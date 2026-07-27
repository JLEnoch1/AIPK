package com.bytedance.pangle.res.j;

import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes2.dex */
public final class r {
    public static <T> T j(T t) {
        t.getClass();
        return t;
    }

    public static int xt(InputStream inputStream, byte[] bArr, int i, int i2) throws IOException {
        j(inputStream);
        j(bArr);
        int i3 = 0;
        if (i2 < 0) {
            throw new IndexOutOfBoundsException(String.format("len (%s) cannot be negative", Integer.valueOf(i2)));
        }
        j(i, i + i2, bArr.length);
        while (i3 < i2) {
            int i4 = inputStream.read(bArr, i + i3, i2 - i3);
            if (i4 == -1) {
                break;
            }
            i3 += i4;
        }
        return i3;
    }

    public static void j(InputStream inputStream, byte[] bArr) throws IOException {
        j(inputStream, bArr, 0, bArr.length);
    }

    public static void j(InputStream inputStream, byte[] bArr, int i, int i2) throws IOException {
        int iXt = xt(inputStream, bArr, i, i2);
        if (iXt == i2) {
            return;
        }
        throw new EOFException("reached end of stream after reading " + iXt + " bytes; " + i2 + " bytes expected");
    }

    public static void j(int i, int i2, int i3) {
        if (i < 0 || i2 < i || i2 > i3) {
            StringBuilder sb = new StringBuilder();
            sb.append(i);
            sb.append(i2);
            sb.append(i3);
            throw new IndexOutOfBoundsException(sb.toString());
        }
    }
}
