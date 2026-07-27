package defpackage;

import com.bytedance.sdk.component.utils.vl;
import com.ss.android.socialbase.downloader.ae.cw;
import com.ss.android.socialbase.downloader.downloader.ae;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class nl5 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private cw f24603a;

    public nl5(cw cwVar) {
        this.f24603a = cwVar;
    }

    @Override // java.lang.Runnable
    public void run() throws Throwable {
        ml5 ml5VarG;
        if (this.f24603a == null || (ml5VarG = lc5.e().g(this.f24603a)) == null) {
            return;
        }
        u95.a().l("cleanspace_task", ml5VarG);
        long jLongValue = Double.valueOf((ui5.h(this.f24603a.ae()) + 1.0d) * this.f24603a.ka()).longValue() - this.f24603a.uq();
        long jH = wa5.H(0L);
        ij5.v();
        kz4.a();
        kz4.e();
        if (ui5.b(ml5VarG.mi())) {
            kz4.b(ij5.getContext());
        }
        long jH2 = wa5.H(0L);
        if (!(jH2 >= jLongValue)) {
            ij5.v();
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.putOpt("show_dialog_result", 3);
            } catch (JSONException e) {
                vl.j(e);
            }
            u95.a().q("cleanspace_window_show", jSONObject, ml5VarG);
            return;
        }
        ml5VarG.M0("1");
        a65.c().f(ml5VarG);
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.putOpt("quite_clean_size", Long.valueOf(jH2 - jH));
        } catch (JSONException e2) {
            vl.j(e2);
        }
        u95.a().q("cleanspace_download_after_quite_clean", jSONObject2, ml5VarG);
        ae.xt(ij5.getContext()).up(this.f24603a.ae());
    }
}
