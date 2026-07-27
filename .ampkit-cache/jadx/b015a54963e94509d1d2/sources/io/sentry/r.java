package io.sentry;

import com.baidu.platform.comapi.basestruct.ComplexPt;
import com.bytedance.android.live.base.api.push.model.PushUIConfig;
import defpackage.gg1;
import defpackage.hf3;
import defpackage.lo0;
import defpackage.mf1;
import defpackage.qf1;
import defpackage.rf1;
import defpackage.xa2;
import io.sentry.SentryOptions;
import java.io.Closeable;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.NavigableMap;
import java.util.Set;
import java.util.concurrent.ConcurrentSkipListMap;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import org.jetbrains.annotations.ApiStatus;

/* JADX INFO: loaded from: classes5.dex */
@ApiStatus.Internal
public final class r implements qf1, Runnable, Closeable {
    private static final Charset j = Charset.forName("UTF-8");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final mf1 f22762a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final rf1 f22763b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final hf3 f22764c;
    private volatile gg1 d;
    private volatile boolean e;
    private volatile boolean f;
    private final NavigableMap<Long, Map<String, xa2>> g;
    private final AtomicInteger h;
    private final int i;

    /* JADX WARN: Illegal instructions before constructor call */
    public r(SentryOptions sentryOptions, rf1 rf1Var) {
        mf1 logger = sentryOptions.getLogger();
        hf3 dateProvider = sentryOptions.getDateProvider();
        sentryOptions.getBeforeEmitMetricCallback();
        this(rf1Var, logger, dateProvider, ComplexPt.TEN_THOUSAND, null, v.e());
    }

    private static int d(Map<String, xa2> map) {
        Iterator<xa2> it = map.values().iterator();
        int iD = 0;
        while (it.hasNext()) {
            iD += it.next().d();
        }
        return iD;
    }

    private Set<Long> g(boolean z) {
        if (z) {
            return this.g.keySet();
        }
        return this.g.headMap(Long.valueOf(io.sentry.metrics.a.c(io.sentry.metrics.a.b(q()))), true).keySet();
    }

    private boolean h() {
        return this.g.size() + this.h.get() >= this.i;
    }

    private long q() {
        return TimeUnit.NANOSECONDS.toMillis(this.f22764c.now().g());
    }

    public void b(boolean z) {
        if (!z && h()) {
            this.f22762a.c(SentryLevel.INFO, "Metrics: total weight exceeded, flushing all buckets", new Object[0]);
            z = true;
        }
        this.f = false;
        Set<Long> setG = g(z);
        if (setG.isEmpty()) {
            this.f22762a.c(SentryLevel.DEBUG, "Metrics: nothing to flush", new Object[0]);
            return;
        }
        this.f22762a.c(SentryLevel.DEBUG, "Metrics: flushing " + setG.size() + " buckets", new Object[0]);
        HashMap map = new HashMap();
        Iterator<Long> it = setG.iterator();
        int size = 0;
        while (it.hasNext()) {
            long jLongValue = it.next().longValue();
            Map<String, xa2> mapRemove = this.g.remove(Long.valueOf(jLongValue));
            if (mapRemove != null) {
                synchronized (mapRemove) {
                    this.h.addAndGet(-d(mapRemove));
                    size += mapRemove.size();
                    map.put(Long.valueOf(jLongValue), mapRemove);
                }
            }
        }
        if (size == 0) {
            this.f22762a.c(SentryLevel.DEBUG, "Metrics: only empty buckets found", new Object[0]);
        } else {
            this.f22762a.c(SentryLevel.DEBUG, "Metrics: capturing metrics", new Object[0]);
            this.f22763b.e(new lo0(map));
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        synchronized (this) {
            this.e = true;
            this.d.a(0L);
        }
        b(true);
    }

    @Override // java.lang.Runnable
    public void run() {
        b(false);
        synchronized (this) {
            if (!this.e && !this.g.isEmpty()) {
                this.d.b(this, PushUIConfig.dismissTime);
            }
        }
    }

    public r(rf1 rf1Var, mf1 mf1Var, hf3 hf3Var, int i, SentryOptions.b bVar, gg1 gg1Var) {
        this.e = false;
        this.f = false;
        this.g = new ConcurrentSkipListMap();
        this.h = new AtomicInteger();
        this.f22763b = rf1Var;
        this.f22762a = mf1Var;
        this.f22764c = hf3Var;
        this.i = i;
        this.d = gg1Var;
    }
}
