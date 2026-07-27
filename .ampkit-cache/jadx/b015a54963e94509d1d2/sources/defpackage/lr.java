package defpackage;

import javax.annotation.Nullable;
import javax.annotation.concurrent.Immutable;

/* JADX INFO: loaded from: classes3.dex */
@Immutable
public class lr {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f23994a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f23995b;

    public lr(int i, int i2) {
        this.f23994a = i;
        this.f23995b = i2;
    }

    public static lr b(int i) {
        kz2.b(i >= 0);
        return new lr(i, Integer.MAX_VALUE);
    }

    public static lr c(int i) {
        kz2.b(i > 0);
        return new lr(0, i);
    }

    private static String d(int i) {
        return i == Integer.MAX_VALUE ? "" : Integer.toString(i);
    }

    public boolean a(@Nullable lr lrVar) {
        return lrVar != null && this.f23994a <= lrVar.f23994a && this.f23995b >= lrVar.f23995b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof lr)) {
            return false;
        }
        lr lrVar = (lr) obj;
        return this.f23994a == lrVar.f23994a && this.f23995b == lrVar.f23995b;
    }

    public int hashCode() {
        return uc1.a(this.f23994a, this.f23995b);
    }

    public String toString() {
        return String.format(null, "%s-%s", d(this.f23994a), d(this.f23995b));
    }
}
