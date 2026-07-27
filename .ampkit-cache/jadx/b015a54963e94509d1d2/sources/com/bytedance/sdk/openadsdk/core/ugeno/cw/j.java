package com.bytedance.sdk.openadsdk.core.ugeno.cw;

import android.app.Activity;
import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.OvalShape;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import anetwork.channel.util.RequestConstant;
import com.bytedance.adsdk.ugeno.cw.av;
import com.bytedance.sdk.component.oq.ae;
import com.bytedance.sdk.component.oq.g;
import com.bytedance.sdk.component.utils.kt;
import com.bytedance.sdk.component.utils.vl;
import com.bytedance.sdk.openadsdk.core.activity.base.TTNativePageActivity;
import com.bytedance.sdk.openadsdk.core.jy.up;
import com.bytedance.sdk.openadsdk.core.qv.cw.oq;
import com.bytedance.sdk.openadsdk.core.qv.tl;
import com.bytedance.sdk.openadsdk.core.rn.ed;
import com.bytedance.sdk.openadsdk.core.rn.m;
import com.bytedance.sdk.openadsdk.core.rn.uf;
import com.bytedance.sdk.openadsdk.core.s;
import com.bytedance.sdk.openadsdk.core.tj.ln;
import com.bytedance.sdk.openadsdk.core.tj.m;
import com.bytedance.sdk.openadsdk.core.tj.n;
import com.bytedance.sdk.openadsdk.core.tj.r;
import com.bytedance.sdk.openadsdk.core.ugeno.ae.up;
import com.bytedance.sdk.openadsdk.core.ugeno.cw.xt;
import com.bytedance.sdk.openadsdk.core.v;
import com.bytedance.sdk.openadsdk.core.v.xt;
import com.netease.nimlib.sdk.team.model.MuteMemberAttachment;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class j implements xt.j {
    private Activity ae;
    private com.bytedance.sdk.openadsdk.core.multipro.xt.j av;
    private com.bytedance.adsdk.ugeno.widget.image.xt az;
    protected com.bytedance.sdk.openadsdk.core.ugeno.r.j cw;
    private com.bytedance.adsdk.ugeno.xt.cw g;
    private com.bytedance.sdk.openadsdk.core.qv.xt.j i = new com.bytedance.sdk.openadsdk.core.qv.xt.j() { // from class: com.bytedance.sdk.openadsdk.core.ugeno.cw.j.8
        @Override // com.bytedance.sdk.openadsdk.core.qv.xt.j
        public void cw(long j, long j2, String str, String str2) {
        }

        @Override // com.bytedance.sdk.openadsdk.core.qv.xt.j
        public void j() {
        }

        @Override // com.bytedance.sdk.openadsdk.core.qv.xt.j
        public void j(long j, long j2, String str, String str2) {
        }

        @Override // com.bytedance.sdk.openadsdk.core.qv.xt.j
        public void j(long j, String str, String str2) {
        }

        @Override // com.bytedance.sdk.openadsdk.core.qv.xt.j
        public void j(String str, String str2) {
        }

        @Override // com.bytedance.sdk.openadsdk.core.qv.xt.j
        public void xt(long j, long j2, String str, String str2) {
        }
    };
    protected n j;
    private String jy;
    private up m;
    private com.bytedance.sdk.openadsdk.core.qv.xt.cw oq;
    private JSONObject qv;
    protected String r;
    private ViewGroup tl;
    protected int up;
    private r vl;
    private com.bytedance.sdk.openadsdk.core.ugeno.component.video.xt ws;
    protected xt xt;

    public j(Activity activity, ViewGroup viewGroup, up upVar, n nVar, String str, int i, com.bytedance.sdk.openadsdk.core.multipro.xt.j jVar) {
        this.j = nVar;
        this.ae = activity;
        this.m = upVar;
        this.tl = viewGroup;
        this.r = str;
        this.up = i;
        this.av = jVar;
    }

    private String ae() {
        return uf.av(this.j);
    }

    private void g() {
        com.bytedance.sdk.openadsdk.core.ugeno.component.video.xt xtVar = this.ws;
        if (xtVar != null) {
            xtVar.j(this.av);
        }
    }

    private void tl() {
        if (this.oq == null) {
            com.bytedance.sdk.openadsdk.core.qv.xt.cw cwVarJ = tl.j(this.ae, this.jy, this.j, this.r);
            this.oq = cwVarJ;
            cwVarJ.j(oq.j(this.j));
            this.oq.j(this.i, false);
            this.oq.xt(false);
        }
        this.oq.j(this.ae);
    }

    protected void j(com.bytedance.adsdk.ugeno.xt.cw<View> cwVar) {
    }

    protected void j(JSONObject jSONObject) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void cw(final JSONObject jSONObject) {
        com.bytedance.sdk.openadsdk.core.ugeno.ae.up.j(this.j.tj(), "lp_" + this.j.kt(), this.j.f(), new up.j() { // from class: com.bytedance.sdk.openadsdk.core.ugeno.cw.j.2
            @Override // com.bytedance.sdk.openadsdk.core.ugeno.ae.up.j
            public void j(JSONObject jSONObject2) {
                if (jSONObject2 == null) {
                    j.this.m.j(-1, "template info load fail");
                    com.bytedance.sdk.openadsdk.core.ugeno.r.j jVar = j.this.cw;
                    if (jVar != null) {
                        jVar.j(-1);
                        return;
                    }
                    return;
                }
                try {
                    jSONObject.put("creative", j.this.j.tv());
                    j.this.j(jSONObject);
                    j.this.j(jSONObject2, jSONObject);
                } catch (JSONException e) {
                    vl.j(e);
                }
            }
        });
    }

    private String m() {
        JSONObject jSONObject = this.qv;
        if (jSONObject == null) {
            return ae();
        }
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("download_buttons");
        if (jSONArrayOptJSONArray == null) {
            return ae();
        }
        JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(0);
        if (jSONObjectOptJSONObject == null) {
            return ae();
        }
        String strOptString = jSONObjectOptJSONObject.optString("url");
        return TextUtils.isEmpty(strOptString) ? ae() : strOptString;
    }

    private void r(final JSONObject jSONObject) {
        if (this.vl != null) {
            try {
                JSONObject jSONObject2 = new JSONObject(this.vl.m());
                jSONObject2.put("is_support_func_desc", RequestConstant.TRUE);
                jSONObject.put("app", jSONObject2);
                cw(jSONObject);
                return;
            } catch (Throwable unused) {
                return;
            }
        }
        String strM = m();
        this.jy = strM;
        if (!TextUtils.isEmpty(strM)) {
            ae.xt(new g("tt_pl_download_check") { // from class: com.bytedance.sdk.openadsdk.core.ugeno.cw.j.4
                @Override // java.lang.Runnable
                public void run() {
                    j jVar = j.this;
                    s<com.bytedance.sdk.openadsdk.core.jy.j> sVarJ = v.j();
                    j jVar2 = j.this;
                    jVar.vl = sVarJ.j(jVar2.j, jVar2.jy);
                    try {
                        JSONObject jSONObject3 = j.this.vl != null ? new JSONObject(j.this.vl.m()) : j.this.j.ov() != null ? new JSONObject(j.this.j.ov()) : new JSONObject();
                        jSONObject3.put("is_support_func_desc", RequestConstant.TRUE);
                        jSONObject.put("app", jSONObject3);
                        jSONObject3.put("download_url", j.this.jy);
                        j.this.cw(jSONObject);
                    } catch (Throwable unused2) {
                    }
                }
            });
            return;
        }
        com.bytedance.sdk.openadsdk.core.ugeno.r.j jVar = this.cw;
        if (jVar != null) {
            jVar.j(-4);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void up() {
        n nVar = this.j;
        if (nVar == null || ln.g(nVar) != 200) {
            return;
        }
        com.bytedance.adsdk.ugeno.xt.cw cwVarR = this.g.r("video");
        if (cwVarR instanceof com.bytedance.sdk.openadsdk.core.ugeno.component.video.xt) {
            com.bytedance.sdk.openadsdk.core.ugeno.component.video.xt xtVar = (com.bytedance.sdk.openadsdk.core.ugeno.component.video.xt) cwVarR;
            this.ws = xtVar;
            xtVar.up(true);
            g();
        }
        com.bytedance.adsdk.ugeno.xt.cw cwVarR2 = this.g.r(MuteMemberAttachment.TAG_MUTE);
        if (cwVarR2 instanceof com.bytedance.adsdk.ugeno.widget.image.xt) {
            this.az = (com.bytedance.adsdk.ugeno.widget.image.xt) cwVarR2;
            ShapeDrawable shapeDrawable = new ShapeDrawable(new OvalShape());
            shapeDrawable.getPaint().setColor(Color.parseColor("#99333333"));
            shapeDrawable.setIntrinsicWidth(ed.cw(this.ae, 28.0f));
            shapeDrawable.setIntrinsicHeight(ed.cw(this.ae, 28.0f));
            this.az.g().setBackground(shapeDrawable);
        }
        com.bytedance.sdk.openadsdk.core.multipro.xt.j jVar = this.av;
        if (jVar != null) {
            j(jVar.tl);
        } else {
            j(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void xt(JSONObject jSONObject) {
        this.qv = jSONObject;
        r(jSONObject);
    }

    private void xt(boolean z) {
        tl();
        com.bytedance.sdk.openadsdk.core.qv.xt.cw cwVar = this.oq;
        if (cwVar instanceof com.bytedance.sdk.openadsdk.core.qv.cw.tl) {
            ((com.bytedance.sdk.openadsdk.core.qv.cw.tl) cwVar).m().j(z);
        }
    }

    private void cw(boolean z) {
        xt(false);
        r(z);
    }

    public void j(com.bytedance.sdk.openadsdk.core.ugeno.r.j jVar) {
        this.cw = jVar;
    }

    private void cw(n nVar) {
        String strG;
        if (nVar == null) {
            return;
        }
        m mVarEt = nVar.et();
        r rVar = this.vl;
        if (rVar != null) {
            strG = rVar.r();
        } else {
            strG = mVarEt == null ? "" : mVarEt.g();
        }
        com.bytedance.sdk.openadsdk.core.rn.m.xt(this.ae, strG, nVar.fs(), new m.j() { // from class: com.bytedance.sdk.openadsdk.core.ugeno.cw.j.7
            @Override // com.bytedance.sdk.openadsdk.core.rn.m.j
            public void onDialogBtnNo() {
                if (j.this.ae instanceof TTNativePageActivity) {
                    ((TTNativePageActivity) j.this.ae).r();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.rn.m.j
            public void onDialogBtnYes() {
                j.this.r(true);
                if (j.this.ae instanceof TTNativePageActivity) {
                    ((TTNativePageActivity) j.this.ae).r();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.rn.m.j
            public void onDialogCancel() {
                if (j.this.ae instanceof TTNativePageActivity) {
                    ((TTNativePageActivity) j.this.ae).r();
                }
            }
        });
    }

    public void j() {
        this.xt = new xt(this.ae, this.m, this.r, this.up);
        if (this.j.x() != null) {
            try {
                xt(new JSONObject(this.j.x().toString()));
                return;
            } catch (JSONException e) {
                vl.j(e);
                return;
            }
        }
        int iKt = this.j.kt();
        if (iKt != 5 && iKt != 4) {
            com.bytedance.sdk.openadsdk.core.v.xt.j(this.j.mi(), new xt.j() { // from class: com.bytedance.sdk.openadsdk.core.ugeno.cw.j.1
                @Override // com.bytedance.sdk.openadsdk.core.v.xt.j
                public void j(JSONObject jSONObject) {
                    j.this.xt(jSONObject);
                }

                @Override // com.bytedance.sdk.openadsdk.core.v.xt.j
                public void j(int i, String str) {
                    j.this.m.j(-3, "ad meta info load fail");
                    com.bytedance.sdk.openadsdk.core.ugeno.r.j jVar = j.this.cw;
                    if (jVar != null) {
                        jVar.j(-3);
                    }
                }
            });
        } else {
            xt(new JSONObject());
        }
    }

    private boolean xt(av avVar) {
        if (avVar == null) {
            return false;
        }
        View viewG = avVar.j().g();
        if (!(viewG instanceof TextView)) {
            return false;
        }
        CharSequence text = ((TextView) viewG).getText();
        if (TextUtils.isEmpty(text)) {
            return false;
        }
        return text.toString().contains("下载");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void r(boolean z) {
        tl();
        com.bytedance.sdk.openadsdk.core.xt.j jVar = new com.bytedance.sdk.openadsdk.core.xt.j(this.ae, this.j, "embeded_ad_landingpage", this.up);
        ((com.bytedance.sdk.openadsdk.core.xt.j.j.j) jVar.j(com.bytedance.sdk.openadsdk.core.xt.j.j.j.class)).cw(true);
        ((com.bytedance.sdk.openadsdk.core.xt.j.j.j) jVar.j(com.bytedance.sdk.openadsdk.core.xt.j.j.j.class)).j(true);
        this.oq.cw(z);
        this.oq.j(this.j, false);
        ((com.bytedance.sdk.openadsdk.core.xt.j.j.j) jVar.j(com.bytedance.sdk.openadsdk.core.xt.j.j.j.class)).j(this.oq);
        this.oq.j(uf.mi(this.j), false);
    }

    public void cw() {
        com.bytedance.sdk.openadsdk.core.qv.xt.cw cwVar = this.oq;
        if (cwVar != null) {
            cwVar.j();
        }
        com.bytedance.sdk.openadsdk.core.ugeno.component.video.xt xtVar = this.ws;
        if (xtVar != null) {
            xtVar.ya();
        }
    }

    private void xt(n nVar) {
        String strOv;
        if (nVar == null) {
            return;
        }
        if (this.vl != null) {
            com.bytedance.sdk.openadsdk.core.tj.m mVarEt = nVar.et();
            if (mVarEt != null) {
                this.vl.j(mVarEt.r());
                this.vl.j(mVarEt.cw());
            }
            strOv = this.vl.m();
        } else {
            strOv = nVar.ov();
        }
        Activity activity = this.ae;
        if (activity instanceof TTNativePageActivity) {
            ((TTNativePageActivity) activity).cw();
        }
        com.bytedance.sdk.openadsdk.core.rn.m.j(this.ae, nVar.fs(), new m.j() { // from class: com.bytedance.sdk.openadsdk.core.ugeno.cw.j.6
            @Override // com.bytedance.sdk.openadsdk.core.rn.m.j
            public void onDialogBtnNo() {
                if (j.this.ae instanceof TTNativePageActivity) {
                    ((TTNativePageActivity) j.this.ae).r();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.rn.m.j
            public void onDialogBtnYes() {
                j.this.r(true);
                if (j.this.ae instanceof TTNativePageActivity) {
                    ((TTNativePageActivity) j.this.ae).r();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.rn.m.j
            public void onDialogCancel() {
                if (j.this.ae instanceof TTNativePageActivity) {
                    ((TTNativePageActivity) j.this.ae).r();
                }
            }
        }, strOv);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j(JSONObject jSONObject, JSONObject jSONObject2) {
        this.m.xt();
        this.xt.j(this);
        this.xt.j(jSONObject, jSONObject2, new com.bytedance.sdk.openadsdk.core.ugeno.ae.ae() { // from class: com.bytedance.sdk.openadsdk.core.ugeno.cw.j.3
            @Override // com.bytedance.sdk.openadsdk.core.ugeno.ae.ae
            public void j(int i, String str) {
                com.bytedance.sdk.openadsdk.core.ugeno.r.j jVar = j.this.cw;
                if (jVar != null) {
                    jVar.j(i);
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.ugeno.ae.ae
            public void j(com.bytedance.adsdk.ugeno.xt.cw<View> cwVar) {
                j.this.g = cwVar;
                j.this.tl.addView(cwVar.g(), new FrameLayout.LayoutParams(cwVar.rn(), cwVar.wq()));
                com.bytedance.sdk.openadsdk.core.ugeno.r.j jVar = j.this.cw;
                if (jVar != null) {
                    jVar.j(cwVar.g());
                }
                j.this.up();
                j.this.j(cwVar);
            }
        });
    }

    private void j(boolean z) {
        com.bytedance.sdk.openadsdk.core.ugeno.component.video.xt xtVar = this.ws;
        if (xtVar != null) {
            xtVar.r(z);
        }
        com.bytedance.adsdk.ugeno.widget.image.xt xtVar2 = this.az;
        if (xtVar2 == null || xtVar2.g() == null) {
            return;
        }
        kt.j((Context) this.ae, z ? "tt_mute" : "tt_unmute", (ImageView) this.az.g());
    }

    public void r() {
        com.bytedance.sdk.openadsdk.core.qv.xt.cw cwVar = this.oq;
        if (cwVar != null) {
            cwVar.xt();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.ugeno.cw.xt.j
    public void j(av avVar) {
        JSONObject jSONObjectCw;
        com.bytedance.sdk.openadsdk.core.ugeno.component.video.xt xtVar;
        if (avVar == null || avVar.xt() != 1 || (jSONObjectCw = avVar.cw()) == null) {
            return;
        }
        String strOptString = jSONObjectCw.optString("type");
        strOptString.hashCode();
        switch (strOptString) {
            case "openAppPermission":
                j(this.j);
                break;
            case "clickVideo":
                com.bytedance.sdk.openadsdk.core.ugeno.component.video.xt xtVar2 = this.ws;
                if (xtVar2 != null) {
                    xtVar2.ry();
                    break;
                }
                break;
            case "openAppFunctionDesc":
                cw(this.j);
                break;
            case "downloadEvent":
                xt(true);
                r(xt(avVar));
                break;
            case "downloadDirect":
                cw(xt(avVar));
                break;
            case "muteVideo":
                if (this.az != null && (xtVar = this.ws) != null) {
                    j(!xtVar.tl());
                    break;
                }
                break;
            case "openAppPolicy":
                xt(this.j);
                break;
            case "openInfringement":
                com.bytedance.sdk.openadsdk.core.rn.m.j(this.ae, this.r, this.j);
                break;
        }
    }

    public void xt() {
        com.bytedance.sdk.openadsdk.core.ugeno.component.video.xt xtVar = this.ws;
        if (xtVar != null) {
            xtVar.sm();
        }
    }

    private void j(n nVar) {
        String strOv;
        if (nVar == null) {
            return;
        }
        if (this.vl != null) {
            com.bytedance.sdk.openadsdk.core.tj.m mVarEt = nVar.et();
            if (mVarEt != null) {
                this.vl.j(mVarEt.r());
                this.vl.j(mVarEt.cw());
            }
            strOv = this.vl.m();
        } else {
            strOv = nVar.ov();
        }
        Activity activity = this.ae;
        if (activity instanceof TTNativePageActivity) {
            ((TTNativePageActivity) activity).cw();
        }
        com.bytedance.sdk.openadsdk.core.rn.m.j(this.ae, nVar.fs(), strOv, new m.j() { // from class: com.bytedance.sdk.openadsdk.core.ugeno.cw.j.5
            @Override // com.bytedance.sdk.openadsdk.core.rn.m.j
            public void onDialogBtnNo() {
                if (j.this.ae instanceof TTNativePageActivity) {
                    ((TTNativePageActivity) j.this.ae).r();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.rn.m.j
            public void onDialogBtnYes() {
                j.this.r(true);
                if (j.this.ae instanceof TTNativePageActivity) {
                    ((TTNativePageActivity) j.this.ae).r();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.rn.m.j
            public void onDialogCancel() {
                if (j.this.ae instanceof TTNativePageActivity) {
                    ((TTNativePageActivity) j.this.ae).r();
                }
            }
        });
    }
}
