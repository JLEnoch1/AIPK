package com.bytedance.sdk.openadsdk.core.i.j;

import com.baidu.idl.face.platform.common.ConstantHelper;
import com.bytedance.sdk.openadsdk.core.tj.e;
import com.bytedance.sdk.openadsdk.core.tj.n;
import java.lang.ref.WeakReference;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class w extends com.bytedance.sdk.component.j.up<JSONObject, JSONObject> {
    private final WeakReference<com.bytedance.sdk.openadsdk.core.rn> j;
    private final String xt;

    public w(com.bytedance.sdk.openadsdk.core.rn rnVar, String str) {
        this.j = new WeakReference<>(rnVar);
        this.xt = str;
    }

    public static void j(com.bytedance.sdk.component.j.i iVar, com.bytedance.sdk.openadsdk.core.rn rnVar) {
        iVar.j("interactiveStart", (com.bytedance.sdk.component.j.up<?, ?>) new w(rnVar, "interactiveStart"));
        iVar.j("interactiveFinish", (com.bytedance.sdk.component.j.up<?, ?>) new w(rnVar, "interactiveFinish"));
        iVar.j("interactiveEnd", (com.bytedance.sdk.component.j.up<?, ?>) new w(rnVar, "interactiveEnd"));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:7:0x002b  */
    @Override // com.bytedance.sdk.component.j.up
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public JSONObject j(JSONObject jSONObject, com.bytedance.sdk.component.j.m mVar) throws Exception {
        com.bytedance.sdk.openadsdk.core.rn rnVar;
        n nVarTl;
        int i;
        boolean z;
        JSONObject jSONObject2 = new JSONObject();
        if (this.j.get() == null) {
            return jSONObject2;
        }
        rnVar = this.j.get();
        nVarTl = rnVar.tl();
        String str = this.xt;
        str.hashCode();
        i = 0;
        z = true;
        switch (str) {
            case "interactiveStart":
                rnVar.az();
                return jSONObject2;
            case "interactiveEnd":
                rnVar.av();
                return jSONObject2;
            case "interactiveFinish":
                try {
                    if (jSONObject.optInt(ConstantHelper.LOG_FINISH, 1) != 1) {
                        z = false;
                    }
                    int iJ = j(nVarTl, jSONObject.optInt("reduce_duration", -1));
                    if (z) {
                        rnVar.r(iJ);
                    } else {
                        i = -1;
                    }
                    jSONObject2.put("code", i);
                    jSONObject2.put("reduce_duration", iJ);
                    break;
                } catch (JSONException e) {
                    com.bytedance.sdk.component.utils.vl.j(e);
                }
                return jSONObject2;
            default:
                return jSONObject2;
        }
    }

    public static int j(n nVar, int i) {
        int iJu = nVar != null ? nVar.ju() : 0;
        if (i >= 0 && iJu >= 0) {
            i = Math.min(i, iJu);
        } else if (i < 0) {
            i = iJu >= 0 ? iJu : 0;
        }
        if (e.up(nVar)) {
            return 0;
        }
        return i;
    }
}
