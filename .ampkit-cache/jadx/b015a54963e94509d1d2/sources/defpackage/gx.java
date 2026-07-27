package defpackage;

import io.sentry.SentryLevel;
import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

/* JADX INFO: loaded from: classes5.dex */
final class gx {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f21673a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ClassLoader f21674b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final mf1 f21675c;

    public gx(String str, ClassLoader classLoader, mf1 mf1Var) {
        this.f21673a = str;
        this.f21674b = dx.a(classLoader);
        this.f21675c = mf1Var;
    }

    public Properties a() {
        try {
            InputStream resourceAsStream = this.f21674b.getResourceAsStream(this.f21673a);
            if (resourceAsStream == null) {
                if (resourceAsStream != null) {
                    resourceAsStream.close();
                }
                return null;
            }
            try {
                BufferedInputStream bufferedInputStream = new BufferedInputStream(resourceAsStream);
                try {
                    Properties properties = new Properties();
                    properties.load(bufferedInputStream);
                    bufferedInputStream.close();
                    resourceAsStream.close();
                    return properties;
                } finally {
                }
            } finally {
            }
        } catch (IOException e) {
            this.f21675c.a(SentryLevel.ERROR, e, "Failed to load Sentry configuration from classpath resource: %s", this.f21673a);
            return null;
        }
    }

    public gx(mf1 mf1Var) {
        this("sentry.properties", gx.class.getClassLoader(), mf1Var);
    }
}
