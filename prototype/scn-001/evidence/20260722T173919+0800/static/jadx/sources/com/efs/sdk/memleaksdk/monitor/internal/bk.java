package com.efs.sdk.memleaksdk.monitor.internal;

import defpackage.pn1;
import java.io.Serializable;
import kotlin.NoWhenBranchMatchedException;

/* JADX INFO: loaded from: classes3.dex */
public final class bk implements Serializable {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f8623c = new a(0);
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final bi f8624a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final b f8625b;
    private final String d;
    private final String e;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(byte b2) {
            this();
        }
    }

    public enum b {
        INSTANCE_FIELD,
        STATIC_FIELD,
        LOCAL,
        ARRAY_ENTRY
    }

    public bk(bi biVar, b bVar, String str, String str2) {
        pn1.f(biVar, "originObject");
        pn1.f(bVar, "referenceType");
        pn1.f(str, "owningClassName");
        pn1.f(str2, "referenceName");
        this.f8624a = biVar;
        this.f8625b = bVar;
        this.d = str;
        this.e = str2;
    }

    public final String a() {
        return ct.a(this.d, '.');
    }

    public final String b() {
        int i = bl.f8629a[this.f8625b.ordinal()];
        if (i == 1) {
            return '[' + this.e + ']';
        }
        if (i == 2 || i == 3) {
            return this.e;
        }
        if (i == 4) {
            return "<Java Local>";
        }
        throw new NoWhenBranchMatchedException();
    }

    public final String c() {
        int i = bl.f8630b[this.f8625b.ordinal()];
        if (i == 1) {
            return "[x]";
        }
        if (i == 2 || i == 3) {
            return this.e;
        }
        if (i == 4) {
            return "<Java Local>";
        }
        throw new NoWhenBranchMatchedException();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bk)) {
            return false;
        }
        bk bkVar = (bk) obj;
        return pn1.a(this.f8624a, bkVar.f8624a) && pn1.a(this.f8625b, bkVar.f8625b) && pn1.a(this.d, bkVar.d) && pn1.a(this.e, bkVar.e);
    }

    public int hashCode() {
        bi biVar = this.f8624a;
        int iHashCode = (biVar != null ? biVar.hashCode() : 0) * 31;
        b bVar = this.f8625b;
        int iHashCode2 = (iHashCode + (bVar != null ? bVar.hashCode() : 0)) * 31;
        String str = this.d;
        int iHashCode3 = (iHashCode2 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.e;
        return iHashCode3 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return "LeakTraceReference(originObject=" + this.f8624a + ", referenceType=" + this.f8625b + ", owningClassName=" + this.d + ", referenceName=" + this.e + ")";
    }
}
