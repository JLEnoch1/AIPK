package com.bytedance.sdk.openadsdk;

import com.bytedance.sdk.openadsdk.CSJConfig;
import com.bytedance.sdk.openadsdk.mediation.init.IMediationConfig;

/* JADX INFO: loaded from: classes3.dex */
public final class TTAdConfig extends CSJConfig {

    public static class Builder {
        private CSJConfig.j j = new CSJConfig.j();

        public Builder addExtra(String str, Object obj) {
            this.j.j(str, obj);
            return this;
        }

        public Builder allowShowNotify(boolean z) {
            this.j.xt(z);
            return this;
        }

        public Builder appId(String str) {
            this.j.j(str);
            return this;
        }

        public Builder appName(String str) {
            this.j.xt(str);
            return this;
        }

        public TTAdConfig build() {
            return new TTAdConfig(this.j);
        }

        public Builder customController(TTCustomController tTCustomController) {
            this.j.j(tTCustomController);
            return this;
        }

        public Builder data(String str) {
            this.j.r(str);
            return this;
        }

        public Builder debug(boolean z) {
            this.j.cw(z);
            return this;
        }

        public Builder directDownloadNetworkType(int... iArr) {
            this.j.j(iArr);
            return this;
        }

        public Builder keywords(String str) {
            this.j.cw(str);
            return this;
        }

        public Builder paid(boolean z) {
            this.j.j(z);
            return this;
        }

        public Builder setAgeGroup(int i) {
            this.j.r(i);
            return this;
        }

        public Builder setMediationConfig(IMediationConfig iMediationConfig) {
            this.j.j(iMediationConfig);
            return this;
        }

        public Builder setPluginUpdateConfig(int i) {
            this.j.cw(i);
            return this;
        }

        public Builder supportMultiProcess(boolean z) {
            this.j.r(z);
            return this;
        }

        public Builder themeStatus(int i) {
            this.j.xt(i);
            return this;
        }

        public Builder titleBarTheme(int i) {
            this.j.j(i);
            return this;
        }

        public Builder useMediation(boolean z) {
            this.j.up(z);
            return this;
        }
    }

    private TTAdConfig(CSJConfig.j jVar) {
        super(jVar);
    }
}
