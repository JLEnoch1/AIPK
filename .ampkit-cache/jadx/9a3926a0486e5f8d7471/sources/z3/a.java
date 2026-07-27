package z3;

import java.lang.reflect.Array;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b[] f14768a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f14769b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f14770c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f14771d;

    a(int i6, int i7) {
        b[] bVarArr = new b[i6];
        this.f14768a = bVarArr;
        int length = bVarArr.length;
        for (int i8 = 0; i8 < length; i8++) {
            this.f14768a[i8] = new b(((i7 + 4) * 17) + 1);
        }
        this.f14771d = i7 * 17;
        this.f14770c = i6;
        this.f14769b = -1;
    }

    b a() {
        return this.f14768a[this.f14769b];
    }

    public byte[][] b(int i6, int i7) {
        byte[][] bArr = (byte[][]) Array.newInstance((Class<?>) Byte.TYPE, this.f14770c * i7, this.f14771d * i6);
        int i8 = this.f14770c * i7;
        for (int i9 = 0; i9 < i8; i9++) {
            bArr[(i8 - i9) - 1] = this.f14768a[i9 / i7].b(i6);
        }
        return bArr;
    }

    void c() {
        this.f14769b++;
    }
}
