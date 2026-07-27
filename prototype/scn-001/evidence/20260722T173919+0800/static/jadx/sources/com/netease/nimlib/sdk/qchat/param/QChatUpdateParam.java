package com.netease.nimlib.sdk.qchat.param;

import androidx.annotation.NonNull;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class QChatUpdateParam {
    private String env;
    private String extension;
    private String pushContent;
    private Map<String, Object> pushPayload;

    @NonNull
    private String postscript = "";
    private boolean routeEnable = true;

    public String getEnv() {
        return this.env;
    }

    public String getExtension() {
        return this.extension;
    }

    @NonNull
    public String getPostscript() {
        return this.postscript;
    }

    public String getPushContent() {
        return this.pushContent;
    }

    public Map<String, Object> getPushPayload() {
        return this.pushPayload;
    }

    public boolean isRouteEnable() {
        return this.routeEnable;
    }

    public void setEnv(String str) {
        this.env = str;
    }

    public void setExtension(String str) {
        this.extension = str;
    }

    public void setPostscript(@NonNull String str) {
        this.postscript = str;
    }

    public void setPushContent(String str) {
        this.pushContent = str;
    }

    public void setPushPayload(Map<String, Object> map) {
        this.pushPayload = map;
    }

    public void setRouteEnable(boolean z) {
        this.routeEnable = z;
    }
}
