package com.bytedance.embedapplog;

import android.content.Context;
import android.telephony.TelephonyManager;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
class e extends l {
    private final rn m;
    private final Context up;

    e(Context context, rn rnVar) {
        super(true, false);
        this.up = context;
        this.m = rnVar;
    }

    @Override // com.bytedance.embedapplog.l
    protected boolean j(JSONObject jSONObject) {
        TelephonyManager telephonyManager = (TelephonyManager) this.up.getSystemService("phone");
        if (telephonyManager != null) {
            try {
                wq.j(jSONObject, "carrier", telephonyManager.getNetworkOperatorName());
                wq.j(jSONObject, "mcc_mnc", telephonyManager.getNetworkOperator());
                wq.j(jSONObject, "udid", this.m.nd() ? xp.j(telephonyManager) : this.m.gx());
                return true;
            } catch (Exception e) {
                uc.xt(e);
            }
        }
        return false;
    }
}
