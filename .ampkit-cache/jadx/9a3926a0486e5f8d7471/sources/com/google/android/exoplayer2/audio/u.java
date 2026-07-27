package com.google.android.exoplayer2.audio;

/* JADX INFO: loaded from: classes.dex */
public final class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f3666a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f3667b;

    public u(int i6, float f6) {
        this.f3666a = i6;
        this.f3667b = f6;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || u.class != obj.getClass()) {
            return false;
        }
        u uVar = (u) obj;
        return this.f3666a == uVar.f3666a && Float.compare(uVar.f3667b, this.f3667b) == 0;
    }

    public int hashCode() {
        return ((527 + this.f3666a) * 31) + Float.floatToIntBits(this.f3667b);
    }
}
