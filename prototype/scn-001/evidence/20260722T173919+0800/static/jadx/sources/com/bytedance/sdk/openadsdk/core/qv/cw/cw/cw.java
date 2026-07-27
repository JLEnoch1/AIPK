package com.bytedance.sdk.openadsdk.core.qv.cw.cw;

import android.content.Context;
import android.view.View;
import com.bykv.vk.component.ttvideo.ILivePlayer;
import com.bytedance.sdk.component.oq.g;
import com.bytedance.sdk.component.utils.vl;
import com.bytedance.sdk.openadsdk.core.activity.base.TTDelegateActivity;
import com.bytedance.sdk.openadsdk.core.qv.cw.oq;
import com.bytedance.sdk.openadsdk.core.rn.m;
import com.bytedance.sdk.openadsdk.core.tj.h;
import com.bytedance.sdk.openadsdk.core.tj.n;
import com.bytedance.sdk.openadsdk.core.tj.tj;
import com.bytedance.sdk.openadsdk.core.ugeno.ae.ae;
import com.bytedance.sdk.openadsdk.core.v;
import com.xiaomi.mipush.sdk.Constants;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class cw {
    private j cw;
    private n j;
    private com.bytedance.sdk.openadsdk.core.qv.cw.j.j up;
    private Context xt;
    private boolean r = true;
    private boolean m = false;
    private int ae = 0;
    private boolean tl = false;

    public cw(Context context, n nVar) {
        this.xt = context;
        this.j = nVar;
    }

    public boolean r(boolean z) {
        j jVar = this.cw;
        boolean z2 = true;
        if (jVar == null) {
            return true;
        }
        if (jVar instanceof xt) {
            xt xtVar = (xt) jVar;
            if (!z && !this.tl) {
                z2 = false;
            }
            xtVar.cw(z2);
            xtVar.xt(this.m);
            xtVar.j(this.ae);
        }
        return this.cw.j();
    }

    public void cw(boolean z) {
        this.tl = z;
    }

    public void xt(boolean z) {
        this.m = z;
    }

    private void xt(final String str) {
        if (tj.w(this.j) != 4) {
            return;
        }
        TTDelegateActivity.j(new ae() { // from class: com.bytedance.sdk.openadsdk.core.qv.cw.cw.cw.2
            @Override // com.bytedance.sdk.openadsdk.core.ugeno.ae.ae
            public void j(int i, String str2) {
                cw.this.j(str, 1, str2);
                TTDelegateActivity.j((ae) null);
            }

            @Override // com.bytedance.sdk.openadsdk.core.ugeno.ae.ae
            public void j(com.bytedance.adsdk.ugeno.xt.cw<View> cwVar) {
                cw.this.j(str, 0, "");
                TTDelegateActivity.j((ae) null);
            }
        });
    }

    public String cw(long j) {
        return j <= 0 ? Constants.ACCEPT_TIME_SEPARATOR_SERVER : String.format("%.1fMB", Double.valueOf((j / 1024.0d) / 1024.0d));
    }

    private ae cw(final String str) {
        return new ae() { // from class: com.bytedance.sdk.openadsdk.core.qv.cw.cw.cw.3
            @Override // com.bytedance.sdk.openadsdk.core.ugeno.ae.ae
            public void j(int i, String str2) {
                cw cwVar = cw.this;
                cwVar.j(cwVar.j, str, 6, i, str2);
                TTDelegateActivity.j((ae) null);
            }

            @Override // com.bytedance.sdk.openadsdk.core.ugeno.ae.ae
            public void j(com.bytedance.adsdk.ugeno.xt.cw<View> cwVar) {
                cw cwVar2 = cw.this;
                cwVar2.j(cwVar2.j, str, 5, 0, "");
                TTDelegateActivity.j((ae) null);
            }
        };
    }

    public void j(j jVar) {
        j(jVar, this.j);
    }

    public String xt(long j) {
        return j >= 100000000 ? String.format("%d亿+", Long.valueOf(Math.round(j / 1.0E8d))) : j >= ILivePlayer.RETRY_TIME_INTERVAL_DEFAULT ? String.format("%d万+", Long.valueOf(Math.round(j / 10000.0d))) : j > 0 ? String.valueOf(j) : Constants.ACCEPT_TIME_SEPARATOR_SERVER;
    }

    public void j(j jVar, n nVar) {
        this.cw = jVar;
        if (jVar == null) {
            return;
        }
        jVar.j(this.xt);
        jVar.j(nVar);
        jVar.j(this.r);
    }

    private String r(String str) {
        com.bytedance.sdk.component.r.j.xt xtVarJ = com.bytedance.sdk.openadsdk.core.xt.j();
        if (xtVarJ == null) {
            return null;
        }
        return xtVarJ.xt(str, "");
    }

    private m.j xt(final String str, final com.bytedance.sdk.openadsdk.core.qv.cw.j.xt xtVar) {
        return new m.j() { // from class: com.bytedance.sdk.openadsdk.core.qv.cw.cw.cw.4
            @Override // com.bytedance.sdk.openadsdk.core.rn.m.j
            public void onDialogBtnNo() {
            }

            @Override // com.bytedance.sdk.openadsdk.core.rn.m.j
            public void onDialogBtnYes() {
                com.bytedance.sdk.openadsdk.core.qv.cw.j.xt xtVar2 = xtVar;
                if (xtVar2 != null) {
                    xtVar2.j();
                }
                if (cw.this.up != null) {
                    cw.this.up.j();
                }
                m.xt = true;
                com.bytedance.sdk.openadsdk.core.jy.cw.xt(cw.this.j, str, "pop_up_download", cw.this.j());
            }

            @Override // com.bytedance.sdk.openadsdk.core.rn.m.j
            public void onDialogCancel() {
                com.bytedance.sdk.openadsdk.core.jy.cw.xt(cw.this.j, str, "pop_up_cancel", cw.this.j());
            }
        };
    }

    public void j(boolean z) {
        this.r = z;
    }

    public void j(com.bytedance.sdk.openadsdk.core.qv.cw.j.j jVar) {
        this.up = jVar;
    }

    public void j(int i) {
        this.ae = i;
    }

    public void j(String str, com.bytedance.sdk.openadsdk.core.qv.cw.j.xt xtVar) {
        if (this.j == null) {
            return;
        }
        j((com.bytedance.sdk.openadsdk.core.tj.r) null, str, xtVar);
    }

    public void j(com.bytedance.sdk.openadsdk.core.tj.r rVar, final String str, final String str2, final com.bytedance.sdk.openadsdk.core.qv.cw.j.xt xtVar) {
        n nVar = this.j;
        if (nVar == null) {
            return;
        }
        if (rVar == null && nVar.nu() == 2 && !(this.cw instanceof up)) {
            com.bytedance.sdk.component.oq.ae.xt(new g("tt_download_check") { // from class: com.bytedance.sdk.openadsdk.core.qv.cw.cw.cw.1
                @Override // java.lang.Runnable
                public void run() {
                    cw.this.j(v.j().j(cw.this.j, str2), str, xtVar);
                }
            });
        } else {
            j(rVar, str, xtVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j(com.bytedance.sdk.openadsdk.core.tj.r rVar, String str, com.bytedance.sdk.openadsdk.core.qv.cw.j.xt xtVar) {
        String strOv;
        String strXt;
        String strJ;
        m.j jVarXt = xt(str, xtVar);
        try {
            if (rVar != null) {
                com.bytedance.sdk.openadsdk.core.tj.m mVarEt = this.j.et();
                if (mVarEt != null) {
                    rVar.j(mVarEt.r());
                    rVar.j(mVarEt.cw());
                }
                strOv = rVar.m();
                strXt = rVar.j();
                strJ = rVar.cw();
            } else {
                strOv = this.j.ov();
                strXt = oq.xt(this.j);
                h hVarIg = this.j.ig();
                strJ = hVarIg != null ? hVarIg.j() : "";
            }
            if (com.bytedance.sdk.openadsdk.core.ugeno.oq.vl(this.j)) {
                if (!com.bytedance.sdk.openadsdk.core.ugeno.oq.j(this.xt, this.j, strXt)) {
                    n nVar = this.j;
                    j(nVar, str, com.bytedance.sdk.openadsdk.core.ugeno.oq.xt(this.xt, nVar, strXt), 0, "");
                }
            } else {
                com.bytedance.sdk.openadsdk.core.jy.cw.xt(this.j, str, "pop_up", j());
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("dialog_title", strXt);
            jSONObject.put("dialog_icon_url", strJ);
            jSONObject.put("dialog_app_description", this.j.zk());
            String strJ2 = j(strOv);
            xt(str);
            if (com.bytedance.sdk.openadsdk.core.ugeno.oq.j(this.xt, this.j, strXt)) {
                j(str, jVarXt, strJ2, strJ, jSONObject);
            } else {
                com.bytedance.sdk.openadsdk.core.rn.m.j(this.xt, this.j.fs(), strJ2, jSONObject.toString(), jVarXt, this.j);
            }
        } catch (JSONException e) {
            vl.j(e);
        }
    }

    private String j(String str) {
        int iW = tj.w(this.j);
        try {
            if (iW != 4) {
                if (iW != 3) {
                    return str;
                }
                JSONObject jSONObject = new JSONObject(str);
                jSONObject.put("hand_icon_url", "https://sf3-fe-tos.pglstatp-toutiao.com/obj/csj-sdk-static/ugeno-source/download_hand_tap.json");
                return jSONObject.toString();
            }
            JSONObject jSONObject2 = new JSONObject(str);
            jSONObject2.put("ugen_url", tj.kt(this.j));
            jSONObject2.put("ugen_md5", tj.tj(this.j));
            jSONObject2.put("download_num", xt(this.j.ja()));
            if (this.j.by() == null) {
                return jSONObject2.toString();
            }
            jSONObject2.put("app_size", cw(r1.ae()));
            jSONObject2.put("comment_num", j(r1.m()));
            return jSONObject2.toString();
        } catch (JSONException unused) {
            return str;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j(String str, int i, String str2) {
        JSONObject jSONObjectJ = j();
        try {
            jSONObjectJ.put("ugen_dl_render_fail_msg", str2);
            jSONObjectJ.put("ugen_dl_render_fail", i);
        } catch (Exception unused) {
        }
        com.bytedance.sdk.openadsdk.core.jy.cw.xt(this.j, str, "pop_up", jSONObjectJ);
    }

    public String j(long j) {
        return j >= 100000000 ? String.format("%d亿+", Long.valueOf(j / 100000000)) : j >= ILivePlayer.RETRY_TIME_INTERVAL_DEFAULT ? String.format("%d万+", Long.valueOf(j / ILivePlayer.RETRY_TIME_INTERVAL_DEFAULT)) : j > 0 ? String.valueOf(j) : Constants.ACCEPT_TIME_SEPARATOR_SERVER;
    }

    private void j(String str, m.j jVar, String str2, String str3, JSONObject jSONObject) throws JSONException {
        jSONObject.put("is_easy_dl_dialog_pop_up_style", true);
        com.bytedance.sdk.openadsdk.core.rn.m.j(this.xt, this.j.fs(), com.bytedance.sdk.openadsdk.core.ugeno.oq.j(this.xt, str2, this.j, str3), jSONObject.toString(), jVar, cw(str), this.j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j(n nVar, String str, int i, int i2, String str2) {
        JSONObject jSONObjectJ = j();
        if (6 == i) {
            try {
                jSONObjectJ.put("easy_dl_render_fail_code", i2);
                if (nVar != null) {
                    String strCw = nVar.qn().cw();
                    jSONObjectJ.put("easy_dl_render_fail_msg", str2);
                    jSONObjectJ.put("easy_dl_render_fail_dsl", r(strCw));
                }
            } catch (Exception unused) {
            }
        }
        jSONObjectJ.put("show_easy_dl_dialog_code", i);
        com.bytedance.sdk.openadsdk.core.jy.cw.xt(this.j, str, "pop_up", jSONObjectJ);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public JSONObject j() {
        JSONObject jSONObject = new JSONObject();
        try {
            j jVar = this.cw;
            jSONObject.put("download_type", jVar != null ? jVar.xt() : 0);
        } catch (Exception e) {
            vl.j(e);
        }
        return jSONObject;
    }
}
