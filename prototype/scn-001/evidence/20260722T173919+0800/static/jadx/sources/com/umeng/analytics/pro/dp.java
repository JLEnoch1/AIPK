package com.umeng.analytics.pro;

import java.io.Serializable;

/* JADX INFO: loaded from: classes5.dex */
public class dp implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f18423a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte f18424b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f18425c;
    private final boolean d;

    public dp(byte b2, boolean z) {
        this.f18424b = b2;
        this.f18423a = false;
        this.f18425c = null;
        this.d = z;
    }

    public boolean a() {
        return this.f18423a;
    }

    public String b() {
        return this.f18425c;
    }

    public boolean c() {
        return this.f18424b == 12;
    }

    public boolean d() {
        byte b2 = this.f18424b;
        return b2 == 15 || b2 == 13 || b2 == 14;
    }

    public boolean e() {
        return this.d;
    }

    public dp(byte b2) {
        this(b2, false);
    }

    public dp(byte b2, String str) {
        this.f18424b = b2;
        this.f18423a = true;
        this.f18425c = str;
        this.d = false;
    }
}
