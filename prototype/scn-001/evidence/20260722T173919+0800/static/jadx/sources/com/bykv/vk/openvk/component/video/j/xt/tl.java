package com.bykv.vk.openvk.component.video.j.xt;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.RandomAccessFile;

/* JADX INFO: loaded from: classes2.dex */
class tl {
    private final RandomAccessFile j;

    static class j extends Exception {
        j(Throwable th) {
            super(th);
        }
    }

    tl(File file, String str) throws j {
        try {
            this.j = new RandomAccessFile(file, str);
        } catch (FileNotFoundException e) {
            throw new j(e);
        }
    }

    void j(long j2) throws j {
        try {
            this.j.seek(j2);
        } catch (IOException e) {
            throw new j(e);
        }
    }

    void j(byte[] bArr, int i, int i2) throws j {
        try {
            this.j.write(bArr, i, i2);
        } catch (IOException e) {
            throw new j(e);
        }
    }

    int j(byte[] bArr) throws j {
        try {
            return this.j.read(bArr);
        } catch (IOException e) {
            throw new j(e);
        }
    }

    void j() {
        com.bykv.vk.openvk.component.video.j.cw.j.j(this.j);
    }
}
