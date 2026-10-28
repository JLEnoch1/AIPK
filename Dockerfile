# AIPK Static Web — single-container image.
#
# NOTE on the toolchain: the scan engines are NOT pip packages and are NOT in
# this repository (they live under .tools/, which is gitignored). This image
# ships the Python web layer + a JDK; the engines are expected to be mounted at
# /app/.tools (and /app/soot for the Soot patches) via a volume, per the
# docker-compose.yml. Engines required:
#   - jadx            (JADX_BIN env or on PATH; 钉版 1.5.5 — deploy.sh/ci.yml 互指认)
#   - aapt2           (from Android build-tools)
#   - semgrep         (.tools/semgrep-venv/bin/semgrep — must be a LINUX venv,
#                      not the macOS venv in this checkout)
#   - flowdroid       (.tools/flowdroid/*.jar)
# AppShark 已按 DEC-031 彻底移除（原 :13 行）——stage/appshark/* 槽位仅为
# golden schema 兼容保留，运行时恒 degraded/unavailable。
# NOTE on production: 生产（lingji 容器）当前走 deploy.sh 裸进程 + supervisor
# 部署，本镜像是等价备用运行时；requirements-web.txt 同为两者的 pip 清单。
FROM python:3.11-slim

# JRE for Soot/FlowDroid subprocesses.
RUN apt-get update && apt-get install -y --no-install-recommends \
        openjdk-17-jre-headless \
        curl \
    && rm -rf /var/lib/apt/lists/*

ENV PYTHONUNBUFFERED=1 \
    PIP_NO_CACHE_DIR=1 \
    JAVA_HOME=/usr/lib/jvm/java-17-openjdk-amd64

WORKDIR /app

# Install Python deps first for better layer caching.
COPY requirements-web.txt .
RUN pip install -r requirements-web.txt

# Copy the application (toolchain excluded via .dockerignore; mounted at runtime).
COPY . .

EXPOSE 8000

CMD ["uvicorn", "ampkit_static.webapp:app", "--host", "0.0.0.0", "--port", "8000"]
