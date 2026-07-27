package com.google.android.exoplayer2;

import android.os.Bundle;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.g;
import com.google.android.exoplayer2.g2;
import defpackage.mf;
import defpackage.p54;
import defpackage.sl2;

/* JADX INFO: loaded from: classes3.dex */
public final class g2 extends b2 {
    private static final String e = p54.t0(1);
    private static final String f = p54.t0(2);
    public static final g.a<g2> g = new g.a() { // from class: dx3
        @Override // com.google.android.exoplayer2.g.a
        public final g a(Bundle bundle) {
            return g2.d(bundle);
        }
    };

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f9443c;
    private final boolean d;

    public g2() {
        this.f9443c = false;
        this.d = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static g2 d(Bundle bundle) {
        mf.a(bundle.getInt(b2.f9342a, -1) == 3);
        return bundle.getBoolean(e, false) ? new g2(bundle.getBoolean(f, false)) : new g2();
    }

    public boolean equals(@Nullable Object obj) {
        if (!(obj instanceof g2)) {
            return false;
        }
        g2 g2Var = (g2) obj;
        return this.d == g2Var.d && this.f9443c == g2Var.f9443c;
    }

    public int hashCode() {
        return sl2.b(Boolean.valueOf(this.f9443c), Boolean.valueOf(this.d));
    }

    @Override // com.google.android.exoplayer2.g
    public Bundle toBundle() {
        Bundle bundle = new Bundle();
        bundle.putInt(b2.f9342a, 3);
        bundle.putBoolean(e, this.f9443c);
        bundle.putBoolean(f, this.d);
        return bundle;
    }

    public g2(boolean z) {
        this.f9443c = true;
        this.d = z;
    }
}
