package io.sentry.android.replay.capture;

import android.graphics.Bitmap;
import android.view.MotionEvent;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.app.NotificationCompat;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.umeng.analytics.pro.f;
import com.xiaomi.mipush.sdk.Constants;
import defpackage.b00;
import defpackage.b90;
import defpackage.ce0;
import defpackage.e31;
import defpackage.j91;
import defpackage.jd1;
import defpackage.k34;
import defpackage.lf1;
import defpackage.mg3;
import defpackage.pn1;
import defpackage.s31;
import defpackage.xc3;
import io.sentry.SentryOptions;
import io.sentry.SentryReplayEvent;
import io.sentry.android.replay.ReplayCache;
import io.sentry.android.replay.capture.CaptureStrategy;
import io.sentry.c;
import io.sentry.c0;
import io.sentry.o;
import io.sentry.rrweb.b;
import io.sentry.rrweb.d;
import io.sentry.rrweb.e;
import io.sentry.rrweb.g;
import java.io.File;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Date;
import java.util.Deque;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: loaded from: classes5.dex */
public interface CaptureStrategy {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Companion f22589a = Companion.f22590a;

    public static final class Companion {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ Companion f22590a = new Companion();

        public static final class a<T> implements Comparator {
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return b00.a(Long.valueOf(((io.sentry.rrweb.b) t).e()), Long.valueOf(((io.sentry.rrweb.b) t2).e()));
            }
        }

        private Companion() {
        }

