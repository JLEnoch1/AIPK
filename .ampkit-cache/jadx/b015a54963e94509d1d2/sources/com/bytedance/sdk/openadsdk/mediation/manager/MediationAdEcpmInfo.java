package com.bytedance.sdk.openadsdk.mediation.manager;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class MediationAdEcpmInfo {
    private String ae;
    private Map<String, String> av;
    private String az;
    private String cw;
    private String g;
    private String j;
    private String jy;
    private int m;
    private String oq;
    private String qv;
    private String r;
    private String tl;
    private String up;
    private String vl;
    private String ws;
    private String xt;

    public MediationAdEcpmInfo() {
        this.av = new HashMap();
    }

    public String getAbTestId() {
        return this.ws;
    }

    public String getChannel() {
        return this.vl;
    }

    public Map<String, String> getCustomData() {
        return this.av;
    }

    public String getCustomSdkName() {
        return this.xt;
    }

    public String getEcpm() {
        return this.up;
    }

    public String getErrorMsg() {
        return this.ae;
    }

    public String getLevelTag() {
        return this.r;
    }

    public int getReqBiddingType() {
        return this.m;
    }

    public String getRequestId() {
        return this.tl;
    }

    public String getRitType() {
        return this.g;
    }

    public String getScenarioId() {
        return this.az;
    }

    public String getSdkName() {
        return this.j;
    }

    public String getSegmentId() {
        return this.qv;
    }

    public String getSlotId() {
        return this.cw;
    }

    public String getSubChannel() {
        return this.jy;
    }

    public String getSubRitType() {
        return this.oq;
    }

    public MediationAdEcpmInfo(String str, String str2, String str3, String str4, String str5, int i, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, Map<String, String> map) {
        HashMap map2 = new HashMap();
        this.av = map2;
        this.j = str;
        this.xt = str2;
        this.cw = str3;
        this.r = str4;
        this.up = str5;
        this.m = i;
        this.ae = str6;
        this.tl = str7;
        this.g = str8;
        this.oq = str9;
        this.qv = str10;
        this.vl = str11;
        this.jy = str12;
        this.ws = str13;
        this.az = str14;
        if (map != null) {
            this.av = map;
        } else {
            map2.clear();
        }
    }
}
