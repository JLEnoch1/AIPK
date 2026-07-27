package com.netease.nimlib.push.packet.asymmetric;

import android.content.Context;
import android.util.Pair;
import com.netease.nimlib.push.packet.a.a.b.a;
import com.netease.nimlib.push.packet.a.a.c.i;
import com.netease.nimlib.push.packet.a.a.c.k;
import com.netease.nimlib.push.packet.a.a.g;
import com.netease.nimlib.push.packet.a.b.a.h;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.math.BigInteger;
import java.nio.ByteBuffer;
import java.security.PublicKey;
import java.security.spec.X509EncodedKeySpec;

/* JADX INFO: loaded from: classes4.dex */
public class f extends com.netease.nimlib.push.packet.asymmetric.a {
    private static final com.netease.nimlib.push.packet.a.b.a.a.a.a d;
    private static final BigInteger e;
    private static final BigInteger f;
    private static final h g;
    private static final com.netease.nimlib.push.packet.a.a.c.f h;

    private class a implements PublicKey {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final BigInteger f16148b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final BigInteger f16149c;
        private final X509EncodedKeySpec d;

        public a(BigInteger bigInteger, BigInteger bigInteger2) {
            this.f16148b = bigInteger;
            this.f16149c = bigInteger2;
            this.d = new X509EncodedKeySpec(new BigInteger("4" + a(bigInteger) + a(bigInteger2), 16).toByteArray());
        }

        @Override // java.security.Key
        public String getAlgorithm() {
            return "SM2";
        }

        @Override // java.security.Key
        public byte[] getEncoded() {
            return this.d.getEncoded();
        }

        @Override // java.security.Key
        public String getFormat() {
            return this.d.getFormat();
        }

        public String toString() {
            return new String(getEncoded());
        }

        private Pair<BigInteger, BigInteger> a(String str) {
            int length = str.length();
            return new Pair<>(new BigInteger(str.substring(1, 65), 16), new BigInteger(str.substring(length - 64, length), 16));
        }

        private String a(BigInteger bigInteger) {
            if (bigInteger == null) {
                return null;
            }
            String string = bigInteger.toString(16);
            int length = 64 - string.length();
            if (length < 0) {
                return null;
            }
            if (length == 0) {
                return string;
            }
            return String.format("%0" + length + "d%s", 0, string);
        }

        public a(byte[] bArr) {
            if (bArr != null) {
                String string = new BigInteger(bArr).toString(16);
                if (string.length() == 129) {
                    Pair<BigInteger, BigInteger> pairA = a(string);
                    this.f16148b = (BigInteger) pairA.first;
                    this.f16149c = (BigInteger) pairA.second;
                    this.d = new X509EncodedKeySpec(new BigInteger(string, 16).toByteArray());
                    return;
                }
                throw new IllegalArgumentException("构造SM2PublicKey失败，buffer位数不对");
            }
            throw new NullPointerException("构造SM2PublicKey失败，buffer为空");
        }
    }

    static {
        com.netease.nimlib.push.packet.a.b.a.a.a.a aVar = new com.netease.nimlib.push.packet.a.b.a.a.a.a();
        d = aVar;
        BigInteger bigInteger = new BigInteger("32C4AE2C1F1981195F9904466A39C9948FE30BBFF2660BE1715A4589334C74C7", 16);
        e = bigInteger;
        BigInteger bigInteger2 = new BigInteger("BC3736A2F4F6779C59BDCEE36B692153D0A9877CC62A474002DF32E52139F0A0", 16);
        f = bigInteger2;
        h hVarB = aVar.b(bigInteger, bigInteger2);
        g = hVarB;
        h = new com.netease.nimlib.push.packet.a.a.c.f(aVar, hVarB, aVar.g(), aVar.h());
    }

    public f(Context context) {
        super(context);
    }

