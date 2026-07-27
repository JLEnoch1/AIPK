package com.bytedance.sdk.gromore.j.j.ae.m;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.msdk.api.r.qv;
import com.bytedance.msdk.cw.r.jy;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;

/* JADX INFO: loaded from: classes2.dex */
public class cw implements com.bytedance.sdk.gromore.j.j.m.cw {
    private com.bytedance.sdk.openadsdk.tj.j.xt.j.j cw;
    private jy j;
    private boolean r;
    private com.bytedance.sdk.openadsdk.mediation.xt.xt.j xt;

    public cw(Context context, com.bytedance.sdk.openadsdk.mediation.xt.xt.j jVar, com.bytedance.sdk.openadsdk.tj.j.xt.j.j jVar2, boolean z) {
        this.xt = jVar;
        this.r = z;
        com.bytedance.msdk.j.up.cw.xt(MediationConstant.TAG, "CSJMSplashLoader 构造函数创建 mAdSlotValueSet = " + this.xt + " mAdSlotValueSet.getCodeId() = " + this.xt.r());
        if (this.xt != null) {
            this.j = new jy(context);
            this.cw = jVar2;
        }
    }

    @Override // com.bytedance.sdk.gromore.j.j.up
    public void j() {
        j(-1);
    }

    @Override // com.bytedance.sdk.gromore.j.j.m.cw
    public void j(int i) {
        final com.bytedance.sdk.openadsdk.mediation.ad.j.xt.j.cw cwVarJy;
        com.bytedance.msdk.j.up.cw.xt(MediationConstant.TAG, "CSJMSplashLoader load timeout = ".concat(String.valueOf(i)));
        com.bytedance.msdk.core.qv.j.j().xt();
        com.bytedance.msdk.api.j.xt xtVar = new com.bytedance.msdk.api.j.xt(3, this.xt.h());
        xtVar.j(this.r);
        if (i != -1) {
            xtVar.tl(i);
        }
        com.bytedance.sdk.openadsdk.mediation.xt.xt.xt xtVarL = this.xt.l();
        this.j.j(xtVar, (xtVarL == null || (cwVarJy = xtVarL.jy()) == null || TextUtils.isEmpty(cwVarJy.j()) || TextUtils.isEmpty(cwVarJy.cw()) || TextUtils.isEmpty(cwVarJy.xt())) ? null : new qv() { // from class: com.bytedance.sdk.gromore.j.j.ae.m.cw.1
            @Override // com.bytedance.msdk.api.r.qv
            public String cw() {
                return cwVarJy.cw();
            }

            @Override // com.bytedance.msdk.api.r.qv
            public int j() {
                String strJ = cwVarJy.j();
                strJ.hashCode();
                switch (strJ) {
                    case "klevin":
                        return 9;
                    case "pangle":
                        return 1;
                    case "sigmob":
                        return 8;
                    case "xiaomi":
                        return 10;
                    case "ks":
                        return 7;
                    case "gdt":
                        return 3;
                    case "baidu":
                        return 6;
                    case "mintegral":
                        return 4;
                    default:
                        return super.j();
                }
            }

            @Override // com.bytedance.msdk.api.r.qv
            public String r() {
                return cwVarJy.r();
            }

            @Override // com.bytedance.msdk.api.r.qv
            public String xt() {
                return cwVarJy.xt();
            }
        }, new com.bytedance.msdk.api.r.j.g.cw() { // from class: com.bytedance.sdk.gromore.j.j.ae.m.cw.2
            @Override // com.bytedance.msdk.api.r.j.g.cw
            public void j(com.bytedance.msdk.api.j jVar) {
                com.bytedance.msdk.j.up.cw.xt(MediationConstant.TAG, "CSJMSplashLoader onSplashAdLoadFail");
                if (jVar == null || cw.this.cw == null) {
                    return;
                }
                com.bytedance.sdk.gromore.j.j.j jVar2 = new com.bytedance.sdk.gromore.j.j.j(jVar.j, jVar.xt);
                cw.this.cw.j(jVar2);
                cw.this.cw.j(null, jVar2);
            }

            @Override // com.bytedance.msdk.api.r.j.g.cw
            public void j() {
                com.bytedance.msdk.j.up.cw.xt(MediationConstant.TAG, "CSJMSplashLoader onSplashAdLoadSuccess");
                if (cw.this.cw != null) {
                    j jVar = new j(cw.this.j, cw.this.cw);
                    cw.this.cw.j(jVar);
                    cw.this.cw.xt(jVar);
                }
            }
        });
    }
}
