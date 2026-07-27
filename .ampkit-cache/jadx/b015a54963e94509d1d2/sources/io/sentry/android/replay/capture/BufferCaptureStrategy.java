package io.sentry.android.replay.capture;

import android.annotation.TargetApi;
import android.graphics.Bitmap;
import android.view.MotionEvent;
import androidx.core.app.NotificationCompat;
import defpackage.af1;
import defpackage.b90;
import defpackage.ce0;
import defpackage.e31;
import defpackage.g63;
import defpackage.gr0;
import defpackage.k34;
import defpackage.lf1;
import defpackage.mg3;
import defpackage.mw0;
import defpackage.pb3;
import defpackage.pn1;
import defpackage.s31;
import defpackage.xc3;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import io.sentry.SentryReplayEvent;
import io.sentry.android.replay.ReplayCache;
import io.sentry.android.replay.capture.BufferCaptureStrategy;
import io.sentry.android.replay.capture.CaptureStrategy;
import io.sentry.o;
import io.sentry.util.Random;
import java.io.File;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.concurrent.ScheduledExecutorService;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.t;
import kotlin.jvm.internal.Ref$BooleanRef;

/* JADX INFO: loaded from: classes5.dex */
@TargetApi(26)
public final class BufferCaptureStrategy extends BaseCaptureStrategy {
    public static final a z = new a(null);
    private final SentryOptions u;
    private final lf1 v;
    private final af1 w;
    private final Random x;
    private final List<CaptureStrategy.b.a> y;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(ce0 ce0Var) {
            this();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BufferCaptureStrategy(SentryOptions sentryOptions, lf1 lf1Var, af1 af1Var, Random random, ScheduledExecutorService scheduledExecutorService, e31<? super mg3, ReplayCache> e31Var) {
        super(sentryOptions, lf1Var, af1Var, scheduledExecutorService, e31Var);
        pn1.f(sentryOptions, "options");
        pn1.f(af1Var, "dateProvider");
        pn1.f(random, "random");
        pn1.f(scheduledExecutorService, "executor");
        this.u = sentryOptions;
        this.v = lf1Var;
        this.w = af1Var;
        this.x = random;
        this.y = new ArrayList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void K(List<CaptureStrategy.b.a> list) throws InterruptedException {
        CaptureStrategy.b.a aVar = (CaptureStrategy.b.a) t.C(list);
        while (aVar != null) {
            CaptureStrategy.b.a.b(aVar, this.v, null, 2, null);
            aVar = (CaptureStrategy.b.a) t.C(list);
            Thread.sleep(100L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void L(BufferCaptureStrategy bufferCaptureStrategy, o oVar) {
        pn1.f(bufferCaptureStrategy, "this$0");
        pn1.f(oVar, "it");
        oVar.f(bufferCaptureStrategy.b());
    }

    private final void M(String str, final e31<? super CaptureStrategy.b, k34> e31Var) {
        Date dateD;
        List<g63> listE;
        long jC = this.u.getSessionReplay().c();
        long jA = this.w.a();
        ReplayCache replayCacheO = o();
        boolean z2 = false;
        if (replayCacheO != null && (listE = replayCacheO.E()) != null && (!listE.isEmpty())) {
            z2 = true;
        }
        if (z2) {
            ReplayCache replayCacheO2 = o();
            pn1.c(replayCacheO2);
            dateD = b90.d(((g63) CollectionsKt___CollectionsKt.M(replayCacheO2.E())).c());
        } else {
            dateD = b90.d(jA - jC);
        }
        final Date date = dateD;
        pn1.e(date, "if (cache?.frames?.isNot…ReplayDuration)\n        }");
        final int iE = e();
        final long time = jA - date.getTime();
        final mg3 mg3VarB = b();
        final int iC = r().c();
        final int iD = r().d();
        gr0.h(s(), this.u, "BufferCaptureStrategy." + str, new Runnable() { // from class: aq
            @Override // java.lang.Runnable
            public final void run() {
                BufferCaptureStrategy.N(this.f1886a, time, date, mg3VarB, iE, iC, iD, e31Var);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void N(BufferCaptureStrategy bufferCaptureStrategy, long j, Date date, mg3 mg3Var, int i, int i2, int i3, e31 e31Var) {
        pn1.f(bufferCaptureStrategy, "this$0");
        pn1.f(date, "$currentSegmentTimestamp");
        pn1.f(mg3Var, "$replayId");
        pn1.f(e31Var, "$onSegmentCreated");
        e31Var.invoke(BaseCaptureStrategy.n(bufferCaptureStrategy, j, date, mg3Var, i, i2, i3, null, null, 0, 0, null, null, null, 8128, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void O(File file) {
        if (file == null) {
            return;
        }
        try {
            if (file.delete()) {
                return;
            }
            this.u.getLogger().c(SentryLevel.ERROR, "Failed to delete replay segment: %s", file.getAbsolutePath());
        } catch (Throwable th) {
            this.u.getLogger().a(SentryLevel.ERROR, th, "Failed to delete replay segment: %s", file.getAbsolutePath());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void P(BufferCaptureStrategy bufferCaptureStrategy, s31 s31Var, long j) {
        pn1.f(bufferCaptureStrategy, "this$0");
        pn1.f(s31Var, "$store");
        ReplayCache replayCacheO = bufferCaptureStrategy.o();
        if (replayCacheO != null) {
            s31Var.invoke(replayCacheO, Long.valueOf(j));
        }
        long jA = bufferCaptureStrategy.w.a() - bufferCaptureStrategy.u.getSessionReplay().c();
        ReplayCache replayCacheO2 = bufferCaptureStrategy.o();
        bufferCaptureStrategy.B(replayCacheO2 != null ? replayCacheO2.J(jA) : null);
        bufferCaptureStrategy.Q(bufferCaptureStrategy.y, jA);
    }

    private final void Q(List<CaptureStrategy.b.a> list, final long j) {
        final Ref$BooleanRef ref$BooleanRef = new Ref$BooleanRef();
        t.B(list, new e31<CaptureStrategy.b.a, Boolean>() { // from class: io.sentry.android.replay.capture.BufferCaptureStrategy$rotate$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // defpackage.e31
            public final Boolean invoke(CaptureStrategy.b.a aVar) {
                pn1.f(aVar, "it");
                if (aVar.c().g0().getTime() >= j) {
                    return Boolean.FALSE;
                }
                this.c(r0.e() - 1);
                this.O(aVar.c().h0());
                ref$BooleanRef.element = true;
                return Boolean.TRUE;
            }
        });
        if (ref$BooleanRef.element) {
            int i = 0;
            for (Object obj : list) {
                int i2 = i + 1;
                if (i < 0) {
                    kotlin.collections.o.r();
                }
                ((CaptureStrategy.b.a) obj).d(i);
                i = i2;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void R(File file) {
        mw0.a(file);
    }

    @Override // io.sentry.android.replay.capture.BaseCaptureStrategy, io.sentry.android.replay.capture.CaptureStrategy
    public void a(io.sentry.android.replay.a aVar) {
        pn1.f(aVar, "recorderConfig");
        M("configuration_changed", new e31<CaptureStrategy.b, k34>() { // from class: io.sentry.android.replay.capture.BufferCaptureStrategy$onConfigurationChanged$1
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
                    this.this$0.y.add(bVar);
                    BufferCaptureStrategy bufferCaptureStrategy = this.this$0;
                    bufferCaptureStrategy.c(bufferCaptureStrategy.e() + 1);
                }
            }
        });
        super.a(aVar);
    }

    @Override // io.sentry.android.replay.capture.CaptureStrategy
    public void d(boolean z2, final e31<? super Date, k34> e31Var) {
        pn1.f(e31Var, "onSegmentSent");
        if (!pb3.a(this.x, this.u.getSessionReplay().g())) {
            this.u.getLogger().c(SentryLevel.INFO, "Replay wasn't sampled by onErrorSampleRate, not capturing for event", new Object[0]);
            return;
        }
        lf1 lf1Var = this.v;
        if (lf1Var != null) {
            lf1Var.x(new xc3() { // from class: bq
                @Override // defpackage.xc3
                public final void a(o oVar) {
                    BufferCaptureStrategy.L(this.f2210a, oVar);
                }
            });
        }
        if (!z2) {
            M("capture_replay", new e31<CaptureStrategy.b, k34>() { // from class: io.sentry.android.replay.capture.BufferCaptureStrategy$captureReplay$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(1);
                }

                @Override // defpackage.e31
                public /* bridge */ /* synthetic */ k34 invoke(CaptureStrategy.b bVar) throws InterruptedException {
                    invoke2(bVar);
                    return k34.f23233a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(CaptureStrategy.b bVar) throws InterruptedException {
                    pn1.f(bVar, "segment");
                    BufferCaptureStrategy bufferCaptureStrategy = this.this$0;
                    bufferCaptureStrategy.K(bufferCaptureStrategy.y);
                    if (bVar instanceof CaptureStrategy.b.a) {
                        CaptureStrategy.b.a aVar = (CaptureStrategy.b.a) bVar;
                        CaptureStrategy.b.a.b(aVar, this.this$0.v, null, 2, null);
                        e31<Date, k34> e31Var2 = e31Var;
                        Date dateG0 = aVar.c().g0();
                        pn1.e(dateG0, "segment.replay.timestamp");
                        e31Var2.invoke(dateG0);
                    }
                }
            });
        } else {
            x().set(true);
            this.u.getLogger().c(SentryLevel.DEBUG, "Not capturing replay for crashed event, will be captured on next launch", new Object[0]);
        }
    }

    @Override // io.sentry.android.replay.capture.CaptureStrategy
    public void g(Bitmap bitmap, final s31<? super ReplayCache, ? super Long, k34> s31Var) {
        pn1.f(s31Var, "store");
        final long jA = this.w.a();
        gr0.h(s(), this.u, "BufferCaptureStrategy.add_frame", new Runnable() { // from class: cq
            @Override // java.lang.Runnable
            public final void run() {
                BufferCaptureStrategy.P(this.f19904a, s31Var, jA);
            }
        });
    }

    @Override // io.sentry.android.replay.capture.CaptureStrategy
    public CaptureStrategy h() {
        if (x().get()) {
            this.u.getLogger().c(SentryLevel.DEBUG, "Not converting to session mode, because the process is about to terminate", new Object[0]);
            return this;
        }
        SessionCaptureStrategy sessionCaptureStrategy = new SessionCaptureStrategy(this.u, this.v, this.w, s(), null, 16, null);
        sessionCaptureStrategy.f(r(), e(), b(), SentryReplayEvent.ReplayType.BUFFER);
        return sessionCaptureStrategy;
    }

    @Override // io.sentry.android.replay.capture.BaseCaptureStrategy, io.sentry.android.replay.capture.CaptureStrategy
    public void onTouchEvent(MotionEvent motionEvent) {
        pn1.f(motionEvent, NotificationCompat.CATEGORY_EVENT);
        super.onTouchEvent(motionEvent);
        CaptureStrategy.Companion.f(CaptureStrategy.f22589a, p(), this.w.a() - this.u.getSessionReplay().c(), null, 4, null);
    }

    @Override // io.sentry.android.replay.capture.BaseCaptureStrategy, io.sentry.android.replay.capture.CaptureStrategy
    public void pause() {
        M("pause", new e31<CaptureStrategy.b, k34>() { // from class: io.sentry.android.replay.capture.BufferCaptureStrategy.pause.1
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
                    BufferCaptureStrategy.this.y.add(bVar);
                    BufferCaptureStrategy bufferCaptureStrategy = BufferCaptureStrategy.this;
                    bufferCaptureStrategy.c(bufferCaptureStrategy.e() + 1);
                }
            }
        });
        super.pause();
    }

    @Override // io.sentry.android.replay.capture.BaseCaptureStrategy, io.sentry.android.replay.capture.CaptureStrategy
    public void stop() {
        ReplayCache replayCacheO = o();
        final File fileH = replayCacheO != null ? replayCacheO.H() : null;
        gr0.h(s(), this.u, "BufferCaptureStrategy.stop", new Runnable() { // from class: zp
            @Override // java.lang.Runnable
            public final void run() {
                BufferCaptureStrategy.R(fileH);
            }
        });
        super.stop();
    }
}
