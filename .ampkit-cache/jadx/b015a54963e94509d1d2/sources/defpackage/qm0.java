package defpackage;

import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import io.sentry.SentryReplayEvent;
import io.sentry.g1;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes5.dex */
public final class qm0 implements yp0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<Throwable, Object> f25630a = Collections.synchronizedMap(new WeakHashMap());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final SentryOptions f25631b;

    public qm0(SentryOptions sentryOptions) {
        this.f25631b = (SentryOptions) tl2.c(sentryOptions, "options are required");
    }

    private static List<Throwable> a(Throwable th) {
        ArrayList arrayList = new ArrayList();
        while (th.getCause() != null) {
            arrayList.add(th.getCause());
            th = th.getCause();
        }
        return arrayList;
    }

    private static <T> boolean c(Map<T, Object> map, List<T> list) {
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            if (map.containsKey(it.next())) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.yp0
    public g1 b(g1 g1Var, jd1 jd1Var) {
        if (this.f25631b.isEnableDeduplication()) {
            Throwable thO = g1Var.O();
            if (thO != null) {
                if (this.f25630a.containsKey(thO) || c(this.f25630a, a(thO))) {
                    this.f25631b.getLogger().c(SentryLevel.DEBUG, "Duplicate Exception detected. Event %s will be discarded.", g1Var.G());
                    return null;
                }
                this.f25630a.put(thO, null);
            }
        } else {
            this.f25631b.getLogger().c(SentryLevel.DEBUG, "Event deduplication is disabled.", new Object[0]);
        }
        return g1Var;
    }

    @Override // defpackage.yp0
    public /* synthetic */ lh3 d(lh3 lh3Var, jd1 jd1Var) {
        return xp0.a(this, lh3Var, jd1Var);
    }

    @Override // defpackage.yp0
    public /* synthetic */ SentryReplayEvent g(SentryReplayEvent sentryReplayEvent, jd1 jd1Var) {
        return xp0.b(this, sentryReplayEvent, jd1Var);
    }
}
