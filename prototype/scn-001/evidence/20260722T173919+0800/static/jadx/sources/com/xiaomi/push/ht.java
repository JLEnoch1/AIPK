package com.xiaomi.push;

/* JADX INFO: loaded from: classes5.dex */
public enum ht {
    RegIdExpired(0),
    PackageUnregistered(1),
    Init(2);


    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private final int f698a;

    ht(int i) {
        this.f698a = i;
    }

    public static ht a(int i) {
        if (i == 0) {
            return RegIdExpired;
        }
        if (i == 1) {
            return PackageUnregistered;
        }
        if (i != 2) {
            return null;
        }
        return Init;
    }

    public int a() {
        return this.f698a;
    }
}
