package com.bytedance.pangle.ae.j;

/* JADX INFO: loaded from: classes2.dex */
public class up {
    public com.bytedance.pangle.cw.j cw;
    public String j;
    public int xt;

    public up(String str, int i) {
        this.j = str;
        this.xt = i;
    }

    public up(com.bytedance.pangle.cw.j jVar) {
        if (jVar != null) {
            this.j = jVar.xt();
            this.xt = jVar.cw();
            this.cw = jVar;
        }
    }
}
