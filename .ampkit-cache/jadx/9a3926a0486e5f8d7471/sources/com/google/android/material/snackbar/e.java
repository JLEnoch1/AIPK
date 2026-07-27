package com.google.android.material.snackbar;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;

/* JADX INFO: loaded from: classes.dex */
class e {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static e f5456c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f5457a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Handler f5458b = new Handler(Looper.getMainLooper(), new a());

    class a implements Handler.Callback {
        a() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            if (message.what != 0) {
                return false;
            }
            e eVar = e.this;
            android.support.v4.media.a.a(message.obj);
            eVar.c(null);
            return true;
        }
    }

    interface b {
    }

    private static class c {
    }

    private e() {
    }

    private boolean a(c cVar, int i6) {
        throw null;
    }

    static e b() {
        if (f5456c == null) {
            f5456c = new e();
        }
        return f5456c;
    }

    private boolean d(b bVar) {
        return false;
    }

    void c(c cVar) {
        synchronized (this.f5457a) {
            a(cVar, 2);
        }
    }

    public void e(b bVar) {
        synchronized (this.f5457a) {
            if (d(bVar)) {
                throw null;
            }
        }
    }

    public void f(b bVar) {
        synchronized (this.f5457a) {
            if (d(bVar)) {
                throw null;
            }
        }
    }
}
