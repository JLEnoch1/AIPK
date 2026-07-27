package io.sentry.android.replay.capture;

import android.graphics.Bitmap;
import defpackage.af1;
import defpackage.ce0;
import defpackage.e31;
import defpackage.gr0;
import defpackage.k34;
import defpackage.lf1;
import defpackage.mg3;
import defpackage.mw0;
import defpackage.pn1;
import defpackage.s31;
import defpackage.xc3;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import io.sentry.SentryReplayEvent;
import io.sentry.android.replay.ReplayCache;
import io.sentry.android.replay.capture.CaptureStrategy;
import io.sentry.android.replay.capture.SessionCaptureStrategy;
import io.sentry.o;
import java.io.File;
import java.util.Date;
import java.util.concurrent.ScheduledExecutorService;
import kotlin.text.StringsKt__StringsKt;

/* JADX INFO: loaded from: classes5.dex */
public final class SessionCaptureStrategy extends BaseCaptureStrategy {
    public static final a x = new a(null);
    private final SentryOptions u;
    private final lf1 v;
    private final af1 w;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(ce0 ce0Var) {
            this();
        }
    }

    public /* synthetic */ SessionCaptureStrategy(SentryOptions sentryOptions, lf1 lf1Var, af1 af1Var, ScheduledExecutorService scheduledExecutorService, e31 e31Var, int i, ce0 ce0Var) {
        this(sentryOptions, lf1Var, af1Var, scheduledExecutorService, (i & 16) != 0 ? null : e31Var);
    }

    private final void H(String str, final e31<? super CaptureStrategy.b, k34> e31Var) {
        long jA = this.w.a();
        final Date dateW = w();
        if (dateW == null) {
            return;
        }
        final int iE = e();
        final long time = jA - dateW.getTime();
        final mg3 mg3VarB = b();
        final int iC = r().c();
        final int iD = r().d();
        gr0.h(s(), this.u, "SessionCaptureStrategy." + str, new Runnable() { // from class: vh3
            @Override // java.lang.Runnable
            public final void run() {
                SessionCaptureStrategy.I(this.f27107a, time, dateW, mg3VarB, iE, iC, iD, e31Var);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void I(SessionCaptureStrategy sessionCaptureStrategy, long j, Date date, mg3 mg3Var, int i, int i2, int i3, e31 e31Var) {
        pn1.f(sessionCaptureStrategy, "this$0");
        pn1.f(date, "$currentSegmentTimestamp");
        pn1.f(mg3Var, "$replayId");
        pn1.f(e31Var, "$onSegmentCreated");
        e31Var.invoke(BaseCaptureStrategy.n(sessionCaptureStrategy, j, date, mg3Var, i, i2, i3, null, null, 0, 0, null, null, null, 8128, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void J(SessionCaptureStrategy sessionCaptureStrategy, s31 s31Var, long j, int i, int i2) {
        SessionCaptureStrategy sessionCaptureStrategy2;
        pn1.f(sessionCaptureStrategy, "this$0");
        pn1.f(s31Var, "$store");
        ReplayCache replayCacheO = sessionCaptureStrategy.o();
        if (replayCacheO != null) {
            s31Var.invoke(replayCacheO, Long.valueOf(j));
        }
        Date dateW = sessionCaptureStrategy.w();
        if (dateW == null) {
            sessionCaptureStrategy.u.getLogger().c(SentryLevel.DEBUG, "Segment timestamp is not set, not recording frame", new Object[0]);
            return;
        }
        if (sessionCaptureStrategy.x().get()) {
            sessionCaptureStrategy.u.getLogger().c(SentryLevel.DEBUG, "Not capturing segment, because the app is terminating, will be captured on next launch", new Object[0]);
            return;
        }
        long jA = sessionCaptureStrategy.w.a();
        if (jA - dateW.getTime() >= sessionCaptureStrategy.u.getSessionReplay().l()) {
            CaptureStrategy.b bVarN = BaseCaptureStrategy.n(sessionCaptureStrategy, sessionCaptureStrategy.u.getSessionReplay().l(), dateW, sessionCaptureStrategy.b(), sessionCaptureStrategy.e(), i, i2, null, null, 0, 0, null, null, null, 8128, null);
            if (bVarN instanceof CaptureStrategy.b.a) {
                CaptureStrategy.b.a aVar = (CaptureStrategy.b.a) bVarN;
                sessionCaptureStrategy2 = sessionCaptureStrategy;
                CaptureStrategy.b.a.b(aVar, sessionCaptureStrategy2.v, null, 2, null);
                sessionCaptureStrategy2.c(sessionCaptureStrategy.e() + 1);
                sessionCaptureStrategy2.i(aVar.c().g0());
            } else {
                sessionCaptureStrategy2 = sessionCaptureStrategy;
            }
        } else {
            sessionCaptureStrategy2 = sessionCaptureStrategy;
        }
        if (jA - sessionCaptureStrategy.t().get() >= sessionCaptureStrategy2.u.getSessionReplay().j()) {
            sessionCaptureStrategy2.u.getReplayController().stop();
            sessionCaptureStrategy2.u.getLogger().c(SentryLevel.INFO, "Session replay deadline exceeded (1h), stopping recording", new Object[0]);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void K(SessionCaptureStrategy sessionCaptureStrategy, o oVar) {
        pn1.f(sessionCaptureStrategy, "this$0");
        pn1.f(oVar, "it");
        oVar.f(sessionCaptureStrategy.b());
        String strM = oVar.m();
        sessionCaptureStrategy.B(strM != null ? StringsKt__StringsKt.v0(strM, '.', null, 2, null) : null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void L(o oVar) {
        pn1.f(oVar, "it");
        oVar.f(mg3.f24224b);
    }

    @Override // io.sentry.android.replay.capture.BaseCaptureStrategy, io.sentry.android.replay.capture.CaptureStrategy
    public void a(io.sentry.android.replay.a aVar) {
        pn1.f(aVar, "recorderConfig");
        H("onConfigurationChanged", new e31<CaptureStrategy.b, k34>() { // from class: io.sentry.android.replay.capture.SessionCaptureStrategy$onConfigurationChanged$1
            {
                super(1);
            }

            @Override // defpackage.e31
            public /* bridge */ /* synthetic */ k34 invoke(CaptureStrategy.b bVar) {
                invoke2(bVar);
                return k34.f23233a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(CaptureStrategy.b bVar) {
                pn1.f(bVar, "segment");
                if (bVar instanceof CaptureStrategy.b.a) {
                    CaptureStrategy.b.a aVar2 = (CaptureStrategy.b.a) bVar;
                    CaptureStrategy.b.a.b(aVar2, this.this$0.v, null, 2, null);
                    SessionCaptureStrategy sessionCaptureStrategy = this.this$0;
                    sessionCaptureStrategy.c(sessionCaptureStrategy.e() + 1);
                    this.this$0.i(aVar2.c().g0());
                }
            }
        });
        super.a(aVar);
    }

    @Override // io.sentry.android.replay.capture.CaptureStrategy
    public void d(boolean z, e31<? super Date, k34> e31Var) {
        pn1.f(e31Var, "onSegmentSent");
        this.u.getLogger().c(SentryLevel.DEBUG, "Replay is already running in 'session' mode, not capturing for event", new Object[0]);
        x().set(z);
    }

    @Override // io.sentry.android.replay.capture.BaseCaptureStrategy, io.sentry.android.replay.capture.CaptureStrategy
    public void f(io.sentry.android.replay.a aVar, int i, mg3 mg3Var, SentryReplayEvent.ReplayType replayType) {
        pn1.f(aVar, "recorderConfig");
        pn1.f(mg3Var, "replayId");
        super.f(aVar, i, mg3Var, replayType);
        lf1 lf1Var = this.v;
        if (lf1Var != null) {
            lf1Var.x(new xc3() { // from class: uh3
                @Override // defpackage.xc3
                public final void a(o oVar) {
                    SessionCaptureStrategy.K(this.f26796a, oVar);
                }
            });
        }
    }

    @Override // io.sentry.android.replay.capture.CaptureStrategy
    public void g(Bitmap bitmap, final s31<? super ReplayCache, ? super Long, k34> s31Var) {
        pn1.f(s31Var, "store");
        final long jA = this.w.a();
        final int iC = r().c();
        final int iD = r().d();
        gr0.h(s(), this.u, "SessionCaptureStrategy.add_frame", new Runnable() { // from class: wh3
            @Override // java.lang.Runnable
            public final void run() {
                SessionCaptureStrategy.J(this.f27418a, s31Var, jA, iC, iD);
            }
        });
    }

    @Override // io.sentry.android.replay.capture.CaptureStrategy
    public CaptureStrategy h() {
        return this;
    }

    @Override // io.sentry.android.replay.capture.BaseCaptureStrategy, io.sentry.android.replay.capture.CaptureStrategy
    public void pause() {
        H("pause", new e31<CaptureStrategy.b, k34>() { // from class: io.sentry.android.replay.capture.SessionCaptureStrategy.pause.1
            {
                super(1);
            }

            @Override // defpackage.e31
            public /* bridge */ /* synthetic */ k34 invoke(CaptureStrategy.b bVar) {
                invoke2(bVar);
                return k34.f23233a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(CaptureStrategy.b bVar) {
                pn1.f(bVar, "segment");
                if (bVar instanceof CaptureStrategy.b.a) {
                    CaptureStrategy.b.a.b((CaptureStrategy.b.a) bVar, SessionCaptureStrategy.this.v, null, 2, null);
                    SessionCaptureStrategy sessionCaptureStrategy = SessionCaptureStrategy.this;
                    sessionCaptureStrategy.c(sessionCaptureStrategy.e() + 1);
                }
            }
        });
        super.pause();
    }

    @Override // io.sentry.android.replay.capture.BaseCaptureStrategy, io.sentry.android.replay.capture.CaptureStrategy
    public void stop() {
        ReplayCache replayCacheO = o();
        final File fileH = replayCacheO != null ? replayCacheO.H() : null;
        H("stop", new e31<CaptureStrategy.b, k34>() { // from class: io.sentry.android.replay.capture.SessionCaptureStrategy.stop.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // defpackage.e31
            public /* bridge */ /* synthetic */ k34 invoke(CaptureStrategy.b bVar) {
                invoke2(bVar);
                return k34.f23233a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(CaptureStrategy.b bVar) {
                pn1.f(bVar, "segment");
                if (bVar instanceof CaptureStrategy.b.a) {
                    CaptureStrategy.b.a.b((CaptureStrategy.b.a) bVar, SessionCaptureStrategy.this.v, null, 2, null);
                }
                mw0.a(fileH);
            }
        });
        lf1 lf1Var = this.v;
        if (lf1Var != null) {
            lf1Var.x(new xc3() { // from class: xh3
                @Override // defpackage.xc3
                public final void a(o oVar) {
                    SessionCaptureStrategy.L(oVar);
                }
            });
        }
        super.stop();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SessionCaptureStrategy(SentryOptions sentryOptions, lf1 lf1Var, af1 af1Var, ScheduledExecutorService scheduledExecutorService, e31<? super mg3, ReplayCache> e31Var) {
        super(sentryOptions, lf1Var, af1Var, scheduledExecutorService, e31Var);
        pn1.f(sentryOptions, "options");
        pn1.f(af1Var, "dateProvider");
        pn1.f(scheduledExecutorService, "executor");
        this.u = sentryOptions;
        this.v = lf1Var;
        this.w = af1Var;
    }
}
