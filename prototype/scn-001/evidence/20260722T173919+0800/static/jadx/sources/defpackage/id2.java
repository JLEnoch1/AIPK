package defpackage;

import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
final class id2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f22177a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f22178b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f22179c;
    public byte[] d;
    public int e;

    public id2(int i, int i2) {
        this.f22177a = i;
        byte[] bArr = new byte[i2 + 3];
        this.d = bArr;
        bArr[2] = 1;
    }

    public void a(byte[] bArr, int i, int i2) {
        if (this.f22178b) {
            int i3 = i2 - i;
            byte[] bArr2 = this.d;
            int length = bArr2.length;
            int i4 = this.e;
            if (length < i4 + i3) {
                this.d = Arrays.copyOf(bArr2, (i4 + i3) * 2);
            }
            System.arraycopy(bArr, i, this.d, this.e, i3);
            this.e += i3;
        }
    }

    public boolean b(int i) {
        if (!this.f22178b) {
            return false;
        }
        this.e -= i;
        this.f22178b = false;
        this.f22179c = true;
        return true;
    }

    public boolean c() {
        return this.f22179c;
    }

    public void d() {
        this.f22178b = false;
        this.f22179c = false;
    }

    public void e(int i) {
        mf.g(!this.f22178b);
        boolean z = i == this.f22177a;
        this.f22178b = z;
        if (z) {
            this.e = 3;
            this.f22179c = false;
        }
    }
}
