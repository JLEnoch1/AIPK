#!/usr/bin/env bash
# AIPK Static Web terminal launcher.
# Usage: ./run.sh [--serve|--daemon|--status|--stop|--logs|--check|--help]
set -Eeuo pipefail

ROOT="$(CDPATH= cd -- "$(dirname -- "$0")" && pwd)"
HOST="${AMPKIT_HOST:-0.0.0.0}"
PORT="${AMPKIT_PORT:-8000}"
DATA_DIR="${AMPKIT_DATA_DIR:-$HOME/.ampkit/data}"
LOG_FILE="${AMPKIT_LOG_FILE:-$DATA_DIR/aipk-web.log}"
PID_FILE="${AMPKIT_PID_FILE:-$DATA_DIR/aipk-web.pid}"
LOG_LEVEL="${AMPKIT_LOG_LEVEL:-info}"

if [ -t 1 ]; then
  BLUE=$'\033[38;5;75m'; GREEN=$'\033[38;5;78m'; YELLOW=$'\033[38;5;221m'; RED=$'\033[38;5;203m'; DIM=$'\033[2m'; RESET=$'\033[0m'
else
  BLUE=""; GREEN=""; YELLOW=""; RED=""; DIM=""; RESET=""
fi

timestamp() { date '+%Y-%m-%d %H:%M:%S %z'; }
line() { local level="$1" color="$2"; shift 2; printf '%s[%s] [%s] [%-5s]%s %s\n' "$color" "$(timestamp)" "$$" "$level" "$RESET" "$*"; }
info() { line INFO "$BLUE" "$@"; }
ok() { line READY "$GREEN" "$@"; }
warn() { line WARN "$YELLOW" "$@"; }
fail() { line ERROR "$RED" "$@" >&2; }

usage() {
  cat <<EOF
AIPK Static Web · Bash terminal

Usage:
  ./run.sh                 Start in foreground and stream server logs
  ./run.sh --daemon        Start with nohup; write PID and log files
  ./run.sh --status        Show service status
  ./run.sh --logs          Follow the daemon log
  ./run.sh --stop          Stop the daemon started by this script
  ./run.sh --check         Validate runtime without starting the service

Environment:
  AMPKIT_HOST=$HOST
  AMPKIT_PORT=$PORT
  AMPKIT_DATA_DIR=$DATA_DIR
  AMPKIT_LOG_FILE=$LOG_FILE
  AMPKIT_WEB_TOKEN=<optional shared token>
EOF
}

check_runtime() {
  [[ "$PORT" =~ ^[0-9]+$ ]] && ((PORT > 0 && PORT < 65536)) || { fail "Invalid AMPKIT_PORT: $PORT"; return 2; }
  command -v python3 >/dev/null 2>&1 || { fail "python3 not found"; return 127; }
  python3 -c 'import fastapi, multipart, uvicorn' >/dev/null 2>&1 || { fail "Missing web dependencies; run: python3 -m pip install -r requirements-web.txt"; return 3; }
  [ -f "$ROOT/ampkit_static/webapp/static/index.html" ] || { fail "Web UI is missing under $ROOT"; return 4; }
  mkdir -p "$DATA_DIR"
  ok "Runtime check passed"
}

show_banner() {
  printf '%s\n' "${BLUE}╭────────────────────────────────────────────────────────────╮${RESET}"
  printf '%s\n' "${BLUE}│${RESET}  AIPK Static Web ${DIM}· evidence-driven Android analysis${RESET}   ${BLUE}│${RESET}"
  printf '%s\n' "${BLUE}╰────────────────────────────────────────────────────────────╯${RESET}"
  info "Listening at http://$HOST:$PORT"
  info "Data directory: $DATA_DIR"
  if [ -n "${AMPKIT_WEB_TOKEN:-}" ]; then info "Access token: enabled"; else warn "Access token: disabled"; fi
}

serve() {
  check_runtime
  show_banner
  info "Starting Uvicorn; press Ctrl+C to stop"
  cd "$ROOT"
  exec python3 -m uvicorn ampkit_static.webapp:app --host "$HOST" --port "$PORT" --log-level "$LOG_LEVEL"
}

daemon_start() {
  check_runtime
  if [ -r "$PID_FILE" ] && kill -0 "$(cat "$PID_FILE")" 2>/dev/null; then
    warn "Already running: PID $(cat "$PID_FILE")"
    return 0
  fi
  mkdir -p "$(dirname "$LOG_FILE")"
  nohup "$0" --serve >"$LOG_FILE" 2>&1 </dev/null &
  local pid=$!
  printf '%s\n' "$pid" > "$PID_FILE"
  sleep 1
  if kill -0 "$pid" 2>/dev/null; then
    ok "Started in background: PID $pid"
    info "URL: http://$HOST:$PORT"
    info "Log: $LOG_FILE"
  else
    fail "Startup failed; inspect $LOG_FILE"
    tail -n 20 "$LOG_FILE" 2>/dev/null || true
    return 1
  fi
}

status() {
  if [ -r "$PID_FILE" ] && kill -0 "$(cat "$PID_FILE")" 2>/dev/null; then
    ok "Running: PID $(cat "$PID_FILE"), http://$HOST:$PORT"
  else
    warn "Stopped"
    return 1
  fi
}

stop() {
  if [ ! -r "$PID_FILE" ]; then warn "No PID file: $PID_FILE"; return 0; fi
  local pid; pid="$(cat "$PID_FILE")"
  if kill -0 "$pid" 2>/dev/null; then
    info "Stopping PID $pid"
    kill "$pid"
    for _ in 1 2 3 4 5; do kill -0 "$pid" 2>/dev/null || break; sleep 1; done
    kill -0 "$pid" 2>/dev/null && { warn "Grace period expired; sending SIGKILL"; kill -9 "$pid"; }
  fi
  rm -f "$PID_FILE"
  ok "Stopped"
}

case "${1:---serve}" in
  --serve) serve ;;
  --daemon) daemon_start ;;
  --status) status ;;
  --stop) stop ;;
  --logs) mkdir -p "$(dirname "$LOG_FILE")"; touch "$LOG_FILE"; info "Following $LOG_FILE"; exec tail -f "$LOG_FILE" ;;
  --check) check_runtime ;;
  --help|-h) usage ;;
  *) fail "Unknown option: $1"; usage >&2; exit 64 ;;
esac
