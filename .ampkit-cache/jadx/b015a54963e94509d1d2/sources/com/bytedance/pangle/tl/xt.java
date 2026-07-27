package com.bytedance.pangle.tl;

import android.util.ArrayMap;
import android.util.Pair;
import androidx.annotation.RequiresApi;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.KeyFactory;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import java.security.Signature;
import java.security.SignatureException;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.X509EncodedKeySpec;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
@RequiresApi(api = 21)
public class xt {

    public static class j {
        public final X509Certificate[][] j;
        public final byte[] xt;

        public j(X509Certificate[][] x509CertificateArr, byte[] bArr) {
            this.j = x509CertificateArr;
            this.xt = bArr;
        }
    }

    private static boolean j(int i) {
        if (i == 513 || i == 514 || i == 769 || i == 1057 || i == 1059 || i == 1061) {
            return true;
        }
        switch (i) {
            case 257:
            case 258:
            case MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_RANGE_TIME /* 259 */:
            case 260:
                return true;
            default:
                return false;
        }
    }

    public static X509Certificate[][] j(RandomAccessFile randomAccessFile, String str) throws ws, SecurityException, IOException {
        jy jyVar = m.j.get(str).get(1896449818);
        if (jyVar != null) {
            return j(randomAccessFile, jyVar, true).j;
        }
        throw new ws("findVerifiedSigner, No APK Signature Scheme v2 signature in package");
    }

    private static j j(RandomAccessFile randomAccessFile, jy jyVar, boolean z) throws SecurityException, IOException {
        ArrayMap arrayMap = new ArrayMap();
        ArrayList arrayList = new ArrayList();
        try {
            CertificateFactory certificateFactory = CertificateFactory.getInstance("X.509");
            try {
                ByteBuffer byteBufferJ = m.j(jyVar.j);
                int i = 0;
                while (byteBufferJ.hasRemaining()) {
                    i++;
                    try {
                        arrayList.add(j(m.j(byteBufferJ), arrayMap, certificateFactory));
                    } catch (IOException | SecurityException | BufferUnderflowException e) {
                        throw new SecurityException("Failed to parse/verify signer #" + i + " block", e);
                    }
                }
                if (i > 0) {
                    if (!arrayMap.isEmpty()) {
                        if (z) {
                            m.j(arrayMap, randomAccessFile, jyVar);
                        }
                        return new j((X509Certificate[][]) arrayList.toArray(new X509Certificate[arrayList.size()][]), arrayMap.containsKey(3) ? m.j((byte[]) arrayMap.get(3), randomAccessFile.length(), jyVar) : null);
                    }
                    throw new SecurityException("No content digests found");
                }
                throw new SecurityException("No signers found");
            } catch (IOException e2) {
                throw new SecurityException("Failed to read list of signers", e2);
            }
        } catch (CertificateException e3) {
            throw new RuntimeException("Failed to obtain X.509 CertificateFactory", e3);
        }
    }

