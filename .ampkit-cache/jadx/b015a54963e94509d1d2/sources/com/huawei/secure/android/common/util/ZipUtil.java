package com.huawei.secure.android.common.util;

import android.annotation.SuppressLint;
import android.text.TextUtils;
import android.util.Log;
import com.icinfo.hxcertcore.hxJSBridge.HXBridgeUtil;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.text.Normalizer;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.List;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import java.util.zip.ZipInputStream;

/* JADX INFO: loaded from: classes4.dex */
public class ZipUtil {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f12734a = "ZipUtil";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int f12735b = 104857600;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f12736c = 100;
    private static final int d = 4096;
    private static final String e = "../";
    private static final String f = "..\\";

    /* JADX WARN: Code restructure failed: missing block: B:63:0x00f4, code lost:
    
        com.huawei.secure.android.common.util.IOUtil.closeSecure(r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x00f7, code lost:
    
        if (r5 != false) goto L77;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x00f9, code lost:
    
        a(r4);
     */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0131  */
    @SuppressLint({"NewApi"})
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static List<File> a(File file, File file2, long j, boolean z) throws Throwable {
        BufferedInputStream bufferedInputStream;
        BufferedOutputStream bufferedOutputStream;
        ZipFile zipFile = null;
        fileOutputStream = null;
        FileOutputStream fileOutputStream = null;
        zipFile = null;
        if (file == null || file2 == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        boolean z2 = false;
        boolean z3 = true;
        try {
            ZipFile zipFile2 = new ZipFile(file);
            try {
                try {
                    Enumeration<? extends ZipEntry> enumerationEntries = zipFile2.entries();
                    int i = 0;
                    while (true) {
                        try {
                            if (!enumerationEntries.hasMoreElements()) {
                                z2 = z3;
                                break;
                            }
                            try {
                                ZipEntry zipEntryNextElement = enumerationEntries.nextElement();
                                String name = zipEntryNextElement.getName();
                                if (!TextUtils.isEmpty(name)) {
                                    String strNormalize = Normalizer.normalize(name, Normalizer.Form.NFKC);
                                    if (e(strNormalize)) {
                                        Log.e(f12734a, "zipPath is a invalid path: " + d(strNormalize));
                                        break;
                                    }
                                    File file3 = new File(file2, strNormalize.replaceAll("\\\\", HXBridgeUtil.SPLIT_MARK));
                                    if (z && file3.exists() && file3.isFile()) {
                                        e(file3);
                                    }
                                    arrayList.add(file3);
                                    if (zipEntryNextElement.isDirectory()) {
                                        if (!a(file3)) {
                                            IOUtil.closeSecure(zipFile2);
                                            a(arrayList);
                                            return null;
                                        }
                                    } else {
                                        if (!b(file3)) {
                                            IOUtil.closeSecure(zipFile2);
                                            a(arrayList);
                                            return null;
                                        }
                                        try {
                                            bufferedInputStream = new BufferedInputStream(zipFile2.getInputStream(zipEntryNextElement));
                                            try {
                                                FileOutputStream fileOutputStream2 = new FileOutputStream(file3);
                                                try {
                                                    bufferedOutputStream = new BufferedOutputStream(fileOutputStream2);
                                                    try {
                                                        byte[] bArr = new byte[1024];
                                                        while (true) {
                                                            int i2 = bufferedInputStream.read(bArr);
                                                            if (i2 == -1) {
                                                                break;
                                                            }
                                                            i += i2;
                                                            if (i > j) {
                                                                Log.e(f12734a, "unzipFileNew: over than top size");
                                                                z3 = false;
                                                                break;
                                                            }
                                                            bufferedOutputStream.write(bArr, 0, i2);
                                                        }
                                                        IOUtil.closeSecure((InputStream) bufferedInputStream);
                                                        IOUtil.closeSecure((OutputStream) bufferedOutputStream);
                                                        IOUtil.closeSecure((OutputStream) fileOutputStream2);
                                                    } catch (Throwable th) {
                                                        th = th;
                                                        fileOutputStream = fileOutputStream2;
                                                        IOUtil.closeSecure((InputStream) bufferedInputStream);
                                                        IOUtil.closeSecure((OutputStream) bufferedOutputStream);
                                                        IOUtil.closeSecure((OutputStream) fileOutputStream);
                                                        throw th;
                                                    }
                                                } catch (Throwable th2) {
                                                    th = th2;
                                                    bufferedOutputStream = null;
                                                }
                                            } catch (Throwable th3) {
                                                th = th3;
                                                bufferedOutputStream = null;
                                            }
                                        } catch (Throwable th4) {
                                            th = th4;
                                            bufferedInputStream = null;
                                            bufferedOutputStream = null;
                                        }
                                    }
                                }
                            } catch (IllegalArgumentException unused) {
                                Log.e(f12734a, "entries.nextElement IllegalArgumentException");
                            }
                        } catch (Throwable th5) {
                            th = th5;
                            z2 = z3;
                            zipFile = zipFile2;
                            z3 = z2;
                            IOUtil.closeSecure(zipFile);
                            if (!z3) {
                            }
                            throw th;
                        }
                    }
                } catch (Throwable th6) {
                    th = th6;
                    zipFile = zipFile2;
                    z2 = true;
                }
            } catch (IOException e2) {
                e = e2;
                zipFile = zipFile2;
                try {
                    Log.e(f12734a, "unzip new IOException : " + e.getMessage());
                    IOUtil.closeSecure(zipFile);
                    a(arrayList);
                    return arrayList;
                } catch (Throwable th7) {
                    th = th7;
                    z3 = z2;
                    IOUtil.closeSecure(zipFile);
                    if (!z3) {
                        a(arrayList);
                    }
                    throw th;
                }
            }
        } catch (IOException e3) {
            e = e3;
        } catch (Throwable th8) {
            th = th8;
            IOUtil.closeSecure(zipFile);
            if (!z3) {
            }
            throw th;
        }
    }

    private static boolean b(File file) {
        if (file == null) {
            return false;
        }
        if (file.exists()) {
            return file.isFile();
        }
        if (!a(file.getParentFile())) {
            return false;
        }
        try {
            return file.createNewFile();
        } catch (IOException unused) {
            Log.e(f12734a, "createOrExistsFile IOException ");
            return false;
        }
    }

    private static File c(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return b(str);
    }

    private static String d(String str) {
        int iLastIndexOf;
        return (TextUtils.isEmpty(str) || (iLastIndexOf = str.lastIndexOf(File.separator)) == -1) ? str : str.substring(iLastIndexOf + 1);
    }

    private static void e(File file) {
        if (file == null) {
            return;
        }
        if (file.isFile()) {
            c(file);
            return;
        }
        if (file.isDirectory()) {
            File[] fileArrListFiles = file.listFiles();
            if (fileArrListFiles == null || fileArrListFiles.length == 0) {
                c(file);
                return;
            }
            for (File file2 : fileArrListFiles) {
                e(file2);
            }
            c(file);
        }
    }

    @Deprecated
    public static boolean unZip(String str, String str2, boolean z) throws SecurityCommonException {
        return unZip(str, str2, 104857600L, 100, z);
    }

    public static List<File> unZipNew(String str, String str2, boolean z) throws SecurityCommonException {
        return unZipNew(str, str2, 104857600L, 100, z);
    }

    private static void c(File file) {
        if (file == null || file.delete()) {
            return;
        }
        LogsUtil.e(f12734a, "delete file error");
    }

    /* JADX WARN: Can't wrap try/catch for region: R(11:5|(1:9)|10|(5:113|11|111|12|13)|(3:105|14|(11:16|(1:118)(6:(1:24)|25|(1:27)(9:28|(1:32)|33|115|34|(4:99|35|36|(2:38|(1:101)(2:44|45))(2:119|46))|103|47|48)|107|49|50)|76|77|83|109|88|89|90|(1:92)|93)(2:117|67))|97|68|69|90|(0)|93) */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x006d, code lost:
    
        android.util.Log.e(com.huawei.secure.android.common.util.ZipUtil.f12734a, "zipPath is a invalid path: " + d(r13));
        r10 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00ce, code lost:
    
        android.util.Log.e(com.huawei.secure.android.common.util.ZipUtil.f12734a, "unzip  over than top size");
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00d3, code lost:
    
        r10 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x0119, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Removed duplicated region for block: B:92:0x015b  */
    @Deprecated
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean unZip(String str, String str2, long j, int i, boolean z) throws Throwable {
        ZipInputStream zipInputStream;
        BufferedOutputStream bufferedOutputStream;
        FileOutputStream fileOutputStream;
        FileOutputStream fileOutputStream2;
        FileInputStream fileInputStream;
        boolean z2;
        boolean z3;
        int i2;
        ZipEntry nextEntry;
        FileOutputStream fileOutputStream3;
        String strSubstring = str2;
        int i3 = 0;
        if (!a(str, str2, j, i)) {
            return false;
        }
        String str3 = File.separator;
        if (strSubstring.endsWith(str3) && str2.length() > str3.length()) {
            strSubstring = strSubstring.substring(0, str2.length() - str3.length());
        }
        int i4 = 4096;
        byte[] bArr = new byte[4096];
        ArrayList arrayList = new ArrayList();
        FileInputStream fileInputStream2 = null;
        BufferedOutputStream bufferedOutputStream2 = null;
        fileInputStream2 = null;
        try {
            fileInputStream = new FileInputStream(str);
            try {
                zipInputStream = new ZipInputStream(new BufferedInputStream(fileInputStream));
                fileOutputStream2 = null;
                z3 = true;
                i2 = 0;
            } catch (IOException e2) {
                e = e2;
                zipInputStream = null;
                bufferedOutputStream = null;
                fileOutputStream = null;
            } catch (Throwable th) {
                th = th;
                zipInputStream = null;
                bufferedOutputStream = null;
                fileOutputStream = null;
            }
        } catch (IOException e3) {
            e = e3;
            zipInputStream = null;
            bufferedOutputStream = null;
            fileOutputStream = null;
        } catch (Throwable th2) {
            th = th2;
            zipInputStream = null;
            bufferedOutputStream = null;
            fileOutputStream = null;
        }
        while (true) {
            try {
                try {
                    nextEntry = zipInputStream.getNextEntry();
                } catch (Throwable th3) {
                    th = th3;
                    fileOutputStream = fileOutputStream2;
                }
            } catch (IOException e4) {
                e = e4;
            }
            if (nextEntry == null) {
                break;
            }
            String strReplaceAll = nextEntry.getName().replaceAll("\\\\", HXBridgeUtil.SPLIT_MARK);
            File file = new File(strSubstring, strReplaceAll);
            String strNormalize = Normalizer.normalize(strReplaceAll, Normalizer.Form.NFKC);
            if (e(strNormalize)) {
                break;
            }
            if (z && file.exists() && file.isFile()) {
                e(file);
            }
            if (nextEntry.isDirectory()) {
                d(file);
                arrayList.add(file);
            } else {
                File parentFile = file.getParentFile();
                if (parentFile != null && !parentFile.exists()) {
                    d(parentFile);
                }
                fileOutputStream = new FileOutputStream(file);
                try {
                    bufferedOutputStream = new BufferedOutputStream(fileOutputStream);
                    while (true) {
                        try {
                            try {
                                int i5 = zipInputStream.read(bArr, i3, i4);
                                if (i5 == -1) {
                                    break;
                                }
                                i2 += i5;
                                if (i2 > j) {
                                    try {
                                        break;
                                    } catch (IOException e5) {
                                        e = e5;
                                        fileOutputStream3 = fileOutputStream;
                                        fileOutputStream = fileOutputStream3;
                                        fileInputStream2 = fileInputStream;
                                        LogsUtil.e(f12734a, "Unzip IOException : " + e.getMessage());
                                        fileInputStream = fileInputStream2;
                                        bufferedOutputStream2 = bufferedOutputStream;
                                        fileOutputStream2 = fileOutputStream;
                                        z2 = false;
                                        a(fileInputStream, bufferedOutputStream2, zipInputStream, fileOutputStream2);
                                        if (!z2) {
                                        }
                                        return z2;
                                    }
                                }
                                bufferedOutputStream.write(bArr, 0, i5);
                                i4 = 4096;
                                i3 = 0;
                            } catch (Throwable th4) {
                                th = th4;
                                fileInputStream2 = fileInputStream;
                                a(fileInputStream2, bufferedOutputStream, zipInputStream, fileOutputStream);
                                throw th;
                            }
                        } catch (IOException e6) {
                            e = e6;
                        }
                    }
                    try {
                        arrayList.add(file);
                        bufferedOutputStream.flush();
                        IOUtil.closeSecure((OutputStream) bufferedOutputStream);
                        IOUtil.closeSecure((OutputStream) fileOutputStream);
                        bufferedOutputStream2 = bufferedOutputStream;
                        fileOutputStream2 = fileOutputStream;
                    } catch (IOException e7) {
                        e = e7;
                        fileOutputStream3 = fileOutputStream;
                        fileOutputStream = fileOutputStream3;
                        fileInputStream2 = fileInputStream;
                        LogsUtil.e(f12734a, "Unzip IOException : " + e.getMessage());
                        fileInputStream = fileInputStream2;
                        bufferedOutputStream2 = bufferedOutputStream;
                        fileOutputStream2 = fileOutputStream;
                        z2 = false;
                        a(fileInputStream, bufferedOutputStream2, zipInputStream, fileOutputStream2);
                        if (!z2) {
                        }
                        return z2;
                    }
                } catch (IOException e8) {
                    e = e8;
                } catch (Throwable th5) {
                    th = th5;
                    bufferedOutputStream = bufferedOutputStream2;
                    fileInputStream2 = fileInputStream;
                    a(fileInputStream2, bufferedOutputStream, zipInputStream, fileOutputStream);
                    throw th;
                }
            }
            try {
                zipInputStream.closeEntry();
                i4 = 4096;
                i3 = 0;
            } catch (IOException e9) {
                e = e9;
                FileOutputStream fileOutputStream4 = fileOutputStream2;
                bufferedOutputStream = bufferedOutputStream2;
                fileOutputStream3 = fileOutputStream4;
                fileOutputStream = fileOutputStream3;
                fileInputStream2 = fileInputStream;
                LogsUtil.e(f12734a, "Unzip IOException : " + e.getMessage());
                fileInputStream = fileInputStream2;
                bufferedOutputStream2 = bufferedOutputStream;
                fileOutputStream2 = fileOutputStream;
                z2 = false;
                a(fileInputStream, bufferedOutputStream2, zipInputStream, fileOutputStream2);
                if (!z2) {
                }
                return z2;
            }
            fileOutputStream = fileOutputStream2;
            bufferedOutputStream = bufferedOutputStream2;
            fileInputStream2 = fileInputStream;
            try {
                LogsUtil.e(f12734a, "Unzip IOException : " + e.getMessage());
                fileInputStream = fileInputStream2;
                bufferedOutputStream2 = bufferedOutputStream;
                fileOutputStream2 = fileOutputStream;
                z2 = false;
                a(fileInputStream, bufferedOutputStream2, zipInputStream, fileOutputStream2);
                if (!z2) {
                    a(arrayList);
                }
                return z2;
            } catch (Throwable th6) {
                th = th6;
                a(fileInputStream2, bufferedOutputStream, zipInputStream, fileOutputStream);
                throw th;
            }
        }
        IOUtil.closeSecure((InputStream) zipInputStream);
        IOUtil.closeSecure((InputStream) fileInputStream);
        z2 = z3;
        a(fileInputStream, bufferedOutputStream2, zipInputStream, fileOutputStream2);
        if (!z2) {
        }
        return z2;
    }

    public static List<File> unZipNew(String str, String str2, long j, int i, boolean z) throws SecurityCommonException {
        if (!a(str, str2, j, i)) {
            return null;
        }
        String str3 = File.separator;
        if (str2.endsWith(str3) && str2.length() > str3.length()) {
            str2 = str2.substring(0, str2.length() - str3.length());
        }
        return a(c(str), c(str2), j, z);
    }

    private static void d(File file) {
        if (file == null || file.exists() || file.mkdirs()) {
            return;
        }
        LogsUtil.e(f12734a, "mkdirs error , files exists or IOException.");
    }

    private static File b(String str) {
        a(str);
        return new File(str);
    }

    private static boolean e(String str) {
        if (!TextUtils.isEmpty(str)) {
            return str.contains(e) || str.contains(f) || str.contains("..") || str.contains("./") || str.contains(".\\.\\") || str.contains("%00");
        }
        Log.e(f12734a, "isContainInvalidStr: name is null");
        return true;
    }

    private static void a(String str) {
        if (TextUtils.isEmpty(str) || !e(str)) {
            return;
        }
        Log.e(f12734a, "IllegalArgumentException--path is not a standard path");
        throw new IllegalArgumentException("path is not a standard path");
    }

    private static boolean a(File file) {
        return file != null && (!file.exists() ? !file.mkdirs() : !file.isDirectory());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.util.zip.ZipFile] */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4, types: [java.util.zip.ZipFile] */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v9 */
    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't find top splitter block for handler:B:30:0x0071
        	at jadx.core.utils.BlockUtils.getTopSplitterForHandler(BlockUtils.java:1182)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.collectHandlerRegions(ExcHandlersRegionMaker.java:53)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.process(ExcHandlersRegionMaker.java:38)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:27)
        */
    private static boolean a(java.lang.String r12, long r13, int r15) {
        /*
            java.lang.String r0 = "close zipFile IOException "
            java.lang.String r1 = "ZipUtil"
            r2 = 0
            r3 = 0
            java.util.zip.ZipFile r4 = new java.util.zip.ZipFile     // Catch: java.lang.Throwable -> L50 java.io.IOException -> L52
            r4.<init>(r12)     // Catch: java.lang.Throwable -> L50 java.io.IOException -> L52
            java.util.Enumeration r12 = r4.entries()     // Catch: java.lang.Throwable -> L4a java.io.IOException -> L4d
            r5 = 0
            r2 = 0
        L12:
            boolean r7 = r12.hasMoreElements()     // Catch: java.lang.Throwable -> L4a java.io.IOException -> L4d
            r8 = 1
            if (r7 == 0) goto L45
            java.lang.Object r7 = r12.nextElement()     // Catch: java.lang.Throwable -> L4a java.io.IOException -> L4d
            java.util.zip.ZipEntry r7 = (java.util.zip.ZipEntry) r7     // Catch: java.lang.Throwable -> L4a java.io.IOException -> L4d
            long r9 = r7.getSize()     // Catch: java.lang.Throwable -> L4a java.io.IOException -> L4d
            long r5 = r5 + r9
            int r2 = r2 + r8
            java.lang.String r8 = r7.getName()     // Catch: java.lang.Throwable -> L4a java.io.IOException -> L4d
            boolean r8 = e(r8)     // Catch: java.lang.Throwable -> L4a java.io.IOException -> L4d
            if (r8 != 0) goto L3f
            if (r2 >= r15) goto L3f
            int r8 = (r5 > r13 ? 1 : (r5 == r13 ? 0 : -1))
            if (r8 > 0) goto L3f
            long r7 = r7.getSize()     // Catch: java.lang.Throwable -> L4a java.io.IOException -> L4d
            r9 = -1
            int r11 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r11 != 0) goto L12
        L3f:
            java.lang.String r12 = "File name is invalid or too many files or too big"
            com.huawei.secure.android.common.util.LogsUtil.e(r1, r12)     // Catch: java.lang.Throwable -> L4a java.io.IOException -> L4d
            goto L46
        L45:
            r3 = 1
        L46:
            r4.close()     // Catch: java.io.IOException -> L71
            goto L74
        L4a:
            r12 = move-exception
            r2 = r4
            goto L75
        L4d:
            r12 = move-exception
            r2 = r4
            goto L53
        L50:
            r12 = move-exception
            goto L75
        L52:
            r12 = move-exception
        L53:
            java.lang.StringBuilder r13 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L50
            r13.<init>()     // Catch: java.lang.Throwable -> L50
            java.lang.String r14 = "not a valid zip file, IOException : "
            r13.append(r14)     // Catch: java.lang.Throwable -> L50
            java.lang.String r12 = r12.getMessage()     // Catch: java.lang.Throwable -> L50
            r13.append(r12)     // Catch: java.lang.Throwable -> L50
            java.lang.String r12 = r13.toString()     // Catch: java.lang.Throwable -> L50
            com.huawei.secure.android.common.util.LogsUtil.e(r1, r12)     // Catch: java.lang.Throwable -> L50
            if (r2 == 0) goto L74
            r2.close()     // Catch: java.io.IOException -> L71
            goto L74
        L71:
            com.huawei.secure.android.common.util.LogsUtil.e(r1, r0)
        L74:
            return r3
        L75:
            if (r2 == 0) goto L7e
            r2.close()     // Catch: java.io.IOException -> L7b
            goto L7e
        L7b:
            com.huawei.secure.android.common.util.LogsUtil.e(r1, r0)
        L7e:
            throw r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.huawei.secure.android.common.util.ZipUtil.a(java.lang.String, long, int):boolean");
    }

    private static boolean a(String str, String str2, long j, int i) throws SecurityCommonException {
        if (!TextUtils.isEmpty(str) && !e(str)) {
            if (!TextUtils.isEmpty(str2) && !e(str2)) {
                if (a(str, j, i)) {
                    return true;
                }
                LogsUtil.e(f12734a, "zip file contains valid chars or too many files");
                throw new SecurityCommonException("unsecure zipfile!");
            }
            LogsUtil.e(f12734a, "target directory is not valid");
            return false;
        }
        LogsUtil.e(f12734a, "zip file is not valid");
        return false;
    }

    private static boolean a(List<File> list) {
        try {
            Iterator<File> it = list.iterator();
            while (it.hasNext()) {
                e(it.next());
            }
            return true;
        } catch (Exception e2) {
            LogsUtil.e(f12734a, "unzip fail delete file failed" + e2.getMessage());
            return false;
        }
    }

    private static void a(FileInputStream fileInputStream, BufferedOutputStream bufferedOutputStream, ZipInputStream zipInputStream, FileOutputStream fileOutputStream) {
        IOUtil.closeSecure((InputStream) fileInputStream);
        IOUtil.closeSecure((OutputStream) bufferedOutputStream);
        IOUtil.closeSecure((InputStream) zipInputStream);
        IOUtil.closeSecure((OutputStream) fileOutputStream);
    }
}
