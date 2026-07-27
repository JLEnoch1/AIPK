package defpackage;

import com.bytedance.sdk.component.utils.vl;
import com.ss.android.socialbase.downloader.ae.cw;
import com.ss.android.socialbase.downloader.downloader.mi;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class zj5 implements mi {
    @Override // com.ss.android.socialbase.downloader.downloader.mi
    public void j(cw cwVar, int i, int i2) {
        ml5 ml5VarG = lc5.e().g(cwVar);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt("reserve_wifi_source", Integer.valueOf(i2));
            jSONObject.putOpt("reserve_wifi_status", Integer.valueOf(i));
        } catch (JSONException e) {
            vl.j(e);
        }
        u95.a().q("pause_reserve_wifi", jSONObject, ml5VarG);
    }
}
