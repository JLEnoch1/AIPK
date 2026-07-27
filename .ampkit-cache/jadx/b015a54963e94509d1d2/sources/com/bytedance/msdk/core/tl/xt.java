package com.bytedance.msdk.core.tl;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class xt {
    private long cw;
    private List<String> j;
    private List<String> xt;

    public List<String> cw() {
        return this.xt;
    }

    public long j() {
        return this.cw;
    }

    public String toString() {
        return "AdnLoadFailShowConfigBean{ breadRequestErrorCode=" + this.j + ",ritList=" + this.xt + ",breadRequestDuration=" + this.cw + " }";
    }

    public List<String> xt() {
        return this.j;
    }

    public void j(long j) {
        this.cw = j;
    }

    public void xt(List<String> list) {
        this.xt = list;
    }

    public void j(List<String> list) {
        this.j = list;
    }
}
