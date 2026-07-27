package com.bytedance.sdk.openadsdk.core.tj;

import com.bykv.vk.component.ttvideo.player.MediaPlayer;

/* JADX INFO: loaded from: classes3.dex */
public class k {
    private int cw;
    private int j;
    private int xt;

    private int r() {
        return com.bytedance.sdk.openadsdk.core.rn.ed.r(com.bytedance.sdk.openadsdk.core.v.getContext(), com.bytedance.sdk.openadsdk.core.rn.ed.up(com.bytedance.sdk.openadsdk.core.v.getContext()));
    }

    public int cw() {
        return this.cw;
    }

    public int j() {
        return this.j;
    }

    public int xt() {
        return this.xt;
    }

    public void cw(int i) {
        if (i > 0 && i < r()) {
            this.cw = i;
            return;
        }
        int i2 = this.j;
        if (i2 == 1) {
            this.cw = 90;
        } else if (i2 == 2) {
            this.cw = MediaPlayer.MEDIA_PLAYER_OPTION_GET_VIDEO_OUTPUT_FPS;
        }
    }

    public void j(int i) {
        if (i != 1 && i != 2) {
            i = 0;
        }
        this.j = i;
    }

    public void xt(int i) {
        if (i > 0 && i < r()) {
            this.xt = i;
            return;
        }
        int i2 = this.j;
        if (i2 == 1) {
            this.xt = 90;
        } else if (i2 == 2) {
            this.xt = MediaPlayer.MEDIA_PLAYER_OPTION_GET_VIDEO_OUTPUT_FPS;
        }
    }
}
