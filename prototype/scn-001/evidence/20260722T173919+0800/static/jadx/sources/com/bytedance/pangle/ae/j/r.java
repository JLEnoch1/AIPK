package com.bytedance.pangle.ae.j;

import android.content.pm.PackageInfo;
import com.bytedance.pangle.Zeus;
import com.bytedance.pangle.log.ZeusLogger;
import com.bytedance.pangle.util.ae;
import java.io.File;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

/* JADX INFO: loaded from: classes2.dex */
public class r {
    public static up j(File file) {
        ZipFile zipFile;
        j jVar;
        int iXt;
        int i;
        try {
            if (!file.exists()) {
                ZeusLogger.w(ZeusLogger.TAG_INSTALL, file.getAbsolutePath() + " not exists!");
                ae.j((ZipFile) null);
                return null;
            }
            ZipFile zipFile2 = new ZipFile(file);
            try {
                ZipEntry entry = zipFile2.getEntry("AndroidManifest.xml");
                if (entry == null) {
                    ZeusLogger.errReport(ZeusLogger.TAG_INSTALL, "没有找到AndroidManifest.xml entry");
                    ae.j(zipFile2);
                    return null;
                }
                jVar = new j();
                try {
                    jVar.j(zipFile2.getInputStream(entry));
                    do {
                        iXt = jVar.xt();
                        if (iXt == 1) {
                            ZeusLogger.errReport(ZeusLogger.TAG_INSTALL, "已达到END_DOCUMENT");
                            try {
                                jVar.j();
                            } catch (Throwable unused) {
                            }
                            ae.j(zipFile2);
                            return null;
                        }
                    } while (iXt != 2);
                    int iCw = jVar.cw();
                    String strJ = null;
                    String strJ2 = null;
                    for (int i2 = 0; i2 != iCw; i2++) {
                        if ("versionCode".equals(jVar.j(i2))) {
                            strJ = j(jVar, i2);
                        } else if ("package".equals(jVar.j(i2))) {
                            strJ2 = j(jVar, i2);
                        }
                    }
                    try {
                        i = Integer.parseInt(strJ);
                    } catch (Throwable unused2) {
                        i = -1;
                    }
                    if (i == -1) {
                        ZeusLogger.errReport(ZeusLogger.TAG_INSTALL, "versionCode获取失败:".concat(String.valueOf(strJ)));
                        try {
                            jVar.j();
                        } catch (Throwable unused3) {
                        }
                        ae.j(zipFile2);
                        return null;
                    }
                    up upVar = new up(strJ2, i);
                    try {
                        jVar.j();
                    } catch (Throwable unused4) {
                    }
                    ae.j(zipFile2);
                    return upVar;
                } catch (Throwable th) {
                    th = th;
                    Throwable th2 = th;
                    zipFile = zipFile2;
                    th = th2;
                    try {
                        PackageInfo packageArchiveInfo = Zeus.getAppApplication().getPackageManager().getPackageArchiveInfo(file.getPath(), 0);
                        if (packageArchiveInfo == null) {
                            ZeusLogger.errReport(ZeusLogger.TAG_INSTALL, "packageArchiveInfo == null", th);
                            return null;
                        }
                        up upVar2 = new up(packageArchiveInfo.packageName, packageArchiveInfo.versionCode);
                        if (jVar != null) {
                            try {
                                jVar.j();
                            } catch (Throwable unused5) {
                            }
                        }
                        ae.j(zipFile);
                        return upVar2;
                    } finally {
                        if (jVar != null) {
                            try {
                                jVar.j();
                            } catch (Throwable unused6) {
                            }
                        }
                        ae.j(zipFile);
                    }
                }
            } catch (Throwable th3) {
                th = th3;
                jVar = null;
            }
        } catch (Throwable th4) {
            th = th4;
            zipFile = null;
            jVar = null;
        }
    }

    private static String j(int i) {
        return (i >>> 24) == 1 ? "android:" : "";
    }

    private static String j(j jVar, int i) {
        int iXt = jVar.xt(i);
        int iCw = jVar.cw(i);
        if (iXt == 3) {
            return jVar.r(i);
        }
        return iXt == 2 ? String.format("?%s%08X", j(iCw), Integer.valueOf(iCw)) : (iXt < 16 || iXt > 31) ? String.format("<0x%X, type 0x%02X>", Integer.valueOf(iCw), Integer.valueOf(iXt)) : String.valueOf(iCw);
    }
}
