package defpackage;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.Arrays;
import kotlin.collections.j;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: classes5.dex */
public class sw0 extends rw0 {
    public static byte[] a(File file) throws IOException {
        pn1.f(file, "<this>");
        FileInputStream fileInputStream = new FileInputStream(file);
        try {
            long length = file.length();
            if (length > 2147483647L) {
                throw new OutOfMemoryError("File " + file + " is too big (" + length + " bytes) to fit in memory.");
            }
            int i = (int) length;
            byte[] bArrD = new byte[i];
            int i2 = i;
            int i3 = 0;
            while (i2 > 0) {
                int i4 = fileInputStream.read(bArrD, i3, i2);
                if (i4 < 0) {
                    break;
                }
                i2 -= i4;
                i3 += i4;
            }
            if (i2 > 0) {
                bArrD = Arrays.copyOf(bArrD, i3);
                pn1.e(bArrD, "copyOf(this, newSize)");
            } else {
                int i5 = fileInputStream.read();
                if (i5 != -1) {
                    is0 is0Var = new is0(8193);
                    is0Var.write(i5);
                    jr.b(fileInputStream, is0Var, 0, 2, null);
                    int size = is0Var.size() + i;
                    if (size < 0) {
                        throw new OutOfMemoryError("File " + file + " is too big to fit in memory.");
                    }
                    byte[] bArrH = is0Var.h();
                    byte[] bArrCopyOf = Arrays.copyOf(bArrD, size);
                    pn1.e(bArrCopyOf, "copyOf(this, newSize)");
                    bArrD = j.d(bArrH, bArrCopyOf, i, 0, is0Var.size());
                }
            }
            wx.a(fileInputStream, null);
            return bArrD;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                wx.a(fileInputStream, th);
                throw th2;
            }
        }
    }

    public static final void b(File file, byte[] bArr) throws IOException {
        pn1.f(file, "<this>");
        pn1.f(bArr, "array");
        FileOutputStream fileOutputStream = new FileOutputStream(file);
        try {
            fileOutputStream.write(bArr);
            k34 k34Var = k34.f23233a;
            wx.a(fileOutputStream, null);
        } finally {
        }
    }

    public static final void c(File file, String str, Charset charset) throws IOException {
        pn1.f(file, "<this>");
        pn1.f(str, "text");
        pn1.f(charset, "charset");
        byte[] bytes = str.getBytes(charset);
        pn1.e(bytes, "this as java.lang.String).getBytes(charset)");
        b(file, bytes);
    }

    public static /* synthetic */ void d(File file, String str, Charset charset, int i, Object obj) throws IOException {
        if ((i & 2) != 0) {
            charset = hw.f22010b;
        }
        c(file, str, charset);
    }
}
