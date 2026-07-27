package com.umeng.analytics.pro;

/* JADX INFO: loaded from: classes5.dex */
public final class dz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f18452a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte f18453b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f18454c;

    public dz() {
        this("", (byte) 0, 0);
    }

    public boolean a(dz dzVar) {
        return this.f18452a.equals(dzVar.f18452a) && this.f18453b == dzVar.f18453b && this.f18454c == dzVar.f18454c;
    }

    public boolean equals(Object obj) {
        if (obj instanceof dz) {
            return a((dz) obj);
        }
        return false;
    }

    public String toString() {
        return "<TMessage name:'" + this.f18452a + "' type: " + ((int) this.f18453b) + " seqid:" + this.f18454c + ">";
    }

    public dz(String str, byte b2, int i) {
        this.f18452a = str;
        this.f18453b = b2;
        this.f18454c = i;
    }
}
