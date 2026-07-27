package com.example.config.model;

import com.taobao.accs.common.Constants;
import defpackage.pn1;

/* JADX INFO: loaded from: classes3.dex */
public final class WxShareKS {
    private String appKey;
    private String appSecret;

    public WxShareKS(String str, String str2) {
        pn1.f(str, Constants.KEY_APP_KEY);
        pn1.f(str2, "appSecret");
        this.appKey = str;
        this.appSecret = str2;
    }

    public static /* synthetic */ WxShareKS copy$default(WxShareKS wxShareKS, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = wxShareKS.appKey;
        }
        if ((i & 2) != 0) {
            str2 = wxShareKS.appSecret;
        }
        return wxShareKS.copy(str, str2);
    }

    public final String component1() {
        return this.appKey;
    }

    public final String component2() {
        return this.appSecret;
    }

    public final WxShareKS copy(String str, String str2) {
        pn1.f(str, Constants.KEY_APP_KEY);
        pn1.f(str2, "appSecret");
        return new WxShareKS(str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof WxShareKS)) {
            return false;
        }
        WxShareKS wxShareKS = (WxShareKS) obj;
        return pn1.a(this.appKey, wxShareKS.appKey) && pn1.a(this.appSecret, wxShareKS.appSecret);
    }

    public final String getAppKey() {
        return this.appKey;
    }

    public final String getAppSecret() {
        return this.appSecret;
    }

    public int hashCode() {
        return (this.appKey.hashCode() * 31) + this.appSecret.hashCode();
    }

    public final void setAppKey(String str) {
        pn1.f(str, "<set-?>");
        this.appKey = str;
    }

    public final void setAppSecret(String str) {
        pn1.f(str, "<set-?>");
        this.appSecret = str;
    }

    public String toString() {
        return "WxShareKS(appKey=" + this.appKey + ", appSecret=" + this.appSecret + ')';
    }
}
