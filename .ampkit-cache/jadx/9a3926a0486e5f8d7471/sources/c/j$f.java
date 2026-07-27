package c;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
final class j$f implements j$g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final j$g[] f3179a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f3180b;

    /* JADX WARN: Illegal instructions before constructor call */
    j$f(List list, boolean z5) {
        ArrayList arrayList = (ArrayList) list;
        this((j$g[]) arrayList.toArray(new j$g[arrayList.size()]), z5);
    }

    j$f(j$g[] j_gArr, boolean z5) {
        this.f3179a = j_gArr;
        this.f3180b = z5;
    }

    @Override // c.j$g
    public final boolean a(j$r j_r, StringBuilder sb) {
        int length = sb.length();
        boolean z5 = this.f3180b;
        if (z5) {
            j_r.g();
        }
        try {
            for (j$g j_g : this.f3179a) {
                if (!j_g.a(j_r, sb)) {
                    sb.setLength(length);
                    return true;
                }
            }
            if (z5) {
                j_r.a();
            }
            return true;
        } finally {
            if (z5) {
                j_r.a();
            }
        }
    }

    public final j$f b() {
        return !this.f3180b ? this : new j$f(this.f3179a, false);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        j$g[] j_gArr = this.f3179a;
        if (j_gArr != null) {
            boolean z5 = this.f3180b;
            sb.append(z5 ? "[" : "(");
            for (j$g j_g : j_gArr) {
                sb.append(j_g);
            }
            sb.append(z5 ? "]" : ")");
        }
        return sb.toString();
    }
}
