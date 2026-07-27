package com.bytedance.adsdk.j.j.j;

import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
class vl extends up {
    static final int j = up.j("IHDR");
    int cw;
    byte[] tl = new byte[5];
    int xt;

    vl() {
    }

    @Override // com.bytedance.adsdk.j.j.j.up
    void j(com.bytedance.adsdk.j.j.xt.j jVar) throws IOException {
        this.xt = jVar.xt();
        this.cw = jVar.xt();
        byte[] bArr = this.tl;
        jVar.j(bArr, 0, bArr.length);
    }
}
