package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import defpackage.ly5;

/* JADX INFO: loaded from: classes3.dex */
final class d0 extends e0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f10784b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f10785c;
    private int d;

    /* synthetic */ d0(byte[] bArr, int i, int i2, boolean z, ly5 ly5Var) {
        super(null);
        this.d = Integer.MAX_VALUE;
        this.f10784b = 0;
    }

    public final int c(int i) throws zzer {
        int i2 = this.d;
        this.d = 0;
        int i3 = this.f10784b + this.f10785c;
        this.f10784b = i3;
        if (i3 > 0) {
            this.f10785c = i3;
            this.f10784b = i3 - i3;
        } else {
            this.f10785c = 0;
        }
        return i2;
    }
}
