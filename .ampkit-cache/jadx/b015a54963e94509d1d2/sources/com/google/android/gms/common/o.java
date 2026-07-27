package com.google.android.gms.common;

import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes3.dex */
abstract class o extends m {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final WeakReference f10562c = new WeakReference(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private WeakReference f10563b;

    o(byte[] bArr) {
        super(bArr);
        this.f10563b = f10562c;
    }

    @Override // com.google.android.gms.common.m
    final byte[] i() {
        byte[] bArrK;
        synchronized (this) {
            bArrK = (byte[]) this.f10563b.get();
            if (bArrK == null) {
                bArrK = k();
                this.f10563b = new WeakReference(bArrK);
            }
        }
        return bArrK;
    }

    protected abstract byte[] k();
}
