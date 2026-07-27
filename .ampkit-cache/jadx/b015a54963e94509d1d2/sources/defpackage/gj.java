package defpackage;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class gj {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f21582a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f21583b;

    public gj(int i, float f) {
        this.f21582a = i;
        this.f21583b = f;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || gj.class != obj.getClass()) {
            return false;
        }
        gj gjVar = (gj) obj;
        return this.f21582a == gjVar.f21582a && Float.compare(gjVar.f21583b, this.f21583b) == 0;
    }

    public int hashCode() {
        return ((527 + this.f21582a) * 31) + Float.floatToIntBits(this.f21583b);
    }
}
