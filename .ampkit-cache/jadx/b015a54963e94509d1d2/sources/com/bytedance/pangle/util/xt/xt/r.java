package com.bytedance.pangle.util.xt.xt;

import java.io.File;

/* JADX INFO: loaded from: classes2.dex */
public class r {
    private final File r;
    private j j = new j();
    private xt xt = new xt();
    private final com.bytedance.pangle.util.xt.j.cw cw = new com.bytedance.pangle.util.xt.j.cw();

    public r(String str) {
        this.r = new File(str);
    }

    public File cw() {
        return this.r;
    }

    public j j() {
        return this.j;
    }

    public com.bytedance.pangle.util.xt.j.cw r() {
        return this.cw;
    }

    public xt xt() {
        return this.xt;
    }

    public void j(j jVar) {
        this.j = jVar;
    }

    public void j(xt xtVar) {
        this.xt = xtVar;
    }
}
