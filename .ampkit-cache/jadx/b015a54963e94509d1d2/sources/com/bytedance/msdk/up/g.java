package com.bytedance.msdk.up;

import android.os.Handler;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.bytedance.msdk.tl.l;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class g implements com.bytedance.sdk.component.tl.j.qv {
    public com.bytedance.msdk.up.xt.j<j> j;
    private static final Handler xt = new Handler(com.bytedance.msdk.j.up.m.xt());
    private static final Runnable cw = new Runnable() { // from class: com.bytedance.msdk.up.g.2
        @Override // java.lang.Runnable
        public void run() {
            com.bytedance.msdk.j.up.cw.j("TMe", "--==--- upload event routine");
            com.bytedance.sdk.component.tl.xt.j.r("csj_mediation");
            g.xt();
        }
    };

    /* JADX INFO: Access modifiers changed from: private */
    public static void xt() {
        Handler handler = xt;
        handler.removeCallbacksAndMessages(null);
        handler.postDelayed(cw, com.bytedance.msdk.core.xt.xt().a());
    }

    private void xt(JSONObject jSONObject, int i, long j, int i2, JSONObject jSONObject2) {
        if (jSONObject != null) {
            try {
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("params");
                if (jSONObjectOptJSONObject != null) {
                    j(jSONObjectOptJSONObject, i, j, i2, jSONObject2 != null ? jSONObject2.optJSONObject("params") : null);
                }
            } catch (Throwable unused) {
            }
        }
    }

    @Override // com.bytedance.sdk.component.tl.j.qv
    public void j(final List<com.bytedance.sdk.component.tl.j.xt> list, @Nullable final com.bytedance.sdk.component.tl.j.oq oqVar) {
        if (list != null && list.size() > 0) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            final ArrayList arrayList = new ArrayList();
            JSONObject jSONObject = null;
            int i = 0;
            for (com.bytedance.sdk.component.tl.j.xt xtVar : list) {
                JSONObject jSONObjectAe = xtVar.ae();
                byte bUp = xtVar.up();
                byte bR = xtVar.r();
                if (bUp == 2 && bR == 3) {
                    xt(jSONObjectAe, list.size(), jCurrentTimeMillis, i, jSONObject);
                    arrayList.add(new ae(xtVar.cw(), jSONObjectAe));
                } else {
                    try {
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.putOpt("not_v3", jSONObjectAe);
                        jSONObject2.putOpt("batchId", Long.valueOf(jCurrentTimeMillis));
                        jSONObject2.putOpt("batchIndex", Integer.valueOf(i));
                        l.j(jSONObject2);
                    } catch (Throwable unused) {
                    }
                }
                i++;
                jSONObject = jSONObjectAe;
            }
            if (arrayList.size() > 0) {
                com.bytedance.msdk.j.up.m.ae().execute(new Runnable() { // from class: com.bytedance.msdk.up.g.1
                    @Override // java.lang.Runnable
                    public void run() {
                        up upVarJ = g.this.j(arrayList);
                        if (oqVar == null || upVarJ == null) {
                            return;
                        }
                        com.bytedance.sdk.component.tl.xt.xt.cw.xt xtVar2 = new com.bytedance.sdk.component.tl.xt.xt.cw.xt(upVarJ.j, upVarJ.xt, upVarJ.cw, upVarJ.r, "");
                        ArrayList arrayList2 = new ArrayList();
                        arrayList2.add(new com.bytedance.sdk.component.tl.xt.xt.cw.j(xtVar2, list));
                        oqVar.j(arrayList2);
                        if (upVarJ.j) {
                            g.xt();
                        }
                    }
                });
            }
        }
    }

    private void j(JSONObject jSONObject, int i, long j, int i2, JSONObject jSONObject2) {
        if (jSONObject != null) {
            try {
                String strOptString = jSONObject.optString("event_extra");
                if (TextUtils.isEmpty(strOptString)) {
                    return;
                }
                JSONObject jSONObject3 = new JSONObject(strOptString);
                jSONObject3.putOpt("size", Integer.valueOf(i));
                jSONObject3.putOpt("batchId", Long.valueOf(j));
                jSONObject3.putOpt("batchIndex", Integer.valueOf(i2));
                jSONObject3.putOpt("preEventId", jSONObject2 != null ? jSONObject2.optString("event_id") : "-1");
                jSONObject.put("event_extra", jSONObject3.toString());
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public up j(List<j> list) {
        try {
            if (this.j == null) {
                this.j = com.bytedance.msdk.core.xt.j();
            }
        } catch (Exception unused) {
        }
        com.bytedance.msdk.up.xt.j<j> jVar = this.j;
        if (jVar == null) {
            return null;
        }
        return jVar.j(list);
    }
}
