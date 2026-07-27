package com.bytedance.sdk.openadsdk.core.ugeno.ae;

import android.content.Context;
import android.os.Looper;
import android.text.TextUtils;
import android.view.View;
import com.bytedance.adsdk.ugeno.cw.av;
import com.bytedance.adsdk.ugeno.cw.az;
import com.bytedance.adsdk.ugeno.cw.oq;
import com.bytedance.adsdk.ugeno.cw.w;
import com.bytedance.adsdk.ugeno.cw.ws;
import com.bytedance.adsdk.ugeno.up.m;
import com.bytedance.sdk.component.utils.vl;
import com.bytedance.sdk.component.widget.recycler.RecyclerView;
import com.bytedance.sdk.openadsdk.core.nativeexpress.qv;
import com.bytedance.sdk.openadsdk.core.rn;
import com.bytedance.sdk.openadsdk.core.tj;
import com.bytedance.sdk.openadsdk.core.tj.n;
import com.bytedance.sdk.openadsdk.core.ugeno.component.xt.m;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class m implements w {
    private com.bytedance.adsdk.ugeno.xt.cw ae;
    private com.bytedance.adsdk.ugeno.xt.cw<View> cw;
    private tl g;
    private Context j;
    private int jy;
    private n m;
    private qv oq;
    private rn qv;
    private r r;
    private xt tl;
    private cw up;
    private String vl;
    private com.bytedance.sdk.openadsdk.core.jy.up xt;

    public m(Context context, com.bytedance.sdk.openadsdk.core.jy.up upVar, n nVar, String str, int i) {
        this.j = context;
        this.xt = upVar;
        this.m = nVar;
        this.vl = str;
        this.jy = i;
    }

    @Override // com.bytedance.adsdk.ugeno.cw.w
    public void j(com.bytedance.adsdk.ugeno.xt.cw cwVar, String str, m.j jVar) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void xt(JSONObject jSONObject, List<com.bytedance.sdk.openadsdk.core.ugeno.component.xt.cw> list, ae aeVar) {
        az azVar = new az(this.j);
        ws wsVar = new ws();
        wsVar.j(this.j);
        HashMap map = new HashMap();
        map.put("key_material", this.m);
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < list.size() && i <= 2; i++) {
            arrayList.add(list.get(i).j());
        }
        rn rnVar = new rn(this.j);
        this.qv = rnVar;
        rnVar.j(this.oq);
        this.qv.j(this.tl);
        this.qv.j(this.vl);
        this.qv.cw(this.jy);
        map.put("key_data_list", arrayList);
        map.put("key_js_object", this.qv);
        wsVar.j(map);
        azVar.j("aggPage", wsVar);
        com.bytedance.adsdk.ugeno.xt.cw<View> cwVarJ = azVar.j(jSONObject);
        this.cw = cwVarJ;
        if (cwVarJ == null || list.size() <= 0) {
            com.bytedance.sdk.openadsdk.core.jy.up upVar = this.xt;
            if (upVar != null) {
                upVar.j(-1, "ugeno render fail");
            }
            if (aeVar != null) {
                aeVar.j(-1, "");
                return;
            }
            return;
        }
        com.bytedance.adsdk.ugeno.xt.cw<T> cwVarR = this.cw.r("recycler_layout");
        this.ae = cwVarR;
        if (cwVarR instanceof com.bytedance.sdk.openadsdk.core.ugeno.component.xt.m) {
            ((com.bytedance.sdk.openadsdk.core.ugeno.component.xt.m) cwVarR).j(list);
            ((com.bytedance.sdk.openadsdk.core.ugeno.component.xt.m) this.ae).j(new m.xt() { // from class: com.bytedance.sdk.openadsdk.core.ugeno.ae.m.2
                @Override // com.bytedance.sdk.openadsdk.core.ugeno.component.xt.m.xt
                public void j() {
                    if (m.this.r != null) {
                        m.this.r.r(m.this.ae);
                    }
                }

                @Override // com.bytedance.sdk.openadsdk.core.ugeno.component.xt.m.xt
                public void j(int i2, int i3) {
                    if (m.this.r != null) {
                        m.this.r.j(i2, i3);
                    }
                }

                @Override // com.bytedance.sdk.openadsdk.core.ugeno.component.xt.m.xt
                public void j(RecyclerView recyclerView, int i2) {
                    if (m.this.r != null) {
                        m.this.r.j(recyclerView, i2);
                    }
                }

                @Override // com.bytedance.sdk.openadsdk.core.ugeno.component.xt.m.xt
                public void j(int i2, View view, com.bytedance.sdk.openadsdk.core.ugeno.component.xt.cw cwVar) {
                    if (m.this.r != null) {
                        m.this.r.j(m.this.ae, i2, view, cwVar);
                    }
                }
            });
            ((com.bytedance.sdk.openadsdk.core.ugeno.component.xt.m) this.ae).j(new com.bytedance.sdk.openadsdk.core.ugeno.component.xt.r() { // from class: com.bytedance.sdk.openadsdk.core.ugeno.ae.m.3
                @Override // com.bytedance.sdk.openadsdk.core.ugeno.component.xt.r
                public void j(com.bytedance.adsdk.ugeno.xt.cw<View> cwVar) {
                    if (m.this.r != null) {
                        m.this.r.up(cwVar);
                    }
                }

                @Override // com.bytedance.sdk.openadsdk.core.ugeno.component.xt.r
                public void xt(com.bytedance.adsdk.ugeno.xt.cw<View> cwVar) {
                    if (m.this.r != null) {
                        m.this.r.m(cwVar);
                    }
                }
            });
        }
        azVar.j(new oq() { // from class: com.bytedance.sdk.openadsdk.core.ugeno.ae.m.4
            @Override // com.bytedance.adsdk.ugeno.cw.oq
            public void j(com.bytedance.adsdk.ugeno.xt.cw cwVar) {
                if (m.this.up != null) {
                    m.this.up.cw(cwVar);
                }
            }
        });
        azVar.j(this);
        JSONObject jSONObjectTv = this.m.tv();
        if (list.size() > 0) {
            try {
                jSONObjectTv.put("ugen_sub_meta", list.get(0).j());
            } catch (JSONException e) {
                vl.j(e);
            }
        }
        azVar.xt(jSONObjectTv);
        this.xt.j(0L);
        if (aeVar != null) {
            aeVar.j(this.cw);
        }
    }

    public void j(r rVar) {
        this.r = rVar;
    }

    public void j(tl tlVar) {
        this.g = tlVar;
    }

    public void j(cw cwVar) {
        this.up = cwVar;
    }

    public void j(final JSONObject jSONObject, final List<com.bytedance.sdk.openadsdk.core.ugeno.component.xt.cw> list, final ae aeVar) {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            xt(jSONObject, list, aeVar);
        } else {
            tj.m().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.ugeno.ae.m.1
                @Override // java.lang.Runnable
                public void run() {
                    m.this.xt(jSONObject, (List<com.bytedance.sdk.openadsdk.core.ugeno.component.xt.cw>) list, aeVar);
                }
            });
        }
    }

    public void j(qv qvVar) {
        this.oq = qvVar;
    }

    public void j(xt xtVar) {
        this.tl = xtVar;
    }

    public com.bytedance.adsdk.ugeno.xt.cw j() {
        return this.ae;
    }

    @Override // com.bytedance.adsdk.ugeno.cw.w
    public void j(av avVar, w.xt xtVar, w.j jVar) {
        tl tlVar;
        if (avVar == null) {
            return;
        }
        if (avVar.xt() == 1) {
            xt(avVar, (w.xt) null, (w.j) null);
            return;
        }
        if (avVar.xt() != 10 || (tlVar = this.g) == null) {
            return;
        }
        tlVar.xt(avVar.j());
        rn rnVar = this.qv;
        if (rnVar != null) {
            rnVar.j("webviewVisible", (JSONObject) null);
        }
    }

    private void xt(av avVar, w.xt xtVar, w.j jVar) {
        if (avVar == null || avVar.j() == null) {
            return;
        }
        JSONObject jSONObjectCw = avVar.cw();
        String strOptString = jSONObjectCw.optString("type");
        String strOptString2 = jSONObjectCw.optString("nodeId");
        strOptString.hashCode();
        if (strOptString.equals("onDismiss")) {
            com.bytedance.adsdk.ugeno.xt.cw<T> cwVarR = this.cw.r(strOptString2);
            if (cwVarR != 0) {
                cwVarR.xt(8);
            }
        } else if (!strOptString.equals("onShow")) {
            cw cwVar = this.up;
            if (cwVar != null) {
                cwVar.cw(avVar.j());
            }
        } else {
            com.bytedance.adsdk.ugeno.xt.cw<T> cwVarR2 = this.cw.r(strOptString2);
            if (cwVarR2 != 0) {
                cwVarR2.xt(0);
            }
        }
        final String strOptString3 = jSONObjectCw.optString("reportType");
        if (!TextUtils.isEmpty(strOptString3)) {
            com.bytedance.sdk.openadsdk.core.kt.ws.j().xt(new com.bytedance.sdk.openadsdk.vl.j.j() { // from class: com.bytedance.sdk.openadsdk.core.ugeno.ae.m.5
                @Override // com.bytedance.sdk.openadsdk.vl.j.j
                public com.bytedance.sdk.openadsdk.core.kt.j.j j() throws Exception {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.putOpt("type", strOptString3);
                    return com.bytedance.sdk.openadsdk.core.kt.j.xt.xt().j("agg_click").xt(jSONObject.toString());
                }
            }, "agg_click");
        }
        if (xtVar == null || avVar.r() == null) {
            return;
        }
        xtVar.j(avVar.r());
    }
}
