package com.google.common.base;

import defpackage.dr3;
import defpackage.nz2;
import defpackage.o31;
import java.io.Serializable;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes2.dex */
class Functions$SupplierFunction<F, T> implements o31<F, T>, Serializable {
    private static final long serialVersionUID = 0;
    private final dr3<T> supplier;

    @Override // defpackage.o31
    public T apply(F f) {
        return this.supplier.get();
    }

    @Override // defpackage.o31
    public boolean equals(@CheckForNull Object obj) {
        if (obj instanceof Functions$SupplierFunction) {
            return this.supplier.equals(((Functions$SupplierFunction) obj).supplier);
        }
        return false;
    }

    public int hashCode() {
        return this.supplier.hashCode();
    }

    public String toString() {
        String strValueOf = String.valueOf(this.supplier);
        StringBuilder sb = new StringBuilder(strValueOf.length() + 23);
        sb.append("Functions.forSupplier(");
        sb.append(strValueOf);
        sb.append(")");
        return sb.toString();
    }

    private Functions$SupplierFunction(dr3<T> dr3Var) {
        this.supplier = (dr3) nz2.p(dr3Var);
    }
}
