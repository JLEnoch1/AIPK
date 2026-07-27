package com.qq.e.comm.util;

/* JADX INFO: loaded from: classes4.dex */
public class AdError {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f17723a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f17724b;

    public AdError() {
    }

    public AdError(int i, String str) {
        this.f17723a = i;
        this.f17724b = str;
    }

    public int getErrorCode() {
        return this.f17723a;
    }

    public String getErrorMsg() {
        return this.f17724b;
    }
}
