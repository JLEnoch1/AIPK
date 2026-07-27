package com.efs.sdk.memleaksdk.monitor.internal;

import defpackage.lr4;

/* JADX INFO: loaded from: classes3.dex */
public final class cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f8775a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f8776b;

    public cz(long j, long j2) {
        this.f8775a = j;
        this.f8776b = j2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cz)) {
            return false;
        }
        cz czVar = (cz) obj;
        return this.f8775a == czVar.f8775a && this.f8776b == czVar.f8776b;
    }

    public int hashCode() {
        return (lr4.a(this.f8775a) * 31) + lr4.a(this.f8776b);
    }

    public String toString() {
        return "LongLongPair(first=" + this.f8775a + ", second=" + this.f8776b + ")";
    }
}
