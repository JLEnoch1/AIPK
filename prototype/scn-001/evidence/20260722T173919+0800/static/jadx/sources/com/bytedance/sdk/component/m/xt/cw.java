package com.bytedance.sdk.component.m.xt;

import com.bytedance.sdk.component.m.ws;

/* JADX INFO: loaded from: classes2.dex */
public class cw implements com.bytedance.sdk.component.m.up {
    private boolean cw;
    private String j;
    private ws r;
    private boolean xt;

    public cw(String str, boolean z, boolean z2, ws wsVar) {
        this.j = str;
        this.xt = z;
        this.cw = z2;
        this.r = wsVar;
    }

    @Override // com.bytedance.sdk.component.m.up
    public boolean cw() {
        return this.cw;
    }

    @Override // com.bytedance.sdk.component.m.up
    public String j() {
        return this.j;
    }

    @Override // com.bytedance.sdk.component.m.up
    public ws r() {
        return this.r;
    }

    @Override // com.bytedance.sdk.component.m.up
    public boolean xt() {
        return this.xt;
    }
}
