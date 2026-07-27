package defpackage;

import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
final class wm3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final cq2 f27496a = new cq2(8);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f27497b;

    private long a(os0 os0Var) throws IOException {
        int i = 0;
        os0Var.o(this.f27496a.e(), 0, 1);
        int i2 = this.f27496a.e()[0] & 255;
        if (i2 == 0) {
            return Long.MIN_VALUE;
        }
        int i3 = 128;
        int i4 = 0;
        while ((i2 & i3) == 0) {
            i3 >>= 1;
            i4++;
        }
        int i5 = i2 & (~i3);
        os0Var.o(this.f27496a.e(), 1, i4);
        while (i < i4) {
            i++;
            i5 = (this.f27496a.e()[i] & 255) + (i5 << 8);
        }
        this.f27497b += i4 + 1;
        return i5;
    }

    public boolean b(os0 os0Var) throws IOException {
        long length = os0Var.getLength();
        long j = 1024;
        if (length != -1 && length <= 1024) {
            j = length;
        }
        int i = (int) j;
        os0Var.o(this.f27496a.e(), 0, 4);
        long jH = this.f27496a.H();
        this.f27497b = 4;
        while (jH != 440786851) {
            int i2 = this.f27497b + 1;
            this.f27497b = i2;
            if (i2 == i) {
                return false;
            }
            os0Var.o(this.f27496a.e(), 0, 1);
            jH = ((jH << 8) & (-256)) | ((long) (this.f27496a.e()[0] & 255));
        }
        long jA = a(os0Var);
        long j2 = this.f27497b;
        if (jA == Long.MIN_VALUE) {
            return false;
        }
        if (length != -1 && j2 + jA >= length) {
            return false;
        }
        while (true) {
            int i3 = this.f27497b;
            long j3 = j2 + jA;
            if (i3 >= j3) {
                return ((long) i3) == j3;
            }
            if (a(os0Var) == Long.MIN_VALUE) {
                return false;
            }
            long jA2 = a(os0Var);
            if (jA2 < 0 || jA2 > 2147483647L) {
                break;
            }
            if (jA2 != 0) {
                int i4 = (int) jA2;
                os0Var.k(i4);
                this.f27497b += i4;
            }
        }
        return false;
    }
}
