package com.baidu.idl.main.facesdk.utils;

import android.util.Log;
import com.baidu.platform.comapi.bmsdk.BmLocated;
import com.icinfo.hxcertcore.hxJSBridge.HXBridgeUtil;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;
import java.util.zip.ZipOutputStream;

/* JADX INFO: loaded from: classes.dex */
public class ZipUtils {
    public static boolean isSuccess;

    private ZipUtils() {
    }

    private static void addEntry(String str, File file, ZipOutputStream zipOutputStream) throws Throwable {
        FileInputStream fileInputStream;
        String str2 = str + file.getName();
        if (file.isDirectory()) {
            for (File file2 : file.listFiles()) {
                addEntry(str2 + HXBridgeUtil.SPLIT_MARK, file2, zipOutputStream);
            }
            return;
        }
        BufferedInputStream bufferedInputStream = null;
        try {
            byte[] bArr = new byte[BmLocated.HALF_RIGHT_BOTTOM];
            fileInputStream = new FileInputStream(file);
            try {
                BufferedInputStream bufferedInputStream2 = new BufferedInputStream(fileInputStream, BmLocated.HALF_RIGHT_BOTTOM);
                try {
                    zipOutputStream.putNextEntry(new ZipEntry(str2));
                    while (true) {
                        int i = bufferedInputStream2.read(bArr, 0, BmLocated.HALF_RIGHT_BOTTOM);
                        if (i == -1) {
                            zipOutputStream.closeEntry();
                            IOUtil.closeQuietly(bufferedInputStream2, fileInputStream);
                            return;
                        }
                        zipOutputStream.write(bArr, 0, i);
                    }
                } catch (Throwable th) {
                    th = th;
                    bufferedInputStream = bufferedInputStream2;
                    IOUtil.closeQuietly(bufferedInputStream, fileInputStream);
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Throwable th3) {
            th = th3;
            fileInputStream = null;
        }
    }

    public static boolean unZipFolder(String str, String str2) {
        try {
            ZipInputStream zipInputStream = new ZipInputStream(new FileInputStream(str));
            while (true) {
                ZipEntry nextEntry = zipInputStream.getNextEntry();
                if (nextEntry == null) {
                    zipInputStream.close();
                    return true;
                }
                String name = nextEntry.getName();
                if (nextEntry.isDirectory()) {
                    new File(str2 + File.separator + name.substring(0, name.length() - 1)).mkdirs();
                } else {
                    StringBuilder sb = new StringBuilder();
                    sb.append(str2);
                    String str3 = File.separator;
                    sb.append(str3);
                    sb.append(name);
                    Log.e("ZipUtils", sb.toString());
                    File file = new File(str2 + str3 + name);
                    if (!file.exists()) {
                        file.getParentFile().mkdirs();
                        file.createNewFile();
                    }
                    FileOutputStream fileOutputStream = new FileOutputStream(file);
                    byte[] bArr = new byte[1024];
                    while (true) {
                        int i = zipInputStream.read(bArr);
                        if (i == -1) {
                            break;
                        }
                        fileOutputStream.write(bArr, 0, i);
                        fileOutputStream.flush();
                    }
                    fileOutputStream.close();
                }
            }
        } catch (Exception e) {
            Log.e("ZipUtils", "e = " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    public static boolean unzip(String str) {
        File file = new File(str);
        try {
            SafeZipInputStream safeZipInputStream = new SafeZipInputStream(new BufferedInputStream(new FileInputStream(file)));
            while (true) {
                SafeZipEntry safeZipEntry = (SafeZipEntry) safeZipInputStream.getNextEntry();
                if (safeZipEntry == null) {
                    safeZipInputStream.close();
                    return true;
                }
                if (!safeZipEntry.isDirectory()) {
                    File file2 = new File(file.getParent(), safeZipEntry.getName());
                    if (!file2.getParentFile().exists()) {
                        file2.getParentFile().mkdirs();
                    }
                    BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(new BufferedOutputStream(new FileOutputStream(file2)));
                    byte[] bArr = new byte[BmLocated.HALF_RIGHT_BOTTOM];
                    while (true) {
                        int i = safeZipInputStream.read(bArr, 0, BmLocated.HALF_RIGHT_BOTTOM);
                        if (i == -1) {
                            break;
                        }
                        bufferedOutputStream.write(bArr, 0, i);
                    }
                    bufferedOutputStream.flush();
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
            return false;
        }
    }

    public static File zip(String str) throws Throwable {
        OutputStream fileOutputStream;
        ZipOutputStream zipOutputStream;
        File file = new File(str);
        OutputStream outputStream = null;
        if (!file.exists()) {
            return null;
        }
        File file2 = new File(file.getParent(), file.getName() + ".zip");
        if (file2.exists()) {
            file2.delete();
        }
        try {
            fileOutputStream = new FileOutputStream(file2);
            try {
                zipOutputStream = new ZipOutputStream(new BufferedOutputStream(fileOutputStream));
                try {
                    addEntry(HXBridgeUtil.SPLIT_MARK, file, zipOutputStream);
                    IOUtil.closeQuietly(zipOutputStream, fileOutputStream);
                    return file2;
                } catch (IOException e) {
                    e = e;
                    outputStream = fileOutputStream;
                    try {
                        throw new RuntimeException(e);
                    } catch (Throwable th) {
                        th = th;
                        fileOutputStream = outputStream;
                        outputStream = zipOutputStream;
                        IOUtil.closeQuietly(outputStream, fileOutputStream);
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    outputStream = zipOutputStream;
                    IOUtil.closeQuietly(outputStream, fileOutputStream);
                    throw th;
                }
            } catch (IOException e2) {
                e = e2;
                zipOutputStream = null;
            } catch (Throwable th3) {
                th = th3;
                IOUtil.closeQuietly(outputStream, fileOutputStream);
                throw th;
            }
        } catch (IOException e3) {
            e = e3;
            zipOutputStream = null;
        } catch (Throwable th4) {
            th = th4;
            fileOutputStream = null;
        }
    }
}
