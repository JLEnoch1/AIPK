package defpackage;

import defpackage.od1;
import io.sentry.DataCategory;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import io.sentry.clientreport.DiscardReason;
import io.sentry.e1;
import java.io.Closeable;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Timer;
import java.util.TimerTask;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes5.dex */
public final class c43 implements Closeable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final af1 f2398a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final SentryOptions f2399b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map<DataCategory, Date> f2400c;
    private final List<b> d;
    private Timer e;
    private final Object f;

    class a extends TimerTask {
        a() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            c43.this.I();
        }
    }

    public interface b {
        void d(c43 c43Var);
    }

    public c43(af1 af1Var, SentryOptions sentryOptions) {
        this.f2400c = new ConcurrentHashMap();
        this.d = new CopyOnWriteArrayList();
        this.e = null;
        this.f = new Object();
        this.f2398a = af1Var;
        this.f2399b = sentryOptions;
    }

    private boolean D(String str) {
        return w(r(str));
    }

    private static void H(jd1 jd1Var, final boolean z) {
        od1.o(jd1Var, mq3.class, new od1.a() { // from class: a43
            @Override // od1.a
            public final void accept(Object obj) {
                ((mq3) obj).setResult(false);
            }
        });
        od1.o(jd1Var, x83.class, new od1.a() { // from class: b43
            @Override // od1.a
            public final void accept(Object obj) {
                ((x83) obj).c(z);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void I() {
        Iterator<b> it = this.d.iterator();
        while (it.hasNext()) {
            it.next().d(this);
        }
    }

    private long J(String str) {
        if (str != null) {
            try {
                return (long) (Double.parseDouble(str) * 1000.0d);
            } catch (NumberFormatException unused) {
            }
        }
        return 60000L;
    }

    private void m(DataCategory dataCategory, Date date) {
        Date date2 = this.f2400c.get(dataCategory);
        if (date2 == null || date.after(date2)) {
            this.f2400c.put(dataCategory, date);
            I();
            synchronized (this.f) {
                if (this.e == null) {
                    this.e = new Timer(true);
                }
                this.e.schedule(new a(), date);
            }
        }
    }

    private DataCategory r(String str) {
        str.hashCode();
        switch (str) {
            case "attachment":
                return DataCategory.Attachment;
            case "replay_video":
                return DataCategory.Replay;
            case "statsd":
                return DataCategory.MetricBucket;
            case "profile":
                return DataCategory.Profile;
            case "event":
                return DataCategory.Error;
            case "check_in":
                return DataCategory.Monitor;
            case "session":
                return DataCategory.Session;
            case "transaction":
                return DataCategory.Transaction;
            default:
                return DataCategory.Unknown;
        }
    }

    public boolean A() {
        Date date = new Date(this.f2398a.a());
        Iterator<DataCategory> it = this.f2400c.keySet().iterator();
        while (it.hasNext()) {
            Date date2 = this.f2400c.get(it.next());
            if (date2 != null && !date.after(date2)) {
                return true;
            }
        }
        return false;
    }

    public void M(b bVar) {
        this.d.remove(bVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x00df A[PHI: r2
      0x00df: PHI (r2v6 java.lang.String[]) = (r2v5 java.lang.String[]), (r2v5 java.lang.String[]), (r2v10 java.lang.String[]) binds: [B:11:0x002b, B:13:0x0035, B:63:0x00df] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void P(java.lang.String r19, java.lang.String r20, int r21) {
        /*
            Method dump skipped, instruction units count: 266
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c43.P(java.lang.String, java.lang.String, int):void");
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        synchronized (this.f) {
            Timer timer = this.e;
            if (timer != null) {
                timer.cancel();
                this.e = null;
            }
        }
        this.d.clear();
    }

    public void h(b bVar) {
        this.d.add(bVar);
    }

    public if3 q(if3 if3Var, jd1 jd1Var) {
        ArrayList arrayList = null;
        for (e1 e1Var : if3Var.c()) {
            if (D(e1Var.G().getType().getItemType())) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(e1Var);
                this.f2399b.getClientReportRecorder().c(DiscardReason.RATELIMIT_BACKOFF, e1Var);
            }
        }
        if (arrayList == null) {
            return if3Var;
        }
        this.f2399b.getLogger().c(SentryLevel.INFO, "%d items will be dropped due rate limiting.", Integer.valueOf(arrayList.size()));
        ArrayList arrayList2 = new ArrayList();
        for (e1 e1Var2 : if3Var.c()) {
            if (!arrayList.contains(e1Var2)) {
                arrayList2.add(e1Var2);
            }
        }
        if (!arrayList2.isEmpty()) {
            return new if3(if3Var.b(), arrayList2);
        }
        this.f2399b.getLogger().c(SentryLevel.INFO, "Envelope discarded due all items rate limited.", new Object[0]);
        H(jd1Var, false);
        return null;
    }

    public boolean w(DataCategory dataCategory) {
        Date date;
        Date date2 = new Date(this.f2398a.a());
        Date date3 = this.f2400c.get(DataCategory.All);
        if (date3 != null && !date2.after(date3)) {
            return true;
        }
        if (DataCategory.Unknown.equals(dataCategory) || (date = this.f2400c.get(dataCategory)) == null) {
            return false;
        }
        return !date2.after(date);
    }

    public c43(SentryOptions sentryOptions) {
        this(n60.b(), sentryOptions);
    }
}
