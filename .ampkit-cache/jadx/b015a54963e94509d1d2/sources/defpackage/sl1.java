package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class sl1 {
    public static int a(long j) {
        return ((int) ((j & 266338304) >>> 21)) - 64;
    }

    public static int b(long j) {
        return (int) ((j & 2031616) >>> 16);
    }

    public static long c(int i, int i2, int i3, int i4, int i5, int i6) {
        return (((long) i2) << 28) | ((((long) i) + 0) << 36) | ((((long) i3) + 64) << 21) | (((long) i4) << 16) | (((long) i5) << 10) | (((long) i6) << 4);
    }

    public static int d(long j) {
        return (int) ((j & 64512) >>> 10);
    }

    public static int e(long j) {
        return (int) ((j & 68451041280L) >>> 28);
    }

    public static int f(long j) {
        return (int) ((j & 1008) >>> 4);
    }

    public static long g(long j, int i) {
        return (j & (-266338305)) | ((((long) i) + 64) << 21);
    }

    public static long h(long j, int i) {
        return (j & (-2031617)) | (((long) i) << 16);
    }

    public static long i(long j, int i) {
        return (j & (-64513)) | (((long) i) << 10);
    }

    public static long j(long j, int i) {
        return (j & (-68451041281L)) | (((long) i) << 28);
    }

    public static long k(long j, int i, int i2) {
        return (j & (-68717379585L)) | (((long) i) << 28) | ((((long) i2) + 64) << 21);
    }

    public static long l(long j, int i) {
        return (j & (-1009)) | (((long) i) << 4);
    }

    public static long m(long j, int i) {
        return (j & (-18014329790005249L)) | ((((long) i) + 0) << 36);
    }

    private static void n(StringBuilder sb, int i) {
        sb.append((char) (((i / 10) % 10) + 48));
        sb.append((char) ((i % 10) + 48));
    }

    public static void o(StringBuilder sb, long j, boolean z) {
        int iP = p(j);
        n(sb, iP / 100);
        n(sb, iP % 100);
        n(sb, e(j) + 1);
        n(sb, a(j));
        if (z) {
            return;
        }
        sb.append('T');
        n(sb, b(j));
        n(sb, d(j));
        n(sb, f(j));
    }

    public static int p(long j) {
        return ((int) ((j & 18014329790005248L) >>> 36)) + 0;
    }
}
