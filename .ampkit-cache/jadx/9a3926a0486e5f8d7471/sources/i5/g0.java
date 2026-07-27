package i5;

import java.io.File;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes.dex */
public abstract class g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f11244a = File.separator;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Charset f11245b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Charset f11246c;

    static {
        Charset charsetForName = Charset.forName("UTF-8");
        f11245b = charsetForName;
        f11246c = charsetForName;
    }
}
