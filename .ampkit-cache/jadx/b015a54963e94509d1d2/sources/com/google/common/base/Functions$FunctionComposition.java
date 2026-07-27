package com.google.common.base;

import defpackage.nz2;
import defpackage.o31;
import java.io.Serializable;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes2.dex */
class Functions$FunctionComposition<A, B, C> implements o31<A, C>, Serializable {
    private static final long serialVersionUID = 0;
    private final o31<A, ? extends B> f;
    private final o31<B, C> g;

    public Functions$FunctionComposition(o31<B, C> o31Var, o31<A, ? extends B> o31Var2) {
        this.g = (o31) nz2.p(o31Var);
        this.f = (o31) nz2.p(o31Var2);
    }

    @Override // defpackage.o31
    public C apply(A a2) {
        return (C) this.g.apply(this.f.apply(a2));
    }

    @Override // defpackage.o31
    public boolean equals(@CheckForNull Object obj) {
        if (!(obj instanceof Functions$FunctionComposition)) {
            return false;
        }
        Functions$FunctionComposition functions$FunctionComposition = (Functions$FunctionComposition) obj;
        return this.f.equals(functions$FunctionComposition.f) && this.g.equals(functions$FunctionComposition.g);
    }

    public int hashCode() {
        return this.f.hashCode() ^ this.g.hashCode();
    }

    public String toString() {
        String strValueOf = String.valueOf(this.g);
        String strValueOf2 = String.valueOf(this.f);
        StringBuilder sb = new StringBuilder(strValueOf.length() + 2 + strValueOf2.length());
        sb.append(strValueOf);
        sb.append("(");
        sb.append(strValueOf2);
        sb.append(")");
        return sb.toString();
    }
}
