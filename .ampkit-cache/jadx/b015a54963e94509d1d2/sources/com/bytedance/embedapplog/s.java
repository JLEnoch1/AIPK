package com.bytedance.embedapplog;

import android.content.Context;
import android.text.TextUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
class s extends l {
    private final rn m;
    private final Context up;

    s(Context context, rn rnVar) {
        super(true, false);
        this.up = context;
        this.m = rnVar;
    }

    @Override // com.bytedance.embedapplog.l
    protected boolean j(JSONObject jSONObject) throws JSONException {
        if (!TextUtils.isEmpty(this.m.wq())) {
            jSONObject.put("ab_client", this.m.wq());
        }
        if (!TextUtils.isEmpty(this.m.mi())) {
            if (uc.xt) {
                uc.j("init config has abversion:" + this.m.mi(), null);
            }
            jSONObject.put("ab_version", this.m.mi());
        }
        if (!TextUtils.isEmpty(this.m.uf())) {
            jSONObject.put("ab_group", this.m.uf());
        }
        if (TextUtils.isEmpty(this.m.ed())) {
            return true;
        }
        jSONObject.put("ab_feature", this.m.ed());
        return true;
    }
}
