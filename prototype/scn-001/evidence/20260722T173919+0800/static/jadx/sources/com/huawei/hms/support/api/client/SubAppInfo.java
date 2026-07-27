package com.huawei.hms.support.api.client;

/* JADX INFO: loaded from: classes4.dex */
public class SubAppInfo {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f12521a;

    public SubAppInfo(SubAppInfo subAppInfo) {
        if (subAppInfo != null) {
            this.f12521a = subAppInfo.getSubAppID();
        }
    }

    public String getSubAppID() {
        return this.f12521a;
    }

    public void setSubAppID(String str) {
        this.f12521a = str;
    }

    public SubAppInfo(String str) {
        this.f12521a = str;
    }
}