    private static X509Certificate[] j(ByteBuffer byteBuffer, Map<Integer, byte[]> map, CertificateFactory certificateFactory) throws IOException, SecurityException {
        ByteBuffer byteBufferJ = m.j(byteBuffer);
        ByteBuffer byteBufferJ2 = m.j(byteBuffer);
        byte[] bArrXt = m.xt(byteBuffer);
        ArrayList arrayList = new ArrayList();
        byte[] bArrXt2 = null;
        byte[] bArrXt3 = null;
        int i = -1;
        int i2 = 0;
        while (byteBufferJ2.hasRemaining()) {
            i2++;
            try {
                ByteBuffer byteBufferJ3 = m.j(byteBufferJ2);
                if (byteBufferJ3.remaining() >= 8) {
                    int i3 = byteBufferJ3.getInt();
                    arrayList.add(Integer.valueOf(i3));
                    if (j(i3) && (i == -1 || m.j(i3, i) > 0)) {
                        bArrXt3 = m.xt(byteBufferJ3);
                        i = i3;
                    }
                } else {
                    throw new SecurityException("Signature record too short");
                }
            } catch (IOException | BufferUnderflowException e) {
                throw new SecurityException("Failed to parse signature record #".concat(String.valueOf(i2)), e);
            }
        }
        if (i == -1) {
            if (i2 == 0) {
                throw new SecurityException("No signatures found");
            }
            throw new SecurityException("No supported signatures found");
        }
        String strCw = m.cw(i);
        Pair<String, ? extends AlgorithmParameterSpec> pairR = m.r(i);
        String str = (String) pairR.first;
        AlgorithmParameterSpec algorithmParameterSpec = (AlgorithmParameterSpec) pairR.second;
        try {
            PublicKey publicKeyGeneratePublic = KeyFactory.getInstance(strCw).generatePublic(new X509EncodedKeySpec(bArrXt));
            Signature signature = Signature.getInstance(str);
            signature.initVerify(publicKeyGeneratePublic);
            if (algorithmParameterSpec != null) {
                signature.setParameter(algorithmParameterSpec);
            }
            signature.update(byteBufferJ);
            if (signature.verify(bArrXt3)) {
                byteBufferJ.clear();
                ByteBuffer byteBufferJ4 = m.j(byteBufferJ);
                ArrayList arrayList2 = new ArrayList();
                int i4 = 0;
                while (byteBufferJ4.hasRemaining()) {
                    i4++;
                    try {
                        ByteBuffer byteBufferJ5 = m.j(byteBufferJ4);
                        if (byteBufferJ5.remaining() >= 8) {
                            int i5 = byteBufferJ5.getInt();
                            arrayList2.add(Integer.valueOf(i5));
                            if (i5 == i) {
                                bArrXt2 = m.xt(byteBufferJ5);
                            }
                        } else {
                            throw new IOException("Record too short");
                        }
                    } catch (IOException | BufferUnderflowException e2) {
                        throw new IOException("Failed to parse digest record #".concat(String.valueOf(i4)), e2);
                    }
                }
                if (arrayList.equals(arrayList2)) {
                    int iJ = m.j(i);
                    byte[] bArrPut = map.put(Integer.valueOf(iJ), bArrXt2);
                    if (bArrPut != null && !MessageDigest.isEqual(bArrPut, bArrXt2)) {
                        throw new SecurityException(m.xt(iJ) + " contents digest does not match the digest specified by a preceding signer");
                    }
                    ByteBuffer byteBufferJ6 = m.j(byteBufferJ);
                    ArrayList arrayList3 = new ArrayList();
                    int i6 = 0;
                    while (byteBufferJ6.hasRemaining()) {
                        i6++;
                        byte[] bArrXt4 = m.xt(byteBufferJ6);
                        try {
                            arrayList3.add(new av((X509Certificate) certificateFactory.generateCertificate(new ByteArrayInputStream(bArrXt4)), bArrXt4));
                        } catch (CertificateException e3) {
                            throw new SecurityException("Failed to decode certificate #".concat(String.valueOf(i6)), e3);
                        }
                    }
                    if (!arrayList3.isEmpty()) {
                        if (Arrays.equals(bArrXt, ((X509Certificate) arrayList3.get(0)).getPublicKey().getEncoded())) {
                            j(m.j(byteBufferJ));
                            return (X509Certificate[]) arrayList3.toArray(new X509Certificate[arrayList3.size()]);
                        }
                        throw new SecurityException("Public key mismatch between certificate and signature record");
                    }
                    throw new SecurityException("No certificates listed");
                }
                throw new SecurityException("Signature algorithms don't match between digests and signatures records");
            }
            throw new SecurityException(str + " signature did not verify");
        } catch (InvalidAlgorithmParameterException | InvalidKeyException | NoSuchAlgorithmException | SignatureException | InvalidKeySpecException e4) {
            throw new SecurityException("Failed to verify " + str + " signature", e4);
        }
    }

    private static void j(ByteBuffer byteBuffer) throws IOException, SecurityException {
        while (byteBuffer.hasRemaining()) {
            ByteBuffer byteBufferJ = m.j(byteBuffer);
            if (byteBufferJ.remaining() >= 4) {
                if (byteBufferJ.getInt() == -1091571699) {
                    if (byteBufferJ.remaining() >= 4) {
                        if (byteBufferJ.getInt() == 3) {
                            throw new SecurityException("V2 signature indicates APK is signed using APK Signature Scheme v3, but none was found. Signature stripped?");
                        }
                    } else {
                        throw new IOException("V2 Signature Scheme Stripping Protection Attribute  value too small. Expected 4 bytes, but found " + byteBufferJ.remaining());
                    }
                }
            } else {
                throw new IOException("Remaining buffer too short to contain additional attribute ID. Remaining: " + byteBufferJ.remaining());
            }
        }
    }
}
