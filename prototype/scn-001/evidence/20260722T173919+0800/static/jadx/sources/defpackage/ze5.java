package defpackage;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.MainThread;
import com.ss.android.socialbase.downloader.downloader.ae;
import com.ss.android.socialbase.downloader.downloader.cw;

/* JADX INFO: loaded from: classes5.dex */
public class ze5 {
    private static volatile ze5 f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final v95 f28679a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b65 f28680b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final la5 f28681c;
    private kl5 d;
    private long e;

    static class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Context f28682a;

        a(Context context) {
            this.f28682a = context;
        }

        @Override // java.lang.Runnable
        public void run() {
            ze5 unused = ze5.f = new ze5(this.f28682a, null);
        }
    }

    class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f28683a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f28684b;

        b(String str, int i) {
            this.f28683a = str;
            this.f28684b = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            ze5.this.q().m(this.f28683a, this.f28684b);
        }
    }

    class c implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f28686a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f28687b;

        c(String str, boolean z) {
            this.f28686a = str;
            this.f28687b = z;
        }

        @Override // java.lang.Runnable
        public void run() {
            ze5.this.q().q(this.f28686a, this.f28687b);
        }
    }

    class d implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Context f28689a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f28690b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ eg5 f28691c;
        final /* synthetic */ dz4 d;

        d(Context context, int i, eg5 eg5Var, dz4 dz4Var) {
            this.f28689a = context;
            this.f28690b = i;
            this.f28691c = eg5Var;
            this.d = dz4Var;
        }

        @Override // java.lang.Runnable
        public void run() {
            ze5.this.q().f(this.f28689a, this.f28690b, this.f28691c, this.d);
        }
    }

    class e implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f28692a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ long f28693b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f28694c;
        final /* synthetic */ al5 d;
        final /* synthetic */ w95 e;
        final /* synthetic */ ly4 f;
        final /* synthetic */ v75 g;

        e(String str, long j, int i, al5 al5Var, w95 w95Var, ly4 ly4Var, v75 v75Var) {
            this.f28692a = str;
            this.f28693b = j;
            this.f28694c = i;
            this.d = al5Var;
            this.e = w95Var;
            this.f = ly4Var;
            this.g = v75Var;
        }

        @Override // java.lang.Runnable
        public void run() {
            ze5.this.q().o(this.f28692a, this.f28693b, this.f28694c, this.d, this.e, this.f, this.g);
        }
    }

    class f implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f28695a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ long f28696b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f28697c;
        final /* synthetic */ al5 d;
        final /* synthetic */ w95 e;

        f(String str, long j, int i, al5 al5Var, w95 w95Var) {
            this.f28695a = str;
            this.f28696b = j;
            this.f28697c = i;
            this.d = al5Var;
            this.e = w95Var;
        }

        @Override // java.lang.Runnable
        public void run() {
            ze5.this.q().n(this.f28695a, this.f28696b, this.f28697c, this.d, this.e);
        }
    }

    class g implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f28698a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ long f28699b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f28700c;
        final /* synthetic */ al5 d;
        final /* synthetic */ w95 e;
        final /* synthetic */ v75 f;

        g(String str, long j, int i, al5 al5Var, w95 w95Var, v75 v75Var) {
            this.f28698a = str;
            this.f28699b = j;
            this.f28700c = i;
            this.d = al5Var;
            this.e = w95Var;
            this.f = v75Var;
        }

        @Override // java.lang.Runnable
        public void run() {
            ze5.this.q().p(this.f28698a, this.f28699b, this.f28700c, this.d, this.e, this.f);
        }
    }

    /* synthetic */ ze5(Context context, a aVar) {
        this(context);
    }

    public static ze5 f(Context context) {
        if (f == null) {
            synchronized (ze5.class) {
                if (f == null) {
                    tk5.c(new a(context));
                }
            }
        }
        return f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public b65 q() {
        return this.f28680b;
    }

    private void v(Context context) {
        ij5.j(context);
        ae.xt(ij5.getContext());
        lc5.e().v();
        com.ss.android.socialbase.appdownloader.a.L().t(ij5.getContext(), "misc_config", new rq4(), new dd5(context), new ry4());
        hf5 hf5Var = new hf5();
        com.ss.android.socialbase.appdownloader.a.L().E(hf5Var);
        ae.xt(context).j(hf5Var);
        com.ss.android.socialbase.appdownloader.a.L().y(new zj5());
        cw.j(new vi5());
        com.ss.android.socialbase.appdownloader.a.L().D(uy4.b());
    }

    public void a() {
        mc5.c().g();
    }

    public void b() {
        this.e = System.currentTimeMillis();
    }

    public com.ss.android.socialbase.downloader.ae.cw c(String str, String str2, boolean z) {
        return (TextUtils.isEmpty(str2) && z) ? t(str) : ae.xt(ij5.getContext()).xt(str, str2);
    }

    public v95 d() {
        return this.f28679a;
    }

    public v95 e(String str) {
        rh5.a().b();
        return this.f28679a;
    }

    @MainThread
    public void h(Context context, int i, eg5 eg5Var, dz4 dz4Var) {
        tk5.c(new d(context, i, eg5Var, dz4Var));
    }

    public void i(x95 x95Var) {
        q().l(x95Var);
    }

    @MainThread
    public void j(String str, int i) {
        tk5.c(new b(str, i));
    }

    @MainThread
    public void k(String str, long j, int i, al5 al5Var, w95 w95Var) {
        tk5.c(new f(str, j, i, al5Var, w95Var));
    }

    @MainThread
    public void l(String str, long j, int i, al5 al5Var, w95 w95Var, ly4 ly4Var, v75 v75Var) {
        tk5.c(new e(str, j, i, al5Var, w95Var, ly4Var, v75Var));
    }

    @MainThread
    public void m(String str, long j, int i, al5 al5Var, w95 w95Var, v75 v75Var) {
        tk5.c(new g(str, j, i, al5Var, w95Var, v75Var));
    }

    @MainThread
    public void n(String str, boolean z) {
        tk5.c(new c(str, z));
    }

    public String o() {
        return ij5.I();
    }

    public la5 p() {
        return this.f28681c;
    }

    public kl5 r() {
        if (this.d == null) {
            this.d = qk5.k();
        }
        return this.d;
    }

    public long s() {
        return this.e;
    }

    public com.ss.android.socialbase.downloader.ae.cw t(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return com.ss.android.socialbase.appdownloader.a.L().j(ij5.getContext(), str);
    }

    private ze5(Context context) {
        this.f28680b = b65.c();
        this.f28679a = new sq4();
        this.e = System.currentTimeMillis();
        v(context);
        this.f28681c = k95.e();
    }
}
