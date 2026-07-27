package com.google.android.exoplayer2;

import android.os.Bundle;
import androidx.annotation.FloatRange;
import androidx.annotation.Nullable;
import com.efs.sdk.base.core.config.remote.RemoteConfig;
import com.google.android.exoplayer2.g;
import com.google.android.exoplayer2.u1;
import defpackage.mf;
import defpackage.p54;
import defpackage.sl2;

/* JADX INFO: loaded from: classes3.dex */
public final class u1 extends b2 {
    private static final String d = p54.t0(1);
    public static final g.a<u1> e = new g.a() { // from class: sr2
        @Override // com.google.android.exoplayer2.g.a
        public final g a(Bundle bundle) {
            return u1.d(bundle);
        }
    };

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final float f10071c;

    public u1() {
        this.f10071c = -1.0f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static u1 d(Bundle bundle) {
        mf.a(bundle.getInt(b2.f9342a, -1) == 1);
        float f = bundle.getFloat(d, -1.0f);
        return f == -1.0f ? new u1() : new u1(f);
    }

    public boolean equals(@Nullable Object obj) {
        return (obj instanceof u1) && this.f10071c == ((u1) obj).f10071c;
    }

    public int hashCode() {
        return sl2.b(Float.valueOf(this.f10071c));
    }

    @Override // com.google.android.exoplayer2.g
    public Bundle toBundle() {
        Bundle bundle = new Bundle();
        bundle.putInt(b2.f9342a, 1);
        bundle.putFloat(d, this.f10071c);
        return bundle;
    }

    public u1(@FloatRange(from = 0.0d, to = RemoteConfig.FULL_RATE) float f) {
        mf.b(f >= 0.0f && f <= 100.0f, "percent must be in the range of [0, 100]");
        this.f10071c = f;
    }
}
