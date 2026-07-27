package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import defpackage.p26;

/* JADX INFO: loaded from: classes3.dex */
public class c1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected volatile p26 f10779a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile zzdf f10780b;

    public final int a() {
        if (this.f10780b != null) {
            return ((zzde) this.f10780b).zza.length;
        }
        if (this.f10779a != null) {
            return this.f10779a.a();
        }
        return 0;
    }

    public final zzdf b() {
        if (this.f10780b != null) {
            return this.f10780b;
        }
        synchronized (this) {
            if (this.f10780b != null) {
                return this.f10780b;
            }
            if (this.f10779a == null) {
                this.f10780b = zzdf.zzb;
            } else {
                this.f10780b = this.f10779a.f();
            }
            return this.f10780b;
        }
    }

    public final p26 c(p26 p26Var) {
        p26 p26Var2 = this.f10779a;
        this.f10780b = null;
        this.f10779a = p26Var;
        return p26Var2;
    }

    protected final void d(p26 p26Var) {
        if (this.f10779a != null) {
            return;
        }
        synchronized (this) {
            if (this.f10779a != null) {
                return;
            }
            try {
                this.f10779a = p26Var;
                this.f10780b = zzdf.zzb;
            } catch (zzer unused) {
                this.f10779a = p26Var;
                this.f10780b = zzdf.zzb;
            }
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c1)) {
            return false;
        }
        c1 c1Var = (c1) obj;
        p26 p26Var = this.f10779a;
        p26 p26Var2 = c1Var.f10779a;
        if (p26Var == null && p26Var2 == null) {
            return b().equals(c1Var.b());
        }
        if (p26Var != null && p26Var2 != null) {
            return p26Var.equals(p26Var2);
        }
        if (p26Var != null) {
            c1Var.d(p26Var.d());
            return p26Var.equals(c1Var.f10779a);
        }
        d(p26Var2.d());
        return this.f10779a.equals(p26Var2);
    }

    public int hashCode() {
        return 1;
    }
}
