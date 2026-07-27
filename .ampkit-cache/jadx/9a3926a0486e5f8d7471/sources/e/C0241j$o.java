package e;

import java.util.NoSuchElementException;

/* JADX INFO: renamed from: e.j$o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0241j$o {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final C0241j$o f9514c = new C0241j$o();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f9515a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f9516b;

    private C0241j$o() {
        this.f9515a = false;
        this.f9516b = 0;
    }

    private C0241j$o(int i6) {
        this.f9515a = true;
        this.f9516b = i6;
    }

    public static C0241j$o a() {
        return f9514c;
    }

    public static C0241j$o d(int i6) {
        return new C0241j$o(i6);
    }

    public final int b() {
        if (this.f9515a) {
            return this.f9516b;
        }
        throw new NoSuchElementException("No value present");
    }

    public final boolean c() {
        return this.f9515a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0241j$o)) {
            return false;
        }
        C0241j$o c0241j$o = (C0241j$o) obj;
        boolean z5 = this.f9515a;
        if (z5 && c0241j$o.f9515a) {
            if (this.f9516b == c0241j$o.f9516b) {
                return true;
            }
        } else if (z5 == c0241j$o.f9515a) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        if (this.f9515a) {
            return this.f9516b;
        }
        return 0;
    }

    public final String toString() {
        return this.f9515a ? String.format("OptionalInt[%s]", Integer.valueOf(this.f9516b)) : "OptionalInt.empty";
    }
}
