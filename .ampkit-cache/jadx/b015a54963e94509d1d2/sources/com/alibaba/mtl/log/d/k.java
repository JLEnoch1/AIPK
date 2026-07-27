package com.alibaba.mtl.log.d;

import android.content.Context;
import android.util.Log;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;

/* JADX INFO: loaded from: classes.dex */
public class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static File f3281a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    static FileChannel f66a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    static FileLock f67a;

    public static synchronized boolean c(Context context) {
        FileLock fileLockTryLock;
        if (f3281a == null) {
            f3281a = new File(context.getFilesDir() + File.separator + "ap.Lock");
        }
        boolean zExists = f3281a.exists();
        if (!zExists) {
            try {
                zExists = f3281a.createNewFile();
            } catch (IOException unused) {
            }
        }
        if (!zExists) {
            return true;
        }
        if (f66a == null) {
            try {
                f66a = new RandomAccessFile(f3281a, "rw").getChannel();
            } catch (Exception unused2) {
                return false;
            }
        }
        try {
            fileLockTryLock = f66a.tryLock();
            if (fileLockTryLock != null) {
                f67a = fileLockTryLock;
                return true;
            }
        } catch (Throwable unused3) {
            fileLockTryLock = null;
        }
        Log.d("TAG", "mLock:" + fileLockTryLock);
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0016 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static synchronized void release() {
        FileChannel fileChannel;
        FileLock fileLock = f67a;
        if (fileLock != null) {
            try {
                fileLock.release();
            } catch (IOException unused) {
            } catch (Throwable th) {
                f67a = null;
                throw th;
            }
            f67a = null;
            fileChannel = f66a;
            if (fileChannel != null) {
                try {
                    fileChannel.close();
                } catch (Exception unused2) {
                } catch (Throwable th2) {
                    f66a = null;
                    throw th2;
                }
                f66a = null;
            }
        } else {
            fileChannel = f66a;
            if (fileChannel != null) {
            }
        }
    }
}
