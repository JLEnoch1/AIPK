package defpackage;

import io.sentry.SentryLevel;
import java.util.Date;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class jl2 {
    public static Date a(String str, mf1 mf1Var) {
        if (str == null) {
            return null;
        }
        try {
            try {
                return b90.e(str);
            } catch (Exception e) {
                mf1Var.b(SentryLevel.ERROR, "Error when deserializing millis timestamp format.", e);
                return null;
            }
        } catch (Exception unused) {
            return b90.f(str);
        }
    }
}
