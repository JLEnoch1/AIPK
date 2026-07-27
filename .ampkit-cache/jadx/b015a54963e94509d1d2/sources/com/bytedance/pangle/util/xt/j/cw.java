package com.bytedance.pangle.util.xt.j;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.io.RandomAccessFile;

/* JADX INFO: loaded from: classes2.dex */
public class cw {
    private final byte[] j = new byte[2];
    private final byte[] xt = new byte[4];

    public int j(RandomAccessFile randomAccessFile) throws IOException {
        randomAccessFile.readFully(this.xt);
        return xt(this.xt);
    }

    public int xt(RandomAccessFile randomAccessFile) throws IOException {
        randomAccessFile.readFully(this.j);
        return j(this.j);
    }

    private int xt(byte[] bArr) {
        return ((((bArr[3] & 255) << 8) | (bArr[2] & 255)) << 16) | (bArr[0] & 255) | ((bArr[1] & 255) << 8);
    }

    public void j(RandomAccessFile randomAccessFile, int i) throws IOException {
        j(this.j, i);
        randomAccessFile.write(this.j);
    }

    private void xt(byte[] bArr, int i) {
        bArr[3] = (byte) (i >>> 24);
        bArr[2] = (byte) (i >>> 16);
        bArr[1] = (byte) (i >>> 8);
        bArr[0] = (byte) (i & 255);
    }

    public void j(ByteArrayOutputStream byteArrayOutputStream, int i) throws IOException {
        j(this.j, i);
        byteArrayOutputStream.write(this.j);
    }

    public void j(OutputStream outputStream, int i) throws IOException {
        xt(this.xt, i);
        outputStream.write(this.xt);
    }

    private int j(byte[] bArr) {
        return ((bArr[1] & 255) << 8) | (bArr[0] & 255);
    }

    private void j(byte[] bArr, int i) {
        bArr[1] = (byte) (i >>> 8);
        bArr[0] = (byte) (i & 255);
    }
}
