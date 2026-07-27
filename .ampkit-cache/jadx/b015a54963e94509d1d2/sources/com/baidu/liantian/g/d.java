package com.baidu.liantian.g;

import android.content.pm.Signature;
import android.text.TextUtils;
import java.io.BufferedInputStream;
import java.io.ByteArrayInputStream;
import java.security.PublicKey;
import java.security.cert.Certificate;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.util.Enumeration;
import java.util.jar.JarEntry;
import java.util.jar.JarFile;

/* JADX INFO: loaded from: classes.dex */
public final class d {
    private static Certificate[] a(JarFile jarFile, JarEntry jarEntry, byte[] bArr) {
        BufferedInputStream bufferedInputStream;
        try {
            bufferedInputStream = new BufferedInputStream(jarFile.getInputStream(jarEntry));
            do {
                try {
                } catch (Throwable unused) {
                    try {
                        e.a();
                        return new Certificate[0];
                    } finally {
                        if (bufferedInputStream != null) {
                            try {
                                bufferedInputStream.close();
                            } catch (Throwable unused2) {
                                e.a();
                            }
                        }
                    }
                }
            } while (bufferedInputStream.read(bArr, 0, 8192) != -1);
            Certificate[] certificates = jarEntry != null ? jarEntry.getCertificates() : new Certificate[0];
            try {
                bufferedInputStream.close();
            } catch (Throwable unused3) {
                e.a();
            }
            return certificates;
        } catch (Throwable unused4) {
            bufferedInputStream = null;
        }
    }

    public static PublicKey a(Signature signature) throws CertificateException {
        CertificateFactory certificateFactory = CertificateFactory.getInstance("X.509");
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(signature.toByteArray());
        Certificate certificateGenerateCertificate = certificateFactory.generateCertificate(byteArrayInputStream);
        try {
            byteArrayInputStream.close();
        } catch (Throwable unused) {
            e.a();
        }
        return certificateGenerateCertificate.getPublicKey();
    }

    public static PublicKey a(String str) {
        int i;
        boolean z;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        byte[] bArr = new byte[8192];
        JarFile jarFile = new JarFile(str);
        Enumeration<JarEntry> enumerationEntries = jarFile.entries();
        Certificate[] certificateArr = null;
        while (enumerationEntries.hasMoreElements()) {
            JarEntry jarEntryNextElement = enumerationEntries.nextElement();
            if (!jarEntryNextElement.isDirectory() && !jarEntryNextElement.getName().startsWith("META-INF/")) {
                Certificate[] certificateArrA = a(jarFile, jarEntryNextElement, bArr);
                if (certificateArrA != null && certificateArrA.length > 0) {
                    if (certificateArr != null) {
                        while (i < certificateArr.length) {
                            int i2 = 0;
                            while (true) {
                                if (i2 >= certificateArrA.length) {
                                    z = false;
                                    break;
                                }
                                Certificate certificate = certificateArr[i];
                                if (certificate != null && certificate.equals(certificateArrA[i2])) {
                                    z = true;
                                    break;
                                }
                                i2++;
                            }
                            i = (z && certificateArr.length == certificateArrA.length) ? i + 1 : 0;
                            jarFile.close();
                            return null;
                        }
                    }
                    certificateArr = certificateArrA;
                }
                jarFile.close();
                return null;
            }
        }
        jarFile.close();
        if (certificateArr != null && certificateArr.length > 0) {
            return certificateArr[0].getPublicKey();
        }
        return null;
    }
}
