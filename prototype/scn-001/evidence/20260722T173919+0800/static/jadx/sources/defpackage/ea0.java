package defpackage;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.v0;

/* JADX INFO: loaded from: classes3.dex */
public final class ea0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f20423a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final v0 f20424b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final v0 f20425c;
    public final int d;
    public final int e;

    public ea0(String str, v0 v0Var, v0 v0Var2, int i, int i2) {
        mf.a(i == 0 || i2 == 0);
        this.f20423a = mf.d(str);
        this.f20424b = (v0) mf.e(v0Var);
        this.f20425c = (v0) mf.e(v0Var2);
        this.d = i;
        this.e = i2;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ea0.class != obj.getClass()) {
            return false;
        }
        ea0 ea0Var = (ea0) obj;
        return this.d == ea0Var.d && this.e == ea0Var.e && this.f20423a.equals(ea0Var.f20423a) && this.f20424b.equals(ea0Var.f20424b) && this.f20425c.equals(ea0Var.f20425c);
    }

    public int hashCode() {
        return ((((((((527 + this.d) * 31) + this.e) * 31) + this.f20423a.hashCode()) * 31) + this.f20424b.hashCode()) * 31) + this.f20425c.hashCode();
    }
}
