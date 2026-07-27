package defpackage;

import java.util.Arrays;
import kotlin.collections.j;

/* JADX INFO: loaded from: classes5.dex */
public final class xd3 {
    public static final a h = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f27732a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f27733b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f27734c;
    public boolean d;
    public boolean e;
    public xd3 f;
    public xd3 g;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(ce0 ce0Var) {
            this();
        }
    }

    public xd3() {
        this.f27732a = new byte[8192];
        this.e = true;
        this.d = false;
    }

    public final void a() {
        xd3 xd3Var = this.g;
        int i = 0;
        if (!(xd3Var != this)) {
            throw new IllegalStateException("cannot compact".toString());
        }
        pn1.c(xd3Var);
        if (xd3Var.e) {
            int i2 = this.f27734c - this.f27733b;
            xd3 xd3Var2 = this.g;
            pn1.c(xd3Var2);
            int i3 = 8192 - xd3Var2.f27734c;
            xd3 xd3Var3 = this.g;
            pn1.c(xd3Var3);
            if (!xd3Var3.d) {
                xd3 xd3Var4 = this.g;
                pn1.c(xd3Var4);
                i = xd3Var4.f27733b;
            }
            if (i2 > i3 + i) {
                return;
            }
            xd3 xd3Var5 = this.g;
            pn1.c(xd3Var5);
            g(xd3Var5, i2);
            b();
            be3.b(this);
        }
    }

    public final xd3 b() {
        xd3 xd3Var = this.f;
        if (xd3Var == this) {
            xd3Var = null;
        }
        xd3 xd3Var2 = this.g;
        pn1.c(xd3Var2);
        xd3Var2.f = this.f;
        xd3 xd3Var3 = this.f;
        pn1.c(xd3Var3);
        xd3Var3.g = this.g;
        this.f = null;
        this.g = null;
        return xd3Var;
    }

    public final xd3 c(xd3 xd3Var) {
        pn1.f(xd3Var, "segment");
        xd3Var.g = this;
        xd3Var.f = this.f;
        xd3 xd3Var2 = this.f;
        pn1.c(xd3Var2);
        xd3Var2.g = xd3Var;
        this.f = xd3Var;
        return xd3Var;
    }

    public final xd3 d() {
        this.d = true;
        return new xd3(this.f27732a, this.f27733b, this.f27734c, true, false);
    }

    public final xd3 e(int i) {
        xd3 xd3VarC;
        if (!(i > 0 && i <= this.f27734c - this.f27733b)) {
            throw new IllegalArgumentException("byteCount out of range".toString());
        }
        if (i >= 1024) {
            xd3VarC = d();
        } else {
            xd3VarC = be3.c();
            byte[] bArr = this.f27732a;
            byte[] bArr2 = xd3VarC.f27732a;
            int i2 = this.f27733b;
            j.f(bArr, bArr2, 0, i2, i2 + i, 2, null);
        }
        xd3VarC.f27734c = xd3VarC.f27733b + i;
        this.f27733b += i;
        xd3 xd3Var = this.g;
        pn1.c(xd3Var);
        xd3Var.c(xd3VarC);
        return xd3VarC;
    }

    public final xd3 f() {
        byte[] bArr = this.f27732a;
        byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
        pn1.e(bArrCopyOf, "java.util.Arrays.copyOf(this, size)");
        return new xd3(bArrCopyOf, this.f27733b, this.f27734c, false, true);
    }

    public final void g(xd3 xd3Var, int i) {
        pn1.f(xd3Var, "sink");
        if (!xd3Var.e) {
            throw new IllegalStateException("only owner can write".toString());
        }
        int i2 = xd3Var.f27734c;
        if (i2 + i > 8192) {
            if (xd3Var.d) {
                throw new IllegalArgumentException();
            }
            int i3 = xd3Var.f27733b;
            if ((i2 + i) - i3 > 8192) {
                throw new IllegalArgumentException();
            }
            byte[] bArr = xd3Var.f27732a;
            j.f(bArr, bArr, 0, i3, i2, 2, null);
            xd3Var.f27734c -= xd3Var.f27733b;
            xd3Var.f27733b = 0;
        }
        byte[] bArr2 = this.f27732a;
        byte[] bArr3 = xd3Var.f27732a;
        int i4 = xd3Var.f27734c;
        int i5 = this.f27733b;
        j.d(bArr2, bArr3, i4, i5, i5 + i);
        xd3Var.f27734c += i;
        this.f27733b += i;
    }

    public xd3(byte[] bArr, int i, int i2, boolean z, boolean z2) {
        pn1.f(bArr, "data");
        this.f27732a = bArr;
        this.f27733b = i;
        this.f27734c = i2;
        this.d = z;
        this.e = z2;
    }
}
