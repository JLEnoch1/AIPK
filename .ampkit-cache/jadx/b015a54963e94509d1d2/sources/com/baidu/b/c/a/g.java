package com.baidu.b.c.a;

import com.facebook.stetho.dumpapp.Framer;
import com.umeng.analytics.pro.ei;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import javax.crypto.BadPaddingException;
import javax.crypto.IllegalBlockSizeException;

/* JADX INFO: loaded from: classes.dex */
public class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static volatile byte[] f3732a;

    public static byte[] a() throws BadPaddingException, IllegalBlockSizeException, InvalidKeyException, InvalidAlgorithmParameterException {
        if (f3732a == null) {
            synchronized (g.class) {
                if (f3732a == null) {
                    byte[] bArr = new byte[16];
                    System.arraycopy(com.baidu.b.c.c.b.b(), 0, bArr, 0, 16);
                    c cVar = new c();
                    cVar.a(2, bArr, bArr);
                    f3732a = cVar.a(new byte[]{-71, -100, -115, 26, 39, -124, ei.l, ei.l, -31, -46, -56, 1, 25, -127, -99, -107, -54, 51, 46, ei.l, 68, -68, -19, 28, 66, 19, -113, 5, 25, -11, -123, Framer.STDERR_FRAME_PREFIX});
                }
            }
        }
        return f3732a;
    }
}
