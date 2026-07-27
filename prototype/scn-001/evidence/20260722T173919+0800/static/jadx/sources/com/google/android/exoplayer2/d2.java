package com.google.android.exoplayer2;

import android.os.Bundle;
import androidx.annotation.FloatRange;
import androidx.annotation.IntRange;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.d2;
import com.google.android.exoplayer2.g;
import defpackage.mf;
import defpackage.p54;
import defpackage.sl2;

/* JADX INFO: loaded from: classes3.dex */
public final class d2 extends b2 {
    private static final String e = p54.t0(1);
    private static final String f = p54.t0(2);
    public static final g.a<d2> g = new g.a() { // from class: cp3
        @Override // com.google.android.exoplayer2.g.a
        public final g a(Bundle bundle) {
            return d2.d(bundle);
        }
    };

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @IntRange(from = 1)
    private final int f9358c;
    private final float d;

    public d2(@IntRange(from = 1) int i) {
        mf.b(i > 0, "maxStars must be a positive integer");
        this.f9358c = i;
        this.d = -1.0f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static d2 d(Bundle bundle) {
        mf.a(bundle.getInt(b2.f9342a, -1) == 2);
        int i = bundle.getInt(e, 5);
        float f2 = bundle.getFloat(f, -1.0f);
        return f2 == -1.0f ? new d2(i) : new d2(i, f2);
    }

    public boolean equals(@Nullable Object obj) {
        if (!(obj instanceof d2)) {
            return false;
        }
        d2 d2Var = (d2) obj;
        return this.f9358c == d2Var.f9358c && this.d == d2Var.d;
    }

    public int hashCode() {
        return sl2.b(Integer.valueOf(this.f9358c), Float.valueOf(this.d));
    }

    @Override // com.google.android.exoplayer2.g
    public Bundle toBundle() {
        Bundle bundle = new Bundle();
        bundle.putInt(b2.f9342a, 2);
        bundle.putInt(e, this.f9358c);
        bundle.putFloat(f, this.d);
        return bundle;
    }

    public d2(@IntRange(from = 1) int i, @FloatRange(from = 0.0d) float f2) {
        mf.b(i > 0, "maxStars must be a positive integer");
        mf.b(f2 >= 0.0f && f2 <= ((float) i), "starRating is out of range [0, maxStars]");
        this.f9358c = i;
        this.d = f2;
    }
}
