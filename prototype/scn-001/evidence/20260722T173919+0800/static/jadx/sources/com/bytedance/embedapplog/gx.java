package com.bytedance.embedapplog;

import android.content.Context;
import android.text.TextUtils;
import com.umeng.analytics.pro.bt;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
class gx extends l {
    private final rn m;
    private final Context up;

    gx(Context context, rn rnVar) {
        super(true, false);
        this.up = context;
        this.m = rnVar;
    }

    @Override // com.bytedance.embedapplog.l
    protected boolean j(JSONObject jSONObject) throws JSONException {
        String strJ = j.vl() != null ? j.vl().h().j() : "";
        if (TextUtils.isEmpty(strJ)) {
            return true;
        }
        jSONObject.put(bt.A, strJ);
        return true;
    }
}
