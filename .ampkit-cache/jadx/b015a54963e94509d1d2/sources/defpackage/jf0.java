package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class jf0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final si1 f23052a = new si1("JPEG", "jpeg");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final si1 f23053b = new si1("PNG", "png");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final si1 f23054c = new si1("GIF", "gif");
    public static final si1 d = new si1("BMP", "bmp");
    public static final si1 e = new si1("ICO", "ico");
    public static final si1 f = new si1("WEBP_SIMPLE", "webp");
    public static final si1 g = new si1("WEBP_LOSSLESS", "webp");
    public static final si1 h = new si1("WEBP_EXTENDED", "webp");
    public static final si1 i = new si1("WEBP_EXTENDED_WITH_ALPHA", "webp");
    public static final si1 j = new si1("WEBP_ANIMATED", "webp");
    public static final si1 k = new si1("HEIF", "heif");

    public static boolean a(si1 si1Var) {
        return si1Var == f || si1Var == g || si1Var == h || si1Var == i;
    }

    public static boolean b(si1 si1Var) {
        return a(si1Var) || si1Var == j;
    }
}
