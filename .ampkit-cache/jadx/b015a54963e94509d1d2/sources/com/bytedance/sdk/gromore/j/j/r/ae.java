package com.bytedance.sdk.gromore.j.j.r;

import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class ae extends com.bytedance.sdk.openadsdk.mediation.manager.j.xt.j.j {
    private com.bytedance.sdk.gromore.j.j.xt j;

    public ae(com.bytedance.sdk.gromore.j.j.xt xtVar) {
        this.j = xtVar;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.manager.j.xt.j.j
    public String getAbTestId() {
        com.bytedance.sdk.gromore.j.j.xt xtVar = this.j;
        return xtVar != null ? xtVar.az() : "";
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.manager.j.xt.j.j
    public String getChannel() {
        com.bytedance.sdk.gromore.j.j.xt xtVar = this.j;
        return xtVar != null ? xtVar.jy() : "";
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.manager.j.xt.j.j
    public Map<String, String> getCustomData() {
        com.bytedance.sdk.gromore.j.j.xt xtVar = this.j;
        if (xtVar != null) {
            return xtVar.j();
        }
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.manager.j.xt.j.j
    public String getCustomSdkName() {
        com.bytedance.sdk.gromore.j.j.xt xtVar = this.j;
        return xtVar != null ? xtVar.cw() : "";
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.manager.j.xt.j.j
    public String getEcpm() {
        com.bytedance.sdk.gromore.j.j.xt xtVar = this.j;
        return xtVar != null ? xtVar.m() : "";
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.manager.j.xt.j.j
    public String getErrorMsg() {
        com.bytedance.sdk.gromore.j.j.xt xtVar = this.j;
        return xtVar != null ? xtVar.tl() : "";
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.manager.j.xt.j.j
    public String getLevelTag() {
        com.bytedance.sdk.gromore.j.j.xt xtVar = this.j;
        return xtVar != null ? xtVar.up() : "";
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.manager.j.xt.j.j
    public int getReqBiddingType() {
        com.bytedance.sdk.gromore.j.j.xt xtVar = this.j;
        if (xtVar != null) {
            return xtVar.ae();
        }
        return 0;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.manager.j.xt.j.j
    public String getRequestId() {
        com.bytedance.sdk.gromore.j.j.xt xtVar = this.j;
        return xtVar != null ? xtVar.g() : "";
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.manager.j.xt.j.j
    public String getRitType() {
        com.bytedance.sdk.gromore.j.j.xt xtVar = this.j;
        return xtVar != null ? xtVar.oq() : "";
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.manager.j.xt.j.j
    public String getScenarioId() {
        com.bytedance.sdk.gromore.j.j.xt xtVar = this.j;
        return xtVar != null ? xtVar.av() : "";
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.manager.j.xt.j.j
    public String getSdkName() {
        com.bytedance.sdk.gromore.j.j.xt xtVar = this.j;
        return xtVar != null ? xtVar.xt() : "";
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.manager.j.xt.j.j
    public String getSegmentId() {
        com.bytedance.sdk.gromore.j.j.xt xtVar = this.j;
        return xtVar != null ? xtVar.vl() : "";
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.manager.j.xt.j.j
    public String getSlotId() {
        com.bytedance.sdk.gromore.j.j.xt xtVar = this.j;
        return xtVar != null ? xtVar.r() : "";
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.manager.j.xt.j.j
    public String getSubChannel() {
        com.bytedance.sdk.gromore.j.j.xt xtVar = this.j;
        return xtVar != null ? xtVar.ws() : "";
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.manager.j.xt.j.j
    public String getSubRitType() {
        com.bytedance.sdk.gromore.j.j.xt xtVar = this.j;
        return xtVar != null ? xtVar.qv() : "";
    }
}
