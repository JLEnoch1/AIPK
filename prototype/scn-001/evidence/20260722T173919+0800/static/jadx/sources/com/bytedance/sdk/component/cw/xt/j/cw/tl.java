package com.bytedance.sdk.component.cw.xt.j.cw;

import com.bytedance.sdk.component.cw.xt.h;
import com.bytedance.sdk.component.cw.xt.tj;

/* JADX INFO: loaded from: classes2.dex */
public final class tl extends h {
    private final com.bytedance.sdk.component.cw.j.up cw;
    private final String j;
    private final long xt;

    public tl(String str, long j, com.bytedance.sdk.component.cw.j.up upVar) {
        this.j = str;
        this.xt = j;
        this.cw = upVar;
    }

    @Override // com.bytedance.sdk.component.cw.xt.h
    public com.bytedance.sdk.component.cw.j.up cw() {
        return this.cw;
    }

    @Override // com.bytedance.sdk.component.cw.xt.h
    public tj j() {
        String str = this.j;
        if (str != null) {
            return tj.j(str);
        }
        return null;
    }

    @Override // com.bytedance.sdk.component.cw.xt.h
    public long xt() {
        return this.xt;
    }
}
