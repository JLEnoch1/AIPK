package defpackage;

import android.os.Environment;
import android.os.Handler;
import android.os.Looper;
import androidx.annotation.NonNull;
import com.ss.android.socialbase.downloader.ae.cw;
import com.ss.android.socialbase.downloader.az.m;
import com.ss.android.socialbase.downloader.j.j;
import com.ss.android.socialbase.downloader.jy.j;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class ry4 implements g65 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Handler f26033a = new Handler(Looper.getMainLooper());

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ij5.d().j(5, ij5.getContext(), null, "无网络，请检查网络设置", null, 0);
        }
    }

    class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ j f26035a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ dz4 f26036b;

        b(j jVar, dz4 dz4Var) {
            this.f26035a = jVar;
            this.f26036b = dz4Var;
        }

        @Override // java.lang.Runnable
        public void run() {
            ij5.d().j(2, ij5.getContext(), this.f26036b, this.f26035a.j("no_enough_space_toast_text", "您的存储空间不足，请清理后再试"), null, 0);
        }
    }

    class c implements j.InterfaceC0618j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ml5 f26038a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ long f26039b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ long f26040c;
        final /* synthetic */ double d;
        final /* synthetic */ cw e;

        c(ml5 ml5Var, long j, long j2, double d, cw cwVar) {
            this.f26038a = ml5Var;
            this.f26039b = j;
            this.f26040c = j2;
            this.d = d;
            this.e = cwVar;
        }

        @Override // com.ss.android.socialbase.downloader.j.j.InterfaceC0618j
        public void cw() {
        }

        @Override // com.ss.android.socialbase.downloader.j.j.InterfaceC0618j
        public void xt() {
            if (wa5.M(this.f26038a)) {
                com.ss.android.socialbase.downloader.j.j.j().xt(this);
                return;
            }
            long j = this.f26039b;
            if (j <= -1 || this.f26040c <= -1 || j >= this.d) {
                return;
            }
            u95.a().q("clean_space_install", jf5.e("install_no_enough_space"), this.f26038a);
            if (jf5.q(this.e, ((long) this.d) - this.f26039b)) {
                com.ss.android.socialbase.downloader.j.j.j().xt(this);
                this.f26038a.e(true);
            }
        }
    }

    private void a(@NonNull cw cwVar) {
        if (ui5.o(cwVar.ae())) {
            mc5.c().k(new nl5(cwVar));
        }
    }

    private void b(cw cwVar, ml5 ml5Var) {
        long jI = wa5.i(Environment.getDataDirectory(), -1L);
        long jMin = Math.min(524288000L, wa5.h(Environment.getDataDirectory()) / 10);
        long jKa = cwVar.ka();
        double d = (jKa * 2.5d) + jMin;
        if (jI > -1 && jKa > -1) {
            double d2 = jI;
            if (d2 < d && d - d2 > jf5.s()) {
                jf5.f(cwVar.ae());
            }
        }
        com.ss.android.socialbase.downloader.j.j.j().j(new c(ml5Var, jI, jKa, d, cwVar));
    }

    @Override // defpackage.g65
    public void j(cw cwVar, com.ss.android.socialbase.downloader.up.j jVar, int i) {
        com.ss.android.socialbase.downloader.up.j jVar2;
        if (cwVar == null) {
            return;
        }
        if (i == -1 && jVar != null) {
            JSONObject jSONObject = new JSONObject();
            cd5.a(cwVar, jSONObject);
            k95.f(jSONObject, cwVar);
            bf5.c("download_failed", jSONObject.toString());
        }
        ml5 ml5VarG = lc5.e().g(cwVar);
        if (ml5VarG == null) {
            return;
        }
        try {
            if (i != -1) {
                if (i == -3) {
                    k95.l(cwVar, ml5VarG);
                    return;
                }
                if (i == 2001) {
                    k95.e().m(cwVar, ml5VarG, 2001);
                    return;
                } else {
                    if (i == 11) {
                        k95.e().m(cwVar, ml5VarG, 2000);
                        if (ml5VarG.G()) {
                            return;
                        }
                        b(cwVar, ml5VarG);
                        return;
                    }
                    return;
                }
            }
            if (jVar != null) {
                if (com.ss.android.socialbase.downloader.jy.j.j(cwVar.ae()).j("toast_without_network", 0) == 1 && jVar.j() == 1049) {
                    this.f26033a.post(new a());
                }
                if (m.tl(jVar)) {
                    ij5.v();
                    u95.a().l("download_failed_for_space", ml5VarG);
                    if (!ml5VarG.F()) {
                        u95.a().l("download_can_restart", ml5VarG);
                        a(cwVar);
                    }
                    ij5.v();
                    dz4 dz4VarC = lc5.e().c(ml5VarG.xt());
                    if (dz4VarC != null && dz4VarC.qv()) {
                        com.ss.android.socialbase.downloader.jy.j jVarJ = com.ss.android.socialbase.downloader.jy.j.j(cwVar.ae());
                        if (jVarJ.j("show_no_enough_space_toast", 0) == 1) {
                            this.f26033a.post(new b(jVarJ, dz4VarC));
                        }
                    }
                }
                jVar2 = new com.ss.android.socialbase.downloader.up.j(jVar.j(), wa5.p(jVar.getMessage(), ij5.f().optInt("exception_msg_length", 500)));
            } else {
                jVar2 = null;
            }
            u95.a().u(cwVar, jVar2);
            b65.c().i(cwVar, jVar, "");
        } catch (Exception e) {
            ij5.w().j(e, "onAppDownloadMonitorSend");
        }
    }
}
