package com.bytedance.pangle.util.xt.j;

import com.bytedance.pangle.util.xt.xt.r;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.io.RandomAccessFile;
import java.nio.charset.Charset;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public class xt {
    public void j(r rVar, RandomAccessFile randomAccessFile) throws Throwable {
        if (rVar == null || randomAccessFile == null) {
            throw new IOException("input parameters is null, cannot finalize zip file");
        }
        ByteArrayOutputStream byteArrayOutputStream = null;
        try {
            ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
            try {
                long filePointer = randomAccessFile.getFilePointer();
                j(rVar, byteArrayOutputStream2);
                j(rVar, byteArrayOutputStream2.size(), (int) filePointer, byteArrayOutputStream2);
                randomAccessFile.write(byteArrayOutputStream2.toByteArray());
                byteArrayOutputStream2.close();
            } catch (Throwable th) {
                th = th;
                byteArrayOutputStream = byteArrayOutputStream2;
                if (byteArrayOutputStream != null) {
                    byteArrayOutputStream.close();
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    private void j(r rVar, ByteArrayOutputStream byteArrayOutputStream) throws IOException {
        if (rVar.j() == null || rVar.j().j() == null || rVar.j().j().size() <= 0) {
            return;
        }
        Iterator<com.bytedance.pangle.util.xt.xt.cw> it = rVar.j().j().iterator();
        while (it.hasNext()) {
            j(it.next(), byteArrayOutputStream, rVar.r());
        }
    }

    private void j(com.bytedance.pangle.util.xt.xt.cw cwVar, ByteArrayOutputStream byteArrayOutputStream, cw cwVar2) throws IOException {
        if (cwVar != null) {
            byte[] bArr = {0, 0};
            cwVar2.j((OutputStream) byteArrayOutputStream, 33639248);
            cwVar2.j(byteArrayOutputStream, 0);
            cwVar2.j(byteArrayOutputStream, 0);
            cwVar2.j(byteArrayOutputStream, 0);
            cwVar2.j(byteArrayOutputStream, cwVar.j());
            cwVar2.j(byteArrayOutputStream, 2081);
            cwVar2.j(byteArrayOutputStream, 545);
            cwVar2.j((OutputStream) byteArrayOutputStream, (int) cwVar.ae());
            cwVar2.j((OutputStream) byteArrayOutputStream, (int) cwVar.tl());
            cwVar2.j((OutputStream) byteArrayOutputStream, (int) cwVar.g());
            byte[] bArrJ = new byte[0];
            if (cwVar.vl() != null && cwVar.vl().trim().length() > 0) {
                bArrJ = j(cwVar.vl());
            }
            cwVar2.j(byteArrayOutputStream, bArrJ.length);
            int iQv = cwVar.qv();
            cwVar2.j(byteArrayOutputStream, iQv);
            cwVar2.j(byteArrayOutputStream, 0);
            byteArrayOutputStream.write(bArr);
            byteArrayOutputStream.write(bArr);
            byteArrayOutputStream.write(bArr);
            byteArrayOutputStream.write(bArr);
            cwVar2.j((OutputStream) byteArrayOutputStream, (int) cwVar.jy());
            if (bArrJ.length > 0) {
                byteArrayOutputStream.write(bArrJ);
            }
            if (iQv > 0) {
                byteArrayOutputStream.write(new byte[iQv]);
                return;
            }
            return;
        }
        throw new IOException("input parameters is null, cannot write local file header");
    }

    private void j(r rVar, int i, int i2, ByteArrayOutputStream byteArrayOutputStream) throws IOException {
        rVar.r().j((OutputStream) byteArrayOutputStream, 101010256);
        rVar.r().j(byteArrayOutputStream, 0);
        rVar.r().j(byteArrayOutputStream, 0);
        int size = rVar.j().j().size();
        rVar.r().j(byteArrayOutputStream, size);
        rVar.r().j(byteArrayOutputStream, size);
        rVar.r().j((OutputStream) byteArrayOutputStream, i);
        rVar.r().j((OutputStream) byteArrayOutputStream, i2);
        rVar.r().j(byteArrayOutputStream, 0);
    }

    private byte[] j(String str) {
        return str.getBytes(Charset.forName("UTF-8"));
    }
}
