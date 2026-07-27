package defpackage;

/* JADX INFO: loaded from: classes5.dex */
public class lr2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Class f24000a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Class f24001b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Class f24002c;
    public static final Class d;
    public static final Class e;
    public static final Class f;
    public static final Class g;
    public static final Class h;
    public static final Class i;
    static /* synthetic */ Class j;
    static /* synthetic */ Class k;
    static /* synthetic */ Class l;
    static /* synthetic */ Class m;
    static /* synthetic */ Class n;
    static /* synthetic */ Class o;
    static /* synthetic */ Class p;
    static /* synthetic */ Class q;
    static /* synthetic */ Class r;

    static {
        Class clsA = j;
        if (clsA == null) {
            clsA = a("java.lang.String");
            j = clsA;
        }
        f24000a = clsA;
        Class clsA2 = k;
        if (clsA2 == null) {
            clsA2 = a("java.lang.Object");
            k = clsA2;
        }
        f24001b = clsA2;
        Class clsA3 = l;
        if (clsA3 == null) {
            clsA3 = a("java.lang.Number");
            l = clsA3;
        }
        f24002c = clsA3;
        Class clsA4 = m;
        if (clsA4 == null) {
            clsA4 = a("java.util.Date");
            m = clsA4;
        }
        d = clsA4;
        Class clsA5 = n;
        if (clsA5 == null) {
            clsA5 = a("java.lang.Class");
            n = clsA5;
        }
        e = clsA5;
        Class clsA6 = o;
        if (clsA6 == null) {
            clsA6 = a("java.io.FileInputStream");
            o = clsA6;
        }
        f = clsA6;
        Class clsA7 = p;
        if (clsA7 == null) {
            clsA7 = a("java.io.File");
            p = clsA7;
        }
        g = clsA7;
        Class clsA8 = q;
        if (clsA8 == null) {
            clsA8 = a("[Ljava.io.File;");
            q = clsA8;
        }
        h = clsA8;
        Class clsA9 = r;
        if (clsA9 == null) {
            clsA9 = a("java.net.URL");
            r = clsA9;
        }
        i = clsA9;
    }

    static /* synthetic */ Class a(String str) throws Throwable {
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException e2) {
            throw new NoClassDefFoundError().initCause(e2);
        }
    }
}
