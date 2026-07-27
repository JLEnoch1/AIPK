package g;

import j$.util.Map;
import java.util.EnumMap;
import java.util.Map;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'f' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:451)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:395)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:324)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:262)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:151)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:100)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes2.dex */
final class j$P2 {
    private static final /* synthetic */ j$P2[] A;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final j$P2 f10252f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final j$P2 f10253g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final j$P2 f10254h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final j$P2 f10255i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final j$P2 f10256j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    static final int f10257k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    static final int f10258l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    static final int f10259m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final int f10260n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final int f10261o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final int f10262p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    static final int f10263q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    static final int f10264r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    static final int f10265s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    static final int f10266t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    static final int f10267u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    static final int f10268v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    static final int f10269w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    static final int f10270x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    static final int f10271y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    static final int f10272z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f10273a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f10274b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f10275c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f10276d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f10277e;

    static {
        j$O2 j_o2 = j$O2.SPLITERATOR;
        j$N2 j_n2F = f(j_o2);
        j$O2 j_o22 = j$O2.STREAM;
        j_n2F.a(j_o22);
        j$O2 j_o23 = j$O2.OP;
        j_n2F.f10234a.put(j_o23, 3);
        j$P2 j_p2 = new j$P2("DISTINCT", 0, 0, j_n2F);
        f10252f = j_p2;
        j$N2 j_n2F2 = f(j_o2);
        j_n2F2.a(j_o22);
        j_n2F2.f10234a.put(j_o23, 3);
        j$P2 j_p22 = new j$P2("SORTED", 1, 1, j_n2F2);
        f10253g = j_p22;
        j$N2 j_n2F3 = f(j_o2);
        j_n2F3.a(j_o22);
        Map map = j_n2F3.f10234a;
        map.put(j_o23, 3);
        j$O2 j_o24 = j$O2.TERMINAL_OP;
        map.put(j_o24, 2);
        j$O2 j_o25 = j$O2.UPSTREAM_TERMINAL_OP;
        map.put(j_o25, 2);
        j$P2 j_p23 = new j$P2("ORDERED", 2, 2, j_n2F3);
        f10254h = j_p23;
        j$N2 j_n2F4 = f(j_o2);
        j_n2F4.a(j_o22);
        j_n2F4.f10234a.put(j_o23, 2);
        j$P2 j_p24 = new j$P2("SIZED", 3, 3, j_n2F4);
        f10255i = j_p24;
        j$N2 j_n2F5 = f(j_o23);
        j_n2F5.a(j_o24);
        j$P2 j_p25 = new j$P2("SHORT_CIRCUIT", 4, 12, j_n2F5);
        f10256j = j_p25;
        A = new j$P2[]{j_p2, j_p22, j_p23, j_p24, j_p25};
        f10257k = b(j_o2);
        f10258l = b(j_o22);
        f10259m = b(j_o23);
        b(j_o24);
        b(j_o25);
        int i6 = 0;
        for (j$P2 j_p26 : values()) {
            i6 |= j_p26.f10277e;
        }
        f10260n = i6;
        int i7 = f10258l;
        f10261o = i7;
        int i8 = i7 << 1;
        f10262p = i8;
        f10263q = i7 | i8;
        j$P2 j_p27 = f10252f;
        f10264r = j_p27.f10275c;
        f10265s = j_p27.f10276d;
        j$P2 j_p28 = f10253g;
        f10266t = j_p28.f10275c;
        f10267u = j_p28.f10276d;
        j$P2 j_p29 = f10254h;
        f10268v = j_p29.f10275c;
        f10269w = j_p29.f10276d;
        j$P2 j_p210 = f10255i;
        f10270x = j_p210.f10275c;
        f10271y = j_p210.f10276d;
        f10272z = f10256j.f10275c;
    }

    private j$P2(String str, int i6, int i7, j$N2 j_n2) {
        j$O2[] j_o2ArrValues = j$O2.values();
        int length = j_o2ArrValues.length;
        int i8 = 0;
        while (true) {
            Map map = j_n2.f10234a;
            if (i8 >= length) {
                this.f10273a = map;
                int i9 = i7 * 2;
                this.f10274b = i9;
                this.f10275c = 1 << i9;
                this.f10276d = 2 << i9;
                this.f10277e = 3 << i9;
                return;
            }
            j$O2 j_o2 = j_o2ArrValues[i8];
            if (map instanceof j$.util.Map) {
                ((j$.util.Map) map).putIfAbsent(j_o2, 0);
            } else {
                Map.CC.$default$putIfAbsent(map, j_o2, 0);
            }
            i8++;
        }
    }

    static int a(int i6, int i7) {
        return i6 | (i7 & (i6 == 0 ? f10260n : ~(((f10261o & i6) << 1) | i6 | ((f10262p & i6) >> 1))));
    }

    private static int b(j$O2 j_o2) {
        int iIntValue = 0;
        for (j$P2 j_p2 : values()) {
            iIntValue |= ((Integer) j_p2.f10273a.get(j_o2)).intValue() << j_p2.f10274b;
        }
        return iIntValue;
    }

    static int c(e.j$J j_j) {
        int iCharacteristics = j_j.characteristics();
        int i6 = iCharacteristics & 4;
        int i7 = f10257k;
        return (i6 == 0 || j_j.getComparator() == null) ? iCharacteristics & i7 : iCharacteristics & i7 & (-5);
    }

    private static j$N2 f(j$O2 j_o2) {
        j$N2 j_n2 = new j$N2(new EnumMap(j$O2.class));
        j_n2.a(j_o2);
        return j_n2;
    }

    static int g(int i6) {
        return i6 & ((~i6) >> 1) & f10261o;
    }

    public static j$P2 valueOf(String str) {
        return (j$P2) Enum.valueOf(j$P2.class, str);
    }

    public static j$P2[] values() {
        return (j$P2[]) A.clone();
    }

    final boolean d(int i6) {
        return (i6 & this.f10277e) == this.f10275c;
    }

    final boolean e(int i6) {
        int i7 = this.f10277e;
        return (i6 & i7) == i7;
    }
}
