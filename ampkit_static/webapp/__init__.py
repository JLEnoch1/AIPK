"""AIPK Web UI — a lightweight single-container web frontend for `ampkit scan`.

Exposes the FastAPI `app` (see server.py). Launch with:

    uvicorn ampkit_static.webapp:app --host 0.0.0.0 --port 8000
"""
from ampkit_static.webapp.server import app

__all__ = ["app"]
