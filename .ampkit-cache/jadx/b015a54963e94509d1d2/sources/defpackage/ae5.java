package defpackage;

import com.bytedance.sdk.component.utils.vl;
import com.ss.android.socialbase.downloader.jy.j;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class ae5 implements s65 {
    private long b(int i) {
        return j.j(i).j("pause_optimise_mistake_click_interval", 300);
    }

    private boolean c(int i) {
        return j.j(i).j("pause_optimise_mistake_click_interval_switch", 0) == 1;
    }

    @Override // defpackage.s65
    public boolean a(ml5 ml5Var, int i, mh5 mh5Var) {
        if (ml5Var == null || !c(ml5Var.mi())) {
            return false;
        }
        if (System.currentTimeMillis() - ml5Var.k() > b(ml5Var.mi())) {
            return false;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt("pause_optimise_type", "mistake_click");
        } catch (JSONException e) {
            vl.j(e);
        }
        u95.a().q("pause_optimise", jSONObject, ml5Var);
        return true;
    }
}
