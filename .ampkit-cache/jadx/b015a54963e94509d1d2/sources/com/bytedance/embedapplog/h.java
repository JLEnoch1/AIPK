package com.bytedance.embedapplog;

import android.content.Context;
import android.text.TextUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
final class h extends l {
    private final rn up;

    h(Context context, rn rnVar) {
        super(true, false);
        this.up = rnVar;
    }

    @Override // com.bytedance.embedapplog.l
    protected boolean j(JSONObject jSONObject) throws JSONException {
        String strJ = wo.j(this.up.r());
        if (TextUtils.isEmpty(strJ)) {
            return false;
        }
        jSONObject.put("cdid", strJ);
        return true;
    }
}
