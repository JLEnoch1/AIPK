package io.sentry.flutter;

import androidx.core.app.NotificationCompat;
import defpackage.jd1;
import defpackage.ld3;
import defpackage.pn1;
import io.sentry.SentryOptions;
import io.sentry.g1;
import xyz.adscope.amps.common.AMPSConstants;

/* JADX INFO: loaded from: classes5.dex */
final class BeforeSendCallbackImpl implements SentryOptions.d {
    private final void setEventEnvironmentTag(g1 g1Var, String str, String str2) {
        g1Var.d0("event.origin", str);
        g1Var.d0("event.environment", str2);
    }

    static /* synthetic */ void setEventEnvironmentTag$default(BeforeSendCallbackImpl beforeSendCallbackImpl, g1 g1Var, String str, String str2, int i, Object obj) {
        if ((i & 2) != 0) {
            str = "android";
        }
        beforeSendCallbackImpl.setEventEnvironmentTag(g1Var, str, str2);
    }

    @Override // io.sentry.SentryOptions.d
    public g1 execute(g1 g1Var, jd1 jd1Var) {
        pn1.f(g1Var, NotificationCompat.CATEGORY_EVENT);
        pn1.f(jd1Var, "hint");
        ld3 ld3VarL = g1Var.L();
        if (ld3VarL != null) {
            String strF = ld3VarL.f();
            int iHashCode = strF.hashCode();
            if (iHashCode != -1079289216) {
                if (iHashCode != 214992565) {
                    if (iHashCode == 1378491996 && strF.equals(SentryFlutter.FLUTTER_SDK)) {
                        setEventEnvironmentTag(g1Var, "flutter", "dart");
                    }
                } else if (strF.equals(SentryFlutter.NATIVE_SDK)) {
                    setEventEnvironmentTag$default(this, g1Var, null, AMPSConstants.AdType.AD_TYPE_NATIVE, 2, null);
                }
            } else if (strF.equals(SentryFlutter.ANDROID_SDK)) {
                setEventEnvironmentTag$default(this, g1Var, null, "java", 2, null);
            }
        }
        return g1Var;
    }
}
