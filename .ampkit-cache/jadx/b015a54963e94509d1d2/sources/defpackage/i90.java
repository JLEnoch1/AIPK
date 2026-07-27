package defpackage;

import com.xiaomi.mipush.sdk.Constants;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import java.util.Iterator;
import java.util.List;
import java.util.Properties;

/* JADX INFO: loaded from: classes5.dex */
public final class i90 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static String f22132a = "sentry-debug-meta.properties";

    private static void a(SentryOptions sentryOptions, List<Properties> list) {
        if (sentryOptions.getBundleIds().isEmpty()) {
            Iterator<Properties> it = list.iterator();
            while (it.hasNext()) {
                String property = it.next().getProperty("io.sentry.bundle-ids");
                sentryOptions.getLogger().c(SentryLevel.DEBUG, "Bundle IDs found: %s", property);
                if (property != null) {
                    for (String str : property.split(Constants.ACCEPT_TIME_SEPARATOR_SP, -1)) {
                        sentryOptions.addBundleId(str);
                    }
                }
            }
        }
    }

    private static void b(SentryOptions sentryOptions, List<Properties> list) {
        if (sentryOptions.getProguardUuid() == null) {
            Iterator<Properties> it = list.iterator();
            while (it.hasNext()) {
                String strD = d(it.next());
                if (strD != null) {
                    sentryOptions.getLogger().c(SentryLevel.DEBUG, "Proguard UUID found: %s", strD);
                    sentryOptions.setProguardUuid(strD);
                    return;
                }
            }
        }
    }

    public static void c(SentryOptions sentryOptions, List<Properties> list) {
        if (list != null) {
            a(sentryOptions, list);
            b(sentryOptions, list);
        }
    }

    public static String d(Properties properties) {
        return properties.getProperty("io.sentry.ProguardUuids");
    }
}
