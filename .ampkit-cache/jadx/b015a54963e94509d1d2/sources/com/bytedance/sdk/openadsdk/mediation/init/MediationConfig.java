package com.bytedance.sdk.openadsdk.mediation.init;

import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class MediationConfig implements IMediationConfig {
    private boolean ae;
    private MediationConfigUserInfoForSegment cw;
    private boolean g;
    private String j;
    private JSONObject m;
    private boolean oq;
    private String qv;
    private Map<String, Object> r;
    private String tl;
    private boolean up;
    private boolean xt;

    public static class Builder {
        private boolean ae;
        private MediationConfigUserInfoForSegment cw;
        private boolean g;
        private String j;
        private JSONObject m;
        private boolean oq;
        private String qv;
        private Map<String, Object> r;
        private String tl;
        private boolean up;
        private boolean xt;

        public MediationConfig build() {
            MediationConfig mediationConfig = new MediationConfig();
            mediationConfig.j = this.j;
            mediationConfig.xt = this.xt;
            mediationConfig.cw = this.cw;
            mediationConfig.r = this.r;
            mediationConfig.up = this.up;
            mediationConfig.m = this.m;
            mediationConfig.ae = this.ae;
            mediationConfig.tl = this.tl;
            mediationConfig.g = this.g;
            mediationConfig.oq = this.oq;
            mediationConfig.qv = this.qv;
            return mediationConfig;
        }

        public Builder setCustomLocalConfig(JSONObject jSONObject) {
            this.m = jSONObject;
            return this;
        }

        public Builder setHttps(boolean z) {
            this.up = z;
            return this;
        }

        @Deprecated
        public Builder setLocalExtra(Map<String, Object> map) {
            this.r = map;
            return this;
        }

        public Builder setMediationConfigUserInfoForSegment(MediationConfigUserInfoForSegment mediationConfigUserInfoForSegment) {
            this.cw = mediationConfigUserInfoForSegment;
            return this;
        }

        public Builder setOpenAdnTest(boolean z) {
            this.xt = z;
            return this;
        }

        public Builder setOpensdkVer(String str) {
            this.tl = str;
            return this;
        }

        public Builder setPublisherDid(String str) {
            this.j = str;
            return this;
        }

        public Builder setSupportH265(boolean z) {
            this.g = z;
            return this;
        }

        public Builder setSupportSplashZoomout(boolean z) {
            this.oq = z;
            return this;
        }

        public Builder setWxAppId(String str) {
            this.qv = str;
            return this;
        }

        public Builder setWxInstalled(boolean z) {
            this.ae = z;
            return this;
        }
    }

    private MediationConfig() {
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.init.IMediationConfig
    public JSONObject getCustomLocalConfig() {
        return this.m;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.init.IMediationConfig
    public boolean getHttps() {
        return this.up;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.init.IMediationConfig
    public Map<String, Object> getLocalExtra() {
        return this.r;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.init.IMediationConfig
    public MediationConfigUserInfoForSegment getMediationConfigUserInfoForSegment() {
        return this.cw;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.init.IMediationConfig
    public String getOpensdkVer() {
        return this.tl;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.init.IMediationConfig
    public String getPublisherDid() {
        return this.j;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.init.IMediationConfig
    public boolean isOpenAdnTest() {
        return this.xt;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.init.IMediationConfig
    public boolean isSupportH265() {
        return this.g;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.init.IMediationConfig
    public boolean isSupportSplashZoomout() {
        return this.oq;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.init.IMediationConfig
    public boolean isWxInstalled() {
        return this.ae;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.init.IMediationConfig
    public String wxAppId() {
        return this.qv;
    }
}
