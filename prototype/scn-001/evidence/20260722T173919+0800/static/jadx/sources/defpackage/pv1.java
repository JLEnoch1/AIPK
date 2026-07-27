package defpackage;

import io.sentry.SentryLevel;
import io.sentry.SentryOptions;

/* JADX INFO: loaded from: classes5.dex */
public final class pv1 {
    public boolean a(String str, mf1 mf1Var) {
        return c(str, mf1Var) != null;
    }

    public boolean b(String str, SentryOptions sentryOptions) {
        return a(str, sentryOptions != null ? sentryOptions.getLogger() : null);
    }

    public Class<?> c(String str, mf1 mf1Var) {
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException e) {
            if (mf1Var == null) {
                return null;
            }
            mf1Var.b(SentryLevel.DEBUG, "Class not available:" + str, e);
            return null;
        } catch (UnsatisfiedLinkError e2) {
            if (mf1Var == null) {
                return null;
            }
            mf1Var.b(SentryLevel.ERROR, "Failed to load (UnsatisfiedLinkError) " + str, e2);
            return null;
        } catch (Throwable th) {
            if (mf1Var == null) {
                return null;
            }
            mf1Var.b(SentryLevel.ERROR, "Failed to initialize " + str, th);
            return null;
        }
    }
}
