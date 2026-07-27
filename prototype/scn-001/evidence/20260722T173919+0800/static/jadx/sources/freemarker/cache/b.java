package freemarker.cache;

import java.io.IOException;
import java.util.Locale;

/* JADX INFO: loaded from: classes5.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f20904a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Locale f20905b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object f20906c;

    b(String str, Locale locale, Object obj) {
        this.f20904a = str;
        this.f20905b = locale;
        this.f20906c = obj;
    }

    public c a() {
        return c.a();
    }

    public Locale b() {
        return this.f20905b;
    }

    public String c() {
        return this.f20904a;
    }

    public abstract c d(String str, Locale locale) throws IOException;
}
