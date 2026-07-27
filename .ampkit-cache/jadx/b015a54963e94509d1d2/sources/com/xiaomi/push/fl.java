package com.xiaomi.push;

import android.util.Pair;
import com.efs.sdk.base.core.util.NetworkUtil;
import com.xiaomi.push.service.XMPushService;
import com.xiaomi.push.service.av;
import java.io.Reader;
import java.io.Writer;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes5.dex */
public abstract class fl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final AtomicInteger f19483a = new AtomicInteger(0);

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public static boolean f534a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    protected fm f537a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    protected XMPushService f539a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    protected int f535a = 0;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    protected long f536a = -1;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    protected volatile long f544b = 0;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    protected volatile long f547c = 0;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private LinkedList<Pair<Integer, Long>> f542a = new LinkedList<>();

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private final Collection<fo> f541a = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    protected final Map<fq, a> f543a = new ConcurrentHashMap();

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    protected final Map<fq, a> f546b = new ConcurrentHashMap();

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    protected fx f538a = null;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    protected String f540a = "";

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    protected String f545b = "";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f19485c = 2;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final int f19484b = f19483a.getAndIncrement();
    private long e = 0;
    protected long d = 0;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private fq f19486a;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        private fy f548a;

        public a(fq fqVar, fy fyVar) {
            this.f19486a = fqVar;
            this.f548a = fyVar;
        }

        public void a(fa faVar) {
            this.f19486a.a(faVar);
        }

        public void a(gc gcVar) {
            fy fyVar = this.f548a;
            if (fyVar == null || fyVar.mo453a(gcVar)) {
                this.f19486a.a(gcVar);
            }
        }
    }

    static {
        f534a = false;
        try {
            f534a = Boolean.getBoolean("smack.debugEnabled");
        } catch (Exception unused) {
        }
        fr.m466a();
    }

    protected fl(XMPushService xMPushService, fm fmVar) {
        this.f537a = fmVar;
        this.f539a = xMPushService;
        m460b();
    }

    private String a(int i) {
        return i == 1 ? "connected" : i == 0 ? "connecting" : i == 2 ? NetworkUtil.NETWORK_CLASS_DISCONNECTED : "unknown";
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    private void m454a(int i) {
        synchronized (this.f542a) {
            if (i == 1) {
                this.f542a.clear();
            } else {
                this.f542a.add(new Pair<>(Integer.valueOf(i), Long.valueOf(System.currentTimeMillis())));
                if (this.f542a.size() > 6) {
                    this.f542a.remove(0);
                }
            }
        }
    }

    public int a() {
        return this.f535a;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public long m455a() {
        return this.f547c;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public fm m456a() {
        return this.f537a;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public String mo457a() {
        return this.f537a.c();
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    protected Map<fq, a> m458a() {
        return this.f543a;
    }

    public void a(int i, int i2, Exception exc) {
        int i3 = this.f19485c;
        if (i != i3) {
            com.xiaomi.channel.commonutils.logger.b.m148a(String.format("update the connection status. %1$s -> %2$s : %3$s ", a(i3), a(i), com.xiaomi.push.service.az.a(i2)));
        }
        if (bg.b(this.f539a)) {
            m454a(i);
        }
        if (i == 1) {
            this.f539a.a(10);
            if (this.f19485c != 0) {
                com.xiaomi.channel.commonutils.logger.b.m148a("try set connected while not connecting.");
            }
            this.f19485c = i;
            Iterator<fo> it = this.f541a.iterator();
            while (it.hasNext()) {
                it.next().b(this);
            }
            return;
        }
        if (i == 0) {
            if (this.f19485c != 2) {
                com.xiaomi.channel.commonutils.logger.b.m148a("try set connecting while not disconnected.");
            }
            this.f19485c = i;
            Iterator<fo> it2 = this.f541a.iterator();
            while (it2.hasNext()) {
                it2.next().a(this);
            }
            return;
        }
        if (i == 2) {
            this.f539a.a(10);
            int i4 = this.f19485c;
            if (i4 == 0) {
                Iterator<fo> it3 = this.f541a.iterator();
                while (it3.hasNext()) {
                    it3.next().a(this, exc == null ? new CancellationException("disconnect while connecting") : exc);
                }
            } else if (i4 == 1) {
                Iterator<fo> it4 = this.f541a.iterator();
                while (it4.hasNext()) {
                    it4.next().a(this, i2, exc);
                }
            }
            this.f19485c = i;
        }
    }

    public void a(fo foVar) {
        if (foVar == null || this.f541a.contains(foVar)) {
            return;
        }
        this.f541a.add(foVar);
    }

    public void a(fq fqVar, fy fyVar) {
        if (fqVar == null) {
            throw new NullPointerException("Packet listener is null.");
        }
        this.f543a.put(fqVar, new a(fqVar, fyVar));
    }

    public abstract void a(gc gcVar);

    public abstract void a(av.b bVar);

    public synchronized void a(String str) {
        if (this.f19485c == 0) {
            com.xiaomi.channel.commonutils.logger.b.m148a("setChallenge hash = " + bl.a(str).substring(0, 8));
            this.f540a = str;
            a(1, 0, null);
        } else {
            com.xiaomi.channel.commonutils.logger.b.m148a("ignore setChallenge because connection was disconnected");
        }
    }

    public abstract void a(String str, String str2);

    public abstract void a(fa[] faVarArr);

    /* JADX INFO: renamed from: a */
    public boolean mo449a() {
        return false;
    }

    public synchronized boolean a(long j) {
        return this.e >= j;
    }

    public int b() {
        return this.f19485c;
    }

    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    public String m459b() {
        return this.f537a.b();
    }

    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    protected void m460b() {
        String property;
        if (this.f537a.m464a() && this.f538a == null) {
            Class<?> cls = null;
            try {
                property = System.getProperty("smack.debuggerClass");
            } catch (Throwable unused) {
                property = null;
            }
            if (property != null) {
                try {
                    cls = Class.forName(property);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
            if (cls == null) {
                this.f538a = new fj(this);
                return;
            }
            try {
                this.f538a = (fx) cls.getConstructor(fl.class, Writer.class, Reader.class).newInstance(this);
            } catch (Exception e2) {
                throw new IllegalArgumentException("Can't initialize the configured debugger!", e2);
            }
        }
    }

    public abstract void b(int i, Exception exc);

    public abstract void b(fa faVar);

    public void b(fo foVar) {
        this.f541a.remove(foVar);
    }

    public void b(fq fqVar, fy fyVar) {
        if (fqVar == null) {
            throw new NullPointerException("Packet listener is null.");
        }
        this.f546b.put(fqVar, new a(fqVar, fyVar));
    }

    public abstract void b(boolean z);

    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    public boolean m461b() {
        return this.f19485c == 0;
    }

    public synchronized void c() {
        this.e = System.currentTimeMillis();
    }

    /* JADX INFO: renamed from: c, reason: collision with other method in class */
    public boolean m462c() {
        return this.f19485c == 1;
    }

    public void d() {
        synchronized (this.f542a) {
            this.f542a.clear();
        }
    }
}
