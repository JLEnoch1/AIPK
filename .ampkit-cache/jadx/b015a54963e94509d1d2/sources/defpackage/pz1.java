package defpackage;

import io.sentry.SentryLevel;
import org.jetbrains.annotations.ApiStatus;

/* JADX INFO: loaded from: classes5.dex */
@ApiStatus.Internal
public final class pz1 {
    public static void a(Class<?> cls, Object obj, mf1 mf1Var) {
        SentryLevel sentryLevel = SentryLevel.DEBUG;
        Object[] objArr = new Object[2];
        objArr[0] = obj != null ? obj.getClass().getCanonicalName() : "Hint";
        objArr[1] = cls.getCanonicalName();
        mf1Var.c(sentryLevel, "%s is not %s", objArr);
    }
}
