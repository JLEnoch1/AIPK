from pathlib import Path
import re


ROOT = Path(__file__).resolve().parent.parent


def _directive(text: str, name: str) -> str:
    match = re.search(rf"^\s*{re.escape(name)}\s+([^;]+);", text, re.MULTILINE)
    assert match, f"missing Nginx directive: {name}"
    return match.group(1).strip()


def test_platform_ingress_large_upload_contract() -> None:
    text = (ROOT / "platform-nginx.conf").read_text(encoding="utf-8")
    assert _directive(text, "client_max_body_size") == "256m"
    for name in (
        "client_body_timeout",
        "proxy_send_timeout",
        "proxy_read_timeout",
        "send_timeout",
    ):
        assert _directive(text, name) == "600s"


def test_platform_ingress_config_is_packaged() -> None:
    pack = (ROOT / "pack.sh").read_text(encoding="utf-8")
    assert "platform-nginx.conf" in pack

