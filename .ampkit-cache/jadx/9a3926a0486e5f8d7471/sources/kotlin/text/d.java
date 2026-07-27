package kotlin.text;

import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d f11532a = new d();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Charset f11533b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Charset f11534c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Charset f11535d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Charset f11536e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Charset f11537f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Charset f11538g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static Charset f11539h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static Charset f11540i;

    static {
        Charset charsetForName = Charset.forName("UTF-8");
        kotlin.jvm.internal.l.c(charsetForName, "forName(\"UTF-8\")");
        f11533b = charsetForName;
        Charset charsetForName2 = Charset.forName("UTF-16");
        kotlin.jvm.internal.l.c(charsetForName2, "forName(\"UTF-16\")");
        f11534c = charsetForName2;
        Charset charsetForName3 = Charset.forName("UTF-16BE");
        kotlin.jvm.internal.l.c(charsetForName3, "forName(\"UTF-16BE\")");
        f11535d = charsetForName3;
        Charset charsetForName4 = Charset.forName("UTF-16LE");
        kotlin.jvm.internal.l.c(charsetForName4, "forName(\"UTF-16LE\")");
        f11536e = charsetForName4;
        Charset charsetForName5 = Charset.forName("US-ASCII");
        kotlin.jvm.internal.l.c(charsetForName5, "forName(\"US-ASCII\")");
        f11537f = charsetForName5;
        Charset charsetForName6 = Charset.forName("ISO-8859-1");
        kotlin.jvm.internal.l.c(charsetForName6, "forName(\"ISO-8859-1\")");
        f11538g = charsetForName6;
    }

    private d() {
    }

    public final Charset a() {
        Charset charset = f11540i;
        if (charset != null) {
            return charset;
        }
        Charset charsetForName = Charset.forName("UTF-32BE");
        kotlin.jvm.internal.l.c(charsetForName, "forName(\"UTF-32BE\")");
        f11540i = charsetForName;
        return charsetForName;
    }

    public final Charset b() {
        Charset charset = f11539h;
        if (charset != null) {
            return charset;
        }
        Charset charsetForName = Charset.forName("UTF-32LE");
        kotlin.jvm.internal.l.c(charsetForName, "forName(\"UTF-32LE\")");
        f11539h = charsetForName;
        return charsetForName;
    }
}
