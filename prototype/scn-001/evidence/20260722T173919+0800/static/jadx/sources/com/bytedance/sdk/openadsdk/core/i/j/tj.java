package com.bytedance.sdk.openadsdk.core.i.j;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.core.activity.base.TTDelegateActivity;
import com.bytedance.sdk.openadsdk.core.tj.n;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class tj extends com.bytedance.sdk.component.j.up<JSONObject, JSONObject> {
    private Context j;
    private n xt;

    public tj(Context context, n nVar) {
        this.j = context;
        this.xt = nVar;
    }

    public static void j(com.bytedance.sdk.component.j.i iVar, Context context, n nVar) {
        iVar.j("openNewCommonWebPage", (com.bytedance.sdk.component.j.up<?, ?>) new tj(context, nVar));
    }

    @Override // com.bytedance.sdk.component.j.up
    public JSONObject j(@NonNull JSONObject jSONObject, @NonNull com.bytedance.sdk.component.j.m mVar) throws Exception {
        try {
            String strOptString = jSONObject.optString("web_url");
            String strOptString2 = jSONObject.optString("web_title");
            if (TextUtils.isEmpty(strOptString)) {
                return null;
            }
            if (TextUtils.isEmpty(strOptString2)) {
                strOptString2 = "";
            }
            TTDelegateActivity.r(this.j, strOptString, strOptString2);
            return null;
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.vl.r("OpenNewWebPageMethod", "method:" + th.getMessage());
            return null;
        }
    }
}
