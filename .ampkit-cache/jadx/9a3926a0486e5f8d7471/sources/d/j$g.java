package d;

import b.j;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
abstract class j$g implements j$l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final j$d f9291a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final j$e f9292b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final j$f f9293c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int[] f9294d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final /* synthetic */ j$g[] f9295e;

    /* JADX INFO: Fake field, exist only in values array */
    j$g EF0;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [d.j$d] */
    /* JADX WARN: Type inference failed for: r2v0, types: [d.j$e] */
    /* JADX WARN: Type inference failed for: r3v0, types: [d.j$f] */
    static {
        j$g j_g = new j$g() { // from class: d.j$c
            @Override // d.j$l
            public final long a(j$k j_k) {
                if (!c(j_k)) {
                    throw new j$p("Unsupported field: DayOfQuarter");
                }
                int iE = j_k.e(j$a.DAY_OF_YEAR);
                int iE2 = j_k.e(j$a.MONTH_OF_YEAR);
                long jA = j_k.a(j$a.YEAR);
                int[] iArr = j$g.f9294d;
                int i6 = (iE2 - 1) / 3;
                j.e.f2970a.getClass();
                return iE - iArr[i6 + (j.e.a(jA) ? 4 : 0)];
            }

            @Override // d.j$l
            public final j$q b() {
                return j$q.j(90L, 92L);
            }

            @Override // d.j$l
            public final boolean c(j$k j_k) {
                return j_k.d(j$a.DAY_OF_YEAR) && j_k.d(j$a.MONTH_OF_YEAR) && j_k.d(j$a.YEAR) && j$g.g(j_k);
            }

            @Override // d.j$g, d.j$l
            public final j$q f(j$k j_k) {
                if (!c(j_k)) {
                    throw new j$p("Unsupported field: DayOfQuarter");
                }
                long jA = j_k.a(j$g.f9291a);
                if (jA != 1) {
                    return jA == 2 ? j$q.i(1L, 91L) : (jA == 3 || jA == 4) ? j$q.i(1L, 92L) : b();
                }
                long jA2 = j_k.a(j$a.YEAR);
                j.e.f2970a.getClass();
                return j.e.a(jA2) ? j$q.i(1L, 91L) : j$q.i(1L, 90L);
            }

            @Override // java.lang.Enum
            public final String toString() {
                return "DayOfQuarter";
            }
        };
        ?? r12 = new j$g() { // from class: d.j$d
            @Override // d.j$l
            public final long a(j$k j_k) {
                if (c(j_k)) {
                    return (j_k.a(j$a.MONTH_OF_YEAR) + 2) / 3;
                }
                throw new j$p("Unsupported field: QuarterOfYear");
            }

            @Override // d.j$l
            public final j$q b() {
                return j$q.i(1L, 4L);
            }

            @Override // d.j$l
            public final boolean c(j$k j_k) {
                return j_k.d(j$a.MONTH_OF_YEAR) && j$g.g(j_k);
            }

            @Override // java.lang.Enum
            public final String toString() {
                return "QuarterOfYear";
            }
        };
        f9291a = r12;
        ?? r22 = new j$g() { // from class: d.j$e
            @Override // d.j$l
            public final long a(j$k j_k) {
                if (c(j_k)) {
                    return j$g.j(a.j$d.h(j_k));
                }
                throw new j$p("Unsupported field: WeekOfWeekBasedYear");
            }

            @Override // d.j$l
            public final j$q b() {
                return j$q.j(52L, 53L);
            }

            @Override // d.j$l
            public final boolean c(j$k j_k) {
                return j_k.d(j$a.EPOCH_DAY) && j$g.g(j_k);
            }

            @Override // d.j$g, d.j$l
            public final j$q f(j$k j_k) {
                if (c(j_k)) {
                    return j$g.m(a.j$d.h(j_k));
                }
                throw new j$p("Unsupported field: WeekOfWeekBasedYear");
            }

            @Override // java.lang.Enum
            public final String toString() {
                return "WeekOfWeekBasedYear";
            }
        };
        f9292b = r22;
        ?? r32 = new j$g() { // from class: d.j$f
            @Override // d.j$l
            public final long a(j$k j_k) {
                if (c(j_k)) {
                    return j$g.l(a.j$d.h(j_k));
                }
                throw new j$p("Unsupported field: WeekBasedYear");
            }

            @Override // d.j$l
            public final j$q b() {
                return j$a.YEAR.b();
            }

            @Override // d.j$l
            public final boolean c(j$k j_k) {
                return j_k.d(j$a.EPOCH_DAY) && j$g.g(j_k);
            }

            @Override // java.lang.Enum
            public final String toString() {
                return "WeekBasedYear";
            }
        };
        f9293c = r32;
        f9295e = new j$g[]{j_g, r12, r22, r32};
        f9294d = new int[]{0, 90, 181, 273, 0, 91, 182, 274};
    }

    j$g(String str, int i6) {
    }

    static boolean g(j$k j_k) {
        if (j_k == null) {
            throw new NullPointerException("temporal");
        }
        Object obj = (j.d) j_k.c(j$j.f9303b);
        if (obj == null) {
            obj = j.e.f2970a;
        }
        return ((j.a) obj).equals(j.e.f2970a);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x004c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    static int j(a.j$d j_d) {
        int iOrdinal = j_d.j().ordinal();
        int i6 = 1;
        int iK = j_d.k() - 1;
        int i7 = (3 - iOrdinal) + iK;
        int i8 = (i7 - ((i7 / 7) * 7)) - 3;
        if (i8 < -3) {
            i8 += 7;
        }
        if (iK < i8) {
            return (int) m(j_d.r().p(-1L)).d();
        }
        int i9 = ((iK - i8) / 7) + 1;
        if (i9 != 53) {
            i6 = i9;
        } else {
            if (i8 == -3 || (i8 == -2 && j_d.m())) {
            }
        }
        return i6;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int l(a.j$d j_d) {
        int iL = j_d.l();
        int iK = j_d.k();
        if (iK <= 3) {
            return iK - j_d.j().ordinal() < -2 ? iL - 1 : iL;
        }
        if (iK >= 363) {
            return ((iK - 363) - (j_d.m() ? 1 : 0)) - j_d.j().ordinal() >= 0 ? iL + 1 : iL;
        }
        return iL;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static j$q m(a.j$d j_d) {
        a.j$d j_dN = a.j$d.n(l(j_d), 1, 1);
        return j$q.i(1L, (j_dN.j() == a.j$c.THURSDAY || (j_dN.j() == a.j$c.WEDNESDAY && j_dN.m())) ? 53 : 52);
    }

    public static j$g valueOf(String str) {
        return (j$g) Enum.valueOf(j$g.class, str);
    }

    public static j$g[] values() {
        return (j$g[]) f9295e.clone();
    }

    @Override // d.j$l
    public final boolean d() {
        return false;
    }

    @Override // d.j$l
    public final boolean e() {
        return true;
    }

    public j$q f(j$k j_k) {
        return b();
    }
}
