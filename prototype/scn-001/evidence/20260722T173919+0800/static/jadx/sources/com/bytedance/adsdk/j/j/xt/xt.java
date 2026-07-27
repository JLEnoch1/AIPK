package com.bytedance.adsdk.j.j.xt;

import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes2.dex */
public class xt extends r {
    @Override // com.bytedance.adsdk.j.j.xt.r
    public void cw(int i) {
        super.cw(i);
        this.j.order(ByteOrder.BIG_ENDIAN);
    }

    public void j(int i) {
        j((byte) (i & 255));
        j((byte) ((i >> 8) & 255));
        j((byte) ((i >> 16) & 255));
        j((byte) ((i >> 24) & 255));
    }

    public void xt(int i) {
        j((byte) ((i >> 24) & 255));
        j((byte) ((i >> 16) & 255));
        j((byte) ((i >> 8) & 255));
        j((byte) (i & 255));
    }
}
