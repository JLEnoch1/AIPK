package com.bykv.vk.openvk.component.video.j.up;

import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;

/* JADX INFO: loaded from: classes2.dex */
public class cw {
    public static File cw(String str, String str2) {
        File file = new File(str);
        if (file.isFile()) {
            file.delete();
        }
        if (!file.exists()) {
            file.mkdirs();
        }
        return new File(file, str2);
    }

    public static long j(String str, String str2) {
        File fileCw = cw(str, str2);
        if (fileCw.exists()) {
            return fileCw.length();
        }
        File fileXt = xt(str, str2);
        if (fileXt.exists()) {
            return fileXt.length();
        }
        return 0L;
    }

    public static File xt(String str, String str2) {
        File file = new File(str);
        if (file.isFile()) {
            file.delete();
        }
        if (!file.exists()) {
            file.mkdirs();
        }
        return new File(file, str2 + ".temp");
    }

    public static boolean j(RandomAccessFile randomAccessFile, byte[] bArr, long j, int i) throws IOException {
        try {
            randomAccessFile.seek(j);
            randomAccessFile.write(bArr, 0, i);
            return true;
        } catch (Throwable th) {
            com.bykv.vk.openvk.component.video.api.m.cw.j("VideoFilesUtils", "append failed", th);
            return false;
        }
    }
}
