package defpackage;

import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Timer;
import java.util.TimerTask;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicBoolean;
import org.jetbrains.annotations.ApiStatus;

/* JADX INFO: loaded from: classes5.dex */
@ApiStatus.Internal
public final class bh0 implements vz3 {
    private final boolean f;
    private final SentryOptions g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f2106a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile Timer f2107b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map<String, List<tr2>> f2108c = new ConcurrentHashMap();
    private final AtomicBoolean h = new AtomicBoolean(false);
    private long i = 0;
    private final List<ag1> d = new ArrayList();
    private final List<zf1> e = new ArrayList();

    class a extends TimerTask {
        a() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            Iterator it = bh0.this.d.iterator();
            while (it.hasNext()) {
                ((ag1) it.next()).c();
            }
        }
    }

    class b extends TimerTask {
        b() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (jCurrentTimeMillis - bh0.this.i < 10) {
                return;
            }
            bh0.this.i = jCurrentTimeMillis;
            tr2 tr2Var = new tr2();
            Iterator it = bh0.this.d.iterator();
            while (it.hasNext()) {
                ((ag1) it.next()).d(tr2Var);
            }
            Iterator it2 = bh0.this.f2108c.values().iterator();
            while (it2.hasNext()) {
                ((List) it2.next()).add(tr2Var);
            }
        }
    }

    public bh0(SentryOptions sentryOptions) {
        boolean z = false;
        this.g = (SentryOptions) tl2.c(sentryOptions, "The options object is required.");
        for (yf1 yf1Var : sentryOptions.getPerformanceCollectors()) {
            if (yf1Var instanceof ag1) {
                this.d.add((ag1) yf1Var);
            }
            if (yf1Var instanceof zf1) {
                this.e.add((zf1) yf1Var);
            }
        }
        if (this.d.isEmpty() && this.e.isEmpty()) {
            z = true;
        }
        this.f = z;
    }

    @Override // defpackage.vz3
    public void a(ig1 ig1Var) {
        Iterator<zf1> it = this.e.iterator();
        while (it.hasNext()) {
            it.next().a(ig1Var);
        }
    }

    @Override // defpackage.vz3
    public void b(ig1 ig1Var) {
        Iterator<zf1> it = this.e.iterator();
        while (it.hasNext()) {
            it.next().b(ig1Var);
        }
    }

    @Override // defpackage.vz3
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public List<tr2> j(lg1 lg1Var) {
        this.g.getLogger().c(SentryLevel.DEBUG, "stop collecting performance info for transactions %s (%s)", lg1Var.getName(), lg1Var.n().k().toString());
        List<tr2> listRemove = this.f2108c.remove(lg1Var.d().toString());
        Iterator<zf1> it = this.e.iterator();
        while (it.hasNext()) {
            it.next().b(lg1Var);
        }
        if (this.f2108c.isEmpty()) {
            close();
        }
        return listRemove;
    }

    @Override // defpackage.vz3
    public void close() {
        this.g.getLogger().c(SentryLevel.DEBUG, "stop collecting all performance info for transactions", new Object[0]);
        this.f2108c.clear();
        Iterator<zf1> it = this.e.iterator();
        while (it.hasNext()) {
            it.next().clear();
        }
        if (this.h.getAndSet(false)) {
            synchronized (this.f2106a) {
                if (this.f2107b != null) {
                    this.f2107b.cancel();
                    this.f2107b = null;
                }
            }
        }
    }

    @Override // defpackage.vz3
    public void d(final lg1 lg1Var) {
        if (this.f) {
            this.g.getLogger().c(SentryLevel.INFO, "No collector found. Performance stats will not be captured during transactions.", new Object[0]);
            return;
        }
        Iterator<zf1> it = this.e.iterator();
        while (it.hasNext()) {
            it.next().a(lg1Var);
        }
        if (!this.f2108c.containsKey(lg1Var.d().toString())) {
            this.f2108c.put(lg1Var.d().toString(), new ArrayList());
            try {
                this.g.getExecutorService().b(new Runnable() { // from class: ah0
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f1279a.j(lg1Var);
                    }
                }, 30000L);
            } catch (RejectedExecutionException e) {
                this.g.getLogger().b(SentryLevel.ERROR, "Failed to call the executor. Performance collector will not be automatically finished. Did you call Sentry.close()?", e);
            }
        }
        if (this.h.getAndSet(true)) {
            return;
        }
        synchronized (this.f2106a) {
            if (this.f2107b == null) {
                this.f2107b = new Timer(true);
            }
            this.f2107b.schedule(new a(), 0L);
            this.f2107b.scheduleAtFixedRate(new b(), 100L, 100L);
        }
    }
}
