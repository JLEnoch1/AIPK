package defpackage;

import android.view.MotionEvent;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.app.NotificationCompat;
import io.sentry.rrweb.RRWebIncrementalSnapshotEvent;
import io.sentry.rrweb.RRWebInteractionEvent;
import io.sentry.rrweb.c;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.n;
import kotlin.collections.p;

/* JADX INFO: loaded from: classes5.dex */
@StabilityInferred(parameters = 0)
public final class h63 {
    public static final a e = new a(null);
    public static final int f = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final af1 f21760a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final LinkedHashMap<Integer, ArrayList<c.b>> f21761b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f21762c;
    private long d;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(ce0 ce0Var) {
            this();
        }
    }

    public h63(af1 af1Var) {
        pn1.f(af1Var, "dateProvider");
        this.f21760a = af1Var;
        this.f21761b = new LinkedHashMap<>(10);
    }

    public final List<RRWebIncrementalSnapshotEvent> a(MotionEvent motionEvent, io.sentry.android.replay.a aVar) {
        pn1.f(motionEvent, NotificationCompat.CATEGORY_EVENT);
        pn1.f(aVar, "recorderConfig");
        int actionMasked = motionEvent.getActionMasked();
        int i = 10;
        int i2 = -1;
        if (actionMasked != 0) {
            if (actionMasked != 1) {
                if (actionMasked == 2) {
                    long jA = this.f21760a.a();
                    long j = this.d;
                    if (j != 0 && j + ((long) 50) > jA) {
                        return null;
                    }
                    this.d = jA;
                    Set<Integer> setKeySet = this.f21761b.keySet();
                    pn1.e(setKeySet, "currentPositions.keys");
                    for (Integer num : setKeySet) {
                        pn1.e(num, "pId");
                        int iFindPointerIndex = motionEvent.findPointerIndex(num.intValue());
                        if (iFindPointerIndex != i2) {
                            if (this.f21762c == 0) {
                                this.f21762c = jA;
                            }
                            ArrayList<c.b> arrayList = this.f21761b.get(num);
                            pn1.c(arrayList);
                            c.b bVar = new c.b();
                            bVar.i(motionEvent.getX(iFindPointerIndex) * aVar.e());
                            bVar.j(motionEvent.getY(iFindPointerIndex) * aVar.f());
                            bVar.f(0);
                            bVar.g(jA - this.f21762c);
                            arrayList.add(bVar);
                        }
                        i2 = -1;
                    }
                    long j2 = jA - this.f21762c;
                    if (j2 <= 500) {
                        return null;
                    }
                    ArrayList arrayList2 = new ArrayList(this.f21761b.size());
                    for (Map.Entry<Integer, ArrayList<c.b>> entry : this.f21761b.entrySet()) {
                        int iIntValue = entry.getKey().intValue();
                        ArrayList<c.b> value = entry.getValue();
                        if (!value.isEmpty()) {
                            c cVar = new c();
                            cVar.f(jA);
                            ArrayList arrayList3 = new ArrayList(p.s(value, i));
                            for (Iterator it = value.iterator(); it.hasNext(); it = it) {
                                c.b bVar2 = (c.b) it.next();
                                bVar2.g(bVar2.e() - j2);
                                arrayList3.add(bVar2);
                            }
                            cVar.n(arrayList3);
                            cVar.m(iIntValue);
                            arrayList2.add(cVar);
                            ArrayList<c.b> arrayList4 = this.f21761b.get(Integer.valueOf(iIntValue));
                            pn1.c(arrayList4);
                            arrayList4.clear();
                            i = 10;
                        }
                    }
                    this.f21762c = 0L;
                    return arrayList2;
                }
                if (actionMasked == 3) {
                    this.f21761b.clear();
                    RRWebInteractionEvent rRWebInteractionEvent = new RRWebInteractionEvent();
                    rRWebInteractionEvent.f(this.f21760a.a());
                    rRWebInteractionEvent.u(motionEvent.getX() * aVar.e());
                    rRWebInteractionEvent.v(motionEvent.getY() * aVar.f());
                    rRWebInteractionEvent.q(0);
                    rRWebInteractionEvent.s(0);
                    rRWebInteractionEvent.r(RRWebInteractionEvent.InteractionType.TouchCancel);
                    return n.e(rRWebInteractionEvent);
                }
                if (actionMasked != 5) {
                    if (actionMasked != 6) {
                        return null;
                    }
                }
            }
            int pointerId = motionEvent.getPointerId(motionEvent.getActionIndex());
            int iFindPointerIndex2 = motionEvent.findPointerIndex(pointerId);
            if (iFindPointerIndex2 == -1) {
                return null;
            }
            this.f21761b.remove(Integer.valueOf(pointerId));
            RRWebInteractionEvent rRWebInteractionEvent2 = new RRWebInteractionEvent();
            rRWebInteractionEvent2.f(this.f21760a.a());
            rRWebInteractionEvent2.u(motionEvent.getX(iFindPointerIndex2) * aVar.e());
            rRWebInteractionEvent2.v(motionEvent.getY(iFindPointerIndex2) * aVar.f());
            rRWebInteractionEvent2.q(0);
            rRWebInteractionEvent2.s(pointerId);
            rRWebInteractionEvent2.r(RRWebInteractionEvent.InteractionType.TouchEnd);
            return n.e(rRWebInteractionEvent2);
        }
        int pointerId2 = motionEvent.getPointerId(motionEvent.getActionIndex());
        int iFindPointerIndex3 = motionEvent.findPointerIndex(pointerId2);
        if (iFindPointerIndex3 == -1) {
            return null;
        }
        this.f21761b.put(Integer.valueOf(pointerId2), new ArrayList<>(10));
        RRWebInteractionEvent rRWebInteractionEvent3 = new RRWebInteractionEvent();
        rRWebInteractionEvent3.f(this.f21760a.a());
        rRWebInteractionEvent3.u(motionEvent.getX(iFindPointerIndex3) * aVar.e());
        rRWebInteractionEvent3.v(motionEvent.getY(iFindPointerIndex3) * aVar.f());
        rRWebInteractionEvent3.q(0);
        rRWebInteractionEvent3.s(pointerId2);
        rRWebInteractionEvent3.r(RRWebInteractionEvent.InteractionType.TouchStart);
        return n.e(rRWebInteractionEvent3);
    }
}
