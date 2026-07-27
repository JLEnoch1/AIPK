package com.efs.sdk.memleaksdk.monitor.internal;

import defpackage.lr4;
import defpackage.pn1;

/* JADX INFO: loaded from: classes3.dex */
public final class db<B> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f8787a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final B f8788b;

    public db(long j, B b2) {
        this.f8787a = j;
        this.f8788b = b2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof db)) {
            return false;
        }
        db dbVar = (db) obj;
        return this.f8787a == dbVar.f8787a && pn1.a(this.f8788b, dbVar.f8788b);
    }

    public int hashCode() {
        int iA = lr4.a(this.f8787a) * 31;
        B b2 = this.f8788b;
        return iA + (b2 != null ? b2.hashCode() : 0);
    }

    public String toString() {
        return "LongObjectPair(first=" + this.f8787a + ", second=" + this.f8788b + ")";
    }
}
