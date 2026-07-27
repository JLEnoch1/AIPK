package com.vivo.push.model;

import android.text.TextUtils;

/* JADX INFO: loaded from: classes5.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f19112a;
    private String d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f19113b = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f19114c = -1;
    private boolean e = false;
    private boolean f = false;

    public b(String str) {
        if (TextUtils.isEmpty(str)) {
            throw new IllegalAccessError("PushPackageInfo need a non-null pkgName.");
        }
        this.f19112a = str;
    }

    public final String a() {
        return this.f19112a;
    }

    public final long b() {
        return this.f19113b;
    }

    public final boolean c() {
        return this.e;
    }

    public final boolean d() {
        return this.f;
    }

    public final String toString() {
        return "PushPackageInfo{mPackageName=" + this.f19112a + ", mPushVersion=" + this.f19113b + ", mPackageVersion=" + this.f19114c + ", mInBlackList=" + this.e + ", mPushEnable=" + this.f + "}";
    }

    public final void a(long j) {
        this.f19113b = j;
    }

    public final void b(boolean z) {
        this.f = z;
    }

    public final void a(boolean z) {
        this.e = z;
    }

    public final void a(int i) {
        this.f19114c = i;
    }

    public final void a(String str) {
        this.d = str;
    }
}
