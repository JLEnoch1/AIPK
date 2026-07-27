package com.bytedance.pangle.util.xt.j;

import com.bytedance.pangle.util.xt.xt.r;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.charset.Charset;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public class j {
    private long cw(RandomAccessFile randomAccessFile, r rVar) throws IOException {
        long length = randomAccessFile.length();
        if (length < 22) {
            throw new IOException("Zip file size less than size of zip headers. Probably not a zip file.");
        }
        long j = length - 22;
        randomAccessFile.seek(j);
        return ((long) rVar.r().j(randomAccessFile)) == 101010256 ? j : r(randomAccessFile, rVar);
    }

    private long r(RandomAccessFile randomAccessFile, r rVar) throws IOException {
        long length = randomAccessFile.length() - 22;
        for (long length2 = randomAccessFile.length() < 65536 ? randomAccessFile.length() : 65536L; length2 > 0 && length > 0; length2--) {
            length--;
            randomAccessFile.seek(length);
            if (rVar.r().j(randomAccessFile) == 101010256) {
                return length;
            }
        }
        throw new IOException("Zip headers not found. Probably not a zip file");
    }

    private void xt(RandomAccessFile randomAccessFile, r rVar) throws IOException {
        com.bytedance.pangle.util.xt.xt.j jVar = new com.bytedance.pangle.util.xt.xt.j();
        ArrayList arrayList = new ArrayList();
        long jXt = rVar.xt().xt();
        long j = rVar.xt().j();
        randomAccessFile.seek(jXt);
        for (int i = 0; i < j; i++) {
            com.bytedance.pangle.util.xt.xt.cw cwVar = new com.bytedance.pangle.util.xt.xt.cw();
            if (rVar.r().j(randomAccessFile) != 33639248) {
                throw new IOException("Expected central directory entry not found (#" + (i + 1) + ")");
            }
            randomAccessFile.skipBytes(6);
            cwVar.j(rVar.r().xt(randomAccessFile));
            randomAccessFile.skipBytes(4);
            cwVar.j(rVar.r().j(randomAccessFile));
            cwVar.xt(rVar.r().j(randomAccessFile));
            cwVar.cw(rVar.r().j(randomAccessFile));
            int iXt = rVar.r().xt(randomAccessFile);
            cwVar.cw(iXt);
            cwVar.r(rVar.r().xt(randomAccessFile));
            int iXt2 = rVar.r().xt(randomAccessFile);
            randomAccessFile.skipBytes(8);
            cwVar.r(rVar.r().j(randomAccessFile));
            if (iXt <= 0) {
                throw new IOException("Invalid entry name in file header");
            }
            byte[] bArr = new byte[iXt];
            randomAccessFile.readFully(bArr);
            cwVar.j(j(bArr));
            randomAccessFile.skipBytes(cwVar.qv());
            if (iXt2 > 0) {
                randomAccessFile.skipBytes(iXt2);
            }
            long filePointer = randomAccessFile.getFilePointer();
            randomAccessFile.seek(cwVar.jy() + 28);
            cwVar.xt(rVar.r().xt(randomAccessFile));
            randomAccessFile.seek(filePointer);
            arrayList.add(cwVar);
        }
        jVar.j(arrayList);
        rVar.j(jVar);
    }

    public r j(String str) throws Throwable {
        RandomAccessFile randomAccessFile = null;
        try {
            RandomAccessFile randomAccessFile2 = new RandomAccessFile(str, "r");
            try {
                if (randomAccessFile2.length() < 22) {
                    throw new IOException("Zip file size less than minimum expected zip file size. Probably not a zip file or a corrupted zip file");
                }
                r rVar = new r(str);
                j(randomAccessFile2, rVar);
                if (rVar.xt().j() == 0) {
                    try {
                        randomAccessFile2.close();
                    } catch (IOException unused) {
                    }
                    return rVar;
                }
                xt(randomAccessFile2, rVar);
                try {
                    randomAccessFile2.close();
                } catch (IOException unused2) {
                }
                return rVar;
            } catch (Throwable th) {
                th = th;
                randomAccessFile = randomAccessFile2;
                if (randomAccessFile != null) {
                    try {
                        randomAccessFile.close();
                    } catch (IOException unused3) {
                    }
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    private void j(RandomAccessFile randomAccessFile, r rVar) throws IOException {
        randomAccessFile.seek(cw(randomAccessFile, rVar) + 4);
        com.bytedance.pangle.util.xt.xt.xt xtVar = new com.bytedance.pangle.util.xt.xt.xt();
        randomAccessFile.skipBytes(6);
        xtVar.j(rVar.r().xt(randomAccessFile));
        randomAccessFile.skipBytes(4);
        xtVar.j(rVar.r().j(randomAccessFile));
        rVar.j(xtVar);
    }

    private String j(byte[] bArr) {
        return new String(bArr, Charset.forName("UTF-8"));
    }
}
