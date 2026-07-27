package defpackage;

import com.bytedance.android.live.base.api.push.model.PushUIConfig;
import com.ss.android.socialbase.downloader.j.j;

/* JADX INFO: loaded from: classes5.dex */
public class gi5 implements j.InterfaceC0618j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long f21576a;

    class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ long f21577a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ dg5 f21578b;

        a(long j, dg5 dg5Var) {
            this.f21577a = j;
            this.f21578b = dg5Var;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (!j.j().cw() || System.currentTimeMillis() - gi5.this.f21576a <= this.f21577a) {
                this.f21578b.j(true);
            } else {
                this.f21578b.j(false);
            }
        }
    }

    private static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static gi5 f21580a = new gi5(null);
    }

    /* synthetic */ gi5(a aVar) {
        this();
    }

    public static gi5 b() {
        return b.f21580a;
    }

    public void c(dg5 dg5Var) {
        d(dg5Var, PushUIConfig.dismissTime);
    }

    @Override // com.ss.android.socialbase.downloader.j.j.InterfaceC0618j
    public void cw() {
    }

    public void d(dg5 dg5Var, long j) {
        if (dg5Var == null) {
            return;
        }
        mc5.c().e(new a(j, dg5Var), j);
    }

    public void e(dg5 dg5Var) {
        if (dg5Var == null) {
            return;
        }
        d(dg5Var, ij5.f().optInt("check_an_result_delay", 1200) > 0 ? r0 : 1200);
    }

    @Override // com.ss.android.socialbase.downloader.j.j.InterfaceC0618j
    public void xt() {
        this.f21576a = System.currentTimeMillis();
    }

    private gi5() {
        this.f21576a = 0L;
        j.j().j(this);
    }
}
