package defpackage;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class km3 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final km3 f23406c = new km3(-1, -1);
    public static final km3 d = new km3(0, 0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f23407a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f23408b;

    public km3(int i, int i2) {
        mf.a((i == -1 || i >= 0) && (i2 == -1 || i2 >= 0));
        this.f23407a = i;
        this.f23408b = i2;
    }

    public int a() {
        return this.f23408b;
    }

    public int b() {
        return this.f23407a;
    }

    public boolean equals(@Nullable Object obj) {
        if (obj == null) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof km3)) {
            return false;
        }
        km3 km3Var = (km3) obj;
        return this.f23407a == km3Var.f23407a && this.f23408b == km3Var.f23408b;
    }

    public int hashCode() {
        int i = this.f23408b;
        int i2 = this.f23407a;
        return i ^ ((i2 >>> 16) | (i2 << 16));
    }

    public String toString() {
        return this.f23407a + "x" + this.f23408b;
    }
}
