package defpackage;

import com.ss.android.socialbase.downloader.downloader.ae;
import com.ss.android.socialbase.downloader.tl.cw;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class vi5 implements cw {
    @Override // com.ss.android.socialbase.downloader.tl.cw
    public void j(int i, String str, JSONObject jSONObject) {
        ml5 ml5VarG;
        com.ss.android.socialbase.downloader.ae.cw cwVarTl = ae.xt(ij5.getContext()).tl(i);
        if (cwVarTl == null || (ml5VarG = lc5.e().g(cwVarTl)) == null) {
            return;
        }
        if ("install_view_result".equals(str)) {
            jSONObject = wa5.r(jSONObject);
            k95.f(jSONObject, cwVarTl);
            wa5.u(jSONObject, "model_id", Long.valueOf(ml5VarG.xt()));
        }
        u95.a().x(str, jSONObject, ml5VarG);
    }

    @Override // com.ss.android.socialbase.downloader.tl.cw
    public void xt(int i, String str, JSONObject jSONObject) {
        ml5 ml5VarG;
        com.ss.android.socialbase.downloader.ae.cw cwVarTl = ae.xt(ij5.getContext()).tl(i);
        if (cwVarTl == null || (ml5VarG = lc5.e().g(cwVarTl)) == null) {
            return;
        }
        u95.a().q(str, jSONObject, ml5VarG);
    }
}
