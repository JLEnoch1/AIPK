package defpackage;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public class k52 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f23244a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f23245b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f23246c;
    public final long d;
    public final int e;

    public k52(Object obj) {
        this(obj, -1L);
    }

    public k52 a(Object obj) {
        return this.f23244a.equals(obj) ? this : new k52(obj, this.f23245b, this.f23246c, this.d, this.e);
    }

    public boolean b() {
        return this.f23245b != -1;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k52)) {
            return false;
        }
        k52 k52Var = (k52) obj;
        return this.f23244a.equals(k52Var.f23244a) && this.f23245b == k52Var.f23245b && this.f23246c == k52Var.f23246c && this.d == k52Var.d && this.e == k52Var.e;
    }

    public int hashCode() {
        return ((((((((527 + this.f23244a.hashCode()) * 31) + this.f23245b) * 31) + this.f23246c) * 31) + ((int) this.d)) * 31) + this.e;
    }

    public k52(Object obj, long j) {
        this(obj, -1, -1, j, -1);
    }

    public k52(Object obj, long j, int i) {
        this(obj, -1, -1, j, i);
    }

    public k52(Object obj, int i, int i2, long j) {
        this(obj, i, i2, j, -1);
    }

    protected k52(k52 k52Var) {
        this.f23244a = k52Var.f23244a;
        this.f23245b = k52Var.f23245b;
        this.f23246c = k52Var.f23246c;
        this.d = k52Var.d;
        this.e = k52Var.e;
    }

    private k52(Object obj, int i, int i2, long j, int i3) {
        this.f23244a = obj;
        this.f23245b = i;
        this.f23246c = i2;
        this.d = j;
        this.e = i3;
    }
}
