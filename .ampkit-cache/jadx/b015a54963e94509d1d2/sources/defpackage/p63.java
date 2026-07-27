package defpackage;

import java.net.MalformedURLException;
import java.net.URI;
import java.net.URL;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public final class p63 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final URL f25134a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map<String, String> f25135b;

    public p63(String str, Map<String, String> map) {
        tl2.c(str, "url is required");
        tl2.c(map, "headers is required");
        try {
            this.f25134a = URI.create(str).toURL();
            this.f25135b = map;
        } catch (MalformedURLException e) {
            throw new IllegalArgumentException("Failed to compose the Sentry's server URL.", e);
        }
    }

    public Map<String, String> a() {
        return this.f25135b;
    }

    public URL b() {
        return this.f25134a;
    }
}
