package defpackage;

import io.sentry.SentryLevel;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.List;
import java.util.Properties;
import org.jetbrains.annotations.ApiStatus;

/* JADX INFO: loaded from: classes5.dex */
@ApiStatus.Internal
public final class y73 implements df1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final mf1 f28320a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ClassLoader f28321b;

    public y73(mf1 mf1Var) {
        this(mf1Var, y73.class.getClassLoader());
    }

    @Override // defpackage.df1
    public List<Properties> a() {
        ArrayList arrayList = new ArrayList();
        try {
            Enumeration<URL> resources = this.f28321b.getResources(i90.f22132a);
            while (resources.hasMoreElements()) {
                URL urlNextElement = resources.nextElement();
                try {
                    InputStream inputStreamOpenStream = urlNextElement.openStream();
                    try {
                        Properties properties = new Properties();
                        properties.load(inputStreamOpenStream);
                        arrayList.add(properties);
                        this.f28320a.c(SentryLevel.INFO, "Debug Meta Data Properties loaded from %s", urlNextElement);
                        if (inputStreamOpenStream != null) {
                            inputStreamOpenStream.close();
                        }
                    } catch (Throwable th) {
                        if (inputStreamOpenStream != null) {
                            try {
                                inputStreamOpenStream.close();
                            } catch (Throwable th2) {
                                th.addSuppressed(th2);
                            }
                        }
                        throw th;
                    }
                } catch (RuntimeException e) {
                    this.f28320a.a(SentryLevel.ERROR, e, "%s file is malformed.", urlNextElement);
                }
            }
        } catch (IOException e2) {
            this.f28320a.a(SentryLevel.ERROR, e2, "Failed to load %s", i90.f22132a);
        }
        if (!arrayList.isEmpty()) {
            return arrayList;
        }
        this.f28320a.c(SentryLevel.INFO, "No %s file was found.", i90.f22132a);
        return null;
    }

    y73(mf1 mf1Var, ClassLoader classLoader) {
        this.f28320a = mf1Var;
        this.f28321b = dx.a(classLoader);
    }
}
