package defpackage;

import android.net.Uri;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class w33 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f27284a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f27285b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f27286c;
    private int d;

    public w33(@Nullable String str, long j, long j2) {
        this.f27286c = str == null ? "" : str;
        this.f27284a = j;
        this.f27285b = j2;
    }

    @Nullable
    public w33 a(@Nullable w33 w33Var, String str) {
        String strC = c(str);
        if (w33Var != null && strC.equals(w33Var.c(str))) {
            long j = this.f27285b;
            if (j != -1) {
                long j2 = this.f27284a;
                if (j2 + j == w33Var.f27284a) {
                    long j3 = w33Var.f27285b;
                    return new w33(strC, j2, j3 != -1 ? j + j3 : -1L);
                }
            }
            long j4 = w33Var.f27285b;
            if (j4 != -1) {
                long j5 = w33Var.f27284a;
                if (j5 + j4 == this.f27284a) {
                    return new w33(strC, j5, j != -1 ? j4 + j : -1L);
                }
            }
        }
        return null;
    }

    public Uri b(String str) {
        return q44.e(str, this.f27286c);
    }

    public String c(String str) {
        return q44.d(str, this.f27286c);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || w33.class != obj.getClass()) {
            return false;
        }
        w33 w33Var = (w33) obj;
        return this.f27284a == w33Var.f27284a && this.f27285b == w33Var.f27285b && this.f27286c.equals(w33Var.f27286c);
    }

    public int hashCode() {
        if (this.d == 0) {
            this.d = ((((527 + ((int) this.f27284a)) * 31) + ((int) this.f27285b)) * 31) + this.f27286c.hashCode();
        }
        return this.d;
    }

    public String toString() {
        return "RangedUri(referenceUri=" + this.f27286c + ", start=" + this.f27284a + ", length=" + this.f27285b + ")";
    }
}
