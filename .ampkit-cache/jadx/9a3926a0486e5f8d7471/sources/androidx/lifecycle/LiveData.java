package androidx.lifecycle;

import androidx.lifecycle.c;
import java.util.Map;
import k.b;

/* JADX INFO: loaded from: classes.dex */
public abstract class LiveData {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    static final Object f1960j = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Object f1961a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private k.b f1962b = new k.b();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f1963c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private volatile Object f1964d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    volatile Object f1965e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f1966f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f1967g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f1968h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Runnable f1969i;

    class LifecycleBoundObserver extends androidx.lifecycle.LiveData.b implements d {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final f f1970d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ LiveData f1971e;

        @Override // androidx.lifecycle.d
        public void a(f fVar, c.a aVar) {
            if (this.f1970d.h().b() == c.b.DESTROYED) {
                this.f1971e.f(null);
            } else {
                b(d());
            }
        }

        void c() {
            this.f1970d.h().c(this);
        }

        boolean d() {
            return this.f1970d.h().b().isAtLeast(c.b.STARTED);
        }
    }

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Object obj;
            synchronized (LiveData.this.f1961a) {
                obj = LiveData.this.f1965e;
                LiveData.this.f1965e = LiveData.f1960j;
            }
            LiveData.this.g(obj);
        }
    }

    private abstract class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        boolean f1973a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f1974b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ LiveData f1975c;

        void b(boolean z5) {
            if (z5 == this.f1973a) {
                return;
            }
            this.f1973a = z5;
            LiveData liveData = this.f1975c;
            int i6 = liveData.f1963c;
            boolean z6 = i6 == 0;
            liveData.f1963c = i6 + (z5 ? 1 : -1);
            if (z6 && z5) {
                liveData.d();
            }
            LiveData liveData2 = this.f1975c;
            if (liveData2.f1963c == 0 && !this.f1973a) {
                liveData2.e();
            }
            if (this.f1973a) {
                this.f1975c.c(this);
            }
        }

        abstract void c();

        abstract boolean d();
    }

    public LiveData() {
        Object obj = f1960j;
        this.f1964d = obj;
        this.f1965e = obj;
        this.f1966f = -1;
        this.f1969i = new a();
    }

    private static void a(String str) {
        if (j.a.d().b()) {
            return;
        }
        throw new IllegalStateException("Cannot invoke " + str + " on a background thread");
    }

    private void b(b bVar) {
        if (bVar.f1973a) {
            if (!bVar.d()) {
                bVar.b(false);
                return;
            }
            int i6 = bVar.f1974b;
            int i7 = this.f1966f;
            if (i6 >= i7) {
                return;
            }
            bVar.f1974b = i7;
            throw null;
        }
    }

    void c(b bVar) {
        if (this.f1967g) {
            this.f1968h = true;
            return;
        }
        this.f1967g = true;
        do {
            this.f1968h = false;
            if (bVar != null) {
                b(bVar);
                bVar = null;
            } else {
                b.d dVarC = this.f1962b.c();
                while (dVarC.hasNext()) {
                    b((b) ((Map.Entry) dVarC.next()).getValue());
                    if (this.f1968h) {
                        break;
                    }
                }
            }
        } while (this.f1968h);
        this.f1967g = false;
    }

    protected void d() {
    }

    protected void e() {
    }

    public void f(k kVar) {
        a("removeObserver");
        b bVar = (b) this.f1962b.f(kVar);
        if (bVar == null) {
            return;
        }
        bVar.c();
        bVar.b(false);
    }

    protected void g(Object obj) {
        a("setValue");
        this.f1966f++;
        this.f1964d = obj;
        c(null);
    }
}
