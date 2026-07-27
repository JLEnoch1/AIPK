package com.baidu.b.a;

import io.flutter.embedding.android.KeyboardMap;

/* JADX INFO: loaded from: classes.dex */
final class j extends g {
    public j(int i, int i2) {
        this.f3669a = KeyboardMap.kValueMask;
        this.f3670b = 4;
        this.f3671c = 32;
        this.d = i;
        this.e = i2;
    }

    @Override // com.baidu.b.a.g
    public b a(byte[] bArr, int i, int i2) {
        k kVar = new k();
        kVar.a(bArr, i, i2);
        return b.a(new long[]{kVar.a()});
    }
}
