package defpackage;

import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes2.dex */
public final class fq extends OutputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    private final OutputStream f20879a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private byte[] f20880b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ef f20881c;
    private int d;

    public fq(@NonNull OutputStream outputStream, @NonNull ef efVar) {
        this(outputStream, efVar, 65536);
    }

    private void h() throws IOException {
        int i = this.d;
        if (i > 0) {
            this.f20879a.write(this.f20880b, 0, i);
            this.d = 0;
        }
    }

    private void q() throws IOException {
        if (this.d == this.f20880b.length) {
            h();
        }
    }

    private void w() {
        byte[] bArr = this.f20880b;
        if (bArr != null) {
            this.f20881c.put(bArr);
            this.f20880b = null;
        }
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        try {
            flush();
            this.f20879a.close();
            w();
        } catch (Throwable th) {
            this.f20879a.close();
            throw th;
        }
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public void flush() throws IOException {
        h();
        this.f20879a.flush();
    }

    @Override // java.io.OutputStream
    public void write(int i) throws IOException {
        byte[] bArr = this.f20880b;
        int i2 = this.d;
        this.d = i2 + 1;
        bArr[i2] = (byte) i;
        q();
    }

    @VisibleForTesting
    fq(@NonNull OutputStream outputStream, ef efVar, int i) {
        this.f20879a = outputStream;
        this.f20881c = efVar;
        this.f20880b = (byte[]) efVar.c(i, byte[].class);
    }

    @Override // java.io.OutputStream
    public void write(@NonNull byte[] bArr) throws IOException {
        write(bArr, 0, bArr.length);
    }

    @Override // java.io.OutputStream
    public void write(@NonNull byte[] bArr, int i, int i2) throws IOException {
        int i3 = 0;
        do {
            int i4 = i2 - i3;
            int i5 = i + i3;
            int i6 = this.d;
            if (i6 == 0 && i4 >= this.f20880b.length) {
                this.f20879a.write(bArr, i5, i4);
                return;
            }
            int iMin = Math.min(i4, this.f20880b.length - i6);
            System.arraycopy(bArr, i5, this.f20880b, this.d, iMin);
            this.d += iMin;
            i3 += iMin;
            q();
        } while (i3 < i2);
    }
}
