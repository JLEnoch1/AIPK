package com.bytedance.pangle.tl;

import android.content.pm.Signature;
import androidx.annotation.RequiresApi;
import com.bytedance.pangle.tl.cw;
import java.io.RandomAccessFile;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.security.cert.Certificate;
import java.security.cert.CertificateEncodingException;

/* JADX INFO: loaded from: classes2.dex */
@RequiresApi(api = 21)
public class r {
    public static az j(String str, int i) throws Throwable {
        RandomAccessFile randomAccessFile;
        int[] iArr;
        if (i > 3) {
            throw new i(4, "No signature found in package of version " + i + " or newer for package " + str);
        }
        RandomAccessFile randomAccessFile2 = null;
        Signature[] signatureArr = null;
        try {
            try {
                randomAccessFile = new RandomAccessFile(str, "r");
            } catch (Throwable th) {
                th = th;
            }
            try {
                try {
                    m.j(str, randomAccessFile, -262969152, 1896449818);
                    try {
                        cw.C0270cw c0270cwJ = cw.j(randomAccessFile, str);
                        Signature[] signatureArrJ = j(new Certificate[][]{c0270cwJ.j});
                        cw.xt xtVar = c0270cwJ.xt;
                        if (xtVar != null) {
                            int size = xtVar.j.size();
                            Signature[] signatureArr2 = new Signature[size];
                            iArr = new int[c0270cwJ.xt.xt.size()];
                            for (int i2 = 0; i2 < size; i2++) {
                                signatureArr2[i2] = new Signature(c0270cwJ.xt.j.get(i2).getEncoded());
                                iArr[i2] = c0270cwJ.xt.xt.get(i2).intValue();
                            }
                            signatureArr = signatureArr2;
                        } else {
                            iArr = null;
                        }
                        az azVar = new az(signatureArrJ, 3, signatureArr, iArr);
                        try {
                            randomAccessFile.close();
                        } catch (Exception unused) {
                        }
                        return azVar;
                    } catch (ws e) {
                        if (i >= 3) {
                            throw new i(4, "No APK Signature Scheme v3 signature in package ".concat(String.valueOf(str)), e);
                        }
                        if (i > 2) {
                            throw new i(4, "No signature found in package of version " + i + " or newer for package " + str);
                        }
                        try {
                            az azVar2 = new az(j(xt.j(randomAccessFile, str)), 2);
                            try {
                                randomAccessFile.close();
                            } catch (Exception unused2) {
                            }
                            return azVar2;
                        } catch (ws e2) {
                            if (i >= 2) {
                                throw new i(4, "No APK Signature Scheme v2 signature in package ".concat(String.valueOf(str)), e2);
                            }
                            if (i <= 1) {
                                az azVarJ = j.j(str, true);
                                try {
                                    randomAccessFile.close();
                                } catch (Exception unused3) {
                                }
                                return azVarJ;
                            }
                            throw new i(4, "No signature found in package of version " + i + " or newer for package " + str);
                        } catch (Exception e3) {
                            throw new i(4, "Failed to collect certificates from " + str + " using APK Signature Scheme v2", e3);
                        }
                    } catch (Exception e4) {
                        throw new i(4, "Failed to collect certificates from " + str + " using APK Signature Scheme v3", e4);
                    }
                } catch (Exception e5) {
                    throw new i(4, "Failed to collect certificates from " + str + " when findSignatureInfo at once", e5);
                }
            } catch (Throwable th2) {
                th = th2;
                randomAccessFile2 = randomAccessFile;
                if (randomAccessFile2 != null) {
                    try {
                        randomAccessFile2.close();
                    } catch (Exception unused4) {
                    }
                }
                throw th;
            }
        } catch (Exception unused5) {
            throw new i(6, "failed to read apk file, minSignatureSchemeVersion : " + i + ", apkPath : " + str);
        }
    }

    public static Signature[] j(Certificate[][] certificateArr) throws CertificateEncodingException {
        Signature[] signatureArr = new Signature[certificateArr.length];
        for (int i = 0; i < certificateArr.length; i++) {
            if (com.bytedance.pangle.util.g.r()) {
                Constructor constructorJ = com.bytedance.pangle.xt.xt.j.j((Class<?>) Signature.class, (Class<?>[]) new Class[]{Certificate[].class});
                if (constructorJ != null) {
                    constructorJ.setAccessible(true);
                }
                if (constructorJ != null && constructorJ.isAccessible()) {
                    try {
                        signatureArr[i] = (Signature) constructorJ.newInstance(certificateArr[i]);
                    } catch (IllegalAccessException e) {
                        com.bytedance.sdk.openadsdk.api.m.j(e);
                    } catch (InstantiationException e2) {
                        com.bytedance.sdk.openadsdk.api.m.j(e2);
                    } catch (InvocationTargetException e3) {
                        com.bytedance.sdk.openadsdk.api.m.j(e3);
                    }
                }
            } else {
                signatureArr[i] = new Signature(certificateArr[i][0].getEncoded());
            }
        }
        return signatureArr;
    }
}
