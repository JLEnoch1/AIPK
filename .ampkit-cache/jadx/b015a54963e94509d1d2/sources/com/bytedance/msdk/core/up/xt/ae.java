package com.bytedance.msdk.core.up.xt;

/* JADX INFO: loaded from: classes2.dex */
public class ae implements Comparable<ae> {
    private boolean cw = false;
    public com.bytedance.msdk.xt.cw j;
    private com.bytedance.msdk.api.j.xt r;
    private long xt;

    public ae(com.bytedance.msdk.xt.cw cwVar, long j, com.bytedance.msdk.api.j.xt xtVar) {
        this.j = cwVar;
        this.xt = j;
        this.r = xtVar;
    }

    public boolean ae() {
        com.bytedance.msdk.xt.cw cwVar = this.j;
        if (cwVar == null) {
            return false;
        }
        return cwVar.f();
    }

    public boolean cw() {
        return this.cw;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public int compareTo(ae aeVar) {
        return this.j.compareTo(aeVar.j);
    }

    public String m() {
        com.bytedance.msdk.api.j.xt xtVar = this.r;
        if (xtVar == null) {
            return null;
        }
        return xtVar.v();
    }

    public com.bytedance.msdk.api.j.xt r() {
        return this.r;
    }

    public boolean up() {
        com.bytedance.msdk.xt.cw cwVar = this.j;
        return (cwVar == null || this.r == null || cwVar.qb() || !this.j.wq(this.r.v())) ? false : true;
    }

    public String xt() {
        com.bytedance.msdk.xt.cw cwVar = this.j;
        if (cwVar == null) {
            return null;
        }
        return cwVar.qa();
    }

    public long j() {
        return this.xt;
    }

    public void j(boolean z) {
        this.cw = z;
    }

    public void xt(boolean z) {
        com.bytedance.msdk.xt.cw cwVar = this.j;
        if (cwVar == null) {
            return;
        }
        cwVar.j(z);
    }
}
