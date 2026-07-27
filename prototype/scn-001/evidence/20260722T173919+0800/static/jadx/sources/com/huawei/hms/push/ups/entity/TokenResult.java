package com.huawei.hms.push.ups.entity;

/* JADX INFO: loaded from: classes4.dex */
public class TokenResult extends CodeResult {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f12495c;

    public TokenResult() {
    }

    public String getToken() {
        return this.f12495c;
    }

    public void setToken(String str) {
        this.f12495c = str;
    }

    public TokenResult(int i) {
        super(i);
    }

    public TokenResult(int i, String str) {
        super(i, str);
    }

    public TokenResult(String str) {
        this.f12495c = str;
    }
}
