package io.sentry.android.replay.capture;

import android.annotation.TargetApi;
import android.view.MotionEvent;
import androidx.core.app.NotificationCompat;
import com.umeng.analytics.pro.f;
import defpackage.af1;
import defpackage.b90;
import defpackage.c31;
import defpackage.ce0;
import defpackage.e31;
import defpackage.gr0;
import defpackage.h43;
import defpackage.h63;
import defpackage.k34;
import defpackage.lf1;
import defpackage.mg3;
import defpackage.pn1;
import defpackage.t43;
import defpackage.ut1;
import defpackage.ws1;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import io.sentry.SentryReplayEvent;
import io.sentry.android.replay.ReplayCache;
import io.sentry.android.replay.capture.BaseCaptureStrategy;
import io.sentry.android.replay.capture.CaptureStrategy;
import io.sentry.c;
import io.sentry.rrweb.RRWebIncrementalSnapshotEvent;
import java.io.File;
import java.util.Date;
import java.util.Deque;
import java.util.List;
import java.util.concurrent.ConcurrentLinkedDeque;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.collections.t;
import kotlin.jvm.internal.MutablePropertyReference1Impl;

/* JADX INFO: loaded from: classes5.dex */
@TargetApi(26)
public abstract class BaseCaptureStrategy implements CaptureStrategy {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final SentryOptions f22562b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final lf1 f22563c;
    private final af1 d;
    private final ScheduledExecutorService e;
    private final e31<mg3, ReplayCache> f;
    private final ut1 g;
    private final h63 h;
    private final AtomicBoolean i;
    private ReplayCache j;
    private final h43 k;
    private final h43 l;
    private final AtomicLong m;
    private final h43 n;
    private final h43 o;
    private final h43 p;
    private final h43 q;
    private final Deque<io.sentry.rrweb.b> r;
    static final /* synthetic */ ws1<Object>[] t = {t43.e(new MutablePropertyReference1Impl(BaseCaptureStrategy.class, "recorderConfig", "getRecorderConfig()Lio/sentry/android/replay/ScreenshotRecorderConfig;", 0)), t43.e(new MutablePropertyReference1Impl(BaseCaptureStrategy.class, "segmentTimestamp", "getSegmentTimestamp()Ljava/util/Date;", 0)), t43.e(new MutablePropertyReference1Impl(BaseCaptureStrategy.class, "screenAtStart", "getScreenAtStart()Ljava/lang/String;", 0)), t43.e(new MutablePropertyReference1Impl(BaseCaptureStrategy.class, "currentReplayId", "getCurrentReplayId()Lio/sentry/protocol/SentryId;", 0)), t43.e(new MutablePropertyReference1Impl(BaseCaptureStrategy.class, "currentSegment", "getCurrentSegment()I", 0)), t43.e(new MutablePropertyReference1Impl(BaseCaptureStrategy.class, "replayType", "getReplayType()Lio/sentry/SentryReplayEvent$ReplayType;", 0))};
    public static final a s = new a(null);

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(ce0 ce0Var) {
            this();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    static final class b implements ThreadFactory {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f22564a;

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            pn1.f(runnable, "r");
            StringBuilder sb = new StringBuilder();
            sb.append("SentryReplayPersister-");
            int i = this.f22564a;
            this.f22564a = i + 1;
            sb.append(i);
            Thread thread = new Thread(runnable, sb.toString());
            thread.setDaemon(true);
            return thread;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public BaseCaptureStrategy(SentryOptions sentryOptions, lf1 lf1Var, af1 af1Var, ScheduledExecutorService scheduledExecutorService, e31<? super mg3, ReplayCache> e31Var) {
        pn1.f(sentryOptions, "options");
        pn1.f(af1Var, "dateProvider");
        pn1.f(scheduledExecutorService, "replayExecutor");
        this.f22562b = sentryOptions;
        this.f22563c = lf1Var;
        this.d = af1Var;
        this.e = scheduledExecutorService;
        this.f = e31Var;
        this.g = kotlin.b.a(new c31<ScheduledExecutorService>() { // from class: io.sentry.android.replay.capture.BaseCaptureStrategy$persistingExecutor$2
            @Override // defpackage.c31
            public final ScheduledExecutorService invoke() {
                return Executors.newSingleThreadScheduledExecutor(new BaseCaptureStrategy.b());
            }
        });
        this.h = new h63(af1Var);
        this.i = new AtomicBoolean(false);
        final Object obj = null;
        final String str = "";
        this.k = new h43<Object, io.sentry.android.replay.a>(obj, this, str, this) { // from class: io.sentry.android.replay.capture.BaseCaptureStrategy$special$$inlined$persistableAtomic$1

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final AtomicReference<io.sentry.android.replay.a> f22565a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ BaseCaptureStrategy f22566b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ String f22567c;
            final /* synthetic */ BaseCaptureStrategy d;

            public static final class a implements Runnable {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ c31 f22568a;

                public a(c31 c31Var) {
                    this.f22568a = c31Var;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    this.f22568a.invoke();
                }
            }

            {
                this.f22566b = this;
                this.f22567c = str;
                this.d = this;
                this.f22565a = new AtomicReference<>(obj);
            }

            private final void c(c31<k34> c31Var) {
                if (this.f22566b.f22562b.getMainThreadChecker().a()) {
                    gr0.h(this.f22566b.q(), this.f22566b.f22562b, "CaptureStrategy.runInBackground", new a(c31Var));
                    return;
                }
                try {
                    c31Var.invoke();
                } catch (Throwable th) {
                    this.f22566b.f22562b.getLogger().b(SentryLevel.ERROR, "Failed to execute task CaptureStrategy.runInBackground", th);
                }
            }

            @Override // defpackage.h43
            public io.sentry.android.replay.a a(Object obj2, ws1<?> ws1Var) {
                pn1.f(ws1Var, "property");
                return this.f22565a.get();
            }

            @Override // defpackage.h43
            public void b(Object obj2, ws1<?> ws1Var, final io.sentry.android.replay.a aVar) {
                pn1.f(ws1Var, "property");
                final io.sentry.android.replay.a andSet = this.f22565a.getAndSet(aVar);
                if (pn1.a(andSet, aVar)) {
                    return;
                }
                final String str2 = this.f22567c;
                final BaseCaptureStrategy baseCaptureStrategy = this.d;
                c(new c31<k34>() { // from class: io.sentry.android.replay.capture.BaseCaptureStrategy$special$$inlined$persistableAtomic$1.2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // defpackage.c31
                    public /* bridge */ /* synthetic */ k34 invoke() {
                        invoke2();
                        return k34.f23233a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2() {
                        Object obj3 = andSet;
                        io.sentry.android.replay.a aVar2 = (io.sentry.android.replay.a) aVar;
                        if (aVar2 == null) {
                            return;
                        }
                        ReplayCache replayCacheO = baseCaptureStrategy.o();
                        if (replayCacheO != null) {
                            replayCacheO.I("config.height", String.valueOf(aVar2.c()));
                        }
                        ReplayCache replayCacheO2 = baseCaptureStrategy.o();
                        if (replayCacheO2 != null) {
                            replayCacheO2.I("config.width", String.valueOf(aVar2.d()));
                        }
                        ReplayCache replayCacheO3 = baseCaptureStrategy.o();
                        if (replayCacheO3 != null) {
                            replayCacheO3.I("config.frame-rate", String.valueOf(aVar2.b()));
                        }
                        ReplayCache replayCacheO4 = baseCaptureStrategy.o();
                        if (replayCacheO4 != null) {
                            replayCacheO4.I("config.bit-rate", String.valueOf(aVar2.a()));
                        }
                    }
                });
            }
        };
        final String str2 = "segment.timestamp";
        this.l = new h43<Object, Date>(obj, this, str2, this) { // from class: io.sentry.android.replay.capture.BaseCaptureStrategy$special$$inlined$persistableAtomicNullable$default$1

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final AtomicReference<Date> f22581a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ BaseCaptureStrategy f22582b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ String f22583c;
            final /* synthetic */ BaseCaptureStrategy d;

            public static final class a implements Runnable {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ c31 f22584a;

                public a(c31 c31Var) {
                    this.f22584a = c31Var;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    this.f22584a.invoke();
                }
            }

            {
                this.f22582b = this;
                this.f22583c = str2;
                this.d = this;
                this.f22581a = new AtomicReference<>(obj);
            }

            private final void c(c31<k34> c31Var) {
                if (this.f22582b.f22562b.getMainThreadChecker().a()) {
                    gr0.h(this.f22582b.q(), this.f22582b.f22562b, "CaptureStrategy.runInBackground", new a(c31Var));
                    return;
                }
                try {
                    c31Var.invoke();
                } catch (Throwable th) {
                    this.f22582b.f22562b.getLogger().b(SentryLevel.ERROR, "Failed to execute task CaptureStrategy.runInBackground", th);
                }
            }

            @Override // defpackage.h43
            public Date a(Object obj2, ws1<?> ws1Var) {
                pn1.f(ws1Var, "property");
                return this.f22581a.get();
            }

            @Override // defpackage.h43
            public void b(Object obj2, ws1<?> ws1Var, final Date date) {
                pn1.f(ws1Var, "property");
                final Date andSet = this.f22581a.getAndSet(date);
                if (pn1.a(andSet, date)) {
                    return;
                }
                final String str3 = this.f22583c;
                final BaseCaptureStrategy baseCaptureStrategy = this.d;
                c(new c31<k34>() { // from class: io.sentry.android.replay.capture.BaseCaptureStrategy$special$$inlined$persistableAtomicNullable$default$1.2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // defpackage.c31
                    public /* bridge */ /* synthetic */ k34 invoke() {
                        invoke2();
                        return k34.f23233a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2() {
                        Object obj3 = andSet;
                        Date date2 = (Date) date;
                        ReplayCache replayCacheO = baseCaptureStrategy.o();
                        if (replayCacheO != null) {
                            replayCacheO.I("segment.timestamp", date2 == null ? null : b90.g(date2));
                        }
                    }
                });
            }
        };
        this.m = new AtomicLong();
        final String str3 = "replay.screen-at-start";
        this.n = new h43<Object, String>(obj, this, str3, this, str3) { // from class: io.sentry.android.replay.capture.BaseCaptureStrategy$special$$inlined$persistableAtomicNullable$default$2

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final AtomicReference<String> f22585a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ BaseCaptureStrategy f22586b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ String f22587c;
            final /* synthetic */ BaseCaptureStrategy d;
            final /* synthetic */ String e;

            public static final class a implements Runnable {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ c31 f22588a;

                public a(c31 c31Var) {
                    this.f22588a = c31Var;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    this.f22588a.invoke();
                }
            }

            {
                this.f22586b = this;
                this.f22587c = str3;
                this.d = this;
                this.e = str3;
                this.f22585a = new AtomicReference<>(obj);
            }

            private final void c(c31<k34> c31Var) {
                if (this.f22586b.f22562b.getMainThreadChecker().a()) {
                    gr0.h(this.f22586b.q(), this.f22586b.f22562b, "CaptureStrategy.runInBackground", new a(c31Var));
                    return;
                }
                try {
                    c31Var.invoke();
                } catch (Throwable th) {
                    this.f22586b.f22562b.getLogger().b(SentryLevel.ERROR, "Failed to execute task CaptureStrategy.runInBackground", th);
                }
            }

            @Override // defpackage.h43
            public String a(Object obj2, ws1<?> ws1Var) {
                pn1.f(ws1Var, "property");
                return this.f22585a.get();
            }

            @Override // defpackage.h43
            public void b(Object obj2, ws1<?> ws1Var, final String str4) {
                pn1.f(ws1Var, "property");
                final String andSet = this.f22585a.getAndSet(str4);
                if (pn1.a(andSet, str4)) {
                    return;
                }
                final String str5 = this.f22587c;
                final BaseCaptureStrategy baseCaptureStrategy = this.d;
                final String str6 = this.e;
                c(new c31<k34>() { // from class: io.sentry.android.replay.capture.BaseCaptureStrategy$special$$inlined$persistableAtomicNullable$default$2.2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // defpackage.c31
                    public /* bridge */ /* synthetic */ k34 invoke() {
                        invoke2();
                        return k34.f23233a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2() {
                        Object obj3 = str4;
                        ReplayCache replayCacheO = baseCaptureStrategy.o();
                        if (replayCacheO != null) {
                            replayCacheO.I(str6, String.valueOf(obj3));
                        }
                    }
                });
            }
        };
        final mg3 mg3Var = mg3.f24224b;
        final String str4 = "replay.id";
        this.o = new h43<Object, mg3>(mg3Var, this, str4, this, str4) { // from class: io.sentry.android.replay.capture.BaseCaptureStrategy$special$$inlined$persistableAtomic$default$1

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final AtomicReference<mg3> f22569a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ BaseCaptureStrategy f22570b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ String f22571c;
            final /* synthetic */ BaseCaptureStrategy d;
            final /* synthetic */ String e;

            public static final class a implements Runnable {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ c31 f22572a;

                public a(c31 c31Var) {
                    this.f22572a = c31Var;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    this.f22572a.invoke();
                }
            }

            {
                this.f22570b = this;
                this.f22571c = str4;
                this.d = this;
                this.e = str4;
                this.f22569a = new AtomicReference<>(mg3Var);
            }

            private final void c(c31<k34> c31Var) {
                if (this.f22570b.f22562b.getMainThreadChecker().a()) {
                    gr0.h(this.f22570b.q(), this.f22570b.f22562b, "CaptureStrategy.runInBackground", new a(c31Var));
                    return;
                }
                try {
                    c31Var.invoke();
                } catch (Throwable th) {
                    this.f22570b.f22562b.getLogger().b(SentryLevel.ERROR, "Failed to execute task CaptureStrategy.runInBackground", th);
                }
            }

            @Override // defpackage.h43
            public mg3 a(Object obj2, ws1<?> ws1Var) {
                pn1.f(ws1Var, "property");
                return this.f22569a.get();
            }

            @Override // defpackage.h43
            public void b(Object obj2, ws1<?> ws1Var, final mg3 mg3Var2) {
                pn1.f(ws1Var, "property");
                final mg3 andSet = this.f22569a.getAndSet(mg3Var2);
                if (pn1.a(andSet, mg3Var2)) {
                    return;
                }
                final String str5 = this.f22571c;
                final BaseCaptureStrategy baseCaptureStrategy = this.d;
                final String str6 = this.e;
                c(new c31<k34>() { // from class: io.sentry.android.replay.capture.BaseCaptureStrategy$special$$inlined$persistableAtomic$default$1.2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // defpackage.c31
                    public /* bridge */ /* synthetic */ k34 invoke() {
                        invoke2();
                        return k34.f23233a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2() {
                        Object obj3 = mg3Var2;
                        ReplayCache replayCacheO = baseCaptureStrategy.o();
                        if (replayCacheO != null) {
                            replayCacheO.I(str6, String.valueOf(obj3));
                        }
                    }
                });
            }
        };
        final int i = -1;
        final String str5 = "segment.id";
        this.p = new h43<Object, Integer>(i, this, str5, this, str5) { // from class: io.sentry.android.replay.capture.BaseCaptureStrategy$special$$inlined$persistableAtomic$default$2

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final AtomicReference<Integer> f22573a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ BaseCaptureStrategy f22574b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ String f22575c;
            final /* synthetic */ BaseCaptureStrategy d;
            final /* synthetic */ String e;

            public static final class a implements Runnable {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ c31 f22576a;

                public a(c31 c31Var) {
                    this.f22576a = c31Var;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    this.f22576a.invoke();
                }
            }

            {
                this.f22574b = this;
                this.f22575c = str5;
                this.d = this;
                this.e = str5;
                this.f22573a = new AtomicReference<>(i);
            }

            private final void c(c31<k34> c31Var) {
                if (this.f22574b.f22562b.getMainThreadChecker().a()) {
                    gr0.h(this.f22574b.q(), this.f22574b.f22562b, "CaptureStrategy.runInBackground", new a(c31Var));
                    return;
                }
                try {
                    c31Var.invoke();
                } catch (Throwable th) {
                    this.f22574b.f22562b.getLogger().b(SentryLevel.ERROR, "Failed to execute task CaptureStrategy.runInBackground", th);
                }
            }

            @Override // defpackage.h43
            public Integer a(Object obj2, ws1<?> ws1Var) {
                pn1.f(ws1Var, "property");
                return this.f22573a.get();
            }

            @Override // defpackage.h43
            public void b(Object obj2, ws1<?> ws1Var, final Integer num) {
                pn1.f(ws1Var, "property");
                final Integer andSet = this.f22573a.getAndSet(num);
                if (pn1.a(andSet, num)) {
                    return;
                }
                final String str6 = this.f22575c;
                final BaseCaptureStrategy baseCaptureStrategy = this.d;
                final String str7 = this.e;
                c(new c31<k34>() { // from class: io.sentry.android.replay.capture.BaseCaptureStrategy$special$$inlined$persistableAtomic$default$2.2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // defpackage.c31
                    public /* bridge */ /* synthetic */ k34 invoke() {
                        invoke2();
                        return k34.f23233a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2() {
                        Object obj3 = num;
                        ReplayCache replayCacheO = baseCaptureStrategy.o();
                        if (replayCacheO != null) {
                            replayCacheO.I(str7, String.valueOf(obj3));
                        }
                    }
                });
            }
        };
        final String str6 = "replay.type";
        final Object obj2 = null;
        this.q = new h43<Object, SentryReplayEvent.ReplayType>(obj2, this, str6, this, str6) { // from class: io.sentry.android.replay.capture.BaseCaptureStrategy$special$$inlined$persistableAtomic$default$3

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final AtomicReference<SentryReplayEvent.ReplayType> f22577a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ BaseCaptureStrategy f22578b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ String f22579c;
            final /* synthetic */ BaseCaptureStrategy d;
            final /* synthetic */ String e;

            public static final class a implements Runnable {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ c31 f22580a;

                public a(c31 c31Var) {
                    this.f22580a = c31Var;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    this.f22580a.invoke();
                }
            }

            {
                this.f22578b = this;
                this.f22579c = str6;
                this.d = this;
                this.e = str6;
                this.f22577a = new AtomicReference<>(obj2);
            }

            private final void c(c31<k34> c31Var) {
                if (this.f22578b.f22562b.getMainThreadChecker().a()) {
                    gr0.h(this.f22578b.q(), this.f22578b.f22562b, "CaptureStrategy.runInBackground", new a(c31Var));
                    return;
                }
                try {
                    c31Var.invoke();
                } catch (Throwable th) {
                    this.f22578b.f22562b.getLogger().b(SentryLevel.ERROR, "Failed to execute task CaptureStrategy.runInBackground", th);
                }
            }

            @Override // defpackage.h43
            public SentryReplayEvent.ReplayType a(Object obj3, ws1<?> ws1Var) {
                pn1.f(ws1Var, "property");
                return this.f22577a.get();
            }

            @Override // defpackage.h43
            public void b(Object obj3, ws1<?> ws1Var, final SentryReplayEvent.ReplayType replayType) {
                pn1.f(ws1Var, "property");
                final SentryReplayEvent.ReplayType andSet = this.f22577a.getAndSet(replayType);
                if (pn1.a(andSet, replayType)) {
                    return;
                }
                final String str7 = this.f22579c;
                final BaseCaptureStrategy baseCaptureStrategy = this.d;
                final String str8 = this.e;
                c(new c31<k34>() { // from class: io.sentry.android.replay.capture.BaseCaptureStrategy$special$$inlined$persistableAtomic$default$3.2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // defpackage.c31
                    public /* bridge */ /* synthetic */ k34 invoke() {
                        invoke2();
                        return k34.f23233a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2() {
                        Object obj4 = replayType;
                        ReplayCache replayCacheO = baseCaptureStrategy.o();
                        if (replayCacheO != null) {
                            replayCacheO.I(str8, String.valueOf(obj4));
                        }
                    }
                });
            }
        };
        this.r = new ConcurrentLinkedDeque();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CaptureStrategy.b n(BaseCaptureStrategy baseCaptureStrategy, long j, Date date, mg3 mg3Var, int i, int i2, int i3, SentryReplayEvent.ReplayType replayType, ReplayCache replayCache, int i4, int i5, String str, List list, Deque deque, int i6, Object obj) {
        if (obj == null) {
            return baseCaptureStrategy.m(j, date, mg3Var, i, i2, i3, (i6 & 64) != 0 ? baseCaptureStrategy.u() : replayType, (i6 & 128) != 0 ? baseCaptureStrategy.j : replayCache, (i6 & 256) != 0 ? baseCaptureStrategy.r().b() : i4, (i6 & 512) != 0 ? baseCaptureStrategy.r().a() : i5, (i6 & 1024) != 0 ? baseCaptureStrategy.v() : str, (i6 & 2048) != 0 ? null : list, (i6 & 4096) != 0 ? baseCaptureStrategy.r : deque);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: createSegmentInternal");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ScheduledExecutorService q() {
        Object value = this.g.getValue();
        pn1.e(value, "<get-persistingExecutor>(...)");
        return (ScheduledExecutorService) value;
    }

    public void A(SentryReplayEvent.ReplayType replayType) {
        pn1.f(replayType, "<set-?>");
        this.q.b(this, t[5], replayType);
    }

    protected final void B(String str) {
        this.n.b(this, t[2], str);
    }

    @Override // io.sentry.android.replay.capture.CaptureStrategy
    public void a(io.sentry.android.replay.a aVar) {
        pn1.f(aVar, "recorderConfig");
        z(aVar);
    }

    @Override // io.sentry.android.replay.capture.CaptureStrategy
    public mg3 b() {
        return (mg3) this.o.a(this, t[3]);
    }

    @Override // io.sentry.android.replay.capture.CaptureStrategy
    public void c(int i) {
        this.p.b(this, t[4], Integer.valueOf(i));
    }

    @Override // io.sentry.android.replay.capture.CaptureStrategy
    public int e() {
        return ((Number) this.p.a(this, t[4])).intValue();
    }

    @Override // io.sentry.android.replay.capture.CaptureStrategy
    public void f(io.sentry.android.replay.a aVar, int i, mg3 mg3Var, SentryReplayEvent.ReplayType replayType) {
        ReplayCache replayCache;
        pn1.f(aVar, "recorderConfig");
        pn1.f(mg3Var, "replayId");
        e31<mg3, ReplayCache> e31Var = this.f;
        if (e31Var == null || (replayCache = e31Var.invoke(mg3Var)) == null) {
            replayCache = new ReplayCache(this.f22562b, mg3Var);
        }
        this.j = replayCache;
        y(mg3Var);
        c(i);
        if (replayType == null) {
            replayType = this instanceof SessionCaptureStrategy ? SentryReplayEvent.ReplayType.SESSION : SentryReplayEvent.ReplayType.BUFFER;
        }
        A(replayType);
        z(aVar);
        i(b90.c());
        this.m.set(this.d.a());
    }

    @Override // io.sentry.android.replay.capture.CaptureStrategy
    public void i(Date date) {
        this.l.b(this, t[1], date);
    }

    @Override // io.sentry.android.replay.capture.CaptureStrategy
    public File j() {
        ReplayCache replayCache = this.j;
        if (replayCache != null) {
            return replayCache.H();
        }
        return null;
    }

    protected final CaptureStrategy.b m(long j, Date date, mg3 mg3Var, int i, int i2, int i3, SentryReplayEvent.ReplayType replayType, ReplayCache replayCache, int i4, int i5, String str, List<c> list, Deque<io.sentry.rrweb.b> deque) {
        pn1.f(date, "currentSegmentTimestamp");
        pn1.f(mg3Var, "replayId");
        pn1.f(replayType, "replayType");
        pn1.f(deque, f.ax);
        return CaptureStrategy.f22589a.c(this.f22563c, this.f22562b, j, date, mg3Var, i, i2, i3, replayType, replayCache, i4, i5, str, list, deque);
    }

    protected final ReplayCache o() {
        return this.j;
    }

    @Override // io.sentry.android.replay.capture.CaptureStrategy
    public void onTouchEvent(MotionEvent motionEvent) {
        pn1.f(motionEvent, NotificationCompat.CATEGORY_EVENT);
        List<RRWebIncrementalSnapshotEvent> listA = this.h.a(motionEvent, r());
        if (listA != null) {
            t.w(this.r, listA);
        }
    }

    protected final Deque<io.sentry.rrweb.b> p() {
        return this.r;
    }

    @Override // io.sentry.android.replay.capture.CaptureStrategy
    public void pause() {
    }

    protected final io.sentry.android.replay.a r() {
        return (io.sentry.android.replay.a) this.k.a(this, t[0]);
    }

    @Override // io.sentry.android.replay.capture.CaptureStrategy
    public void resume() {
        i(b90.c());
    }

    protected final ScheduledExecutorService s() {
        return this.e;
    }

    @Override // io.sentry.android.replay.capture.CaptureStrategy
    public void stop() {
        ReplayCache replayCache = this.j;
        if (replayCache != null) {
            replayCache.close();
        }
        c(-1);
        this.m.set(0L);
        i(null);
        mg3 mg3Var = mg3.f24224b;
        pn1.e(mg3Var, "EMPTY_ID");
        y(mg3Var);
    }

    protected final AtomicLong t() {
        return this.m;
    }

    public SentryReplayEvent.ReplayType u() {
        return (SentryReplayEvent.ReplayType) this.q.a(this, t[5]);
    }

    protected final String v() {
        return (String) this.n.a(this, t[2]);
    }

    public Date w() {
        return (Date) this.l.a(this, t[1]);
    }

    protected final AtomicBoolean x() {
        return this.i;
    }

    public void y(mg3 mg3Var) {
        pn1.f(mg3Var, "<set-?>");
        this.o.b(this, t[3], mg3Var);
    }

    protected final void z(io.sentry.android.replay.a aVar) {
        pn1.f(aVar, "<set-?>");
        this.k.b(this, t[0], aVar);
    }
}
