package com.efs.sdk.base.core.model;

/* JADX INFO: loaded from: classes3.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    String f8283a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    byte f8284b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f8285c = 0;
    String d = "none";
    int e = 1;
    long f = 0;
    int g = 1;
    String h = "";
    String i = "";
    long j = 0;
    long k = 0;

    a(String str, byte b2) {
        this.f8284b = (byte) 2;
        this.f8283a = str;
        if (b2 <= 0 || 3 < b2) {
            throw new IllegalArgumentException("log protocol flag invalid : ".concat(String.valueOf((int) b2)));
        }
        this.f8284b = b2;
    }
}
