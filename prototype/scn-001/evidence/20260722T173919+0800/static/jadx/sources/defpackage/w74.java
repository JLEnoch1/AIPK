package defpackage;

import android.os.Bundle;
import androidx.annotation.FloatRange;
import androidx.annotation.IntRange;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.g;

/* JADX INFO: loaded from: classes3.dex */
public final class w74 implements g {
    public static final w74 e = new w74(0, 0);
    private static final String f = p54.t0(0);
    private static final String g = p54.t0(1);
    private static final String h = p54.t0(2);
    private static final String i = p54.t0(3);
    public static final g.a<w74> j = new g.a() { // from class: v74
        @Override // com.google.android.exoplayer2.g.a
        public final g a(Bundle bundle) {
            return w74.b(bundle);
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @IntRange(from = 0)
    public final int f27313a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @IntRange(from = 0)
    public final int f27314b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @IntRange(from = 0, to = 359)
    public final int f27315c;

    @FloatRange(from = 0.0d, fromInclusive = false)
    public final float d;

    public w74(@IntRange(from = 0) int i2, @IntRange(from = 0) int i3) {
        this(i2, i3, 0, 1.0f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ w74 b(Bundle bundle) {
        return new w74(bundle.getInt(f, 0), bundle.getInt(g, 0), bundle.getInt(h, 0), bundle.getFloat(i, 1.0f));
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w74)) {
            return false;
        }
        w74 w74Var = (w74) obj;
        return this.f27313a == w74Var.f27313a && this.f27314b == w74Var.f27314b && this.f27315c == w74Var.f27315c && this.d == w74Var.d;
    }

    public int hashCode() {
        return ((((((217 + this.f27313a) * 31) + this.f27314b) * 31) + this.f27315c) * 31) + Float.floatToRawIntBits(this.d);
    }

    @Override // com.google.android.exoplayer2.g
    public Bundle toBundle() {
        Bundle bundle = new Bundle();
        bundle.putInt(f, this.f27313a);
        bundle.putInt(g, this.f27314b);
        bundle.putInt(h, this.f27315c);
        bundle.putFloat(i, this.d);
        return bundle;
    }

    public w74(@IntRange(from = 0) int i2, @IntRange(from = 0) int i3, @IntRange(from = 0, to = 359) int i4, @FloatRange(from = 0.0d, fromInclusive = false) float f2) {
        this.f27313a = i2;
        this.f27314b = i3;
        this.f27315c = i4;
        this.d = f2;
    }
}
