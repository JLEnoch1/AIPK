package com.bumptech.glide.load.engine;

import android.os.Build;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.core.util.Pools;
import com.bumptech.glide.Priority;
import com.bumptech.glide.Registry;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.EncodeStrategy;
import com.bumptech.glide.load.engine.e;
import com.bumptech.glide.load.engine.g;
import defpackage.b04;
import defpackage.ct1;
import defpackage.g73;
import defpackage.gp3;
import defpackage.m73;
import defpackage.mi0;
import defpackage.nz1;
import defpackage.po2;
import defpackage.q70;
import defpackage.qi0;
import defpackage.rn2;
import defpackage.sa1;
import defpackage.vu0;
import defpackage.zk1;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
class DecodeJob<R> implements e.a, Runnable, Comparable<DecodeJob<?>>, vu0.f {
    private DataSource A;
    private q70<?> B;
    private volatile com.bumptech.glide.load.engine.e C;
    private volatile boolean D;
    private volatile boolean E;
    private boolean F;
    private final e d;
    private final Pools.Pool<DecodeJob<?>> e;
    private com.bumptech.glide.c h;
    private ct1 i;
    private Priority j;
    private k k;
    private int l;
    private int m;
    private qi0 n;
    private po2 o;
    private b<R> p;
    private int q;
    private Stage r;
    private RunReason s;
    private long t;
    private boolean u;
    private Object v;
    private Thread w;
    private ct1 x;
    private ct1 y;
    private Object z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.bumptech.glide.load.engine.f<R> f7766a = new com.bumptech.glide.load.engine.f<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<Throwable> f7767b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final gp3 f7768c = gp3.a();
    private final d<?> f = new d<>();
    private final f g = new f();

    private enum RunReason {
        INITIALIZE,
        SWITCH_TO_SOURCE_SERVICE,
        DECODE_DATA
    }

    private enum Stage {
        INITIALIZE,
        RESOURCE_CACHE,
        DATA_CACHE,
        SOURCE,
        ENCODE,
        FINISHED
    }

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f7769a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f7770b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        static final /* synthetic */ int[] f7771c;

