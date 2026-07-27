package com.bytedance.sdk.component.xt.j.j.j;

import com.bytedance.sdk.component.cw.xt.p;
import com.bytedance.sdk.component.xt.j.av;
import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
public class r implements com.bytedance.sdk.component.xt.j.xt {
    com.bytedance.sdk.component.cw.xt.up j;

    public r(com.bytedance.sdk.component.cw.xt.up upVar) {
        this.j = upVar;
    }

    @Override // com.bytedance.sdk.component.xt.j.xt
    public boolean cw() {
        return this.j.r();
    }

    @Override // com.bytedance.sdk.component.xt.j.xt
    public av j() throws IOException {
        return new g(this.j.xt());
    }

    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public com.bytedance.sdk.component.xt.j.xt clone() {
        return new r(this.j.up());
    }

    @Override // com.bytedance.sdk.component.xt.j.xt
    public void xt() {
        this.j.cw();
    }

    @Override // com.bytedance.sdk.component.xt.j.xt
    public void j(final com.bytedance.sdk.component.xt.j.cw cwVar) {
        this.j.j(new com.bytedance.sdk.component.cw.xt.m() { // from class: com.bytedance.sdk.component.xt.j.j.j.r.1
            @Override // com.bytedance.sdk.component.cw.xt.m
            public void j(com.bytedance.sdk.component.cw.xt.up upVar, IOException iOException) {
                cwVar.onFailure(new r(upVar), iOException);
            }

            @Override // com.bytedance.sdk.component.cw.xt.m
            public void j(com.bytedance.sdk.component.cw.xt.up upVar, p pVar) throws IOException {
                cwVar.onResponse(new r(upVar), new g(pVar));
            }
        });
    }
}
