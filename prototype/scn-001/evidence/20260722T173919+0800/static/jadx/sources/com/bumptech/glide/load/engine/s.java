package com.bumptech.glide.load.engine;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import defpackage.g73;

/* JADX INFO: loaded from: classes2.dex */
class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f7849a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Handler f7850b = new Handler(Looper.getMainLooper(), new a());

    private static final class a implements Handler.Callback {
        a() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            if (message.what != 1) {
                return false;
            }
            ((g73) message.obj).a();
            return true;
        }
    }

    s() {
    }

    synchronized void a(g73<?> g73Var, boolean z) {
        if (this.f7849a || z) {
            this.f7850b.obtainMessage(1, g73Var).sendToTarget();
        } else {
            this.f7849a = true;
            g73Var.a();
            this.f7849a = false;
        }
    }
}
