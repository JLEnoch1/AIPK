package com.huawei.secure.android.common.util;

/* JADX INFO: loaded from: classes4.dex */
public class SecurityCommonException extends Exception {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final long f12730c = 1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f12731a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f12732b;

    public SecurityCommonException() {
    }

    public String getMsgDes() {
        return this.f12732b;
    }

    public String getRetCd() {
        return this.f12731a;
    }

    public SecurityCommonException(Throwable th) {
        super(th);
    }

    public SecurityCommonException(String str, Throwable th) {
        super(str, th);
    }

    public SecurityCommonException(String str) {
        super(str);
        this.f12732b = str;
    }

    public SecurityCommonException(String str, String str2) {
        this.f12731a = str;
        this.f12732b = str2;
    }
}
