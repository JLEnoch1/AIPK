package com.google.zxing.qrcode.decoder;

import defpackage.q83;

/* JADX INFO: loaded from: classes4.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f11891a;

    f(boolean z) {
        this.f11891a = z;
    }

    public void a(q83[] q83VarArr) {
        if (!this.f11891a || q83VarArr == null || q83VarArr.length < 3) {
            return;
        }
        q83 q83Var = q83VarArr[0];
        q83VarArr[0] = q83VarArr[2];
        q83VarArr[2] = q83Var;
    }
}