        private final b b(SentryOptions sentryOptions, File file, mg3 mg3Var, final Date date, int i, int i2, int i3, int i4, int i5, long j, SentryReplayEvent.ReplayType replayType, String str, List<c> list, Deque<io.sentry.rrweb.b> deque) {
            io.sentry.rrweb.b bVarConvert;
            Date dateD = b90.d(date.getTime() + j);
            pn1.e(dateD, "getDateTime(segmentTimestamp.time + videoDuration)");
            SentryReplayEvent sentryReplayEvent = new SentryReplayEvent();
            sentryReplayEvent.V(mg3Var);
            sentryReplayEvent.j0(mg3Var);
            sentryReplayEvent.m0(i);
            sentryReplayEvent.n0(dateD);
            sentryReplayEvent.k0(date);
            sentryReplayEvent.l0(replayType);
            sentryReplayEvent.s0(file);
            final ArrayList arrayList = new ArrayList();
            d dVar = new d();
            dVar.f(date.getTime());
            dVar.l(i2);
            dVar.n(i3);
            arrayList.add(dVar);
            g gVar = new g();
            gVar.f(date.getTime());
            gVar.C(i);
            gVar.w(j);
            gVar.x(i4);
            gVar.D(file.length());
            gVar.y(i5);
            gVar.z(i2);
            gVar.G(i3);
            gVar.A(0);
            gVar.E(0);
            arrayList.add(gVar);
            LinkedList linkedList = new LinkedList();
            for (c cVar : list) {
                if (cVar.l().getTime() + 100 >= date.getTime() && cVar.l().getTime() < dateD.getTime() && (bVarConvert = sentryOptions.getReplayController().q().convert(cVar)) != null) {
                    arrayList.add(bVarConvert);
                    Object obj = null;
                    io.sentry.rrweb.a aVar = bVarConvert instanceof io.sentry.rrweb.a ? (io.sentry.rrweb.a) bVarConvert : null;
                    if (pn1.a(aVar != null ? aVar.n() : null, NotificationCompat.CATEGORY_NAVIGATION)) {
                        io.sentry.rrweb.a aVar2 = (io.sentry.rrweb.a) bVarConvert;
                        Map<String, Object> mapO = aVar2.o();
                        if (mapO != null) {
                            pn1.e(mapO, "data");
                            Object obj2 = mapO.get(RemoteMessageConst.TO);
                            if (obj2 != null) {
                                obj = obj2;
                            }
                        }
                        if (obj instanceof String) {
                            Map<String, Object> mapO2 = aVar2.o();
                            pn1.c(mapO2);
                            Object obj3 = mapO2.get(RemoteMessageConst.TO);
                            pn1.d(obj3, "null cannot be cast to non-null type kotlin.String");
                            linkedList.add((String) obj3);
                        }
                    }
                }
            }
            if (str != null && !pn1.a(CollectionsKt___CollectionsKt.O(linkedList), str)) {
                linkedList.addFirst(str);
            }
            e(deque, dateD.getTime(), new e31<io.sentry.rrweb.b, k34>() { // from class: io.sentry.android.replay.capture.CaptureStrategy$Companion$buildReplay$4
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // defpackage.e31
                public /* bridge */ /* synthetic */ k34 invoke(b bVar) {
                    invoke2(bVar);
                    return k34.f23233a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(b bVar) {
                    pn1.f(bVar, NotificationCompat.CATEGORY_EVENT);
                    if (bVar.e() >= date.getTime()) {
                        arrayList.add(bVar);
                    }
                }
            });
            if (i == 0) {
                arrayList.add(new e(sentryOptions));
            }
            c0 c0Var = new c0();
            c0Var.c(Integer.valueOf(i));
            c0Var.b(CollectionsKt___CollectionsKt.f0(arrayList, new a()));
            sentryReplayEvent.r0(linkedList);
            return new b.a(sentryReplayEvent, c0Var);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Type inference failed for: r0v2, types: [T, java.util.ArrayList] */
        public static final void d(Ref$ObjectRef ref$ObjectRef, o oVar) {
            pn1.f(ref$ObjectRef, "$crumbs");
            pn1.f(oVar, "scope");
            ref$ObjectRef.element = new ArrayList(oVar.i());
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void f(Companion companion, Deque deque, long j, e31 e31Var, int i, Object obj) {
            if ((i & 4) != 0) {
                e31Var = null;
            }
            companion.e(deque, j, e31Var);
        }

        /* JADX WARN: Type inference failed for: r2v1, types: [T, java.util.List] */
        public final b c(lf1 lf1Var, SentryOptions sentryOptions, long j, Date date, mg3 mg3Var, int i, int i2, int i3, SentryReplayEvent.ReplayType replayType, ReplayCache replayCache, int i4, int i5, String str, List<c> list, Deque<io.sentry.rrweb.b> deque) {
            j91 j91VarW;
            List<c> list2;
            pn1.f(sentryOptions, "options");
            pn1.f(date, "currentSegmentTimestamp");
            pn1.f(mg3Var, "replayId");
            pn1.f(replayType, "replayType");
            pn1.f(deque, f.ax);
            if (replayCache == null || (j91VarW = ReplayCache.w(replayCache, Math.min(j, Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL), date.getTime(), i, i2, i3, i4, i5, null, 128, null)) == null) {
                return b.C0692b.f22593a;
            }
            File fileA = j91VarW.a();
            int iB = j91VarW.b();
            long jC = j91VarW.c();
            if (list == null) {
                final Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
                ref$ObjectRef.element = kotlin.collections.o.j();
                if (lf1Var != null) {
                    lf1Var.x(new xc3() { // from class: kv
                        @Override // defpackage.xc3
                        public final void a(o oVar) {
                            CaptureStrategy.Companion.d(ref$ObjectRef, oVar);
                        }
                    });
                }
                list2 = (List) ref$ObjectRef.element;
            } else {
                list2 = list;
            }
            return b(sentryOptions, fileA, mg3Var, date, i, i2, i3, iB, i4, jC, replayType, str, list2, deque);
        }

        public final void e(Deque<io.sentry.rrweb.b> deque, long j, e31<? super io.sentry.rrweb.b, k34> e31Var) {
            pn1.f(deque, f.ax);
            Iterator<io.sentry.rrweb.b> it = deque.iterator();
            pn1.e(it, "events.iterator()");
            while (it.hasNext()) {
                io.sentry.rrweb.b next = it.next();
                if (next.e() < j) {
                    if (e31Var != null) {
                        pn1.e(next, NotificationCompat.CATEGORY_EVENT);
                        e31Var.invoke(next);
                    }
                    it.remove();
                }
            }
        }
    }

    public static final class a {
        public static /* synthetic */ void a(CaptureStrategy captureStrategy, Bitmap bitmap, s31 s31Var, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onScreenshotRecorded");
            }
            if ((i & 1) != 0) {
                bitmap = null;
            }
            captureStrategy.g(bitmap, s31Var);
        }

        public static /* synthetic */ void b(CaptureStrategy captureStrategy, io.sentry.android.replay.a aVar, int i, mg3 mg3Var, SentryReplayEvent.ReplayType replayType, int i2, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: start");
            }
            if ((i2 & 2) != 0) {
                i = 0;
            }
            if ((i2 & 4) != 0) {
                mg3Var = new mg3();
            }
            if ((i2 & 8) != 0) {
                replayType = null;
            }
            captureStrategy.f(aVar, i, mg3Var, replayType);
        }
    }

