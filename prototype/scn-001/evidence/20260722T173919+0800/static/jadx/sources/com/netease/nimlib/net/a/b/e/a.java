package com.netease.nimlib.net.a.b.e;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.RandomAccessFile;

/* JADX INFO: loaded from: classes4.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f15740a = b.a(a.class);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final RandomAccessFile f15741b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final File f15742c;
    private final String d;

    public a(File file, String str) throws FileNotFoundException {
        this.f15742c = file;
        this.f15741b = new RandomAccessFile(file, "r");
        this.d = (str == null || str.trim().length() <= 0) ? file.getName() : str;
    }

    public long a() {
        return this.f15742c.length();
    }

    public void b() {
        RandomAccessFile randomAccessFile = this.f15741b;
        if (randomAccessFile != null) {
            try {
                randomAccessFile.close();
            } catch (Throwable th) {
                com.netease.nimlib.log.c.b.a.d(f15740a, "close file exception", th);
            }
        }
    }

    public byte[] a(long j, int i) throws IOException {
        if (j == 0 && i == 0 && a() == 0) {
            return new byte[0];
        }
        if (j >= a()) {
            return null;
        }
        byte[] bArr = new byte[i];
        this.f15741b.seek(j);
        this.f15741b.read(bArr);
        return bArr;
    }
}
