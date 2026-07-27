package com.baidu.vis.unified.license;

import com.xiaomi.mipush.sdk.Constants;

/* JADX INFO: loaded from: classes2.dex */
public class BDLicenseAuthInfo {
    public int algorithmId;
    public String deviceId;
    public long expireTime;
    public String functionList;
    public String licenseKey;
    public String md5;
    public String packageName;

    public BDLicenseAuthInfo(String str, int i, String str2, String str3, String str4, long j, String str5) {
        this.licenseKey = str;
        this.algorithmId = i;
        this.packageName = str2;
        this.md5 = str3;
        this.deviceId = str4;
        this.expireTime = j;
        this.functionList = str5;
    }

    public String toString() {
        return "licenseKey:" + this.licenseKey + Constants.ACCEPT_TIME_SEPARATOR_SP + "algorithmId:" + this.algorithmId + ";packageName:" + this.packageName + Constants.ACCEPT_TIME_SEPARATOR_SP + "md5:" + this.md5 + ";deviceId:" + this.deviceId + Constants.ACCEPT_TIME_SEPARATOR_SP + "expireTime:" + this.expireTime + ";functionList:" + this.functionList;
    }
}
