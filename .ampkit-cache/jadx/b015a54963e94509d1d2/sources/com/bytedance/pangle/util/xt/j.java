package com.bytedance.pangle.util.xt;

import com.bytedance.pangle.util.ae;
import com.bytedance.pangle.util.g;
import com.bytedance.pangle.util.xt.xt.cw;
import com.bytedance.pangle.util.xt.xt.r;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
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
    */
    public void j(boolean z, boolean z2) throws Throwable {
        File file;
        RandomAccessFile randomAccessFile;
        Iterator<cw> it;
        File file2;
        File file3 = new File(this.j.cw().getAbsolutePath() + ".rm_tmp");
        if (file3.exists()) {
            file3.delete();
        }
        RandomAccessFile randomAccessFile2 = null;
        try {
            randomAccessFile = new RandomAccessFile(file3, "rw");
            try {
                RandomAccessFile randomAccessFile3 = new RandomAccessFile(this.j.cw(), "r");
                try {
                    List<cw> listJ = this.j.j().j();
                    HashSet hashSet = new HashSet();
                    Iterator<cw> it2 = listJ.iterator();
                    int iCw = 0;
                    while (it2.hasNext()) {
                        cw next = it2.next();
                        if (j(next, z, z2)) {
                            hashSet.add(next.vl());
                        } else {
                            long jJy = next.jy();
                            if ("resources.arsc".equals(next.vl())) {
                                long filePointer = randomAccessFile.getFilePointer() + next.r();
                                long jM = filePointer % 4096 == 0 ? 0L : 4096 - ((filePointer - ((long) next.m())) % 4096);
                                if (jM != 0) {
                                    int iM = next.m();
                                    int i = (int) jM;
                                    next.xt(i);
                                    it = it2;
                                    file2 = file3;
                                    try {
                                        j(randomAccessFile3, randomAccessFile, jJy, next.up(), next.vl());
                                        this.j.r().j(randomAccessFile, i);
                                        j(randomAccessFile3, randomAccessFile, jJy + next.up() + 2, next.oq(), next.vl());
                                        randomAccessFile.write(new byte[i]);
                                        j(randomAccessFile3, randomAccessFile, jJy + next.up() + 2 + ((long) next.oq()) + ((long) iM), next.xt(), next.vl());
                                    } catch (Throwable th) {
                                        th = th;
                                        randomAccessFile2 = randomAccessFile3;
                                        file = file2;
                                        if (randomAccessFile2 != null) {
                                        }
                                        if (randomAccessFile != null) {
                                        }
                                        j(file);
                                        throw th;
                                    }
                                } else {
                                    it = it2;
                                    file2 = file3;
                                    j(randomAccessFile3, randomAccessFile, jJy, next.cw(), next.vl());
                                }
                                long j = iCw;
                                next.r(j);
                                iCw = (int) (j + next.cw());
                                it2 = it;
                                file3 = file2;
                            }
                        }
                    }
                    File file4 = file3;
                    try {
                        this.j.j().j(hashSet);
                        this.xt.j(this.j, randomAccessFile);
                        file = file4;
                        try {
                            j(this.j.cw(), file);
                            randomAccessFile3.close();
                            randomAccessFile.close();
                            j(file);
                        } catch (Throwable th2) {
                            th = th2;
                            randomAccessFile2 = randomAccessFile3;
                            if (randomAccessFile2 != null) {
                                randomAccessFile2.close();
                            }
                            if (randomAccessFile != null) {
                                randomAccessFile.close();
                            }
                            j(file);
                            throw th;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        file = file4;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    file = file3;
                }
            } catch (Throwable th5) {
                th = th5;
                file = file3;
            }
        } catch (Throwable th6) {
            th = th6;
            file = file3;
            randomAccessFile = null;
        }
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
