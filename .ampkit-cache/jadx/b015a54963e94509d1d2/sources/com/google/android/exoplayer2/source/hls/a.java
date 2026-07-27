package com.google.android.exoplayer2.source.hls;

import android.net.Uri;
import androidx.annotation.Nullable;
import com.litepal_n.crud.LitePalSupport;
import defpackage.mf;
import defpackage.x70;
import defpackage.xz3;
import defpackage.z70;
import java.io.IOException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.List;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.CipherInputStream;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: classes3.dex */
class a implements x70 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final x70 f9772a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final byte[] f9773b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final byte[] f9774c;

    @Nullable
    private CipherInputStream d;

    public a(x70 x70Var, byte[] bArr, byte[] bArr2) {
        this.f9772a = x70Var;
        this.f9773b = bArr;
        this.f9774c = bArr2;
    }

    @Override // defpackage.x70
    public final long a(com.google.android.exoplayer2.upstream.a aVar) throws IOException {
        try {
            Cipher cipherH = h();
            try {
                cipherH.init(2, new SecretKeySpec(this.f9773b, LitePalSupport.AES), new IvParameterSpec(this.f9774c));
                z70 z70Var = new z70(this.f9772a, aVar);
                this.d = new CipherInputStream(z70Var, cipherH);
                z70Var.q();
                return -1L;
            } catch (InvalidAlgorithmParameterException | InvalidKeyException e) {
                throw new RuntimeException(e);
            }
        } catch (NoSuchAlgorithmException | NoSuchPaddingException e2) {
            throw new RuntimeException(e2);
        }
    }

    @Override // defpackage.x70
    public void close() throws IOException {
        if (this.d != null) {
            this.d = null;
            this.f9772a.close();
        }
    }

    @Override // defpackage.x70
    public final Map<String, List<String>> d() {
        return this.f9772a.d();
    }

    @Override // defpackage.x70
    public final void g(xz3 xz3Var) {
        mf.e(xz3Var);
        this.f9772a.g(xz3Var);
    }

    @Override // defpackage.x70
    @Nullable
    public final Uri getUri() {
        return this.f9772a.getUri();
    }

    protected Cipher h() throws NoSuchPaddingException, NoSuchAlgorithmException {
        return Cipher.getInstance("AES/CBC/PKCS7Padding");
    }

    @Override // defpackage.t70
    public final int read(byte[] bArr, int i, int i2) throws IOException {
        mf.e(this.d);
        int i3 = this.d.read(bArr, i, i2);
        if (i3 < 0) {
            return -1;
        }
        return i3;
    }
}
