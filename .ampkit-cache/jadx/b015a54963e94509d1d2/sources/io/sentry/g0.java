package io.sentry;

import defpackage.mf1;
import defpackage.ne3;
import defpackage.pe3;
import java.io.File;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class g0 {
    public static boolean a(pe3 pe3Var, String str, mf1 mf1Var) {
        if (str != null && !str.isEmpty()) {
            return true;
        }
        mf1Var.c(SentryLevel.INFO, "No cached dir path is defined in options.", new Object[0]);
        return false;
    }

    public static ne3 b(pe3 pe3Var, final f fVar, final String str, final mf1 mf1Var) {
        final File file = new File(str);
        return new ne3() { // from class: io.sentry.f0
            @Override // defpackage.ne3
            public final void send() {
                g0.c(mf1Var, str, fVar, file);
            }
        };
    }

    public static /* synthetic */ void c(mf1 mf1Var, String str, f fVar, File file) {
        SentryLevel sentryLevel = SentryLevel.DEBUG;
        mf1Var.c(sentryLevel, "Started processing cached files from %s", str);
        fVar.e(file);
        mf1Var.c(sentryLevel, "Finished processing cached files from %s", str);
    }
}
