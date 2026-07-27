package com.taobao.accs.utl;

import com.facebook.stetho.dumpapp.Framer;
import com.litepal_n.crud.LitePalSupport;
import java.security.MessageDigest;
import java.security.spec.AlgorithmParameterSpec;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;

/* JADX INFO: loaded from: classes5.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final byte[] f18061a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final ThreadLocal<Cipher> f18062b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final AlgorithmParameterSpec f18063c;

    static {
        byte[] bArr = {82, 22, Framer.STDERR_FRAME_PREFIX, 44, -16, 124, -40, -114, -87, -40, 37, 23, -56, 23, -33, 75};
        f18061a = bArr;
        f18062b = new ThreadLocal<>();
        f18063c = new IvParameterSpec(bArr);
    }

    public static byte[] a(byte[] bArr) {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance(LitePalSupport.MD5);
            messageDigest.update(bArr);
            return messageDigest.digest();
        } catch (Throwable th) {
            throw new RuntimeException("md5 value Throwable", th);
        }
    }
}
