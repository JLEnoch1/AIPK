package com.bytedance.sdk.component.m.xt;

import com.bytedance.sdk.component.m.ae;
import com.bytedance.sdk.openadsdk.ats.ATSMethod;

/* JADX INFO: loaded from: classes2.dex */
public class up implements ae {
    private long cw;
    private long j;
    private long xt;

    @Override // com.bytedance.sdk.component.m.ae
    @ATSMethod(3)
    public long cw() {
        return this.cw;
    }

    @Override // com.bytedance.sdk.component.m.ae
    @ATSMethod(1)
    public long j() {
        return this.j;
    }

    @Override // com.bytedance.sdk.component.m.ae
    @ATSMethod(2)
    public long xt() {
        return this.xt;
    }

    public void cw(long j) {
        this.cw = j;
    }

    public void j(long j) {
        this.j = j;
    }

    public void xt(long j) {
        this.xt = j;
    }
}
