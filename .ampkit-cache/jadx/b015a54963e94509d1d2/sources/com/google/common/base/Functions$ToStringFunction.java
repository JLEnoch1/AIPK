package com.google.common.base;

import defpackage.nz2;
import defpackage.o31;

/* JADX INFO: loaded from: classes2.dex */
enum Functions$ToStringFunction implements o31<Object, String> {
    INSTANCE;

    @Override // java.lang.Enum
    public String toString() {
        return "Functions.toStringFunction()";
    }

    @Override // defpackage.o31
    public String apply(Object obj) {
        nz2.p(obj);
        return obj.toString();
    }
}
