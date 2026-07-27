package com.bytedance.sdk.openadsdk.core.qv.r;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.core.qv.r.g;
import com.bytedance.sdk.openadsdk.core.rn.ed;
import com.bytedance.sdk.openadsdk.core.tj.n;
import com.bytedance.sdk.openadsdk.core.v;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import com.huawei.hms.push.constant.RemoteMessageConst;
import defpackage.dz4;
import defpackage.lc5;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class jy implements r {
    private jy() {
    }

    public static r r() {
        return new jy();
    }

    @Override // com.bytedance.sdk.openadsdk.core.qv.r.r
    public boolean cw() {
        return com.bytedance.sdk.openadsdk.core.oq.i().j();
    }

    @Override // com.bytedance.sdk.openadsdk.core.qv.r.r
    public void j(JSONObject jSONObject, String str) {
        com.bytedance.sdk.openadsdk.core.qv.cw.xt.j jVarJ;
        n nVar;
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(com.bytedance.sdk.openadsdk.core.qv.j.oq.EXTRA_DOWN_INFO_KEY);
        if (jSONObjectOptJSONObject == null || !ed.j() || (jVarJ = com.bytedance.sdk.openadsdk.core.qv.cw.xt.j.j(jSONObjectOptJSONObject)) == null || (nVar = jVarJ.j) == null) {
            return;
        }
        com.bytedance.sdk.openadsdk.core.qv.g.j(str, nVar);
    }

    @Override // com.bytedance.sdk.openadsdk.core.qv.r.r
    public boolean j(dz4 dz4Var, com.ss.android.socialbase.downloader.ae.cw cwVar) {
        return true;
    }

    @Override // com.bytedance.sdk.openadsdk.core.qv.r.r
    public ae xt() {
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.core.qv.r.r
    public void xt(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        com.bytedance.sdk.component.utils.m.cw(new File(str));
    }

    @Override // com.bytedance.sdk.openadsdk.core.qv.r.r
    public boolean xt(dz4 dz4Var, com.ss.android.socialbase.downloader.ae.cw cwVar) {
        String str;
        String str2;
        String str3;
        int i;
        JSONObject jSONObjectOptJSONObject;
        if (dz4Var == null || cwVar == null) {
            return false;
        }
        String strCh = dz4Var.ch();
        String strA = dz4Var.a();
        String strTl = dz4Var.tl();
        String strS = dz4Var.s();
        String strWs = cwVar.ws();
        long jR = dz4Var.r();
        int iAe = cwVar.ae();
        JSONObject jSONObjectAe = lc5.e().q(jR).ae();
        String strOptString = null;
        if (jSONObjectAe == null || (jSONObjectOptJSONObject = jSONObjectAe.optJSONObject(com.bytedance.sdk.openadsdk.core.qv.j.oq.EXTRA_DOWN_INFO_KEY)) == null) {
            str = strCh;
            str2 = null;
            str3 = null;
            i = 0;
        } else {
            String strOptString2 = jSONObjectOptJSONObject.optString(RemoteMessageConst.Notification.TAG);
            JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("material_meta");
            if (jSONObjectOptJSONObject2 != null) {
                JSONObject jSONObjectOptJSONObject3 = jSONObjectOptJSONObject2.optJSONObject("download_conf");
                iOptInt = jSONObjectOptJSONObject3 != null ? jSONObjectOptJSONObject3.optInt("enable_notification", 0) : 0;
                strOptString = jSONObjectOptJSONObject2.optString(MediationConstant.EXTRA_ADID);
            }
            if (TextUtils.isEmpty(strCh)) {
                strCh = jSONObjectOptJSONObject2.optString("ext");
            }
            i = iOptInt;
            str = strCh;
            str3 = strOptString;
            str2 = strOptString2;
        }
        return new com.bytedance.sdk.openadsdk.core.qv.m().j(strTl, strA, strS, iAe, str, strWs, i, str2, str3);
    }

    @Override // com.bytedance.sdk.openadsdk.core.qv.r.r
    public JSONObject j() {
        JSONObject jSONObjectXt = com.bytedance.sdk.openadsdk.core.qv.g.xt();
        try {
            if (!v.xt().a()) {
                jSONObjectXt.put("enable_app_install_receiver", 0);
            }
            if (jSONObjectXt.optInt("enable_target_34", -1) == -1) {
                jSONObjectXt.put("enable_target_34", v.xt().zk());
            }
        } catch (Exception unused) {
        }
        return jSONObjectXt;
    }

    @Override // com.bytedance.sdk.openadsdk.core.qv.r.r
    public String j(boolean z) {
        return com.bytedance.sdk.openadsdk.core.qv.g.j(z);
    }

    @Override // com.bytedance.sdk.openadsdk.core.qv.r.r
    public void j(Activity activity, String[] strArr, m mVar) {
        vl.j(activity, strArr, mVar);
    }

    @Override // com.bytedance.sdk.openadsdk.core.qv.r.r
    public boolean j(Context context, String str) {
        return vl.j(context, str);
    }

    @Override // com.bytedance.sdk.openadsdk.core.qv.r.r
    public void j(int i, String str, Map<String, Object> map, up upVar) {
        oq.j(i, str, map, upVar);
    }

    @Override // com.bytedance.sdk.openadsdk.core.qv.r.r
    public void j(String str, byte[] bArr, String str2, up upVar) {
        oq.j(str, bArr, str2, 0, upVar);
    }

    @Override // com.bytedance.sdk.openadsdk.core.qv.r.r
    public AlertDialog j(Activity activity, boolean z, j jVar) {
        return qv.j(activity, z, jVar);
    }

    @Override // com.bytedance.sdk.openadsdk.core.qv.r.r
    public void j(WeakReference<Context> weakReference, boolean z, j jVar) {
        qv.j(weakReference, z, jVar);
    }

    @Override // com.bytedance.sdk.openadsdk.core.qv.r.r
    public boolean j(String str) {
        return g.j(str);
    }

    @Override // com.bytedance.sdk.openadsdk.core.qv.r.r
    public void j(tl tlVar, boolean z) {
        if (j(tlVar)) {
            try {
                com.bytedance.sdk.component.oq.ae.j(g.j.j(tlVar, z), 5);
            } catch (Throwable unused) {
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.qv.r.r
    public boolean j(dz4 dz4Var) {
        String str;
        String str2;
        String str3;
        int i;
        JSONObject jSONObjectOptJSONObject;
        if (dz4Var == null) {
            return true;
        }
        String strCh = dz4Var.ch();
        String strA = dz4Var.a();
        String strTl = dz4Var.tl();
        String strS = dz4Var.s();
        JSONObject jSONObjectAe = lc5.e().q(dz4Var.r()).ae();
        String strOptString = null;
        if (jSONObjectAe == null || (jSONObjectOptJSONObject = jSONObjectAe.optJSONObject(com.bytedance.sdk.openadsdk.core.qv.j.oq.EXTRA_DOWN_INFO_KEY)) == null) {
            str = strCh;
            str2 = null;
            str3 = null;
            i = 0;
        } else {
            String strOptString2 = jSONObjectOptJSONObject.optString(RemoteMessageConst.Notification.TAG);
            JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("material_meta");
            if (jSONObjectOptJSONObject2 != null) {
                JSONObject jSONObjectOptJSONObject3 = jSONObjectOptJSONObject2.optJSONObject("download_conf");
                iOptInt = jSONObjectOptJSONObject3 != null ? jSONObjectOptJSONObject3.optInt("enable_notification", 0) : 0;
                strOptString = jSONObjectOptJSONObject2.optString(MediationConstant.EXTRA_ADID);
            }
            if (TextUtils.isEmpty(strCh)) {
                strCh = jSONObjectOptJSONObject2.optString("ext");
            }
            str3 = strOptString;
            str2 = strOptString2;
            i = iOptInt;
            str = strCh;
        }
        return new com.bytedance.sdk.openadsdk.core.qv.m().j(strTl, strA, strS, str, i, str2, str3);
    }

    private boolean j(tl tlVar) {
        JSONObject jSONObjectR;
        if (tlVar == null || (jSONObjectR = tlVar.r()) == null) {
            return false;
        }
        String strOptString = jSONObjectR.optString("ad_extra_data");
        if (TextUtils.isEmpty(strOptString)) {
            return false;
        }
        try {
            return new JSONObject(strOptString).optJSONObject(com.bytedance.sdk.openadsdk.core.qv.j.oq.EXTRA_DOWN_INFO_KEY) != null;
        } catch (Throwable unused) {
            return false;
        }
    }
}
