package com.google.zxing.qrcode.decoder;

import com.google.zxing.p;

/* JADX INFO: loaded from: classes.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f5990a;

    i(boolean z5) {
        this.f5990a = z5;
    }

    public void a(p[] pVarArr) {
        if (!this.f5990a || pVarArr == null || pVarArr.length < 3) {
            return;
        }
        p pVar = pVarArr[0];
        pVarArr[0] = pVarArr[2];
        pVarArr[2] = pVar;
    }
}
