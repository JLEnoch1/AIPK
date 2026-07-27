package com.huawei.hms.push.ups.entity;

/* JADX INFO: loaded from: classes4.dex */
public class CodeResult {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f12493a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f12494b;

    public CodeResult() {
    }

    public String getReason() {
        return this.f12494b;
    }

    public int getReturnCode() {
        return this.f12493a;
    }

    public void setReason(String str) {
        this.f12494b = str;
    }

    public void setReturnCode(int i) {
        this.f12493a = i;
    }

    public CodeResult(int i) {
        this.f12493a = i;
    }

    public CodeResult(int i, String str) {
        this.f12493a = i;
        this.f12494b = str;
    }
}
