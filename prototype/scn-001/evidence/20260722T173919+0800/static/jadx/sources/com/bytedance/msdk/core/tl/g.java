package com.bytedance.msdk.core.tl;

import android.text.TextUtils;

/* JADX INFO: loaded from: classes2.dex */
public class g extends r {
    private String ae;
    private long m;
    private long tl;

    public g(String str, String str2, String str3, String str4, int i, String str5, String str6) {
        super(str, str2, str3, str4, i);
        this.tl = 0L;
        this.m = 0L;
        try {
            this.m = Long.parseLong(str5);
        } catch (Exception unused) {
        }
        this.ae = str6;
    }

    public long g() {
        return this.m;
    }

    public void j(long j) {
        this.tl = j;
    }

    public String oq() {
        return this.ae;
    }

    public long qv() {
        return this.tl;
    }

    @Override // com.bytedance.msdk.core.tl.r
    public boolean tl() {
        return (TextUtils.isEmpty(this.ae) || this.m == 0) ? false : true;
    }

    @Override // com.bytedance.msdk.core.tl.r
    public String toString() {
        return "BaseIntervalBean{waterfallId='" + this.j + "', showRulesVersion='" + this.cw + "', timingMode=" + this.up + "}IntervalPacingBean{pacing=" + this.m + ", pacingRuleId='" + this.ae + "', effectiveTime=" + this.tl + '}';
    }

    public boolean vl() {
        return this.tl != 0;
    }

    public g(String str, String str2, String str3, String str4, int i, String str5, String str6, String str7) {
        this(str, str2, str3, str4, i, str5, str6);
        this.tl = 0L;
        try {
            this.tl = Long.parseLong(str7);
        } catch (Exception unused) {
        }
    }
}
