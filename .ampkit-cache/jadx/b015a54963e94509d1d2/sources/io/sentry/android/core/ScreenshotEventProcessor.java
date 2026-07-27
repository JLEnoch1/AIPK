package io.sentry.android.core;

import android.app.Activity;
import defpackage.e90;
import defpackage.hm1;
import defpackage.iq;
import defpackage.jd1;
import defpackage.kd3;
import defpackage.lh3;
import defpackage.m60;
import defpackage.od1;
import defpackage.tl2;
import defpackage.xp0;
import defpackage.yp0;
import defpackage.z7;
import io.sentry.SentryLevel;
import io.sentry.SentryReplayEvent;
import io.sentry.g1;
import org.jetbrains.annotations.ApiStatus;

/* JADX INFO: loaded from: classes5.dex */
@ApiStatus.Internal
public final class ScreenshotEventProcessor implements yp0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final SentryAndroidOptions f22422a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final iq f22423b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final e90 f22424c = new e90(z7.b(), 2000, 3);

    public ScreenshotEventProcessor(SentryAndroidOptions sentryAndroidOptions, iq iqVar) {
        this.f22422a = (SentryAndroidOptions) tl2.c(sentryAndroidOptions, "SentryAndroidOptions is required");
        this.f22423b = (iq) tl2.c(iqVar, "BuildInfoProvider is required");
        if (sentryAndroidOptions.isAttachScreenshot()) {
            hm1.a("Screenshot");
        }
    }

    @Override // defpackage.yp0
    public g1 b(g1 g1Var, jd1 jd1Var) {
        byte[] bArrF;
        if (!g1Var.y0()) {
            return g1Var;
        }
        if (!this.f22422a.isAttachScreenshot()) {
            this.f22422a.getLogger().c(SentryLevel.DEBUG, "attachScreenshot is disabled.", new Object[0]);
            return g1Var;
        }
        Activity activity = m60.b().getActivity();
        if (activity != null && !od1.i(jd1Var)) {
            boolean zA = this.f22424c.a();
            this.f22422a.getBeforeScreenshotCaptureCallback();
            if (zA || (bArrF = kd3.f(activity, this.f22422a.getMainThreadChecker(), this.f22422a.getLogger(), this.f22423b)) == null) {
                return g1Var;
            }
            jd1Var.m(io.sentry.a.a(bArrF));
            jd1Var.k("android:activity", activity);
        }
        return g1Var;
    }

    @Override // defpackage.yp0
    public lh3 d(lh3 lh3Var, jd1 jd1Var) {
        return lh3Var;
    }

    @Override // defpackage.yp0
    public /* synthetic */ SentryReplayEvent g(SentryReplayEvent sentryReplayEvent, jd1 jd1Var) {
        return xp0.b(this, sentryReplayEvent, jd1Var);
    }
}
