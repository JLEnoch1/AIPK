package defpackage;

import com.google.errorprone.annotations.CanIgnoreReturnValue;

/* JADX INFO: loaded from: classes2.dex */
public final class z34 {
    @CanIgnoreReturnValue
    public static byte a(long j) {
        nz2.h((j >> 8) == 0, "out of range: %s", j);
        return (byte) j;
    }

    public static int b(byte b2, byte b3) {
        return c(b2) - c(b3);
    }

    public static int c(byte b2) {
        return b2 & 255;
    }
}
