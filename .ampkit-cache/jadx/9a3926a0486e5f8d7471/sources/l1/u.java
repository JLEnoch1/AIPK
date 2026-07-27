package l1;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
final class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f11956a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f11957b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f11958c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public byte[] f11959d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f11960e;

    public u(int i6, int i7) {
        this.f11956a = i6;
        byte[] bArr = new byte[i7 + 3];
        this.f11959d = bArr;
        bArr[2] = 1;
    }

    public void a(byte[] bArr, int i6, int i7) {
        if (this.f11957b) {
            int i8 = i7 - i6;
            byte[] bArr2 = this.f11959d;
            int length = bArr2.length;
            int i9 = this.f11960e;
            if (length < i9 + i8) {
                this.f11959d = Arrays.copyOf(bArr2, (i9 + i8) * 2);
            }
            System.arraycopy(bArr, i6, this.f11959d, this.f11960e, i8);
            this.f11960e += i8;
        }
    }

    public boolean b(int i6) {
        if (!this.f11957b) {
            return false;
        }
        this.f11960e -= i6;
        this.f11957b = false;
        this.f11958c = true;
        return true;
    }

    public boolean c() {
        return this.f11958c;
    }

    public void d() {
        this.f11957b = false;
        this.f11958c = false;
    }

    public void e(int i6) {
        com.google.android.exoplayer2.util.a.g(!this.f11957b);
        boolean z5 = i6 == this.f11956a;
        this.f11957b = z5;
        if (z5) {
            this.f11960e = 3;
            this.f11958c = false;
        }
    }
}
