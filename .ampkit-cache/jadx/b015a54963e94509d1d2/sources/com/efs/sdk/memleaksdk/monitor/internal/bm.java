package com.efs.sdk.memleaksdk.monitor.internal;

import defpackage.pn1;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class bm extends bf {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f8631a = new a(0);
    private static final long serialVersionUID = 3943636164568681903L;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List<bg> f8632c;
    private final bx d;
    private final String e;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(byte b2) {
            this();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bm(List<bg> list, bx bxVar, String str) {
        super((byte) 0);
        pn1.f(list, "leakTraces");
        pn1.f(bxVar, "pattern");
        pn1.f(str, "description");
        this.f8632c = list;
        this.d = bxVar;
        this.e = str;
    }

    @Override // com.efs.sdk.memleaksdk.monitor.internal.bf
    public String a() {
        return ct.a(this.d.toString());
    }

    @Override // com.efs.sdk.memleaksdk.monitor.internal.bf
    public List<bg> c() {
        return this.f8632c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bm)) {
            return false;
        }
        bm bmVar = (bm) obj;
        return pn1.a(c(), bmVar.c()) && pn1.a(this.d, bmVar.d) && pn1.a(this.e, bmVar.e);
    }

    public int hashCode() {
        List<bg> listC = c();
        int iHashCode = (listC != null ? listC.hashCode() : 0) * 31;
        bx bxVar = this.d;
        int iHashCode2 = (iHashCode + (bxVar != null ? bxVar.hashCode() : 0)) * 31;
        String str = this.e;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    @Override // com.efs.sdk.memleaksdk.monitor.internal.bf
    public String toString() {
        return "Leak pattern: " + this.d + "\nDescription: " + this.e + '\n' + super.toString() + '\n';
    }
}
