"""Recover dependency source from a pub mirror, closing the source-verification loop.

For un-obfuscated Flutter AOT APKs, ``libapp.so`` leaks ``file:///.../.pub-cache/
hosted/<host>/<name>-<version>/lib/...`` paths (see [[flutter-aot-source-recovery]]).
From those we already know the dependency *name + version + pub host*. This module
turns that into *source text* so the agent can verify hypotheses against real Dart
source (e.g. confirm a host-allowlist actually backstops a deep-link), instead of
guessing from strings alone.

Design constraints:
  - **Offline-safe**: fetching is opt-in; every failure just leaves the source
    empty, it never aborts the audit.
  - **Deterministic**: no credentials; archive URLs are derived from the leaked
    host + name + version. The政采云 private mirror ``pub.cai-inc.com`` is known
    to serve package archives unauthenticated.
  - **Bounded**: one HEAD/GET per dependency with a small timeout; a source-size
    cap keeps the index small enough for the LLM prompt.
"""
from __future__ import annotations

import tarfile
import time
from io import BytesIO
from pathlib import Path
from typing import Any
from urllib.error import HTTPError, URLError
from urllib.request import Request, urlopen

from .surface_extract import DartDependency

# Known pub mirrors, in fallback order. The host in the leaked path is preferred
# when it looks like a pub host (matches the memory of pub.cai-inc.com serving
# unauthenticated archives); otherwise we fall back to public mirrors.
_PUB_MIRROR_HOSTS = (
    "pub.cai-inc.com",
    "pub.flutter-io.cn",
    "pub.dev",
)

# Max bytes of source we are willing to hold per dependency (controls LLM prompt
# size and avoids pulling huge monorepos).
MAX_SOURCE_BYTES = 2_000_000


def _archive_url(host: str, name: str, version: str) -> str:
    """Build the package archive URL for a pub host.

    The政采云 mirror serves ``/packages/<name>/versions/<version>.tar.gz``
    directly (empirically confirmed); pub.dev uses ``/packages/<name>/versions/
    <version>.tar.gz`` as well. We return the first candidate that responds.
    """
    clean_host = host.rstrip("/")
    return f"https://{clean_host}/packages/{name}/versions/{version}.tar.gz"


def _candidate_urls(name: str, version: str, leaked_host: str) -> list[str]:
    """Ordered list of archive URLs to try for a dependency."""
    urls: list[str] = []
    if leaked_host and any(m in leaked_host for m in _PUB_MIRROR_HOSTS):
        urls.append(_archive_url(leaked_host, name, version))
    for host in _PUB_MIRROR_HOSTS:
        u = _archive_url(host, name, version)
        if u not in urls:
            urls.append(u)
    return urls


def _extract_dart_sources(tar_bytes: bytes, max_bytes: int = MAX_SOURCE_BYTES) -> str:
    """Extract concatenated ``lib/**.dart`` text from a pub package tar.gz.

    Returns a single string with ``// === <path> ===`` separators. Source files
    are concatenated so the agent can grep them; the separator keeps file
    boundaries greppable.
    """
    chunks: list[str] = []
    total = 0
    try:
        with tarfile.open(fileobj=BytesIO(tar_bytes), mode="r:gz") as tar:
            for member in tar.getmembers():
                if not member.isfile():
                    continue
                # Only Dart library sources; skip tests, examples, and the
                # pubspec/CHANGELOG noise.
                name = member.name
                if not name.endswith(".dart") or "/lib/" not in f"/{name}":
                    continue
                f = tar.extractfile(member)
                if f is None:
                    continue
                data = f.read()
                if total + len(data) > max_bytes:
                    data = data[: max_bytes - total]
                total += len(data)
                chunks.append(f"// === {name} ===\n")
                chunks.append(data.decode("utf-8", errors="replace"))
                chunks.append("\n")
                if total >= max_bytes:
                    break
    except tarfile.TarError:
        return ""
    return "".join(chunks)


class PubFetcher:
    """Fetches dependency source text from pub mirrors.

    Instances are cheap and stateless; each ``fetch`` is independent. Network
    failures are swallowed and logged to ``errors`` (opt-in diagnostics).
    """

    def __init__(self, timeout: float = 10.0, max_bytes: int = MAX_SOURCE_BYTES) -> None:
        self.timeout = timeout
        self.max_bytes = max_bytes
        self.errors: list[str] = []

    def fetch(self, dep: DartDependency) -> str | None:
        """Return concatenated Dart source for ``dep``, or None if unrecoverable."""
        for url in _candidate_urls(dep.name, dep.version, dep.pub_host):
            try:
                req = Request(url, headers={"User-Agent": "ampkit-flutter-audit/2.0"})
                with urlopen(req, timeout=self.timeout) as resp:
                    data = resp.read(self.max_bytes * 2)  # allow gz overhead
                text = _extract_dart_sources(data, self.max_bytes)
                if text:
                    return text
            except (HTTPError, URLError, OSError, TimeoutError) as exc:
                self.errors.append(f"{url}: {exc}")
        return None

    def __call__(self, dep: DartDependency) -> str | None:
        return self.fetch(dep)
