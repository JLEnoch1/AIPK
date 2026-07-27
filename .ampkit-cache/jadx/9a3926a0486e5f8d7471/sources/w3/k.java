package w3;

/* JADX INFO: loaded from: classes.dex */
public class k {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    static final k[] f14535i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static k[] f14536j;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f14537a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f14538b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f14539c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f14540d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f14541e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f14542f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f14543g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int f14544h;

    static {
        k[] kVarArr = {new k(false, 3, 5, 8, 8, 1), new k(false, 5, 7, 10, 10, 1), new k(true, 5, 7, 16, 6, 1), new k(false, 8, 10, 12, 12, 1), new k(true, 10, 11, 14, 6, 2), new k(false, 12, 12, 14, 14, 1), new k(true, 16, 14, 24, 10, 1), new k(false, 18, 14, 16, 16, 1), new k(false, 22, 18, 18, 18, 1), new k(true, 22, 18, 16, 10, 2), new k(false, 30, 20, 20, 20, 1), new k(true, 32, 24, 16, 14, 2), new k(false, 36, 24, 22, 22, 1), new k(false, 44, 28, 24, 24, 1), new k(true, 49, 28, 22, 14, 2), new k(false, 62, 36, 14, 14, 4), new k(false, 86, 42, 16, 16, 4), new k(false, 114, 48, 18, 18, 4), new k(false, 144, 56, 20, 20, 4), new k(false, 174, 68, 22, 22, 4), new k(false, 204, 84, 24, 24, 4, 102, 42), new k(false, 280, 112, 14, 14, 16, 140, 56), new k(false, 368, 144, 16, 16, 16, 92, 36), new k(false, 456, 192, 18, 18, 16, 114, 48), new k(false, 576, 224, 20, 20, 16, 144, 56), new k(false, 696, 272, 22, 22, 16, 174, 68), new k(false, 816, 336, 24, 24, 16, 136, 56), new k(false, 1050, 408, 18, 18, 36, 175, 68), new k(false, 1304, 496, 20, 20, 36, 163, 62), new d()};
        f14535i = kVarArr;
        f14536j = kVarArr;
    }

    public k(boolean z5, int i6, int i7, int i8, int i9, int i10) {
        this(z5, i6, i7, i8, i9, i10, i6, i7);
    }

    private int e() {
        int i6 = this.f14542f;
        int i7 = 1;
        if (i6 != 1) {
            i7 = 2;
            if (i6 != 2 && i6 != 4) {
                if (i6 == 16) {
                    return 4;
                }
                if (i6 == 36) {
                    return 6;
                }
                throw new IllegalStateException("Cannot handle this number of data regions");
            }
        }
        return i7;
    }

    private int k() {
        int i6 = this.f14542f;
        if (i6 == 1 || i6 == 2) {
            return 1;
        }
        if (i6 == 4) {
            return 2;
        }
        if (i6 == 16) {
            return 4;
        }
        if (i6 == 36) {
            return 6;
        }
        throw new IllegalStateException("Cannot handle this number of data regions");
    }

    public static k l(int i6, l lVar, com.google.zxing.f fVar, com.google.zxing.f fVar2, boolean z5) {
        for (k kVar : f14536j) {
            if (!(lVar == l.FORCE_SQUARE && kVar.f14537a) && ((lVar != l.FORCE_RECTANGLE || kVar.f14537a) && i6 <= kVar.f14538b)) {
                return kVar;
            }
        }
        if (!z5) {
            return null;
        }
        throw new IllegalArgumentException("Can't find a symbol arrangement that matches the message. Data codewords: " + i6);
    }

    public final int a() {
        return this.f14538b;
    }

    public int b(int i6) {
        return this.f14543g;
    }

    public final int c() {
        return this.f14539c;
    }

    public final int d(int i6) {
        return this.f14544h;
    }

    public int f() {
        return this.f14538b / this.f14543g;
    }

    public final int g() {
        return k() * this.f14541e;
    }

    public final int h() {
        return e() * this.f14540d;
    }

    public final int i() {
        return g() + (k() << 1);
    }

    public final int j() {
        return h() + (e() << 1);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f14537a ? "Rectangular Symbol:" : "Square Symbol:");
        sb.append(" data region ");
        sb.append(this.f14540d);
        sb.append('x');
        sb.append(this.f14541e);
        sb.append(", symbol size ");
        sb.append(j());
        sb.append('x');
        sb.append(i());
        sb.append(", symbol data size ");
        sb.append(h());
        sb.append('x');
        sb.append(g());
        sb.append(", codewords ");
        sb.append(this.f14538b);
        sb.append('+');
        sb.append(this.f14539c);
        return sb.toString();
    }

    k(boolean z5, int i6, int i7, int i8, int i9, int i10, int i11, int i12) {
        this.f14537a = z5;
        this.f14538b = i6;
        this.f14539c = i7;
        this.f14540d = i8;
        this.f14541e = i9;
        this.f14542f = i10;
        this.f14543g = i11;
        this.f14544h = i12;
    }
}
