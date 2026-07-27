package com.bytedance.msdk.core.tl;

/* JADX INFO: loaded from: classes2.dex */
public class j {
    private long cw;
    private String j;
    private String r;
    private String xt;

    public j(String str, String str2, long j) {
        this(str, str2, j, null);
    }

    public long j() {
        return this.cw;
    }

    public String toString() {
        return "AdnLoadFailShowBean{slotId='" + this.j + "', adnName='" + this.xt + "', effectiveTime=" + this.cw + '}';
    }

    public String xt() {
        return this.r;
    }

    public j(String str, String str2, long j, String str3) {
        this.j = str2;
        this.xt = str;
        this.cw = j;
        this.r = str3;
    }
}
