package com.netease.nimlib.i.a.c;

/* JADX INFO: loaded from: classes4.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f15103a;

    public abstract boolean a();

    public boolean a(long j) throws InterruptedException, com.netease.nimlib.i.a.a.b {
        long jCurrentTimeMillis = System.currentTimeMillis();
        synchronized (this) {
            if (a()) {
                return true;
            }
            if (j <= 0) {
                return a();
            }
            do {
                try {
                    com.netease.nimlib.log.b.B("waiting...");
                    this.f15103a = true;
                    wait(j);
                    com.netease.nimlib.log.b.B("wait done!");
                    if (a()) {
                        this.f15103a = false;
                        return true;
                    }
                    j -= System.currentTimeMillis() - jCurrentTimeMillis;
                } catch (InterruptedException e) {
                    this.f15103a = false;
                    com.netease.nimlib.log.b.B("wait done as interrupted! e=" + e.getMessage());
                    throw e;
                }
            } while (j > 0);
            this.f15103a = false;
            com.netease.nimlib.log.b.B("wait done as timeout!");
            throw new com.netease.nimlib.i.a.a.b("wait time out");
        }
    }

    public void b() {
        if (this.f15103a) {
            com.netease.nimlib.log.b.B("onEvent on thread=" + Thread.currentThread().getId());
            synchronized (this) {
                if (a()) {
                    com.netease.nimlib.log.b.B("notify all...");
                    notifyAll();
                }
            }
        }
    }
}
