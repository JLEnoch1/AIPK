package defpackage;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class ud3 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final ud3 f26768c = new ud3(0, 0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f26769a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f26770b;

    public ud3(long j, long j2) {
        this.f26769a = j;
        this.f26770b = j2;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ud3.class != obj.getClass()) {
            return false;
        }
        ud3 ud3Var = (ud3) obj;
        return this.f26769a == ud3Var.f26769a && this.f26770b == ud3Var.f26770b;
    }

    public int hashCode() {
        return (((int) this.f26769a) * 31) + ((int) this.f26770b);
    }

    public String toString() {
        return "[timeUs=" + this.f26769a + ", position=" + this.f26770b + "]";
    }
}
