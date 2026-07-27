package defpackage;

import com.netease.nimlib.sdk.ResponseCode;

/* JADX INFO: loaded from: classes5.dex */
public final class b34 implements Comparable<b34> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f2001b = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final short f2002a;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(ce0 ce0Var) {
            this();
        }
    }

    private /* synthetic */ b34(short s) {
        this.f2002a = s;
    }

    public static final /* synthetic */ b34 a(short s) {
        return new b34(s);
    }

    public static short c(short s) {
        return s;
    }

    public static boolean d(short s, Object obj) {
        return (obj instanceof b34) && s == ((b34) obj).g();
    }

    public static int e(short s) {
        return s;
    }

    public static String f(short s) {
        return String.valueOf(s & ResponseCode.RES_UNKNOWN);
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(b34 b34Var) {
        return pn1.h(g() & ResponseCode.RES_UNKNOWN, b34Var.g() & ResponseCode.RES_UNKNOWN);
    }

    public boolean equals(Object obj) {
        return d(this.f2002a, obj);
    }

    public final /* synthetic */ short g() {
        return this.f2002a;
    }

    public int hashCode() {
        return e(this.f2002a);
    }

    public String toString() {
        return f(this.f2002a);
    }
}
