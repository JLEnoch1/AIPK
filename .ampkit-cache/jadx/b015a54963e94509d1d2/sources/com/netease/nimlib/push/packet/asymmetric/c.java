package com.netease.nimlib.push.packet.asymmetric;

import android.content.Context;
import com.icinfo.hxcertcore.hxJSBridge.HXBridgeUtil;
import com.netease.nimlib.o.k;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.math.BigInteger;
import java.nio.ByteBuffer;
import java.security.KeyFactory;
import java.security.PublicKey;
import java.security.interfaces.RSAPublicKey;
import java.security.spec.RSAPublicKeySpec;
import java.security.spec.X509EncodedKeySpec;
import java.util.zip.CRC32;

/* JADX INFO: loaded from: classes4.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int f16144a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    PublicKey f16145b;

    public static c a(Context context) throws Throwable {
        c cVar = new c();
        cVar.b(context.getApplicationContext());
        return cVar;
    }

    private void b(Context context) throws Throwable {
        c();
        File file = new File(b());
        try {
            FileInputStream fileInputStream = file.exists() ? new FileInputStream(file) : null;
            if ((fileInputStream == null || !a((InputStream) fileInputStream, true)) && !a(context.getAssets().open(a(true)), false)) {
                com.netease.nimlib.log.c.b.a.O("load public key from assets failed!!");
            }
        } catch (Exception e) {
            com.netease.nimlib.log.c.b.a.d("core", "load public key error", e);
        }
        if (this.f16145b == null) {
            file.delete();
        }
    }

    private void c() throws Throwable {
        if (!com.netease.nimlib.d.e.d() || new File(b()).exists()) {
            return;
        }
        byte[] bArrA = k.a(com.netease.nimlib.c.i().module);
        CRC32 crc32 = new CRC32();
        crc32.update(bArrA, 0, bArrA.length);
        int i = com.netease.nimlib.c.i().publicKeyVersion;
        a(i >= 0 ? i : 0, bArrA, crc32.getValue());
    }

    private void d() {
        new File(b()).delete();
    }

    public void a(int i, byte[] bArr, long j) throws Throwable {
        ByteBuffer byteBufferAllocate;
        FileOutputStream fileOutputStream;
        if (bArr != null && a(bArr, j)) {
            FileOutputStream fileOutputStream2 = null;
            try {
                try {
                    byte[] encoded = KeyFactory.getInstance("RSA").generatePublic(new RSAPublicKeySpec(new BigInteger(bArr), new BigInteger("10001", 16))).getEncoded();
                    byteBufferAllocate = ByteBuffer.allocate(encoded.length + 12);
                    byteBufferAllocate.putLong(j);
                    byteBufferAllocate.putInt(i);
                    byteBufferAllocate.put(encoded);
                    File file = new File(b());
                    if (!file.exists()) {
                        file.getParentFile().mkdirs();
                    }
                    fileOutputStream = new FileOutputStream(new File(b()));
                } catch (Throwable th) {
                    th = th;
                }
            } catch (Exception unused) {
            }
            try {
                fileOutputStream.write(byteBufferAllocate.array(), 0, byteBufferAllocate.capacity());
                com.netease.nimlib.log.c.a.a.a(fileOutputStream);
            } catch (Exception unused2) {
                fileOutputStream2 = fileOutputStream;
                d();
                com.netease.nimlib.log.c.a.a.a(fileOutputStream2);
            } catch (Throwable th2) {
                fileOutputStream2 = fileOutputStream;
                th = th2;
                com.netease.nimlib.log.c.a.a.a(fileOutputStream2);
                throw th;
            }
        }
    }

    private String b() {
        return com.netease.nimlib.a.f14196b + HXBridgeUtil.SPLIT_MARK + a(false);
    }

    public void a() {
        d();
    }

    /* JADX WARN: Can't wrap try/catch for region: R(8:0|2|(5:37|3|(1:5)(1:6)|7|(3:43|9|10)(3:11|12|(3:46|19|20)(4:16|39|17|18)))|22|35|28|29|(1:(0))) */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean a(InputStream inputStream, boolean z) {
        long j;
        byte[] bArr = new byte[256];
        try {
            try {
                int i = inputStream.read(bArr);
                ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
                if (z) {
                    j = byteBufferWrap.getLong();
                    i -= 8;
                } else {
                    j = 0;
                }
                int i2 = byteBufferWrap.getInt();
                this.f16144a = i2;
                if (i2 < 0) {
                    try {
                        inputStream.close();
                    } catch (IOException unused) {
                    }
                    return false;
                }
                byte[] bArr2 = new byte[i - 4];
                byteBufferWrap.get(bArr2);
                PublicKey publicKeyGeneratePublic = KeyFactory.getInstance("RSA").generatePublic(new X509EncodedKeySpec(bArr2));
                this.f16145b = publicKeyGeneratePublic;
                if (!z || a(((RSAPublicKey) publicKeyGeneratePublic).getModulus().toByteArray(), j)) {
                    try {
                        inputStream.close();
                        return true;
                    } catch (IOException unused2) {
                        return true;
                    }
                }
                a();
                this.f16145b = null;
                return false;
            } catch (Exception e) {
                e.printStackTrace();
                try {
                    inputStream.close();
                } catch (IOException unused3) {
                }
                return false;
            }
        } finally {
            inputStream.close();
        }
        inputStream.close();
    }

    private boolean a(byte[] bArr, long j) {
        if (bArr == null) {
            return false;
        }
        CRC32 crc32 = new CRC32();
        crc32.update(bArr, 0, bArr.length);
        return j == crc32.getValue();
    }

    private final String a(boolean z) {
        return com.netease.nimlib.d.e.d() ? "bbgsvirgin4" : z ? "nim/nim_keystore" : "bbgsvirgin";
    }
}
