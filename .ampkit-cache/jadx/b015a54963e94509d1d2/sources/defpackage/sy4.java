package defpackage;

import com.ss.android.socialbase.downloader.ae.cw;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes5.dex */
public class sy4 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile sy4 f26345b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ConcurrentHashMap<Long, Runnable> f26346a;

    class a implements dg5 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ hi5 f26347a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f26348b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ dz4 f26349c;

        a(hi5 hi5Var, int i, dz4 dz4Var) {
            this.f26347a = hi5Var;
            this.f26348b = i;
            this.f26349c = dz4Var;
        }

        @Override // defpackage.dg5
        public void j(boolean z) {
            sy4.this.d(this.f26347a, z, this.f26348b, this.f26349c);
        }
    }

    public sy4() {
        this.f26346a = null;
        this.f26346a = new ConcurrentHashMap<>();
    }

    public static sy4 a() {
        if (f26345b == null) {
            synchronized (sy4.class) {
                if (f26345b == null) {
                    f26345b = new sy4();
                }
            }
        }
        return f26345b;
    }

    private void b(long j, boolean z, int i) {
        u95.a().f(j, z, i);
        if (z) {
            ij5.C();
        }
    }

    public static boolean e(cw cwVar) {
        return cwVar == null || cwVar.i() == 0 || cwVar.i() == -4;
    }

    public void c(hi5 hi5Var, int i, dz4 dz4Var) {
        gi5.b().d(new a(hi5Var, i, dz4Var), f());
    }

    public void d(hi5 hi5Var, boolean z, int i, dz4 dz4Var) {
        if (dz4Var instanceof jz4) {
            ((jz4) dz4Var).e(3);
        }
        long jR = dz4Var.r();
        if (i == 4) {
            if (z) {
                b(jR, true, 2);
                return;
            } else {
                b(jR, false, 2);
                hi5Var.X(false);
                return;
            }
        }
        if (i == 5) {
            if (z) {
                b(jR, true, 1);
                return;
            } else {
                b(jR, false, 1);
                hi5Var.n(false);
                return;
            }
        }
        if (i != 7) {
            return;
        }
        Runnable runnableRemove = this.f26346a.remove(Long.valueOf(jR));
        if (z) {
            u95.a().c(jR, 1);
            b(jR, true, 1);
        } else {
            if (runnableRemove != null) {
                b65.c().s().post(runnableRemove);
            }
            b(jR, false, 1);
        }
    }

    public long f() {
        return ij5.f().optLong("quick_app_check_internal", 1200L);
    }
}
