package com.bytedance.pangle.ae.j;

import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes2.dex */
public class xt {
    private InputStream j;
    private int xt;

    public xt(InputStream inputStream) {
        j(inputStream);
    }

    public final void cw() throws IOException {
        long jSkip = this.j.skip(4L);
        this.xt = (int) (((long) this.xt) + jSkip);
        if (jSkip != 4) {
            throw new EOFException();
        }
    }

    public final void j(InputStream inputStream) {
        this.j = inputStream;
        this.xt = 0;
    }

    public final int xt() throws IOException {
        int i = 0;
        for (int i2 = 0; i2 != 32; i2 += 8) {
            int i3 = this.j.read();
            if (i3 == -1) {
                throw new EOFException();
            }
            this.xt++;
            i |= i3 << i2;
        }
        return i;
    }

    public final void j() {
        InputStream inputStream = this.j;
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (IOException unused) {
            }
            j((InputStream) null);
        }
    }

    public void xt(int i) throws IOException {
        int iXt = xt();
        if (iXt != i) {
            throw new IOException(String.format("Expected: 0x%08x got: 0x%08x", Integer.valueOf(i), Integer.valueOf(iXt)));
        }
    }

    public final int[] j(int i) throws IOException {
        int[] iArr = new int[i];
        int i2 = 0;
        while (i > 0) {
            iArr[i2] = xt();
            i--;
            i2++;
        }
        return iArr;
    }
}
