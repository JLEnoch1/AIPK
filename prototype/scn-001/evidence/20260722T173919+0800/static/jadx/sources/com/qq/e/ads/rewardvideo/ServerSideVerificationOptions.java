package com.qq.e.ads.rewardvideo;

import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class ServerSideVerificationOptions {
    public static final String ACTION = "rewardAction";
    public static final String TRANS_ID = "transId";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f17663a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f17664b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final JSONObject f17665c;

    public static class Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f17666a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f17667b;

        public ServerSideVerificationOptions build() {
            return new ServerSideVerificationOptions(this);
        }

        public Builder setCustomData(String str) {
            this.f17666a = str;
            return this;
        }

        public Builder setUserId(String str) {
            this.f17667b = str;
            return this;
        }
    }

    private ServerSideVerificationOptions(Builder builder) {
        this.f17665c = new JSONObject();
        this.f17663a = builder.f17666a;
        this.f17664b = builder.f17667b;
    }

    public String getCustomData() {
        return this.f17663a;
    }

    public JSONObject getOptions() {
        return this.f17665c;
    }

    public String getUserId() {
        return this.f17664b;
    }
}
