package com.bytedance.pangle.util.xt;

import com.bytedance.pangle.util.ae;
import com.bytedance.pangle.util.g;
import com.bytedance.pangle.util.xt.xt.cw;
import com.bytedance.pangle.util.xt.xt.r;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.zip.ZipException;

/* JADX INFO: loaded from: classes2.dex */
public class j {
    private final r j;
    private final com.bytedance.pangle.util.xt.j.xt xt = new com.bytedance.pangle.util.xt.j.xt();

    public j(r rVar) {
        this.j = rVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0113 A[Catch: all -> 0x0138, TryCatch #3 {all -> 0x0138, blocks: (B:24:0x00c6, B:26:0x0128, B:25:0x0113), top: B:59:0x00c6 }] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x017b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void j(boolean r24, boolean r25) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 386
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.pangle.util.xt.j.j(boolean, boolean):void");
    }

    private boolean j(cw cwVar, boolean z, boolean z2) {
        if (z) {
            if (g.m() && cwVar.vl().equals("classes.dex")) {
                return false;
            }
            if (cwVar.vl().startsWith("classes") && cwVar.vl().endsWith(".dex")) {
                return true;
            }
        }
        return z2 && cwVar.vl().startsWith("lib/") && cwVar.vl().endsWith(".so");
    }

    void j(File file) throws ZipException {
        if (file.exists() && !file.delete()) {
            throw new ZipException("Could not delete temporary file");
        }
    }

    void j(RandomAccessFile randomAccessFile, RandomAccessFile randomAccessFile2, long j, long j2, String str) throws IOException {
        ae.j(randomAccessFile, randomAccessFile2, j, j + j2, str);
    }

    private void j(File file, File file2) throws ZipException {
        if (!file2.renameTo(file)) {
            throw new ZipException("cannot rename modified zip file");
        }
    }
}
