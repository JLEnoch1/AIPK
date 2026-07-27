package com.google.common.base;

import defpackage.nz2;
import defpackage.o31;
import defpackage.xz2;
import java.io.Serializable;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes2.dex */
class Functions$PredicateFunction<T> implements o31<T, Boolean>, Serializable {
    private static final long serialVersionUID = 0;
    private final xz2<T> predicate;

    @Override // defpackage.o31
    public boolean equals(@CheckForNull Object obj) {
        if (obj instanceof Functions$PredicateFunction) {
            return this.predicate.equals(((Functions$PredicateFunction) obj).predicate);
        }
        return false;
    }

    public int hashCode() {
        return this.predicate.hashCode();
    }

    public String toString() {
        String strValueOf = String.valueOf(this.predicate);
        StringBuilder sb = new StringBuilder(strValueOf.length() + 24);
        sb.append("Functions.forPredicate(");
        sb.append(strValueOf);
        sb.append(")");
        return sb.toString();
    }

    private Functions$PredicateFunction(xz2<T> xz2Var) {
        this.predicate = (xz2) nz2.p(xz2Var);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // defpackage.o31
    public Boolean apply(T t) {
        return Boolean.valueOf(this.predicate.apply(t));
    }
}
