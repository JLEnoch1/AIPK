package defpackage;

import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes5.dex */
public class tf5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private InputStream f26485a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f26486b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f26487c;

    public tf5(InputStream inputStream, boolean z) {
        e(inputStream, z);
    }

    public final void a() throws IOException {
        b(4);
    }

    public final void b(int i) throws IOException {
        if (i > 0) {
            long j = i;
            long jSkip = this.f26485a.skip(j);
            this.f26487c = (int) (((long) this.f26487c) + jSkip);
            if (jSkip != j) {
                throw new EOFException();
            }
        }
    }

    public final int c(int i) throws IOException {
        if (i < 0 || i > 4) {
            throw new IllegalArgumentException();
        }
        int i2 = 0;
        if (this.f26486b) {
            for (int i3 = (i - 1) * 8; i3 >= 0; i3 -= 8) {
                int i4 = this.f26485a.read();
                if (i4 == -1) {
                    throw new EOFException();
                }
                this.f26487c++;
                i2 |= i4 << i3;
            }
            return i2;
        }
        int i5 = i * 8;
        int i6 = 0;
        while (i2 != i5) {
            int i7 = this.f26485a.read();
            if (i7 == -1) {
                throw new EOFException();
            }
            this.f26487c++;
            i6 |= i7 << i2;
            i2 += 8;
        }
        return i6;
    }

    public final void d() {
        InputStream inputStream = this.f26485a;
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (IOException unused) {
            }
            e(null, false);
        }
    }

    public final void e(InputStream inputStream, boolean z) {
        this.f26485a = inputStream;
        this.f26486b = z;
        this.f26487c = 0;
    }

    public final void f(int[] iArr, int i, int i2) throws IOException {
        while (i2 > 0) {
            iArr[i] = g();
            i2--;
            i++;
        }
    }

    public final int g() throws IOException {
        return c(4);
    }

    public final int[] h(int i) throws IOException {
        int[] iArr = new int[i];
        f(iArr, 0, i);
        return iArr;
    }
}
