package defpackage;

import android.graphics.Bitmap;
import javax.annotation.Nullable;
import javax.annotation.concurrent.Immutable;

/* JADX INFO: loaded from: classes3.dex */
@Immutable
public class ki1 {
    private static final ki1 i = b().a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f23375a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f23376b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f23377c;
    public final boolean d;
    public final boolean e;
    public final boolean f;
    public final Bitmap.Config g;

    @Nullable
    public final ni1 h;

    public ki1(li1 li1Var) {
        this.f23375a = li1Var.h();
        this.f23376b = li1Var.f();
        this.f23377c = li1Var.j();
        this.d = li1Var.e();
        this.e = li1Var.g();
        this.g = li1Var.b();
        this.h = li1Var.d();
        this.f = li1Var.i();
        li1Var.c();
    }

    public static ki1 a() {
        return i;
    }

    public static li1 b() {
        return new li1();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        ki1 ki1Var = (ki1) obj;
        return this.f23376b == ki1Var.f23376b && this.f23377c == ki1Var.f23377c && this.d == ki1Var.d && this.e == ki1Var.e && this.f == ki1Var.f && this.g == ki1Var.g && this.h == ki1Var.h;
    }

    public int hashCode() {
        int iOrdinal = ((((((((((((this.f23375a * 31) + (this.f23376b ? 1 : 0)) * 31) + (this.f23377c ? 1 : 0)) * 31) + (this.d ? 1 : 0)) * 31) + (this.e ? 1 : 0)) * 31) + (this.f ? 1 : 0)) * 31) + this.g.ordinal()) * 31;
        ni1 ni1Var = this.h;
        return ((iOrdinal + (ni1Var != null ? ni1Var.hashCode() : 0)) * 31) + 0;
    }

    public String toString() {
        return String.format(null, "%d-%b-%b-%b-%b-%b-%s-%s-%s", Integer.valueOf(this.f23375a), Boolean.valueOf(this.f23376b), Boolean.valueOf(this.f23377c), Boolean.valueOf(this.d), Boolean.valueOf(this.e), Boolean.valueOf(this.f), this.g.name(), this.h, null);
    }
}
