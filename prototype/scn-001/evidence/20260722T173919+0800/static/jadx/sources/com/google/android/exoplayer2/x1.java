package com.google.android.exoplayer2;

import android.os.Bundle;
import androidx.annotation.CheckResult;
import androidx.annotation.FloatRange;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.g;
import com.google.android.exoplayer2.x1;
import defpackage.mf;
import defpackage.p54;

/* JADX INFO: loaded from: classes3.dex */
public final class x1 implements g {
    public static final x1 d = new x1(1.0f);
    private static final String e = p54.t0(0);
    private static final String f = p54.t0(1);
    public static final g.a<x1> g = new g.a() { // from class: ix2
        @Override // com.google.android.exoplayer2.g.a
        public final g a(Bundle bundle) {
            return x1.c(bundle);
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f10256a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f10257b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f10258c;

    public x1(float f2) {
        this(f2, 1.0f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ x1 c(Bundle bundle) {
        return new x1(bundle.getFloat(e, 1.0f), bundle.getFloat(f, 1.0f));
    }

    public long b(long j) {
        return j * ((long) this.f10258c);
    }

    @CheckResult
    public x1 d(@FloatRange(from = 0.0d, fromInclusive = false) float f2) {
        return new x1(f2, this.f10257b);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || x1.class != obj.getClass()) {
            return false;
        }
        x1 x1Var = (x1) obj;
        return this.f10256a == x1Var.f10256a && this.f10257b == x1Var.f10257b;
    }

    public int hashCode() {
        return ((527 + Float.floatToRawIntBits(this.f10256a)) * 31) + Float.floatToRawIntBits(this.f10257b);
    }

    @Override // com.google.android.exoplayer2.g
    public Bundle toBundle() {
        Bundle bundle = new Bundle();
        bundle.putFloat(e, this.f10256a);
        bundle.putFloat(f, this.f10257b);
        return bundle;
    }

    public String toString() {
        return p54.C("PlaybackParameters(speed=%.2f, pitch=%.2f)", Float.valueOf(this.f10256a), Float.valueOf(this.f10257b));
    }

    public x1(@FloatRange(from = 0.0d, fromInclusive = false) float f2, @FloatRange(from = 0.0d, fromInclusive = false) float f3) {
        mf.a(f2 > 0.0f);
        mf.a(f3 > 0.0f);
        this.f10256a = f2;
        this.f10257b = f3;
        this.f10258c = Math.round(f2 * 1000.0f);
    }
}
