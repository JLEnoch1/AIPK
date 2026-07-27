package com.bytedance.sdk.openadsdk.mediation.ad;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class MediationViewBinder implements IMediationViewBinder {
    public final int callToActionId;
    public final int decriptionTextId;
    public final Map<String, Integer> extras;
    public final int groupImage1Id;
    public final int groupImage2Id;
    public final int groupImage3Id;
    public final int iconImageId;
    public final int layoutId;
    public final int logoLayoutId;
    public final int mainImageId;
    public final int mediaViewId;
    public final int shakeViewContainerId;
    public final int sourceId;
    public final int titleId;

    public static class Builder {
        protected int ae;
        protected int cw;
        protected int g;
        protected int j;
        protected int jy;
        protected int m;
        protected int oq;
        protected int qv;
        protected int r;
        protected int tl;
        protected int up;
        protected int vl;
        protected Map<String, Integer> ws;
        protected int xt;

        public Builder(int i) {
            this.ws = Collections.emptyMap();
            this.j = i;
            this.ws = new HashMap();
        }

        public Builder addExtra(String str, int i) {
            this.ws.put(str, Integer.valueOf(i));
            return this;
        }

        public Builder addExtras(Map<String, Integer> map) {
            this.ws = new HashMap(map);
            return this;
        }

        public MediationViewBinder build() {
            return new MediationViewBinder(this);
        }

        public Builder callToActionId(int i) {
            this.r = i;
            return this;
        }

        public Builder descriptionTextId(int i) {
            this.cw = i;
            return this;
        }

        public Builder groupImage1Id(int i) {
            this.oq = i;
            return this;
        }

        public Builder groupImage2Id(int i) {
            this.qv = i;
            return this;
        }

        public Builder groupImage3Id(int i) {
            this.vl = i;
            return this;
        }

        public Builder iconImageId(int i) {
            this.up = i;
            return this;
        }

        public Builder logoLayoutId(int i) {
            this.g = i;
            return this;
        }

        public Builder mainImageId(int i) {
            this.m = i;
            return this;
        }

        public Builder mediaViewIdId(int i) {
            this.ae = i;
            return this;
        }

        public Builder shakeViewContainerId(int i) {
            this.jy = i;
            return this;
        }

        public Builder sourceId(int i) {
            this.tl = i;
            return this;
        }

        public Builder titleId(int i) {
            this.xt = i;
            return this;
        }
    }

    protected MediationViewBinder(Builder builder) {
        this.layoutId = builder.j;
        this.titleId = builder.xt;
        this.decriptionTextId = builder.cw;
        this.callToActionId = builder.r;
        this.iconImageId = builder.up;
        this.mainImageId = builder.m;
        this.mediaViewId = builder.ae;
        this.sourceId = builder.tl;
        this.extras = builder.ws;
        this.groupImage1Id = builder.oq;
        this.groupImage2Id = builder.qv;
        this.groupImage3Id = builder.vl;
        this.logoLayoutId = builder.g;
        this.shakeViewContainerId = builder.jy;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.ad.IMediationViewBinder
    public int getCallToActionId() {
        return this.callToActionId;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.ad.IMediationViewBinder
    public int getDecriptionTextId() {
        return this.decriptionTextId;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.ad.IMediationViewBinder
    public Map<String, Integer> getExtras() {
        return this.extras;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.ad.IMediationViewBinder
    public int getGroupImage1Id() {
        return this.groupImage1Id;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.ad.IMediationViewBinder
    public int getGroupImage2Id() {
        return this.groupImage2Id;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.ad.IMediationViewBinder
    public int getGroupImage3Id() {
        return this.groupImage3Id;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.ad.IMediationViewBinder
    public int getIconImageId() {
        return this.iconImageId;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.ad.IMediationViewBinder
    public int getLayoutId() {
        return this.layoutId;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.ad.IMediationViewBinder
    public int getLogoLayoutId() {
        return this.logoLayoutId;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.ad.IMediationViewBinder
    public int getMainImageId() {
        return this.mainImageId;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.ad.IMediationViewBinder
    public int getMediaViewId() {
        return this.mediaViewId;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.ad.IMediationViewBinder
    public int getShakeViewContainerId() {
        return this.shakeViewContainerId;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.ad.IMediationViewBinder
    public int getSourceId() {
        return this.sourceId;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.ad.IMediationViewBinder
    public int getTitleId() {
        return this.titleId;
    }
}
