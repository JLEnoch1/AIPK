package com.netease.nimlib.user;

/* JADX INFO: loaded from: classes4.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f16823a;

    public a() {
    }

    public a(int i) {
        this.f16823a = i;
    }

    public static final a a(com.netease.nimlib.push.packet.b.c cVar) {
        return new a(cVar.d(1));
    }

    public boolean a() {
        return this.f16823a == 1;
    }
}
