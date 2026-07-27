package com.google.common.base;

import defpackage.o31;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes2.dex */
enum Functions$IdentityFunction implements o31<Object, Object> {
    INSTANCE;

    @Override // defpackage.o31
    @CheckForNull
    public Object apply(@CheckForNull Object obj) {
        return obj;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "Functions.identity()";
    }
}