        static {
            int[] iArr = new int[EncodeStrategy.values().length];
            f7771c = iArr;
            try {
                iArr[EncodeStrategy.SOURCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f7771c[EncodeStrategy.TRANSFORMED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            int[] iArr2 = new int[Stage.values().length];
            f7770b = iArr2;
            try {
                iArr2[Stage.RESOURCE_CACHE.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f7770b[Stage.DATA_CACHE.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f7770b[Stage.SOURCE.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f7770b[Stage.FINISHED.ordinal()] = 4;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f7770b[Stage.INITIALIZE.ordinal()] = 5;
            } catch (NoSuchFieldError unused7) {
            }
            int[] iArr3 = new int[RunReason.values().length];
            f7769a = iArr3;
            try {
                iArr3[RunReason.INITIALIZE.ordinal()] = 1;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f7769a[RunReason.SWITCH_TO_SOURCE_SERVICE.ordinal()] = 2;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f7769a[RunReason.DECODE_DATA.ordinal()] = 3;
            } catch (NoSuchFieldError unused10) {
            }
        }
    }

    interface b<R> {
        void a(DecodeJob<?> decodeJob);

        void b(g73<R> g73Var, DataSource dataSource, boolean z);

        void c(GlideException glideException);
    }

    private final class c<Z> implements g.a<Z> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final DataSource f7772a;

        c(DataSource dataSource) {
            this.f7772a = dataSource;
        }

        @Override // com.bumptech.glide.load.engine.g.a
        @NonNull
        public g73<Z> a(@NonNull g73<Z> g73Var) {
            return DecodeJob.this.w(this.f7772a, g73Var);
        }
    }

    private static class d<Z> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private ct1 f7774a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private m73<Z> f7775b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private p<Z> f7776c;

        d() {
        }

        void a() {
            this.f7774a = null;
            this.f7775b = null;
            this.f7776c = null;
        }

        void b(e eVar, po2 po2Var) {
            sa1.a("DecodeJob.encode");
            try {
                eVar.a().b(this.f7774a, new com.bumptech.glide.load.engine.d(this.f7775b, this.f7776c, po2Var));
            } finally {
                this.f7776c.g();
                sa1.e();
            }
        }

        boolean c() {
            return this.f7776c != null;
        }

        /* JADX WARN: Multi-variable type inference failed */
        <X> void d(ct1 ct1Var, m73<X> m73Var, p<X> pVar) {
            this.f7774a = ct1Var;
            this.f7775b = m73Var;
            this.f7776c = pVar;
        }
    }

    interface e {
        mi0 a();
    }

    private static class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f7777a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f7778b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f7779c;

        f() {
        }

        private boolean a(boolean z) {
            return (this.f7779c || z || this.f7778b) && this.f7777a;
        }

        synchronized boolean b() {
            this.f7778b = true;
            return a(false);
        }

        synchronized boolean c() {
            this.f7779c = true;
            return a(false);
        }

        synchronized boolean d(boolean z) {
            this.f7777a = true;
            return a(z);
        }

        synchronized void e() {
            this.f7778b = false;
            this.f7777a = false;
            this.f7779c = false;
        }
    }

    DecodeJob(e eVar, Pools.Pool<DecodeJob<?>> pool) {
        this.d = eVar;
        this.e = pool;
    }

    private void A() {
        this.w = Thread.currentThread();
        this.t = nz1.b();
        boolean zB = false;
        while (!this.E && this.C != null && !(zB = this.C.b())) {
            this.r = l(this.r);
            this.C = k();
            if (this.r == Stage.SOURCE) {
                z(RunReason.SWITCH_TO_SOURCE_SERVICE);
                return;
            }
        }
        if ((this.r == Stage.FINISHED || this.E) && !zB) {
            t();
        }
    }

    private <Data, ResourceType> g73<R> B(Data data, DataSource dataSource, o<Data, ResourceType, R> oVar) throws GlideException {
        po2 po2VarM = m(dataSource);
        com.bumptech.glide.load.data.a<Data> aVarL = this.h.i().l(data);
        try {
            return oVar.a(aVarL, po2VarM, this.l, this.m, new c(dataSource));
        } finally {
            aVarL.b();
        }
    }

    private void C() {
        int i = a.f7769a[this.s.ordinal()];
        if (i == 1) {
            this.r = l(Stage.INITIALIZE);
            this.C = k();
            A();
        } else if (i == 2) {
            A();
        } else {
            if (i == 3) {
                j();
                return;
            }
            throw new IllegalStateException("Unrecognized run reason: " + this.s);
        }
    }

    private void M() {
        Throwable th;
        this.f7768c.c();
        if (!this.D) {
            this.D = true;
            return;
        }
        if (this.f7767b.isEmpty()) {
            th = null;
        } else {
            List<Throwable> list = this.f7767b;
            th = list.get(list.size() - 1);
        }
        throw new IllegalStateException("Already notified", th);
    }

    private <Data> g73<R> h(q70<?> q70Var, Data data, DataSource dataSource) throws GlideException {
        if (data == null) {
            q70Var.b();
            return null;
        }
        try {
            long jB = nz1.b();
            g73<R> g73VarI = i(data, dataSource);
            if (Log.isLoggable("DecodeJob", 2)) {
                p("Decoded result " + g73VarI, jB);
            }
            return g73VarI;
        } finally {
            q70Var.b();
        }
    }

    private <Data> g73<R> i(Data data, DataSource dataSource) throws GlideException {
        return B(data, dataSource, this.f7766a.h(data.getClass()));
    }

    private void j() {
        g73<R> g73VarH;
        if (Log.isLoggable("DecodeJob", 2)) {
            q("Retrieved data", this.t, "data: " + this.z + ", cache key: " + this.x + ", fetcher: " + this.B);
        }
        try {
            g73VarH = h(this.B, this.z, this.A);
        } catch (GlideException e2) {
            e2.setLoggingDetails(this.y, this.A);
            this.f7767b.add(e2);
            g73VarH = null;
        }
        if (g73VarH != null) {
            s(g73VarH, this.A, this.F);
        } else {
            A();
        }
    }

    private com.bumptech.glide.load.engine.e k() {
        int i = a.f7770b[this.r.ordinal()];
        if (i == 1) {
            return new q(this.f7766a, this);
        }
        if (i == 2) {
            return new com.bumptech.glide.load.engine.b(this.f7766a, this);
        }
        if (i == 3) {
            return new t(this.f7766a, this);
        }
        if (i == 4) {
            return null;
        }
        throw new IllegalStateException("Unrecognized stage: " + this.r);
    }

    private Stage l(Stage stage) {
        int i = a.f7770b[stage.ordinal()];
        if (i == 1) {
            return this.n.a() ? Stage.DATA_CACHE : l(Stage.DATA_CACHE);
        }
        if (i == 2) {
            return this.u ? Stage.FINISHED : Stage.SOURCE;
        }
        if (i == 3 || i == 4) {
            return Stage.FINISHED;
        }
        if (i == 5) {
            return this.n.b() ? Stage.RESOURCE_CACHE : l(Stage.RESOURCE_CACHE);
        }
        throw new IllegalArgumentException("Unrecognized stage: " + stage);
    }

    @NonNull
    private po2 m(DataSource dataSource) {
        po2 po2Var = this.o;
        if (Build.VERSION.SDK_INT < 26) {
            return po2Var;
        }
        boolean z = dataSource == DataSource.RESOURCE_DISK_CACHE || this.f7766a.x();
        rn2<Boolean> rn2Var = com.bumptech.glide.load.resource.bitmap.a.j;
        Boolean bool = (Boolean) po2Var.c(rn2Var);
        if (bool != null && (!bool.booleanValue() || z)) {
            return po2Var;
        }
        po2 po2Var2 = new po2();
        po2Var2.d(this.o);
        po2Var2.f(rn2Var, Boolean.valueOf(z));
        return po2Var2;
    }

    private int n() {
        return this.j.ordinal();
    }

    private void p(String str, long j) {
        q(str, j, null);
    }

    private void q(String str, long j, String str2) {
        String str3;
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(" in ");
        sb.append(nz1.a(j));
        sb.append(", load key: ");
        sb.append(this.k);
        if (str2 != null) {
            str3 = ", " + str2;
        } else {
            str3 = "";
        }
        sb.append(str3);
        sb.append(", thread: ");
        sb.append(Thread.currentThread().getName());
        Log.v("DecodeJob", sb.toString());
    }

    private void r(g73<R> g73Var, DataSource dataSource, boolean z) {
        M();
        this.p.b(g73Var, dataSource, z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void s(g73<R> g73Var, DataSource dataSource, boolean z) {
        p pVar;
        sa1.a("DecodeJob.notifyEncodeAndRelease");
        try {
            if (g73Var instanceof zk1) {
                ((zk1) g73Var).initialize();
            }
            if (this.f.c()) {
                g73Var = p.e(g73Var);
                pVar = g73Var;
            } else {
                pVar = 0;
            }
            r(g73Var, dataSource, z);
            this.r = Stage.ENCODE;
            try {
                if (this.f.c()) {
                    this.f.b(this.d, this.o);
                }
                u();
            } finally {
                if (pVar != 0) {
                    pVar.g();
                }
            }
        } finally {
            sa1.e();
        }
    }

    private void t() {
        M();
        this.p.c(new GlideException("Failed to load resource", new ArrayList(this.f7767b)));
        v();
    }

    private void u() {
        if (this.g.b()) {
            y();
        }
    }

    private void v() {
        if (this.g.c()) {
            y();
        }
    }

    private void y() {
        this.g.e();
        this.f.a();
        this.f7766a.a();
        this.D = false;
        this.h = null;
        this.i = null;
        this.o = null;
        this.j = null;
        this.k = null;
        this.p = null;
        this.r = null;
        this.C = null;
        this.w = null;
        this.x = null;
        this.z = null;
        this.A = null;
        this.B = null;
        this.t = 0L;
        this.E = false;
        this.v = null;
        this.f7767b.clear();
        this.e.release(this);
    }

    private void z(RunReason runReason) {
        this.s = runReason;
        this.p.a(this);
    }

    boolean N() {
        Stage stageL = l(Stage.INITIALIZE);
        return stageL == Stage.RESOURCE_CACHE || stageL == Stage.DATA_CACHE;
    }

    @Override // com.bumptech.glide.load.engine.e.a
    public void a(ct1 ct1Var, Object obj, q70<?> q70Var, DataSource dataSource, ct1 ct1Var2) {
        this.x = ct1Var;
        this.z = obj;
        this.B = q70Var;
        this.A = dataSource;
        this.y = ct1Var2;
        this.F = ct1Var != this.f7766a.c().get(0);
        if (Thread.currentThread() != this.w) {
            z(RunReason.DECODE_DATA);
            return;
        }
        sa1.a("DecodeJob.decodeFromRetrievedData");
        try {
            j();
        } finally {
            sa1.e();
        }
    }

    @Override // com.bumptech.glide.load.engine.e.a
    public void c(ct1 ct1Var, Exception exc, q70<?> q70Var, DataSource dataSource) {
        q70Var.b();
        GlideException glideException = new GlideException("Fetching data failed", exc);
        glideException.setLoggingDetails(ct1Var, dataSource, q70Var.a());
        this.f7767b.add(glideException);
        if (Thread.currentThread() != this.w) {
            z(RunReason.SWITCH_TO_SOURCE_SERVICE);
        } else {
            A();
        }
    }

    @Override // vu0.f
    @NonNull
    public gp3 d() {
        return this.f7768c;
    }

    @Override // com.bumptech.glide.load.engine.e.a
    public void e() {
        z(RunReason.SWITCH_TO_SOURCE_SERVICE);
    }

    public void f() {
        this.E = true;
        com.bumptech.glide.load.engine.e eVar = this.C;
        if (eVar != null) {
            eVar.cancel();
        }
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public int compareTo(@NonNull DecodeJob<?> decodeJob) {
        int iN = n() - decodeJob.n();
        return iN == 0 ? this.q - decodeJob.q : iN;
    }

    DecodeJob<R> o(com.bumptech.glide.c cVar, Object obj, k kVar, ct1 ct1Var, int i, int i2, Class<?> cls, Class<R> cls2, Priority priority, qi0 qi0Var, Map<Class<?>, b04<?>> map, boolean z, boolean z2, boolean z3, po2 po2Var, b<R> bVar, int i3) {
        this.f7766a.v(cVar, obj, ct1Var, i, i2, qi0Var, cls, cls2, priority, po2Var, map, z, z2, this.d);
        this.h = cVar;
        this.i = ct1Var;
        this.j = priority;
        this.k = kVar;
        this.l = i;
        this.m = i2;
        this.n = qi0Var;
        this.u = z3;
        this.o = po2Var;
        this.p = bVar;
        this.q = i3;
        this.s = RunReason.INITIALIZE;
        this.v = obj;
        return this;
    }

    @Override // java.lang.Runnable
    public void run() {
        sa1.c("DecodeJob#run(reason=%s, model=%s)", this.s, this.v);
        q70<?> q70Var = this.B;
        try {
            try {
                try {
                    if (this.E) {
                        t();
                        if (q70Var != null) {
                            q70Var.b();
                        }
                        sa1.e();
                        return;
                    }
                    C();
                    if (q70Var != null) {
                        q70Var.b();
                    }
                    sa1.e();
                } catch (CallbackException e2) {
                    throw e2;
                }
            } catch (Throwable th) {
                if (Log.isLoggable("DecodeJob", 3)) {
                    Log.d("DecodeJob", "DecodeJob threw unexpectedly, isCancelled: " + this.E + ", stage: " + this.r, th);
                }
                if (this.r != Stage.ENCODE) {
                    this.f7767b.add(th);
                    t();
                }
                if (!this.E) {
                    throw th;
                }
                throw th;
            }
        } catch (Throwable th2) {
            if (q70Var != null) {
                q70Var.b();
            }
            sa1.e();
            throw th2;
        }
    }

    @NonNull
    <Z> g73<Z> w(DataSource dataSource, @NonNull g73<Z> g73Var) {
        g73<Z> g73VarA;
        b04<Z> b04Var;
        EncodeStrategy encodeStrategyB;
        ct1 cVar;
        Class<?> cls = g73Var.get().getClass();
        m73<Z> m73VarN = null;
        if (dataSource != DataSource.RESOURCE_DISK_CACHE) {
            b04<Z> b04VarS = this.f7766a.s(cls);
            b04Var = b04VarS;
            g73VarA = b04VarS.a(this.h, g73Var, this.l, this.m);
        } else {
            g73VarA = g73Var;
            b04Var = null;
        }
        if (!g73Var.equals(g73VarA)) {
            g73Var.a();
        }
        if (this.f7766a.w(g73VarA)) {
            m73VarN = this.f7766a.n(g73VarA);
            encodeStrategyB = m73VarN.b(this.o);
        } else {
            encodeStrategyB = EncodeStrategy.NONE;
        }
        m73 m73Var = m73VarN;
        if (!this.n.d(!this.f7766a.y(this.x), dataSource, encodeStrategyB)) {
            return g73VarA;
        }
        if (m73Var == null) {
            throw new Registry.NoResultEncoderAvailableException(g73VarA.get().getClass());
        }
        int i = a.f7771c[encodeStrategyB.ordinal()];
        if (i == 1) {
            cVar = new com.bumptech.glide.load.engine.c(this.x, this.i);
        } else {
            if (i != 2) {
                throw new IllegalArgumentException("Unknown strategy: " + encodeStrategyB);
            }
            cVar = new r(this.f7766a.b(), this.x, this.i, this.l, this.m, b04Var, cls, this.o);
        }
        p pVarE = p.e(g73VarA);
        this.f.d(cVar, m73Var, pVarE);
        return pVarE;
    }

    void x(boolean z) {
        if (this.g.d(z)) {
            y();
        }
    }
}
