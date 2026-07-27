package com.bytedance.sdk.openadsdk.ws.j;

import com.bytedance.sdk.component.m.ae;
import com.bytedance.sdk.component.m.qv;
import com.bytedance.sdk.openadsdk.core.tj.ry;
import com.bytedance.sdk.openadsdk.core.v.j.j;

/* JADX INFO: loaded from: classes3.dex */
public class j extends com.bytedance.sdk.openadsdk.core.v.j.j {
    private ry j;

    private void j(qv qvVar) {
        ae aeVarOq = qvVar.oq();
        if (aeVarOq == null || !r()) {
            return;
        }
        j(aeVarOq.j(), aeVarOq.xt());
    }

    private boolean r() {
        ry ryVar = this.j;
        return ryVar != null && ryVar.f();
    }

    private void up() {
        if (r()) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            ry ryVar = this.j;
            ryVar.tl(jCurrentTimeMillis - ryVar.mi());
            this.j.jy(jCurrentTimeMillis);
        }
    }

    public ry cw() {
        return this.j;
    }

    private void j(long j, long j2) {
        this.j.ws(j2);
        ry ryVar = this.j;
        ryVar.g(j2 - ryVar.tj());
        this.j.mi(j2 - j);
    }

    public void j(ry ryVar) {
        this.j = ryVar;
    }

    @Override // com.bytedance.sdk.openadsdk.core.v.j.j
    protected void j(qv qvVar, j.xt xtVar) {
        j(qvVar);
        super.j(qvVar, xtVar);
    }

    @Override // com.bytedance.sdk.openadsdk.core.v.j.j
    protected void j() {
        up();
    }
}
