package com.efs.sdk.memleaksdk.monitor.internal;

import defpackage.e31;
import defpackage.pn1;

/* JADX INFO: loaded from: classes3.dex */
public final class bn extends bw {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final String f8633a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final e31<au, Boolean> f8634b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final bx f8635c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public bn(bx bxVar, String str, e31<? super au, Boolean> e31Var) {
        super((byte) 0);
        pn1.f(bxVar, "pattern");
        pn1.f(str, "description");
        pn1.f(e31Var, "patternApplies");
        this.f8635c = bxVar;
        this.f8633a = str;
        this.f8634b = e31Var;
    }

    @Override // com.efs.sdk.memleaksdk.monitor.internal.bw
    public bx a() {
        return this.f8635c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bn)) {
            return false;
        }
        bn bnVar = (bn) obj;
        return pn1.a(a(), bnVar.a()) && pn1.a(this.f8633a, bnVar.f8633a) && pn1.a(this.f8634b, bnVar.f8634b);
    }

    public int hashCode() {
        bx bxVarA = a();
        int iHashCode = (bxVarA != null ? bxVarA.hashCode() : 0) * 31;
        String str = this.f8633a;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        e31<au, Boolean> e31Var = this.f8634b;
        return iHashCode2 + (e31Var != null ? e31Var.hashCode() : 0);
    }

    public String toString() {
        return "library leak: " + a();
    }
}