    private void h() {
        File file = new File(b());
        try {
            FileInputStream fileInputStream = file.exists() ? new FileInputStream(file) : null;
            if ((fileInputStream == null || !a(fileInputStream, true)) && !a(this.f16137a.getAssets().open(e()), true)) {
                com.netease.nimlib.log.c.b.a.O("load public key from assets failed!!");
            }
        } catch (Exception e2) {
            com.netease.nimlib.log.c.b.a.d("core", "load public key error", e2);
        }
        if (this.f16139c == null) {
            file.delete();
        }
    }

    @Override // com.netease.nimlib.push.packet.asymmetric.a
    protected void a() {
        f();
        h();
    }

    @Override // com.netease.nimlib.push.packet.asymmetric.a
    protected String c() {
        return "nim/sm2/";
    }

    @Override // com.netease.nimlib.push.packet.asymmetric.a
    protected String e() {
        return com.netease.nimlib.d.e.c() ? "bbgsvirgin4" : "nim/sm2/r.jks";
    }

    /* JADX WARN: Can't wrap try/catch for region: R(8:0|2|(5:39|3|(1:5)(1:6)|7|(3:43|9|10)(3:11|12|(3:35|19|20)(4:16|41|17|18)))|22|37|28|29|(1:(0))) */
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
            int r2 = r7.read(r0)     // Catch: java.lang.Throwable -> L5b java.lang.Exception -> L5d
            java.nio.ByteBuffer r0 = java.nio.ByteBuffer.wrap(r0)     // Catch: java.lang.Throwable -> L5b java.lang.Exception -> L5d
            if (r8 == 0) goto L16
            long r3 = r0.getLong()     // Catch: java.lang.Throwable -> L5b java.lang.Exception -> L5d
            int r2 = r2 + (-8)
            goto L18
        L16:
            r3 = 0
        L18:
            int r5 = r0.getInt()     // Catch: java.lang.Throwable -> L5b java.lang.Exception -> L5d
            r6.f16138b = r5     // Catch: java.lang.Throwable -> L5b java.lang.Exception -> L5d
            if (r5 >= 0) goto L24
            r7.close()     // Catch: java.io.IOException -> L23
        L23:
            return r1
        L24:
            int r2 = r2 + (-4)
            byte[] r2 = new byte[r2]     // Catch: java.lang.Throwable -> L5b java.lang.Exception -> L5d
            r0.get(r2)     // Catch: java.lang.Throwable -> L5b java.lang.Exception -> L5d
            com.netease.nimlib.push.packet.asymmetric.f$a r0 = new com.netease.nimlib.push.packet.asymmetric.f$a     // Catch: java.lang.Throwable -> L5b java.lang.Exception -> L5d
            r0.<init>(r2)     // Catch: java.lang.Throwable -> L5b java.lang.Exception -> L5d
            r6.f16139c = r0     // Catch: java.lang.Throwable -> L5b java.lang.Exception -> L5d
            if (r8 == 0) goto L56
            java.math.BigInteger r8 = com.netease.nimlib.push.packet.asymmetric.f.a.a(r0)     // Catch: java.lang.Throwable -> L5b java.lang.Exception -> L5d
            r2 = 16
            java.lang.String r8 = r8.toString(r2)     // Catch: java.lang.Throwable -> L5b java.lang.Exception -> L5d
            java.math.BigInteger r0 = com.netease.nimlib.push.packet.asymmetric.f.a.b(r0)     // Catch: java.lang.Throwable -> L5b java.lang.Exception -> L5d
            java.lang.String r0 = r0.toString(r2)     // Catch: java.lang.Throwable -> L5b java.lang.Exception -> L5d
            boolean r8 = com.netease.nimlib.push.packet.asymmetric.a.a(r8, r0, r3)     // Catch: java.lang.Throwable -> L5b java.lang.Exception -> L5d
            if (r8 != 0) goto L56
            r6.g()     // Catch: java.lang.Throwable -> L5b java.lang.Exception -> L5d
            r8 = 0
            r6.f16139c = r8     // Catch: java.lang.Throwable -> L5b java.lang.Exception -> L5d
            r7.close()     // Catch: java.io.IOException -> L55
        L55:
            return r1
        L56:
            r7.close()     // Catch: java.io.IOException -> L59
        L59:
            r7 = 1
            return r7
        L5b:
            r8 = move-exception
            goto L65
        L5d:
            r8 = move-exception
            r8.printStackTrace()     // Catch: java.lang.Throwable -> L5b
            r7.close()     // Catch: java.io.IOException -> L64
        L64:
            return r1
        L65:
            r7.close()     // Catch: java.io.IOException -> L68
        L68:
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.netease.nimlib.push.packet.asymmetric.f.a(java.io.InputStream, boolean):boolean");
    }

    @Override // com.netease.nimlib.push.packet.asymmetric.a
    public void a(int i, String str, String str2, long j) throws Throwable {
        ByteBuffer byteBufferAllocate;
        FileOutputStream fileOutputStream;
        if (str == null || str2 == null || !com.netease.nimlib.push.packet.asymmetric.a.a(str, str2, j)) {
            return;
        }
        FileOutputStream fileOutputStream2 = null;
        try {
            try {
                byte[] encoded = new a(new BigInteger(str, 16), new BigInteger(str2, 16)).getEncoded();
                byteBufferAllocate = ByteBuffer.allocate(encoded.length + 12);
                byteBufferAllocate.putLong(j);
                byteBufferAllocate.putInt(i);
                byteBufferAllocate.put(encoded);
                File file = new File(b());
                if (!file.exists()) {
                    file.getParentFile().mkdirs();
                }
                fileOutputStream = new FileOutputStream(new File(b()));
            } catch (Exception unused) {
            }
        } catch (Throwable th) {
            th = th;
        }
        try {
            fileOutputStream.write(byteBufferAllocate.array(), 0, byteBufferAllocate.capacity());
            com.netease.nimlib.log.c.a.a.a(fileOutputStream);
        } catch (Exception unused2) {
            fileOutputStream2 = fileOutputStream;
            g();
            com.netease.nimlib.log.c.a.a.a(fileOutputStream2);
        } catch (Throwable th2) {
            fileOutputStream2 = fileOutputStream;
            th = th2;
            com.netease.nimlib.log.c.a.a.a(fileOutputStream2);
            throw th;
        }
    }

    @Override // com.netease.nimlib.push.packet.asymmetric.a
    public byte[] a(PublicKey publicKey, byte[] bArr, int i, int i2) {
        int i3;
        i iVarA;
        if (bArr == null || i < 0 || i2 < 0 || i >= bArr.length || (i3 = i2 + i) > bArr.length || (iVarA = a(publicKey)) == null) {
            return null;
        }
        com.netease.nimlib.push.packet.a.a.b.a aVar = new com.netease.nimlib.push.packet.a.a.b.a(a.EnumC0571a.C1C2C3);
        aVar.a(true, (com.netease.nimlib.push.packet.a.a.a) new k(iVarA));
        try {
            return aVar.a(bArr, i, i3);
        } catch (g e2) {
            e2.printStackTrace();
            return null;
        }
    }

    private i a(PublicKey publicKey) {
        if (!(publicKey instanceof a)) {
            return null;
        }
        a aVar = (a) publicKey;
        byte[] byteArray = aVar.f16148b.toByteArray();
        byte[] byteArray2 = aVar.f16149c.toByteArray();
        return new i(new com.netease.nimlib.push.packet.a.b.a.a.a.d(d, new com.netease.nimlib.push.packet.a.b.a.a.a.c(new BigInteger(byteArray)), new com.netease.nimlib.push.packet.a.b.a.a.a.c(new BigInteger(byteArray2))), h);
    }
}
