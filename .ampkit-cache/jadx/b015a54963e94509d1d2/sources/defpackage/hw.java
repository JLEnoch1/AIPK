package defpackage;

import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes5.dex */
public final class hw {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final hw f22009a = new hw();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Charset f22010b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Charset f22011c;
    public static final Charset d;
    public static final Charset e;
    public static final Charset f;
    public static final Charset g;

    static {
        Charset charsetForName = Charset.forName("UTF-8");
        pn1.e(charsetForName, "forName(\"UTF-8\")");
        f22010b = charsetForName;
        Charset charsetForName2 = Charset.forName("UTF-16");
        pn1.e(charsetForName2, "forName(\"UTF-16\")");
        f22011c = charsetForName2;
        Charset charsetForName3 = Charset.forName("UTF-16BE");
        pn1.e(charsetForName3, "forName(\"UTF-16BE\")");
        d = charsetForName3;
        Charset charsetForName4 = Charset.forName("UTF-16LE");
        pn1.e(charsetForName4, "forName(\"UTF-16LE\")");
        e = charsetForName4;
        Charset charsetForName5 = Charset.forName("US-ASCII");
        pn1.e(charsetForName5, "forName(\"US-ASCII\")");
        f = charsetForName5;
        Charset charsetForName6 = Charset.forName("ISO-8859-1");
        pn1.e(charsetForName6, "forName(\"ISO-8859-1\")");
        g = charsetForName6;
    }

    private hw() {
    }
}
