package com.bytedance.msdk.core.tl;

/* JADX INFO: loaded from: classes2.dex */
public class up {
    private String cw;
    private int j;
    private long r;
    private int up;
    private long xt;

    public String cw() {
        return this.cw;
    }

    public void j(up upVar) {
        this.j = upVar.j();
        this.xt = upVar.xt();
        this.cw = upVar.cw();
        this.r = upVar.r();
        this.up = upVar.up();
    }

    public long r() {
        return this.r;
    }

    public int up() {
        return this.up;
    }

    public long xt() {
        return this.xt;
    }

    public void xt(long j) {
        this.r = j;
    }

    public void xt(int i) {
        this.up = i;
    }

    public int j() {
        return this.j;
    }

    public void j(int i) {
        this.j = i;
    }

    public void j(long j) {
        this.xt = j;
    }

    public void j(String str) {
        this.cw = str;
    }
}
