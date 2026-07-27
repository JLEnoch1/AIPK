package com.bytedance.embedapplog;

import android.annotation.SuppressLint;
import android.content.Context;
import com.umeng.analytics.pro.bt;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
class n extends l {
    private final Context up;

    n(Context context) {
        super(true, true);
        this.up = context;
    }

    @Override // com.bytedance.embedapplog.l
    @SuppressLint({"MissingPermission"})
    protected boolean j(JSONObject jSONObject) throws JSONException {
        wq.j(jSONObject, bt.Q, ln.j(this.up));
        return true;
    }
}
