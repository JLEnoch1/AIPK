package com.netease.nimlib.push.packet.asymmetric;

import android.content.Context;
import com.netease.nimlib.o.g;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.math.BigInteger;
import java.nio.ByteBuffer;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.KeyFactory;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import java.security.interfaces.RSAPublicKey;
import java.security.spec.MGF1ParameterSpec;
import java.security.spec.RSAPublicKeySpec;
import java.security.spec.X509EncodedKeySpec;
import javax.crypto.Cipher;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.OAEPParameterSpec;
import javax.crypto.spec.PSource;

/* JADX INFO: loaded from: classes4.dex */
public class e extends a {
    private final AsymmetricType d;
    private final int e;
    private int f;

    /* JADX INFO: renamed from: com.netease.nimlib.push.packet.asymmetric.e$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f16146a;

        static {
            int[] iArr = new int[AsymmetricType.values().length];
            f16146a = iArr;
            try {
                iArr[AsymmetricType.RSA_OAEP_256.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f16146a[AsymmetricType.RSA_OAEP_1.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f16146a[AsymmetricType.RSA.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public e(Context context, AsymmetricType asymmetricType) {
        super(context);
        asymmetricType = asymmetricType == null ? AsymmetricType.RSA : asymmetricType;
        this.d = asymmetricType;
        int i = AnonymousClass1.f16146a[asymmetricType.ordinal()];
        if (i == 1 || i == 2) {
            this.e = this.f - 66;
        } else {
            this.e = this.f - 11;
        }
    }

    private void h() {
        File file = new File(b());
        try {
            FileInputStream fileInputStream = file.exists() ? new FileInputStream(file) : null;
            if ((fileInputStream == null || !a((InputStream) fileInputStream, true)) && !a(this.f16137a.getAssets().open(e()), true)) {
                com.netease.nimlib.log.c.b.a.O("load public key from assets failed!!");
            }
        } catch (Exception e) {
            com.netease.nimlib.log.c.b.a.d("core", "load public key error", e);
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
        return "nim/rsa/";
    }

    @Override // com.netease.nimlib.push.packet.asymmetric.a
    protected String e() {
        return com.netease.nimlib.d.e.c() ? "bbgsvirgin4" : "nim/rsa/r.jks";
    }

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
                this.f16138b = i2;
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
                this.f16139c = publicKeyGeneratePublic;
                RSAPublicKey rSAPublicKey = (RSAPublicKey) publicKeyGeneratePublic;
                this.f = (rSAPublicKey.getModulus().toByteArray().length / 128) * 128;
                if (!z || a.a(rSAPublicKey.getModulus().toString(16), rSAPublicKey.getPublicExponent().toString(16), j)) {
                    try {
                        inputStream.close();
                        return true;
                    } catch (IOException unused2) {
                        return true;
                    }
                }
                g();
                this.f16139c = null;
                return false;
            } finally {
                try {
                    inputStream.close();
                } catch (IOException unused3) {
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
            try {
                inputStream.close();
            } catch (IOException unused4) {
            }
            return false;
        }
    }

    @Override // com.netease.nimlib.push.packet.asymmetric.a
    public void a(int i, String str, String str2, long j) throws Throwable {
        ByteBuffer byteBufferAllocate;
        FileOutputStream fileOutputStream;
        if (str != null && a.a(str, str2, j)) {
            FileOutputStream fileOutputStream2 = null;
            try {
                try {
                    byte[] encoded = KeyFactory.getInstance("RSA").generatePublic(new RSAPublicKeySpec(new BigInteger(str, 16), new BigInteger(str2, 16))).getEncoded();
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
                g();
                com.netease.nimlib.log.c.a.a.a(fileOutputStream2);
            } catch (Throwable th2) {
                fileOutputStream2 = fileOutputStream;
                th = th2;
                com.netease.nimlib.log.c.a.a.a(fileOutputStream2);
                throw th;
            }
        }
    }

    @Override // com.netease.nimlib.push.packet.asymmetric.a
    public byte[] a(PublicKey publicKey, byte[] bArr, int i, int i2) {
        if (bArr != null && i >= 0 && i2 >= 0 && i + i2 <= bArr.length) {
            try {
                Cipher cipherA = a(publicKey, this.d);
                if (cipherA == null) {
                    return null;
                }
                byte[] bArr2 = new byte[(((i2 - 1) / this.e) * 128) + 128];
                int i3 = 0;
                while (i < i2) {
                    int i4 = this.e;
                    int iMin = Math.min(i2 - (i3 * i4), i4);
                    byte[] bArrDoFinal = cipherA.doFinal(bArr, i, iMin);
                    System.arraycopy(bArrDoFinal, 0, bArr2, i3 * 128, bArrDoFinal.length);
                    i3++;
                    i += iMin;
                }
                return bArr2;
            } catch (Exception unused) {
            }
        }
        return null;
    }

    private Cipher a(PublicKey publicKey, AsymmetricType asymmetricType) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        if (asymmetricType == null) {
            return null;
        }
        int i = AnonymousClass1.f16146a[asymmetricType.ordinal()];
        if (i == 1) {
            String strA = g.a("UlNBL0VDQi9PQUVQUGFkZGluZw==");
            com.netease.nimlib.log.b.I("RSAAsymmetric#createAndInitCipher RSA_OAEP_256 transformation = " + strA);
            Cipher cipher = Cipher.getInstance(strA);
            cipher.init(1, publicKey, new OAEPParameterSpec("SHA-256", "MGF1", MGF1ParameterSpec.SHA1, PSource.PSpecified.DEFAULT));
            return cipher;
        }
        if (i == 2) {
            String strA2 = g.a("UlNBL0VDQi9PQUVQV2l0aFNIQS0xQW5kTUdGMVBhZGRpbmc=");
            com.netease.nimlib.log.b.I("RSAAsymmetric#createAndInitCipher RSA_OAEP_1 transformation = " + strA2);
            Cipher cipher2 = Cipher.getInstance(strA2);
            cipher2.init(1, publicKey);
            return cipher2;
        }
        if (i != 3) {
            com.netease.nimlib.log.c.b.a.O("unsupported RSA type, type=" + asymmetricType.name());
            return null;
        }
        String strA3 = g.a("UlNBL0VDQi9QS0NTMVBhZGRpbmc=");
        com.netease.nimlib.log.b.I("RSAAsymmetric#createAndInitCipher RSA transformation = " + strA3);
        Cipher cipher3 = Cipher.getInstance(strA3);
        cipher3.init(1, publicKey);
        return cipher3;
    }
}
