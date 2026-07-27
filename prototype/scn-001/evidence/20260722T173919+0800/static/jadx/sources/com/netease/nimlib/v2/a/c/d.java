package com.netease.nimlib.v2.a.c;

import com.netease.nimlib.o.y;
import com.netease.nimlib.v2.a.c.b.d;

/* JADX INFO: loaded from: classes4.dex */
public class d {

    public static final class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private long f16882a = y.a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final com.netease.nimlib.v2.a.c.b f16883b;

        public a(com.netease.nimlib.v2.a.c.b bVar) {
            this.f16883b = bVar;
        }

        public void a(long j) {
            this.f16882a = j;
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (this.f16883b) {
                d.a(this.f16883b, true, this.f16882a);
            }
        }
    }

    public static final class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private long f16884a = y.a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final com.netease.nimlib.v2.a.c.b f16885b;

        public b(com.netease.nimlib.v2.a.c.b bVar) {
            this.f16885b = bVar;
        }

        public void a(long j) {
            this.f16884a = j;
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (this.f16885b) {
                d.a(this.f16885b, false, this.f16884a);
            }
        }
    }

    static void a(com.netease.nimlib.v2.a.c.b bVar, boolean z, long j) {
        com.netease.nimlib.log.c.b.a.e("V2LoginStateMachineTimeouts", String.format("LoginTimeoutRunnable run... %s  %s %s -> %s", Boolean.valueOf(z), bVar.h, Long.valueOf(j), Long.valueOf(y.a())));
        com.netease.nimlib.push.net.d dVar = bVar.e;
        if (dVar != null) {
            dVar.c();
        }
        Object[] objArr = new Object[1];
        objArr[0] = z ? "API" : "Protocol";
        bVar.a((d.a) new d.a.b(new Throwable(String.format("Login %s Timeout", objArr)), z));
    }
}
