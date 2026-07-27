package com.google.android.exoplayer2;

import android.os.Bundle;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.g;
import com.google.android.exoplayer2.x0;
import defpackage.mf;
import defpackage.p54;
import defpackage.sl2;

/* JADX INFO: loaded from: classes3.dex */
public final class x0 extends b2 {
    private static final String e = p54.t0(1);
    private static final String f = p54.t0(2);
    public static final g.a<x0> g = new g.a() { // from class: cd1
        @Override // com.google.android.exoplayer2.g.a
        public final g a(Bundle bundle) {
            return x0.d(bundle);
        }
    };

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f10255c;
    private final boolean d;

    public x0() {
        this.f10255c = false;
        this.d = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static x0 d(Bundle bundle) {
        mf.a(bundle.getInt(b2.f9342a, -1) == 0);
        return bundle.getBoolean(e, false) ? new x0(bundle.getBoolean(f, false)) : new x0();
    }

    public boolean equals(@Nullable Object obj) {
        if (!(obj instanceof x0)) {
            return false;
        }
        x0 x0Var = (x0) obj;
        return this.d == x0Var.d && this.f10255c == x0Var.f10255c;
    }

    public int hashCode() {
        return sl2.b(Boolean.valueOf(this.f10255c), Boolean.valueOf(this.d));
    }

    @Override // com.google.android.exoplayer2.g
    public Bundle toBundle() {
        Bundle bundle = new Bundle();
        bundle.putInt(b2.f9342a, 0);
        bundle.putBoolean(e, this.f10255c);
        bundle.putBoolean(f, this.d);
        return bundle;
    }

    public x0(boolean z) {
        this.f10255c = true;
        this.d = z;
    }
}
