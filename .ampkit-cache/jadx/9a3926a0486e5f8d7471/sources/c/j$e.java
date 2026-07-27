package c;

/* JADX INFO: loaded from: classes2.dex */
final class j$e implements j$g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final char f3178a;

    j$e(char c6) {
        this.f3178a = c6;
    }

    @Override // c.j$g
    public final boolean a(j$r j_r, StringBuilder sb) {
        sb.append(this.f3178a);
        return true;
    }

    public final String toString() {
        char c6 = this.f3178a;
        if (c6 == '\'') {
            return "''";
        }
        return "'" + c6 + "'";
    }
}
