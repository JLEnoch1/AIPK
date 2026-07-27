package defpackage;

import io.sentry.SentryLevel;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

/* JADX INFO: loaded from: classes5.dex */
final class vw0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f27239a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final mf1 f27240b;

    public vw0(String str, mf1 mf1Var) {
        this.f27239a = str;
        this.f27240b = mf1Var;
    }

    public Properties a() {
        try {
            File file = new File(this.f27239a);
            if (!file.isFile() || !file.canRead()) {
                return null;
            }
            BufferedInputStream bufferedInputStream = new BufferedInputStream(new FileInputStream(file));
            try {
                Properties properties = new Properties();
                properties.load(bufferedInputStream);
                bufferedInputStream.close();
                return properties;
            } finally {
            }
        } catch (IOException e) {
            this.f27240b.a(SentryLevel.ERROR, e, "Failed to load Sentry configuration from file: %s", this.f27239a);
            return null;
        }
    }
}
