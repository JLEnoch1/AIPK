package com.netease.nimlib.qchat;

/* JADX INFO: loaded from: classes4.dex */
public class g extends com.netease.nimlib.o.j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long f16514a;

    public g(long j, int i) {
        super(j, i);
        this.f16514a = 0L;
    }

    public void a(long j) {
        this.f16514a = j;
        a();
    }

    public boolean b(long j) {
        if (j == this.f16514a) {
            return super.b();
        }
        c();
        return true;
    }
}
