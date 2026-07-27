package defpackage;

import com.facebook.stetho.dumpapp.Framer;
import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes5.dex */
public class nx4 implements kp4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f24679a = {48, Framer.STDOUT_FRAME_PREFIX, Framer.STDERR_FRAME_PREFIX, 51, 52, 53, 54, 55, 56, 57, 97, 98, 99, 100, 101, 102};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte[] f24680b = new byte[128];

    public nx4() {
        c();
    }

    public static boolean d(char c2) {
        return c2 == '\n' || c2 == '\r' || c2 == '\t' || c2 == ' ';
    }

    public int a(String str, OutputStream outputStream) throws IOException {
        int length = str.length();
        while (length > 0 && d(str.charAt(length - 1))) {
            length--;
        }
        int i = 0;
        int i2 = 0;
        while (i < length) {
            while (i < length && d(str.charAt(i))) {
                i++;
            }
            int i3 = i + 1;
            byte b2 = this.f24680b[str.charAt(i)];
            while (i3 < length && d(str.charAt(i3))) {
                i3++;
            }
            int i4 = i3 + 1;
            byte b3 = this.f24680b[str.charAt(i3)];
            if ((b2 | b3) < 0) {
                throw new IOException("invalid characters encountered in Hex string");
            }
            outputStream.write((b2 << 4) | b3);
            i2++;
            i = i4;
        }
        return i2;
    }

    public int b(byte[] bArr, int i, int i2, OutputStream outputStream) throws IOException {
        for (int i3 = i; i3 < i + i2; i3++) {
            int i4 = bArr[i3] & 255;
            outputStream.write(this.f24679a[i4 >>> 4]);
            outputStream.write(this.f24679a[i4 & 15]);
        }
        return i2 * 2;
    }

    public void c() {
        int i = 0;
        int i2 = 0;
        while (true) {
            byte[] bArr = this.f24680b;
            if (i2 >= bArr.length) {
                break;
            }
            bArr[i2] = -1;
            i2++;
        }
        while (true) {
            byte[] bArr2 = this.f24679a;
            if (i >= bArr2.length) {
                byte[] bArr3 = this.f24680b;
                bArr3[65] = bArr3[97];
                bArr3[66] = bArr3[98];
                bArr3[67] = bArr3[99];
                bArr3[68] = bArr3[100];
                bArr3[69] = bArr3[101];
                bArr3[70] = bArr3[102];
                return;
            }
            this.f24680b[bArr2[i]] = (byte) i;
            i++;
        }
    }
}
