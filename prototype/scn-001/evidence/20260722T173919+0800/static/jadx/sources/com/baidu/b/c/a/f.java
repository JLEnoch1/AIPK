package com.baidu.b.c.a;

import java.security.InvalidKeyException;

/* JADX INFO: loaded from: classes.dex */
abstract class f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final b f3730b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final int f3731c;
    byte[] d;

    f(b bVar) {
        this.f3730b = bVar;
        this.f3731c = bVar.a();
    }

    abstract void a();

    abstract void a(boolean z, String str, byte[] bArr, byte[] bArr2) throws InvalidKeyException;

    abstract void a(byte[] bArr, int i, int i2, byte[] bArr2, int i3);

    abstract void b();

    abstract void b(byte[] bArr, int i, int i2, byte[] bArr2, int i3);

    abstract void c();

    void c(byte[] bArr, int i, int i2, byte[] bArr2, int i3) {
        a(bArr, i, i2, bArr2, i3);
    }

    void d(byte[] bArr, int i, int i2, byte[] bArr2, int i3) {
        b(bArr, i, i2, bArr2, i3);
    }
}
