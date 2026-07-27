package com.bytedance.sdk.component.xt.j.j.xt;

import com.bytedance.sdk.component.xt.j.av;
import com.bytedance.sdk.component.xt.j.g;
import com.bytedance.sdk.component.xt.j.ws;
import java.io.IOException;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class xt implements g.j {
    int cw = 0;
    List<g> j;
    ws xt;

    xt(List<g> list, ws wsVar) {
        this.j = list;
        this.xt = wsVar;
    }

    @Override // com.bytedance.sdk.component.xt.j.g.j
    public ws j() {
        return this.xt;
    }

    @Override // com.bytedance.sdk.component.xt.j.g.j
    public av j(ws wsVar) throws IOException {
        this.xt = wsVar;
        int i = this.cw + 1;
        this.cw = i;
        return this.j.get(i).j(this);
    }
}
