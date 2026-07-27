package e;

import java.util.NoSuchElementException;

/* JADX INFO: renamed from: e.j$n, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0240j$n {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final C0240j$n f9511c = new C0240j$n();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f9512a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final double f9513b;

    private C0240j$n() {
        this.f9512a = false;
        this.f9513b = Double.NaN;
    }

    private C0240j$n(double d6) {
        this.f9512a = true;
        this.f9513b = d6;
    }

    public static C0240j$n a() {
        return f9511c;
    }

    public static C0240j$n d(double d6) {
        return new C0240j$n(d6);
    }

    public final double b() {
        if (this.f9512a) {
            return this.f9513b;
        }
        throw new NoSuchElementException("No value present");
    }

    public final boolean c() {
        return this.f9512a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0240j$n)) {
            return false;
        }
        C0240j$n c0240j$n = (C0240j$n) obj;
        boolean z5 = this.f9512a;
        if (z5 && c0240j$n.f9512a) {
            if (Double.compare(this.f9513b, c0240j$n.f9513b) == 0) {
                return true;
            }
        } else if (z5 == c0240j$n.f9512a) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        if (!this.f9512a) {
            return 0;
        }
        long jDoubleToLongBits = Double.doubleToLongBits(this.f9513b);
        return (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
    }

    public final String toString() {
        return this.f9512a ? String.format("OptionalDouble[%s]", Double.valueOf(this.f9513b)) : "OptionalDouble.empty";
    }
}
