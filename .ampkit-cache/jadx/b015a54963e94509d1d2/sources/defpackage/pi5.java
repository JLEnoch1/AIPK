package defpackage;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import androidx.annotation.NonNull;
import com.ss.android.socialbase.appdownloader.m.j.cw;
import com.ss.android.socialbase.downloader.az.j;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.util.Enumeration;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import java.util.zip.ZipInputStream;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class pi5 {
    public static PackageInfo a(@NonNull Context context, @NonNull File file, int i) {
        if (j.j(268435456) && Build.VERSION.SDK_INT < 26) {
            try {
                return b(file);
            } catch (Throwable th) {
                f("getPackageInfo::unzip_getpackagearchiveinfo", th.getMessage());
            }
        }
        return g(context, file, i);
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x0068, code lost:
    
        r13 = r1.getInputStream(r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x006c, code lost:
    
        r4 = r1;
        r5 = r2;
        r1 = null;
        r13 = r13;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0077 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v19 */
    /* JADX WARN: Type inference failed for: r1v20 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r1v9, types: [java.util.zip.ZipInputStream] */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.io.FileInputStream] */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.util.zip.ZipFile] */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v19 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v20 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static PackageInfo b(@NonNull File file) {
        ?? r1;
        ?? r2;
        ?? r4;
        Enumeration<? extends ZipEntry> enumerationEntries;
        ZipEntry zipEntryNextElement;
        InputStream inputStream;
        ZipFile zipFile;
        ZipEntry zipEntry;
        FileInputStream fileInputStream;
        FileInputStream fileInputStream2;
        InputStream inputStream2;
        ZipFile zipFile2;
        ?? r12;
        int iJ;
        long j;
        ha5 ha5Var = null;
        ha5Var = null;
        String strE = null;
        ha5Var = null;
        ha5Var = null;
        try {
            if (Build.VERSION.SDK_INT < 24) {
                ZipFile zipFile3 = new ZipFile(file);
                try {
                    enumerationEntries = zipFile3.entries();
                    zipEntryNextElement = null;
                } catch (Throwable th) {
                    th = th;
                    r2 = 0;
                    r4 = zipFile3;
                    r1 = 0;
                }
                while (true) {
                    if (!enumerationEntries.hasMoreElements()) {
                        inputStream = null;
                        zipFile = zipFile3;
                        zipEntry = zipEntryNextElement;
                        fileInputStream = null;
                        break;
                    }
                    zipEntryNextElement = enumerationEntries.nextElement();
                    if (!zipEntryNextElement.isDirectory() && "AndroidManifest.xml".equals(zipEntryNextElement.getName())) {
                        break;
                    }
                }
                fileInputStream2 = fileInputStream;
                r12 = fileInputStream;
                zipFile2 = zipFile;
                inputStream2 = inputStream;
                if (zipEntry != null) {
                }
                throw new cw("没有找到AndroidManifest.xml entry");
            }
            FileInputStream fileInputStream3 = new FileInputStream(file);
            try {
                ZipInputStream zipInputStream = new ZipInputStream(fileInputStream3);
                while (true) {
                    ZipEntry nextEntry = zipInputStream.getNextEntry();
                    if (nextEntry == null) {
                        zipFile2 = null;
                        zipEntry = nextEntry;
                        fileInputStream2 = fileInputStream3;
                        r12 = zipInputStream;
                        inputStream2 = null;
                        break;
                    }
                    if (!nextEntry.isDirectory()) {
                        if ("AndroidManifest.xml".equals(nextEntry.getName())) {
                            zipFile2 = null;
                            zipEntry = nextEntry;
                            fileInputStream2 = fileInputStream3;
                            r12 = zipInputStream;
                            inputStream2 = zipInputStream;
                            break;
                        }
                        zipInputStream.closeEntry();
                    } else {
                        try {
                            zipInputStream.closeEntry();
                        } catch (Throwable unused) {
                        }
                    }
                }
                if (zipEntry != null) {
                    try {
                        if ("AndroidManifest.xml".equals(zipEntry.getName())) {
                            ha5 ha5Var2 = new ha5();
                            try {
                                ha5Var2.e(inputStream2);
                                do {
                                    iJ = ha5Var2.j();
                                    if (iJ == 1) {
                                        throw new cw("已达到END_DOCUMENT");
                                    }
                                } while (iJ != 2);
                                int iH = ha5Var2.h();
                                String strE2 = null;
                                String strE3 = null;
                                for (int i = 0; i != iH; i++) {
                                    if ("versionName".equals(ha5Var2.c(i))) {
                                        strE2 = e(ha5Var2, i);
                                    } else if ("versionCode".equals(ha5Var2.c(i))) {
                                        strE = e(ha5Var2, i);
                                    } else if ("package".equals(ha5Var2.c(i))) {
                                        strE3 = e(ha5Var2, i);
                                    }
                                }
                                try {
                                    j = Long.parseLong(strE);
                                } catch (cw unused2) {
                                    j = -1;
                                }
                                if (j == -1) {
                                    throw new cw("versionCode获取失败: ".concat(String.valueOf(strE)));
                                }
                                PackageInfo packageInfo = new PackageInfo();
                                packageInfo.versionName = strE2;
                                packageInfo.versionCode = (int) j;
                                packageInfo.packageName = strE3;
                                if (r12 != 0) {
                                    try {
                                        r12.closeEntry();
                                    } catch (Throwable unused3) {
                                    }
                                }
                                try {
                                    ha5Var2.d();
                                } catch (Throwable unused4) {
                                }
                                if (inputStream2 != null) {
                                    try {
                                        inputStream2.close();
                                    } catch (Throwable unused5) {
                                    }
                                }
                                if (zipFile2 != null) {
                                    try {
                                        zipFile2.close();
                                    } catch (Throwable unused6) {
                                    }
                                }
                                if (fileInputStream2 != null) {
                                    try {
                                        fileInputStream2.close();
                                    } catch (Throwable unused7) {
                                    }
                                }
                                return packageInfo;
                            } catch (Throwable th2) {
                                r1 = inputStream2;
                                th = th2;
                                ha5Var = ha5Var2;
                                r2 = fileInputStream2;
                                r4 = zipFile2;
                            }
                        }
                    } catch (Throwable th3) {
                        r1 = inputStream2;
                        th = th3;
                        r2 = fileInputStream2;
                        r4 = zipFile2;
                    }
                }
                throw new cw("没有找到AndroidManifest.xml entry");
            } catch (Throwable th4) {
                th = th4;
                r4 = 0;
                r2 = fileInputStream3;
                r1 = 0;
            }
        } catch (Throwable th5) {
            th = th5;
            r1 = ha5Var;
            r2 = r1;
            r4 = r2;
        }
        try {
            throw new cw("throwable: " + th.getMessage() + th.toString());
        } finally {
        }
    }

    private static String c(int i) {
        return (i >>> 24) == 1 ? "android:" : "";
    }

    public static String d(Context context, PackageInfo packageInfo, String str) {
        ApplicationInfo applicationInfo;
        if (packageInfo == null || (applicationInfo = packageInfo.applicationInfo) == null) {
            return null;
        }
        applicationInfo.sourceDir = str;
        applicationInfo.publicSourceDir = str;
        try {
            return applicationInfo.loadLabel(context.getPackageManager()).toString();
        } catch (OutOfMemoryError e) {
            f("getPackageInfo::fail_load_label", e.getMessage());
            return null;
        }
    }

    private static String e(ha5 ha5Var, int i) {
        int iK = ha5Var.k(i);
        int iB = ha5Var.b(i);
        return iK == 3 ? ha5Var.f(i) : iK == 2 ? String.format("?%s%08X", c(iB), Integer.valueOf(iB)) : (iK < 16 || iK > 31) ? String.format("<0x%X, type 0x%02X>", Integer.valueOf(iB), Integer.valueOf(iK)) : String.valueOf(iB);
    }

    private static void f(@NonNull String str, @NonNull String str2) {
        if (com.ss.android.socialbase.downloader.downloader.cw.m() == null) {
            return;
        }
        try {
            new JSONObject().put("message", str2);
        } catch (JSONException unused) {
        }
    }

    private static PackageInfo g(@NonNull Context context, @NonNull File file, int i) {
        PackageManager packageManager = context.getPackageManager();
        if (packageManager == null) {
            f("unzip_getpackagearchiveinfo", "packageManager == null");
            return null;
        }
        try {
            return packageManager.getPackageArchiveInfo(file.getPath(), i);
        } catch (Throwable th) {
            f("unzip_getpackagearchiveinfo", "pm.getPackageArchiveInfo failed: " + th.getMessage());
            return null;
        }
    }
}