    @StabilityInferred(parameters = 0)
    public static abstract class b {

        @StabilityInferred(parameters = 0)
        public static final class a extends b {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final SentryReplayEvent f22591a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private final c0 f22592b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(SentryReplayEvent sentryReplayEvent, c0 c0Var) {
                super(null);
                pn1.f(sentryReplayEvent, "replay");
                pn1.f(c0Var, "recording");
                this.f22591a = sentryReplayEvent;
                this.f22592b = c0Var;
            }

            public static /* synthetic */ void b(a aVar, lf1 lf1Var, jd1 jd1Var, int i, Object obj) {
                if ((i & 2) != 0) {
                    jd1Var = new jd1();
                }
                aVar.a(lf1Var, jd1Var);
            }

            public final void a(lf1 lf1Var, jd1 jd1Var) {
                pn1.f(jd1Var, "hint");
                if (lf1Var != null) {
                    SentryReplayEvent sentryReplayEvent = this.f22591a;
                    jd1Var.l(this.f22592b);
                    k34 k34Var = k34.f23233a;
                    lf1Var.z(sentryReplayEvent, jd1Var);
                }
            }

            public final SentryReplayEvent c() {
                return this.f22591a;
            }

            public final void d(int i) {
                this.f22591a.m0(i);
                List<? extends io.sentry.rrweb.b> listA = this.f22592b.a();
                if (listA != null) {
                    for (io.sentry.rrweb.b bVar : listA) {
                        if (bVar instanceof g) {
                            ((g) bVar).C(i);
                        }
                    }
                }
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof a)) {
                    return false;
                }
                a aVar = (a) obj;
                return pn1.a(this.f22591a, aVar.f22591a) && pn1.a(this.f22592b, aVar.f22592b);
            }

            public int hashCode() {
                return (this.f22591a.hashCode() * 31) + this.f22592b.hashCode();
            }

            public String toString() {
                return "Created(replay=" + this.f22591a + ", recording=" + this.f22592b + ')';
            }
        }

        /* JADX INFO: renamed from: io.sentry.android.replay.capture.CaptureStrategy$b$b, reason: collision with other inner class name */
        @StabilityInferred(parameters = 0)
        public static final class C0692b extends b {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final C0692b f22593a = new C0692b();

            private C0692b() {
                super(null);
            }
        }

        private b() {
        }

        public /* synthetic */ b(ce0 ce0Var) {
            this();
        }
    }

    void a(io.sentry.android.replay.a aVar);

    mg3 b();

    void c(int i);

    void d(boolean z, e31<? super Date, k34> e31Var);

    int e();

    void f(io.sentry.android.replay.a aVar, int i, mg3 mg3Var, SentryReplayEvent.ReplayType replayType);

    void g(Bitmap bitmap, s31<? super ReplayCache, ? super Long, k34> s31Var);

    CaptureStrategy h();

    void i(Date date);

    File j();

    void onTouchEvent(MotionEvent motionEvent);

    void pause();

    void resume();

    void stop();
}
