package com.ta.a.c;

import java.io.File;
import java.io.RandomAccessFile;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;

/* JADX INFO: loaded from: classes5.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static File f17875a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static FileChannel f150a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static FileLock f151a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static File f17876b;

    public static synchronized void c() {
        f.e();
        if (f17875a == null) {
            f17875a = new File(com.ta.a.b.e.c());
        }
        if (!f17875a.exists()) {
            try {
                f17875a.createNewFile();
            } catch (Exception unused) {
                return;
            }
        }
        if (f150a == null) {
            try {
                f150a = new RandomAccessFile(f17875a, "rw").getChannel();
            } catch (Exception unused2) {
                return;
            }
        }
        try {
            f151a = f150a.lock();
        } catch (Throwable unused3) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0019 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static synchronized void d() {
        FileChannel fileChannel;
        f.e();
        FileLock fileLock = f151a;
        if (fileLock != null) {
            try {
                fileLock.release();
            } catch (Exception unused) {
            } catch (Throwable th) {
                f151a = null;
                throw th;
            }
            f151a = null;
            fileChannel = f150a;
            if (fileChannel != null) {
                try {
                    fileChannel.close();
                } catch (Exception unused2) {
                } catch (Throwable th2) {
                    f150a = null;
                    throw th2;
                }
                f150a = null;
            }
        } else {
            fileChannel = f150a;
            if (fileChannel != null) {
            }
        }
    }
}
