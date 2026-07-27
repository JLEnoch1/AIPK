package io.sentry.cache;

import defpackage.ld3;
import defpackage.xf1;
import defpackage.xq1;
import io.sentry.SentryOptions;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public final class b implements xf1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final SentryOptions f22628a;

    public b(SentryOptions sentryOptions) {
        this.f22628a = sentryOptions;
    }

    public static <T> T a(SentryOptions sentryOptions, String str, Class<T> cls) {
        return (T) b(sentryOptions, str, cls, null);
    }

    public static <T, R> T b(SentryOptions sentryOptions, String str, Class<T> cls, xq1<R> xq1Var) {
        return (T) a.b(sentryOptions, ".options-cache", str, cls, xq1Var);
    }

    private <T> void c(T t, String str) {
        a.c(this.f22628a, t, ".options-cache", str);
    }

    private void delete(String str) {
        a.delete(this.f22628a, ".options-cache", str);
    }

    @Override // defpackage.xf1
    public void g(Map<String, String> map) {
        c(map, "tags.json");
    }

    @Override // defpackage.xf1
    public void h(String str) {
        if (str == null) {
            delete("dist.json");
        } else {
            c(str, "dist.json");
        }
    }

    @Override // defpackage.xf1
    public void i(ld3 ld3Var) {
        if (ld3Var == null) {
            delete("sdk-version.json");
        } else {
            c(ld3Var, "sdk-version.json");
        }
    }

    @Override // defpackage.xf1
    public void j(Double d) {
        if (d == null) {
            delete("replay-error-sample-rate.json");
        } else {
            c(d.toString(), "replay-error-sample-rate.json");
        }
    }

    @Override // defpackage.xf1
    public void k(String str) {
        if (str == null) {
            delete("environment.json");
        } else {
            c(str, "environment.json");
        }
    }

    @Override // defpackage.xf1
    public void l(String str) {
        if (str == null) {
            delete("proguard-uuid.json");
        } else {
            c(str, "proguard-uuid.json");
        }
    }

    @Override // defpackage.xf1
    public void m(String str) {
        if (str == null) {
            delete("release.json");
        } else {
            c(str, "release.json");
        }
    }
}
