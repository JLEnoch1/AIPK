package defpackage;

import androidx.annotation.NonNull;
import com.baidu.mapapi.SDKInitializer;
import com.ss.android.socialbase.downloader.ae.cw;
import com.ss.android.socialbase.downloader.downloader.ae;
import com.ss.android.socialbase.downloader.jy.j;
import com.ss.android.socialbase.downloader.notification.xt;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class gh5 {

    class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f21559a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ ml5 f21560b;

        a(int i, ml5 ml5Var) {
            this.f21559a = i;
            this.f21560b = ml5Var;
        }

        @Override // java.lang.Runnable
        public void run() {
            cw cwVarTl = ae.xt(ij5.getContext()).tl(this.f21559a);
            JSONObject jSONObject = new JSONObject();
            wa5.u(jSONObject, "ttdownloader_type", 1);
            cd5.a(cwVarTl, jSONObject);
            if (cwVarTl == null || -2 != cwVarTl.v() || cwVarTl.qb()) {
                wa5.u(jSONObject, SDKInitializer.SDK_BROADTCAST_INTENT_EXTRA_INFO_KEY_ERROR_CODE, 1001);
            } else {
                gh5.this.e(this.f21559a, this.f21560b, jSONObject);
            }
            u95.a().x("download_notification_try_show", jSONObject, this.f21560b);
        }
    }

    class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f21562a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ ml5 f21563b;

        b(int i, ml5 ml5Var) {
            this.f21562a = i;
            this.f21563b = ml5Var;
        }

        @Override // java.lang.Runnable
        public void run() {
            cw cwVarTl = ae.xt(ij5.getContext()).tl(this.f21562a);
            JSONObject jSONObject = new JSONObject();
            wa5.u(jSONObject, "ttdownloader_type", 2);
            cd5.a(cwVarTl, jSONObject);
            if (wa5.M(this.f21563b)) {
                wa5.u(jSONObject, SDKInitializer.SDK_BROADTCAST_INTENT_EXTRA_INFO_KEY_ERROR_CODE, 1002);
            } else {
                gh5.this.e(this.f21562a, this.f21563b, jSONObject);
            }
            u95.a().x("download_notification_try_show", jSONObject, this.f21563b);
        }
    }

    class c implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f21565a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ ml5 f21566b;

        c(int i, ml5 ml5Var) {
            this.f21565a = i;
            this.f21566b = ml5Var;
        }

        @Override // java.lang.Runnable
        public void run() {
            cw cwVarTl = ae.xt(ij5.getContext()).tl(this.f21565a);
            JSONObject jSONObject = new JSONObject();
            wa5.u(jSONObject, "ttdownloader_type", 3);
            cd5.a(cwVarTl, jSONObject);
            if (wa5.d(this.f21566b.up())) {
                wa5.u(jSONObject, SDKInitializer.SDK_BROADTCAST_INTENT_EXTRA_INFO_KEY_ERROR_CODE, 1003);
            } else {
                gh5.this.e(this.f21565a, this.f21566b, jSONObject);
            }
            u95.a().x("download_notification_try_show", jSONObject, this.f21566b);
        }
    }

    private static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static gh5 f21568a = new gh5(null);
    }

    /* synthetic */ gh5(a aVar) {
        this();
    }

    private void b(@NonNull ml5 ml5Var, long j) {
        int iMi = ml5Var.mi();
        if (j.j(iMi).xt("notification_opt_2") != 1) {
            return;
        }
        d(iMi);
        mc5.c().e(new b(iMi, ml5Var), j * 1000);
    }

    public static gh5 c() {
        return d.f21568a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e(int i, ml5 ml5Var, JSONObject jSONObject) {
        if (!if5.e()) {
            wa5.u(jSONObject, SDKInitializer.SDK_BROADTCAST_INTENT_EXTRA_INFO_KEY_ERROR_CODE, 1004);
            return;
        }
        cw cwVarTl = ae.xt(ij5.getContext()).tl(i);
        if (cwVarTl == null) {
            wa5.u(jSONObject, SDKInitializer.SDK_BROADTCAST_INTENT_EXTRA_INFO_KEY_ERROR_CODE, 1005);
            return;
        }
        if (xt.j().up(i) != null) {
            xt.j().m(i);
        }
        ja5 ja5Var = new ja5(ij5.getContext(), i, cwVarTl.g(), cwVarTl.qv(), cwVarTl.tl(), cwVarTl.h());
        ja5Var.j(cwVarTl.uq());
        ja5Var.xt(cwVarTl.ka());
        ja5Var.j(cwVarTl.i(), null, false, false);
        xt.j().j(ja5Var);
        ja5Var.j((com.ss.android.socialbase.downloader.up.j) null, false);
        u95.a().x("download_notification_show", jSONObject, ml5Var);
    }

    private void m(@NonNull ml5 ml5Var, long j) {
        int iMi = ml5Var.mi();
        if (j.j(iMi).xt("notification_opt_2") != 1) {
            return;
        }
        d(iMi);
        mc5.c().e(new a(iMi, ml5Var), j * 1000);
    }

    public void a(@NonNull ml5 ml5Var) {
        b(ml5Var, 5L);
    }

    public void d(int i) {
        cw cwVarTl;
        if (com.ss.android.socialbase.appdownloader.up.cw.d().b(i) != null || (cwVarTl = ae.xt(ij5.getContext()).tl(i)) == null) {
            return;
        }
        com.ss.android.socialbase.appdownloader.up.cw.d().f(i, cwVarTl.et());
    }

    public void g(ml5 ml5Var) {
        m(ml5Var, 5L);
    }

    public void h(@NonNull ml5 ml5Var, long j) {
        int iMi = ml5Var.mi();
        if (j.j(iMi).xt("notification_opt_2") != 1) {
            return;
        }
        d(iMi);
        mc5.c().e(new c(iMi, ml5Var), j * 1000);
    }

    public void i(@NonNull ml5 ml5Var) {
        h(ml5Var, j.j(ml5Var.mi()).j("noti_open_delay_secs", 5));
    }

    public void j(@NonNull ml5 ml5Var) {
        b(ml5Var, j.j(ml5Var.mi()).j("noti_install_delay_secs", 5));
    }

    public void k(@NonNull ml5 ml5Var) {
        h(ml5Var, 5L);
    }

    public void l(ml5 ml5Var) {
        if (ml5Var == null) {
            return;
        }
        m(ml5Var, j.j(ml5Var.mi()).j("noti_continue_delay_secs", 5));
    }

    private gh5() {
    }
}
