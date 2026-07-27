package com.beizi.fusion.model;

import com.taobao.accs.common.Constants;

/* JADX INFO: loaded from: classes2.dex */
public class S2SBiddingConfig {

    @JsonNode(key = Constants.KEY_APP_KEY)
    private String appKey;

    @JsonNode(key = "secret")
    private String secret;

    @JsonNode(key = "url")
    private String url;

    public String getAppKey() {
        return this.appKey;
    }

    public String getSecret() {
        return this.secret;
    }

    public String getUrl() {
        return this.url;
    }

    public void setAppKey(String str) {
        this.appKey = str;
    }

    public void setSecret(String str) {
        this.secret = str;
    }

    public void setUrl(String str) {
        this.url = str;
    }
}
