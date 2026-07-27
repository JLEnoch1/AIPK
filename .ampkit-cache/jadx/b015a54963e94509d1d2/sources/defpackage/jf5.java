package defpackage;

import android.os.Handler;
import androidx.annotation.NonNull;
import com.bytedance.sdk.component.utils.vl;
import com.ss.android.socialbase.downloader.ae.cw;
import com.ss.android.socialbase.downloader.g.j.xt;
import com.ss.android.socialbase.downloader.g.qv;
import defpackage.hi5;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class jf5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Handler f23058a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ti5 f23059b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private AtomicBoolean f23060c = new AtomicBoolean(false);
    private AtomicBoolean d = new AtomicBoolean(false);

    class a implements hi5.l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f23061a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f23062b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ ml5 f23063c;
        final /* synthetic */ long d;
        final /* synthetic */ hi5.k e;

        a(int i, String str, ml5 ml5Var, long j, hi5.k kVar) {
            this.f23061a = i;
            this.f23062b = str;
            this.f23063c = ml5Var;
            this.d = j;
            this.e = kVar;
        }

        @Override // hi5.l
        public void j(long j) throws Throwable {
            jf5.this.h(this.f23061a, this.f23062b, j, this.f23063c, this.d, this.e);
        }
    }

    class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ hi5.k f23064a;

        b(hi5.k kVar) {
            this.f23064a = kVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (jf5.this.f23060c.get()) {
                return;
            }
            jf5.this.f23060c.set(true);
            this.f23064a.j();
        }
    }

    class c implements qv {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ hi5.l f23066a;

        c(hi5.l lVar) {
            this.f23066a = lVar;
        }

        @Override // com.ss.android.socialbase.downloader.g.qv
        public void j(Map<String, String> map) {
            if (jf5.this.f23060c.get()) {
                return;
            }
            jf5.this.f23060c.set(true);
            long jB = jf5.this.b(map);
            if (jB > 0) {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.putOpt("apk_size", Long.valueOf(jB));
                    jSONObject.putOpt("available_space", Long.valueOf(jf5.r()));
                } catch (JSONException e) {
                    vl.j(e);
                }
            }
            this.f23066a.j(jB);
        }
    }

    class d implements ri5 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ml5 f23068a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ hi5.k f23069b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f23070c;

        d(ml5 ml5Var, hi5.k kVar, String str) {
            this.f23068a = ml5Var;
            this.f23069b = kVar;
            this.f23070c = str;
        }
    }

    class e implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ hi5.k f23071a;

        e(hi5.k kVar) {
            this.f23071a = kVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f23071a.j();
        }
    }

    jf5(Handler handler) {
        this.f23058a = handler;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public long b(Map<String, String> map) {
        if (map != null && map.size() != 0) {
            try {
                for (Map.Entry<String, String> entry : map.entrySet()) {
                    String key = entry.getKey();
                    String value = entry.getValue();
                    if ("content-length".equalsIgnoreCase(key)) {
                        return Long.parseLong(value);
                    }
                }
            } catch (Exception e2) {
                vl.j(e2);
            }
        }
        return 0L;
    }

    public static JSONObject e(String str) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt("clean_space_install_params", str);
        } catch (JSONException e2) {
            vl.j(e2);
        }
        return jSONObject;
    }

    public static void f(int i) {
        if (ui5.o(i)) {
            ij5.v();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h(int i, String str, long j, ml5 ml5Var, long j2, hi5.k kVar) throws Throwable {
        this.f23060c.set(true);
        boolean zP = false;
        if (j > 0) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.putOpt("apk_size", Long.valueOf(j));
            } catch (JSONException e2) {
                vl.j(e2);
            }
            long jLongValue = (Double.valueOf((ui5.h(i) + 1.0d) * j).longValue() + ui5.w(i)) - j2;
            long jR = r();
            if (jR < jLongValue) {
                m(ml5Var, jSONObject, jLongValue, jR);
                l(ml5Var);
                long jR2 = r();
                if (jR2 < jLongValue) {
                    ml5Var.s0(true);
                    String strJ = ml5Var.j();
                    wf5.b().e(strJ, new d(ml5Var, kVar, strJ));
                    zP = p(i, ml5Var, str, jLongValue);
                    if (zP) {
                        ml5Var.J0(true);
                    }
                } else {
                    t(ml5Var, jSONObject, jR, jR2);
                }
            }
        }
        if (zP) {
            return;
        }
        this.f23058a.post(new e(kVar));
    }

    private void i(String str, ml5 ml5Var, hi5.l lVar) {
        if (lVar == null) {
            return;
        }
        xt.j(str, new c(lVar));
    }

    private static void l(ml5 ml5Var) throws Throwable {
        long jR = r();
        ij5.v();
        kz4.a();
        kz4.e();
        if (ui5.b(ml5Var.mi())) {
            kz4.b(ij5.getContext());
        }
        long jR2 = r();
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt("quite_clean_size", Long.valueOf(jR2 - jR));
        } catch (JSONException e2) {
            vl.j(e2);
        }
        u95.a().q("clean_quite_finish", jSONObject, ml5Var);
    }

    private void m(ml5 ml5Var, JSONObject jSONObject, long j, long j2) {
        try {
            jSONObject.putOpt("available_space", Long.valueOf(j2));
            jSONObject.putOpt("apk_download_need_size", Long.valueOf(j));
        } catch (JSONException e2) {
            vl.j(e2);
        }
        u95.a().q("clean_space_no_enough_for_download", jSONObject, ml5Var);
    }

    private boolean p(int i, @NonNull ml5 ml5Var, String str, long j) {
        if (!ui5.o(i)) {
            return false;
        }
        ij5.v();
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt("show_dialog_result", 3);
        } catch (JSONException e2) {
            vl.j(e2);
        }
        u95.a().q("cleanspace_window_show", jSONObject, ml5Var);
        return false;
    }

    public static boolean q(cw cwVar, long j) {
        if (!ui5.o(cwVar.ae())) {
            return false;
        }
        ij5.v();
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static long r() {
        return wa5.H(0L);
    }

    public static long s() {
        ij5.v();
        return 0L;
    }

    private void t(ml5 ml5Var, JSONObject jSONObject, long j, long j2) {
        ml5Var.M0("1");
        a65.c().f(ml5Var);
        try {
            jSONObject.putOpt("quite_clean_size", Long.valueOf(j2 - j));
        } catch (JSONException e2) {
            vl.j(e2);
        }
        u95.a().q("cleanspace_download_after_quite_clean", jSONObject, ml5Var);
    }

    void g(int i, long j, long j2, hi5.k kVar) {
        this.d.set(false);
        if (kVar == null) {
            return;
        }
        if (!ui5.o(i) || !ui5.t(i)) {
            kVar.j();
            return;
        }
        long jD = ui5.d(i);
        this.f23060c.set(false);
        String strJ = this.f23059b.f26510b.j();
        ml5 ml5VarU = lc5.e().u(strJ);
        if (ml5VarU == null) {
            ti5 ti5Var = this.f23059b;
            ml5VarU = new ml5(ti5Var.f26510b, ti5Var.f26511c, ti5Var.d, 0);
            lc5.e().m(ml5VarU);
        }
        ml5 ml5Var = ml5VarU;
        ml5Var.J0(false);
        ij5.v();
        wf5.b().d(ml5Var.j());
        boolean zQ = ui5.q(i);
        if (j2 > 0) {
            h(i, strJ, j2, ml5Var, j, kVar);
        } else if (zQ) {
            i(strJ, ml5Var, new a(i, strJ, ml5Var, j, kVar));
        } else {
            jD = 0;
        }
        this.f23058a.postDelayed(new b(kVar), jD);
    }

    public void k(ti5 ti5Var) {
        this.f23059b = ti5Var;
    }

    public void n(boolean z) {
        this.d.set(z);
    }

    public boolean o() {
        return this.d.get();
    }
}
