package com.efs.sdk.memleaksdk.monitor.internal;

import defpackage.pn1;

/* JADX INFO: loaded from: classes3.dex */
public final class cy<B> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f8773a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final B f8774b;

    public cy(int i, B b2) {
        this.f8773a = i;
        this.f8774b = b2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cy)) {
            return false;
        }
        cy cyVar = (cy) obj;
        return this.f8773a == cyVar.f8773a && pn1.a(this.f8774b, cyVar.f8774b);
    }

    public int hashCode() {
        int i = this.f8773a * 31;
        B b2 = this.f8774b;
        return i + (b2 != null ? b2.hashCode() : 0);
    }

    public String toString() {
        return "IntObjectPair(first=" + this.f8773a + ", second=" + this.f8774b + ")";
    }
}
