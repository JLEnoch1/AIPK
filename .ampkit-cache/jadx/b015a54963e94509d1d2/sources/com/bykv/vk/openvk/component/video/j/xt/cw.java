package com.bykv.vk.openvk.component.video.j.xt;

/* JADX INFO: loaded from: classes2.dex */
public class cw {
    private final long cw;
    private final long j;
    private final long xt;

    public long j(int i) {
        return i <= 0 ? this.j : Math.min(this.j + (this.xt * ((long) i)), this.cw);
    }
}
