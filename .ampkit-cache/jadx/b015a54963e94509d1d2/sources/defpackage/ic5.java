package defpackage;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import androidx.annotation.NonNull;
import com.bytedance.sdk.component.utils.vl;
import com.netease.nimlib.sdk.SDKOptions;
import com.ss.android.socialbase.downloader.j.j;
import com.xiaomi.mipush.sdk.Constants;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class ic5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static Handler f22169a = new Handler(Looper.getMainLooper());

    static class a implements j.InterfaceC0618j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ml5 f22170a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ long f22171b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ oh5 f22172c;

        /* JADX INFO: renamed from: ic5$a$a, reason: collision with other inner class name */
        class RunnableC0685a implements Runnable {
            RunnableC0685a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                boolean zD = wa5.d(a.this.f22170a.up());
                long jK = ic5.k(a.this.f22170a);
                if (!zD || jK >= System.currentTimeMillis() - a.this.f22171b) {
                    long j = ic5.j(a.this.f22170a);
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    a aVar = a.this;
                    if (jCurrentTimeMillis - aVar.f22171b > j) {
                        u95.a().l("deeplink_delay_timeout", a.this.f22170a);
                        return;
                    }
                    aVar.f22170a.N0(true);
                    u95.a().l("deeplink_delay_invoke", a.this.f22170a);
                    a.this.f22172c.j(true);
                    ml5 ml5Var = a.this.f22170a;
                    ic5.l(ml5Var, ic5.h(ml5Var));
                }
            }
        }

        a(ml5 ml5Var, long j, oh5 oh5Var) {
            this.f22170a = ml5Var;
            this.f22171b = j;
            this.f22172c = oh5Var;
        }

        @Override // com.ss.android.socialbase.downloader.j.j.InterfaceC0618j
        public void cw() {
        }

        @Override // com.ss.android.socialbase.downloader.j.j.InterfaceC0618j
        public void xt() {
            j.j().xt(this);
            mc5.c().d(new RunnableC0685a());
        }
    }

    static class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ml5 f22174a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f22175b;

        b(ml5 ml5Var, int i) {
            this.f22174a = ml5Var;
            this.f22175b = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            int i = 1;
            if (!wa5.d(this.f22174a.up())) {
                ic5.l(this.f22174a, this.f22175b - 1);
                return;
            }
            JSONObject jSONObject = new JSONObject();
            try {
                if (!this.f22174a.P()) {
                    i = 2;
                }
                jSONObject.putOpt("deeplink_source", Integer.valueOf(i));
            } catch (JSONException e) {
                vl.j(e);
            }
            u95.a().q("deeplink_success_2", jSONObject, this.f22174a);
        }
    }

    public static boolean b(ml5 ml5Var) {
        return ui5.k(ml5Var).xt("app_link_opt_invoke_switch") == 1;
    }

    private static int c(ml5 ml5Var) {
        return ui5.k(ml5Var).j("app_link_check_delay", 1);
    }

    public static void e(ml5 ml5Var, @NonNull oh5 oh5Var) {
        boolean zXt = j.j().xt();
        if (!zXt && Build.VERSION.SDK_INT >= 29) {
            wa5.c();
        }
        boolean zXt2 = j.j().xt();
        boolean z = !zXt && zXt2;
        if (ml5Var != null) {
            ml5Var.N0(z);
        }
        oh5Var.j(z);
        if (ml5Var == null) {
            return;
        }
        l(ml5Var, h(ml5Var));
        if (zXt2) {
            return;
        }
        j.j().j(new a(ml5Var, System.currentTimeMillis(), oh5Var));
    }

    public static boolean f(ml5 ml5Var) {
        return ui5.k(ml5Var).xt("app_link_opt_switch") == 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int h(ml5 ml5Var) {
        return ui5.k(ml5Var).j("app_link_check_count", 10);
    }

    public static boolean i(ml5 ml5Var) {
        return ui5.k(ml5Var).xt("app_link_opt_dialog_switch") == 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static long j(ml5 ml5Var) {
        return ui5.k(ml5Var).j("app_link_check_timeout", Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL);
    }

    public static long k(ml5 ml5Var) {
        return ml5Var == null ? SDKOptions.MIN_MSG_TYPING_EVENT_INTERVAL : ui5.k(ml5Var).j("app_link_opt_back_time_limit", 3) * 1000;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void l(@NonNull ml5 ml5Var, int i) {
        if (i <= 0) {
            return;
        }
        mc5.c().e(new b(ml5Var, i), c(ml5Var) * 1000);
    }

    public static boolean m(ml5 ml5Var) {
        return ui5.k(ml5Var).xt("app_link_opt_install_switch") == 1;
    }
}
