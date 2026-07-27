package com.netease.nimlib.push.packet.asymmetric;

import android.content.Context;
import com.icinfo.hxcertcore.hxJSBridge.HXBridgeUtil;
import com.netease.nimlib.o.k;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.math.BigInteger;
import java.nio.ByteBuffer;
import java.security.KeyFactory;
import java.security.PublicKey;
import java.security.spec.RSAPublicKeySpec;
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
        To view partially-correct add '--show-bad-code' argument
    */
    private boolean a(java.io.InputStream r7, boolean r8) {
        /*
            r6 = this;
            r0 = 256(0x100, float:3.59E-43)
            byte[] r0 = new byte[r0]
            r1 = 0
            int r2 = r7.read(r0)     // Catch: java.lang.Throwable -> L5d java.lang.Exception -> L5f
            java.nio.ByteBuffer r0 = java.nio.ByteBuffer.wrap(r0)     // Catch: java.lang.Throwable -> L5d java.lang.Exception -> L5f
            if (r8 == 0) goto L16
            long r3 = r0.getLong()     // Catch: java.lang.Throwable -> L5d java.lang.Exception -> L5f
            int r2 = r2 + (-8)
            goto L18
        L16:
            r3 = 0
        L18:
            int r5 = r0.getInt()     // Catch: java.lang.Throwable -> L5d java.lang.Exception -> L5f
            r6.f16144a = r5     // Catch: java.lang.Throwable -> L5d java.lang.Exception -> L5f
            if (r5 >= 0) goto L24
            r7.close()     // Catch: java.io.IOException -> L23
        L23:
            return r1
        L24:
            int r2 = r2 + (-4)
            byte[] r2 = new byte[r2]     // Catch: java.lang.Throwable -> L5d java.lang.Exception -> L5f
            r0.get(r2)     // Catch: java.lang.Throwable -> L5d java.lang.Exception -> L5f
            java.lang.String r0 = "RSA"
            java.security.KeyFactory r0 = java.security.KeyFactory.getInstance(r0)     // Catch: java.lang.Throwable -> L5d java.lang.Exception -> L5f
            java.security.spec.X509EncodedKeySpec r5 = new java.security.spec.X509EncodedKeySpec     // Catch: java.lang.Throwable -> L5d java.lang.Exception -> L5f
            r5.<init>(r2)     // Catch: java.lang.Throwable -> L5d java.lang.Exception -> L5f
            java.security.PublicKey r0 = r0.generatePublic(r5)     // Catch: java.lang.Throwable -> L5d java.lang.Exception -> L5f
            r6.f16145b = r0     // Catch: java.lang.Throwable -> L5d java.lang.Exception -> L5f
            if (r8 == 0) goto L58
            java.security.interfaces.RSAPublicKey r0 = (java.security.interfaces.RSAPublicKey) r0     // Catch: java.lang.Throwable -> L5d java.lang.Exception -> L5f
            java.math.BigInteger r8 = r0.getModulus()     // Catch: java.lang.Throwable -> L5d java.lang.Exception -> L5f
            byte[] r8 = r8.toByteArray()     // Catch: java.lang.Throwable -> L5d java.lang.Exception -> L5f
            boolean r8 = r6.a(r8, r3)     // Catch: java.lang.Throwable -> L5d java.lang.Exception -> L5f
            if (r8 != 0) goto L58
            r6.a()     // Catch: java.lang.Throwable -> L5d java.lang.Exception -> L5f
            r8 = 0
            r6.f16145b = r8     // Catch: java.lang.Throwable -> L5d java.lang.Exception -> L5f
            r7.close()     // Catch: java.io.IOException -> L57
        L57:
            return r1
        L58:
            r7.close()     // Catch: java.io.IOException -> L5b
        L5b:
            r7 = 1
            return r7
        L5d:
            r8 = move-exception
            goto L67
        L5f:
            r8 = move-exception
            r8.printStackTrace()     // Catch: java.lang.Throwable -> L5d
            r7.close()     // Catch: java.io.IOException -> L66
        L66:
            return r1
        L67:
            r7.close()     // Catch: java.io.IOException -> L6a
        L6a:
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.netease.nimlib.push.packet.asymmetric.c.a(java.io.InputStream, boolean):boolean");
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
