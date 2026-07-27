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
import java.security.cert.CertificateEncodingException;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.X509EncodedKeySpec;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
@RequiresApi(api = 21)
public class cw {

    /* JADX INFO: renamed from: com.bytedance.pangle.tl.cw$cw, reason: collision with other inner class name */
    public static class C0270cw {
        public byte[] cw;
        public final X509Certificate[] j;
        public final xt xt;

        public C0270cw(X509Certificate[] x509CertificateArr, xt xtVar) {
            this.j = x509CertificateArr;
            this.xt = xtVar;
        }
    }

    private static class j extends Exception {
    }

    public static class xt {
        public final List<X509Certificate> j;
        public final List<Integer> xt;

        public xt(List<X509Certificate> list, List<Integer> list2) {
            this.j = list;
            this.xt = list2;
        }
    }

    public static C0270cw j(RandomAccessFile randomAccessFile, String str) throws ws, IOException {
        jy jyVar = m.j.get(str).get(-262969152);
        if (jyVar != null) {
            return j(randomAccessFile, jyVar, true);
        }
        throw new ws("findVerifiedSigner, No APK Signature Scheme v3 signature in package");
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

    private static C0270cw j(RandomAccessFile randomAccessFile, jy jyVar, boolean z) throws SecurityException, IOException {
        ArrayMap arrayMap = new ArrayMap();
        try {
            CertificateFactory certificateFactory = CertificateFactory.getInstance("X.509");
            try {
                ByteBuffer byteBufferJ = m.j(jyVar.j);
                int i = 0;
                C0270cw c0270cwJ = null;
                while (byteBufferJ.hasRemaining()) {
                    try {
                        c0270cwJ = j(m.j(byteBufferJ), arrayMap, certificateFactory);
                        i++;
                    } catch (j unused) {
                    } catch (IOException e) {
                        e = e;
                        throw new SecurityException("Failed to parse/verify signer #" + i + " block", e);
                    } catch (SecurityException e2) {
                        e = e2;
                        throw new SecurityException("Failed to parse/verify signer #" + i + " block", e);
                    } catch (BufferUnderflowException e3) {
                        e = e3;
                        throw new SecurityException("Failed to parse/verify signer #" + i + " block", e);
                    }
                }
                if (i <= 0 || c0270cwJ == null) {
                    throw new SecurityException("No signers found");
                }
                if (i == 1) {
                    if (!arrayMap.isEmpty()) {
                        if (z) {
                            m.j(arrayMap, randomAccessFile, jyVar);
                        }
                        if (arrayMap.containsKey(3)) {
                            c0270cwJ.cw = m.j((byte[]) arrayMap.get(3), randomAccessFile.length(), jyVar);
                        }
                        return c0270cwJ;
                    }
                    throw new SecurityException("No content digests found");
                }
                throw new SecurityException("APK Signature Scheme V3 only supports one signer: multiple signers found.");
            } catch (IOException e4) {
                throw new SecurityException("Failed to read list of signers", e4);
            }
        } catch (CertificateException e5) {
            throw new RuntimeException("Failed to obtain X.509 CertificateFactory", e5);
        }
    }

    private static C0270cw j(ByteBuffer byteBuffer, Map<Integer, byte[]> map, CertificateFactory certificateFactory) throws IOException, SecurityException, j {
        ByteBuffer byteBufferJ = m.j(byteBuffer);
        int i = byteBuffer.getInt();
        int i2 = byteBuffer.getInt();
        ByteBuffer byteBufferJ2 = m.j(byteBuffer);
        byte[] bArrXt = m.xt(byteBuffer);
        ArrayList arrayList = new ArrayList();
        byte[] bArrXt2 = null;
        byte[] bArrXt3 = null;
        int i3 = -1;
        int i4 = 0;
        while (byteBufferJ2.hasRemaining()) {
            i4++;
            try {
                ByteBuffer byteBufferJ3 = m.j(byteBufferJ2);
                if (byteBufferJ3.remaining() >= 8) {
                    int i5 = byteBufferJ3.getInt();
                    arrayList.add(Integer.valueOf(i5));
                    if (j(i5) && (i3 == -1 || m.j(i5, i3) > 0)) {
                        bArrXt3 = m.xt(byteBufferJ3);
                        i3 = i5;
                    }
                } else {
                    throw new SecurityException("Signature record too short");
                }
            } catch (IOException | BufferUnderflowException e) {
                throw new SecurityException("Failed to parse signature record #".concat(String.valueOf(i4)), e);
            }
        }
        if (i3 == -1) {
            if (i4 == 0) {
                throw new SecurityException("No signatures found");
            }
            throw new SecurityException("No supported signatures found");
        }
        String strCw = m.cw(i3);
        Pair<String, ? extends AlgorithmParameterSpec> pairR = m.r(i3);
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
                int i6 = 0;
                while (byteBufferJ4.hasRemaining()) {
                    i6++;
                    try {
                        ByteBuffer byteBufferJ5 = m.j(byteBufferJ4);
                        if (byteBufferJ5.remaining() >= 8) {
                            int i7 = byteBufferJ5.getInt();
                            arrayList2.add(Integer.valueOf(i7));
                            if (i7 == i3) {
                                bArrXt2 = m.xt(byteBufferJ5);
                            }
                        } else {
                            throw new IOException("Record too short");
                        }
                    } catch (IOException | BufferUnderflowException e2) {
                        throw new IOException("Failed to parse digest record #".concat(String.valueOf(i6)), e2);
                    }
                }
                if (arrayList.equals(arrayList2)) {
                    int iJ = m.j(i3);
                    byte[] bArrPut = map.put(Integer.valueOf(iJ), bArrXt2);
                    if (bArrPut != null && !MessageDigest.isEqual(bArrPut, bArrXt2)) {
                        throw new SecurityException(m.xt(iJ) + " contents digest does not match the digest specified by a preceding signer");
                    }
                    ByteBuffer byteBufferJ6 = m.j(byteBufferJ);
                    ArrayList arrayList3 = new ArrayList();
                    int i8 = 0;
                    while (byteBufferJ6.hasRemaining()) {
                        i8++;
                        byte[] bArrXt4 = m.xt(byteBufferJ6);
                        try {
                            arrayList3.add(new av((X509Certificate) certificateFactory.generateCertificate(new ByteArrayInputStream(bArrXt4)), bArrXt4));
                        } catch (CertificateException e3) {
                            throw new SecurityException("Failed to decode certificate #".concat(String.valueOf(i8)), e3);
                        }
                    }
                    if (!arrayList3.isEmpty()) {
                        if (Arrays.equals(bArrXt, ((X509Certificate) arrayList3.get(0)).getPublicKey().getEncoded())) {
                            if (byteBufferJ.getInt() == i) {
                                if (byteBufferJ.getInt() == i2) {
                                    return j(m.j(byteBufferJ), arrayList3, certificateFactory);
                                }
                                throw new SecurityException("maxSdkVersion mismatch between signed and unsigned in v3 signer block.");
                            }
                            throw new SecurityException("minSdkVersion mismatch between signed and unsigned in v3 signer block.");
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

    private static C0270cw j(ByteBuffer byteBuffer, List<X509Certificate> list, CertificateFactory certificateFactory) throws IOException {
        X509Certificate[] x509CertificateArr = (X509Certificate[]) list.toArray(new X509Certificate[list.size()]);
        xt xtVarJ = null;
        while (byteBuffer.hasRemaining()) {
            ByteBuffer byteBufferJ = m.j(byteBuffer);
            if (byteBufferJ.remaining() >= 4) {
                if (byteBufferJ.getInt() == 1000370060) {
                    if (xtVarJ == null) {
                        xtVarJ = j(byteBufferJ, certificateFactory);
                        try {
                            if (xtVarJ.j.size() > 0) {
                                if (!Arrays.equals(xtVarJ.j.get(r1.size() - 1).getEncoded(), x509CertificateArr[0].getEncoded())) {
                                    throw new SecurityException("Terminal certificate in Proof-of-rotation record does not match APK signing certificate");
                                }
                            } else {
                                continue;
                            }
                        } catch (CertificateEncodingException e) {
                            throw new SecurityException("Failed to encode certificate when comparing Proof-of-rotation record and signing certificate", e);
                        }
                    } else {
                        throw new SecurityException("Encountered multiple Proof-of-rotation records when verifying APK Signature Scheme v3 signature");
                    }
                }
            } else {
                throw new IOException("Remaining buffer too short to contain additional attribute ID. Remaining: " + byteBufferJ.remaining());
            }
        }
        return new C0270cw(x509CertificateArr, xtVarJ);
    }

    private static xt j(ByteBuffer byteBuffer, CertificateFactory certificateFactory) throws IOException, SecurityException {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int i = 0;
        try {
            byteBuffer.getInt();
            HashSet hashSet = new HashSet();
            int i2 = -1;
            av avVar = null;
            while (byteBuffer.hasRemaining()) {
                i++;
                ByteBuffer byteBufferJ = m.j(byteBuffer);
                ByteBuffer byteBufferJ2 = m.j(byteBufferJ);
                int i3 = byteBufferJ.getInt();
                int i4 = byteBufferJ.getInt();
                byte[] bArrXt = m.xt(byteBufferJ);
                if (avVar != null) {
                    Pair<String, ? extends AlgorithmParameterSpec> pairR = m.r(i2);
                    PublicKey publicKey = avVar.getPublicKey();
                    Signature signature = Signature.getInstance((String) pairR.first);
                    signature.initVerify(publicKey);
                    Object obj = pairR.second;
                    if (obj != null) {
                        signature.setParameter((AlgorithmParameterSpec) obj);
                    }
                    signature.update(byteBufferJ2);
                    if (!signature.verify(bArrXt)) {
                        throw new SecurityException("Unable to verify signature of certificate #" + i + " using " + ((String) pairR.first) + " when verifying Proof-of-rotation record");
                    }
                }
                byteBufferJ2.rewind();
                byte[] bArrXt2 = m.xt(byteBufferJ2);
                int i5 = byteBufferJ2.getInt();
                if (avVar != null && i2 != i5) {
                    throw new SecurityException("Signing algorithm ID mismatch for certificate #" + i + " when verifying Proof-of-rotation record");
                }
                avVar = new av((X509Certificate) certificateFactory.generateCertificate(new ByteArrayInputStream(bArrXt2)), bArrXt2);
                if (!hashSet.contains(avVar)) {
                    hashSet.add(avVar);
                    arrayList.add(avVar);
                    arrayList2.add(Integer.valueOf(i3));
                    i2 = i4;
                } else {
                    throw new SecurityException("Encountered duplicate entries in Proof-of-rotation record at certificate #" + i + ".  All signing certificates should be unique");
                }
            }
            return new xt(arrayList, arrayList2);
        } catch (IOException e) {
            e = e;
            throw new IOException("Failed to parse Proof-of-rotation record", e);
        } catch (BufferUnderflowException e2) {
            e = e2;
            throw new IOException("Failed to parse Proof-of-rotation record", e);
        } catch (InvalidAlgorithmParameterException e3) {
            e = e3;
            throw new SecurityException("Failed to verify signature over signed data for certificate #0 when verifying Proof-of-rotation record", e);
        } catch (InvalidKeyException e4) {
            e = e4;
            throw new SecurityException("Failed to verify signature over signed data for certificate #0 when verifying Proof-of-rotation record", e);
        } catch (NoSuchAlgorithmException e5) {
            e = e5;
            throw new SecurityException("Failed to verify signature over signed data for certificate #0 when verifying Proof-of-rotation record", e);
        } catch (SignatureException e6) {
            e = e6;
            throw new SecurityException("Failed to verify signature over signed data for certificate #0 when verifying Proof-of-rotation record", e);
        } catch (CertificateException e7) {
            throw new SecurityException("Failed to decode certificate #0 when verifying Proof-of-rotation record", e7);
        }
    }
}
