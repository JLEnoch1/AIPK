package com.bytedance.embedapplog;

import android.content.Context;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
final class nd extends l {
    private final rn m;
    private final Context up;

    nd(Context context, rn rnVar) {
        super(true, false);
        this.up = context;
        this.m = rnVar;
    }

    @Override // com.bytedance.embedapplog.l
    protected boolean j(JSONObject jSONObject) {
        Map<String, String> mapJ = wo.j(this.up, this.m.r());
        if (mapJ == null) {
            return !j.xt;
        }
        jSONObject.put("oaid", new JSONObject(mapJ));
        return true;
    }
}
