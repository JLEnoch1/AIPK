package com.bytedance.sdk.openadsdk.mediation.ad;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class MediationAdSlot implements IMediationAdSlot {
    private boolean ae;
    private MediationSplashRequestInfo av;
    private String az;
    private String cw;
    private boolean g;
    private boolean j;
    private float jy;
    private boolean m;
    private String oq;
    private boolean qv;
    private int r;
    private Map<String, Object> tl;
    private float up;
    private MediationNativeToBannerListener vl;
    private float ws;
    private boolean xt;

    public static class Builder {
        private boolean ae;
        private MediationSplashRequestInfo av;
        private String az;
        private boolean cw;
        private boolean j;
        private int oq;
        private boolean qv;
        private float r;
        private String tl;
        private boolean up;
        private MediationNativeToBannerListener vl;
        private boolean xt;
        private Map<String, Object> m = new HashMap();
        private String g = "";
        private float jy = 80.0f;
        private float ws = 80.0f;

        public MediationAdSlot build() {
            MediationAdSlot mediationAdSlot = new MediationAdSlot();
            mediationAdSlot.j = this.j;
            mediationAdSlot.xt = this.xt;
            mediationAdSlot.ae = this.cw;
            mediationAdSlot.up = this.r;
            mediationAdSlot.m = this.up;
            mediationAdSlot.tl = this.m;
            mediationAdSlot.g = this.ae;
            mediationAdSlot.oq = this.tl;
            mediationAdSlot.cw = this.g;
            mediationAdSlot.r = this.oq;
            mediationAdSlot.qv = this.qv;
            mediationAdSlot.vl = this.vl;
            mediationAdSlot.jy = this.jy;
            mediationAdSlot.ws = this.ws;
            mediationAdSlot.az = this.az;
            mediationAdSlot.av = this.av;
            return mediationAdSlot;
        }

        public Builder setAllowShowCloseBtn(boolean z) {
            this.qv = z;
            return this;
        }

        public Builder setBidNotify(boolean z) {
            this.ae = z;
            return this;
        }

        public Builder setExtraObject(String str, Object obj) {
            Map<String, Object> map = this.m;
            if (map != null) {
                map.put(str, obj);
            }
            return this;
        }

        public Builder setMediationNativeToBannerListener(MediationNativeToBannerListener mediationNativeToBannerListener) {
            this.vl = mediationNativeToBannerListener;
            return this;
        }

        public Builder setMediationSplashRequestInfo(MediationSplashRequestInfo mediationSplashRequestInfo) {
            this.av = mediationSplashRequestInfo;
            return this;
        }

        public Builder setMuted(boolean z) {
            this.cw = z;
            return this;
        }

        @Deprecated
        public Builder setRewardAmount(int i) {
            this.oq = i;
            return this;
        }

        @Deprecated
        public Builder setRewardName(String str) {
            this.g = str;
            return this;
        }

        public Builder setScenarioId(String str) {
            this.tl = str;
            return this;
        }

        public Builder setShakeViewSize(float f, float f2) {
            this.jy = f;
            this.ws = f2;
            return this;
        }

        public Builder setSplashPreLoad(boolean z) {
            this.xt = z;
            return this;
        }

        public Builder setSplashShakeButton(boolean z) {
            this.j = z;
            return this;
        }

        public Builder setUseSurfaceView(boolean z) {
            this.up = z;
            return this;
        }

        public Builder setVolume(float f) {
            this.r = f;
            return this;
        }

        public Builder setWxAppId(String str) {
            this.az = str;
            return this;
        }
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.ad.IMediationAdSlot
    public Map<String, Object> getExtraObject() {
        return this.tl;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.ad.IMediationAdSlot
    public int getRewardAmount() {
        return this.r;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.ad.IMediationAdSlot
    public String getRewardName() {
        return this.cw;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.ad.IMediationAdSlot
    public String getScenarioId() {
        return this.oq;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.ad.IMediationAdSlot
    public float getShakeViewHeight() {
        return this.ws;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.ad.IMediationAdSlot
    public float getShakeViewWidth() {
        return this.jy;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.ad.IMediationAdSlot
    public float getVolume() {
        return this.up;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.ad.IMediationAdSlot
    public String getWxAppId() {
        return this.az;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.ad.IMediationAdSlot
    public boolean isAllowShowCloseBtn() {
        return this.qv;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.ad.IMediationAdSlot
    public boolean isBidNotify() {
        return this.g;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.ad.IMediationAdSlot
    public boolean isMuted() {
        return this.ae;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.ad.IMediationAdSlot
    public boolean isSplashPreLoad() {
        return this.xt;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.ad.IMediationAdSlot
    public boolean isSplashShakeButton() {
        return this.j;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.ad.IMediationAdSlot
    public boolean isUseSurfaceView() {
        return this.m;
    }

    private MediationAdSlot() {
        this.cw = "";
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.ad.IMediationAdSlot
    public MediationNativeToBannerListener getMediationNativeToBannerListener() {
        return this.vl;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.ad.IMediationAdSlot
    public MediationSplashRequestInfo getMediationSplashRequestInfo() {
        return this.av;
    }
}
