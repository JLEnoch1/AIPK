package com.google.android.exoplayer2.source.hls;

import android.net.Uri;
import java.io.IOException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.CipherInputStream;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import q2.i0;

/* JADX INFO: loaded from: classes.dex */
class a implements q2.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final q2.l f4380a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final byte[] f4381b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final byte[] f4382c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private CipherInputStream f4383d;

    public a(q2.l lVar, byte[] bArr, byte[] bArr2) {
        this.f4380a = lVar;
        this.f4381b = bArr;
        this.f4382c = bArr2;
    }

    @Override // q2.l
    public final long b(q2.o oVar) {
        try {
            Cipher cipherQ = q();
            try {
                cipherQ.init(2, new SecretKeySpec(this.f4381b, "AES"), new IvParameterSpec(this.f4382c));
                q2.n nVar = new q2.n(this.f4380a, oVar);
                this.f4383d = new CipherInputStream(nVar, cipherQ);
                nVar.b();
                return -1L;
            } catch (InvalidAlgorithmParameterException | InvalidKeyException e6) {
                throw new RuntimeException(e6);
            }
        } catch (NoSuchAlgorithmException | NoSuchPaddingException e7) {
            throw new RuntimeException(e7);
        }
    }

    @Override // q2.l
    public void close() {
        if (this.f4383d != null) {
            this.f4383d = null;
            this.f4380a.close();
        }
    }

    @Override // q2.l
    public final Map f() {
        return this.f4380a.f();
    }

    @Override // q2.l
    public final void i(i0 i0Var) {
        com.google.android.exoplayer2.util.a.e(i0Var);
        this.f4380a.i(i0Var);
    }

    @Override // q2.l
    public final Uri k() {
        return this.f4380a.k();
    }

    protected Cipher q() {
        return Cipher.getInstance("AES/CBC/PKCS7Padding");
    }

    @Override // q2.h
    public final int read(byte[] bArr, int i6, int i7) throws IOException {
        com.google.android.exoplayer2.util.a.e(this.f4383d);
        int i8 = this.f4383d.read(bArr, i6, i7);
        if (i8 < 0) {
            return -1;
        }
        return i8;
    }
}
