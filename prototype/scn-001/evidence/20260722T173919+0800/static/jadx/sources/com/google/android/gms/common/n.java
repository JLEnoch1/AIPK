package com.google.android.gms.common;

import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
final class n extends m {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final byte[] f10561b;

    n(byte[] bArr) {
        super(Arrays.copyOfRange(bArr, 0, 25));
        this.f10561b = bArr;
    }

    @Override // com.google.android.gms.common.m
    final byte[] i() {
        return this.f10561b;
    }
}
