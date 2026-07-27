package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import defpackage.p26;

/* JADX INFO: loaded from: classes3.dex */
final class v1 implements m1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p26 f10864a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f10865b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object[] f10866c;
    private final int d;

    v1(p26 p26Var, String str, Object[] objArr) {
        this.f10864a = p26Var;
        this.f10865b = str;
        this.f10866c = objArr;
        char cCharAt = str.charAt(0);
        if (cCharAt < 55296) {
            this.d = cCharAt;
            return;
        }
        int i = cCharAt & 8191;
        int i2 = 1;
        int i3 = 13;
        while (true) {
            int i4 = i2 + 1;
            char cCharAt2 = str.charAt(i2);
            if (cCharAt2 < 55296) {
                this.d = i | (cCharAt2 << i3);
                return;
            } else {
                i |= (cCharAt2 & 8191) << i3;
                i3 += 13;
                i2 = i4;
            }
        }
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.m1
    public final int S() {
        int i = this.d;
        if ((i & 1) != 0) {
            return 1;
        }
        return (i & 4) == 4 ? 3 : 2;
    }

    final String a() {
        return this.f10865b;
    }

    final Object[] b() {
        return this.f10866c;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.m1
    public final p26 zza() {
        return this.f10864a;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.m1
    public final boolean zzb() {
        return (this.d & 2) == 2;
    }
}
