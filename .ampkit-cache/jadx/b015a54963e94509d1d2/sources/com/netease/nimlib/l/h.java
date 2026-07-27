package com.netease.nimlib.l;

/* JADX INFO: loaded from: classes4.dex */
public enum h {
    MESSAGE("MESSAGE", 1),
    ADD_BUDDY("ADD_BUDDY", 2);


    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final h[] f15367c;
    public static final h[] d;
    private String e;
    private int f;

    static {
        h hVar = MESSAGE;
        h hVar2 = ADD_BUDDY;
        f15367c = new h[]{hVar, hVar2};
        d = new h[]{hVar, hVar2};
    }

    h(String str, int i) {
        this.e = str;
        this.f = i;
    }

    public String a() {
        return this.e;
    }

    public int b() {
        return this.f;
    }

    public int c() {
        return ordinal();
    }
}
