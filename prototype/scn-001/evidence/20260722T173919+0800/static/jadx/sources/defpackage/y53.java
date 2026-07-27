package defpackage;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class y53 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final y53 f28301b = new y53(false);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f28302a;

    public y53(boolean z) {
        this.f28302a = z;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && y53.class == obj.getClass() && this.f28302a == ((y53) obj).f28302a;
    }

    public int hashCode() {
        return !this.f28302a ? 1 : 0;
    }
}
