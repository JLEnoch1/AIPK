package defpackage;

import android.text.Layout;
import androidx.annotation.Nullable;
import com.google.errorprone.annotations.CanIgnoreReturnValue;

/* JADX INFO: loaded from: classes3.dex */
final class i14 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    private String f22065a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f22066b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f22067c;
    private int d;
    private boolean e;
    private float k;

    @Nullable
    private String l;

    @Nullable
    private Layout.Alignment o;

    @Nullable
    private Layout.Alignment p;

    @Nullable
    private wu3 r;
    private int f = -1;
    private int g = -1;
    private int h = -1;
    private int i = -1;
    private int j = -1;
    private int m = -1;
    private int n = -1;
    private int q = -1;
    private float s = Float.MAX_VALUE;

    @CanIgnoreReturnValue
    private i14 r(@Nullable i14 i14Var, boolean z) {
        int i;
        Layout.Alignment alignment;
        Layout.Alignment alignment2;
        String str;
        if (i14Var != null) {
            if (!this.f22067c && i14Var.f22067c) {
                w(i14Var.f22066b);
            }
            if (this.h == -1) {
                this.h = i14Var.h;
            }
            if (this.i == -1) {
                this.i = i14Var.i;
            }
            if (this.f22065a == null && (str = i14Var.f22065a) != null) {
                this.f22065a = str;
            }
            if (this.f == -1) {
                this.f = i14Var.f;
            }
            if (this.g == -1) {
                this.g = i14Var.g;
            }
            if (this.n == -1) {
                this.n = i14Var.n;
            }
            if (this.o == null && (alignment2 = i14Var.o) != null) {
                this.o = alignment2;
            }
            if (this.p == null && (alignment = i14Var.p) != null) {
                this.p = alignment;
            }
            if (this.q == -1) {
                this.q = i14Var.q;
            }
            if (this.j == -1) {
                this.j = i14Var.j;
                this.k = i14Var.k;
            }
            if (this.r == null) {
                this.r = i14Var.r;
            }
            if (this.s == Float.MAX_VALUE) {
                this.s = i14Var.s;
            }
            if (z && !this.e && i14Var.e) {
                u(i14Var.d);
            }
            if (z && this.m == -1 && (i = i14Var.m) != -1) {
                this.m = i;
            }
        }
        return this;
    }

    @CanIgnoreReturnValue
    public i14 A(@Nullable String str) {
        this.l = str;
        return this;
    }

    @CanIgnoreReturnValue
    public i14 B(boolean z) {
        this.i = z ? 1 : 0;
        return this;
    }

    @CanIgnoreReturnValue
    public i14 C(boolean z) {
        this.f = z ? 1 : 0;
        return this;
    }

    @CanIgnoreReturnValue
    public i14 D(@Nullable Layout.Alignment alignment) {
        this.p = alignment;
        return this;
    }

    @CanIgnoreReturnValue
    public i14 E(int i) {
        this.n = i;
        return this;
    }

    @CanIgnoreReturnValue
    public i14 F(int i) {
        this.m = i;
        return this;
    }

    @CanIgnoreReturnValue
    public i14 G(float f) {
        this.s = f;
        return this;
    }

    @CanIgnoreReturnValue
    public i14 H(@Nullable Layout.Alignment alignment) {
        this.o = alignment;
        return this;
    }

    @CanIgnoreReturnValue
    public i14 I(boolean z) {
        this.q = z ? 1 : 0;
        return this;
    }

    @CanIgnoreReturnValue
    public i14 J(@Nullable wu3 wu3Var) {
        this.r = wu3Var;
        return this;
    }

    @CanIgnoreReturnValue
    public i14 K(boolean z) {
        this.g = z ? 1 : 0;
        return this;
    }

    @CanIgnoreReturnValue
    public i14 a(@Nullable i14 i14Var) {
        return r(i14Var, true);
    }

    public int b() {
        if (this.e) {
            return this.d;
        }
        throw new IllegalStateException("Background color has not been defined.");
    }

    public int c() {
        if (this.f22067c) {
            return this.f22066b;
        }
        throw new IllegalStateException("Font color has not been defined.");
    }

    @Nullable
    public String d() {
        return this.f22065a;
    }

    public float e() {
        return this.k;
    }

    public int f() {
        return this.j;
    }

    @Nullable
    public String g() {
        return this.l;
    }

    @Nullable
    public Layout.Alignment h() {
        return this.p;
    }

    public int i() {
        return this.n;
    }

    public int j() {
        return this.m;
    }

    public float k() {
        return this.s;
    }

    public int l() {
        int i = this.h;
        if (i == -1 && this.i == -1) {
            return -1;
        }
        return (i == 1 ? 1 : 0) | (this.i == 1 ? 2 : 0);
    }

    @Nullable
    public Layout.Alignment m() {
        return this.o;
    }

    public boolean n() {
        return this.q == 1;
    }

    @Nullable
    public wu3 o() {
        return this.r;
    }

    public boolean p() {
        return this.e;
    }

    public boolean q() {
        return this.f22067c;
    }

    public boolean s() {
        return this.f == 1;
    }

    public boolean t() {
        return this.g == 1;
    }

    @CanIgnoreReturnValue
    public i14 u(int i) {
        this.d = i;
        this.e = true;
        return this;
    }

    @CanIgnoreReturnValue
    public i14 v(boolean z) {
        this.h = z ? 1 : 0;
        return this;
    }

    @CanIgnoreReturnValue
    public i14 w(int i) {
        this.f22066b = i;
        this.f22067c = true;
        return this;
    }

    @CanIgnoreReturnValue
    public i14 x(@Nullable String str) {
        this.f22065a = str;
        return this;
    }

    @CanIgnoreReturnValue
    public i14 y(float f) {
        this.k = f;
        return this;
    }

    @CanIgnoreReturnValue
    public i14 z(int i) {
        this.j = i;
        return this;
    }
}
