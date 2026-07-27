package defpackage;

import androidx.annotation.NonNull;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes3.dex */
final class zq5 extends OutputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long f28758a = 0;

    zq5() {
    }

    final long h() {
        return this.f28758a;
    }

    @Override // java.io.OutputStream
    public final void write(int i) {
        this.f28758a++;
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr) {
        this.f28758a += (long) bArr.length;
    }

    @Override // java.io.OutputStream
    public final void write(@NonNull byte[] bArr, int i, int i2) {
        int length;
        int i3;
        if (i < 0 || i > (length = bArr.length) || i2 < 0 || (i3 = i + i2) > length || i3 < 0) {
            throw new IndexOutOfBoundsException();
        }
        this.f28758a += (long) i2;
    }
}
