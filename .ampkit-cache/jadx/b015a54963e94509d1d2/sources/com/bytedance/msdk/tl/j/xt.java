package com.bytedance.msdk.tl.j;

import java.text.SimpleDateFormat;
import java.util.Date;

/* JADX INFO: loaded from: classes2.dex */
public class xt {
    private String cw;
    private String j;
    private String r;
    private long up;
    private String xt;

    public void cw(String str) {
        this.cw = str;
    }

    public void j(String str) {
        this.j = str;
    }

    public void r(String str) {
        this.r = str;
    }

    public String toString() {
        return "MediationBehaviorDbData{primeRit='" + this.j + "', adnRit='" + this.xt + "', adnName='" + this.cw + "', adAction='" + this.r + "', timeStamp=" + new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date(this.up)) + '}';
    }

    public void xt(String str) {
        this.xt = str;
    }

    public String j() {
        return this.r;
    }

    public void j(long j) {
        this.up = j;
    }
}
