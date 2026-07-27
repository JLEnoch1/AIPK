package defpackage;

/* JADX INFO: loaded from: classes4.dex */
public abstract class m02 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f24065a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f24066b;

    protected m02(int i, int i2) {
        this.f24065a = i;
        this.f24066b = i2;
    }

    public abstract m02 a(int i, int i2, int i3, int i4);

    public final int b() {
        return this.f24066b;
    }

    public abstract byte[] c();

    public abstract byte[] d(int i, byte[] bArr);

    public final int e() {
        return this.f24065a;
    }

    public m02 f() {
        return new sn1(this);
    }

    public boolean g() {
        return false;
    }

    public m02 h() {
        throw new UnsupportedOperationException("This luminance source does not support rotation by 90 degrees.");
    }

    public final String toString() {
        int i = this.f24065a;
        byte[] bArrD = new byte[i];
        StringBuilder sb = new StringBuilder(this.f24066b * (i + 1));
        for (int i2 = 0; i2 < this.f24066b; i2++) {
            bArrD = d(i2, bArrD);
            for (int i3 = 0; i3 < this.f24065a; i3++) {
                int i4 = bArrD[i3] & 255;
                sb.append(i4 < 64 ? '#' : i4 < 128 ? '+' : i4 < 192 ? '.' : ' ');
            }
            sb.append('\n');
        }
        return sb.toString();
    }
}
