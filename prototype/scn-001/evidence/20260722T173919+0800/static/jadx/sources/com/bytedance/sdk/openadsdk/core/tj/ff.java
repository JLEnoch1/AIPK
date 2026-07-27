package com.bytedance.sdk.openadsdk.core.tj;

import android.graphics.Color;
import android.text.TextUtils;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class ff {
    private int ae;
    private int az;
    private int j;
    private int jy;
    private int m;
    private xt qv;
    private int r;
    private int tl;
    private int up;
    private xt vl;
    private j ws;
    private String xt;
    private boolean cw = false;
    private String g = "#008DEA";
    private String oq = "点击查看";

    public class j {
        int cw;
        int j;
        int r;
        int xt;

        public j(JSONObject jSONObject, int i) {
            this.j = 30;
            this.xt = 30;
            this.cw = MediaPlayer.MEDIA_PLAYER_OPTION_GET_VIDEO_OUTPUT_FPS;
            this.r = 40;
            if (jSONObject == null) {
                if (i == 2) {
                    this.cw = 40;
                    this.r = 20;
                    return;
                }
                return;
            }
            int iOptInt = jSONObject.optInt("left_margin", 30);
            this.j = iOptInt;
            if (iOptInt < 0 || iOptInt > ff.this.i()) {
                this.j = 30;
            }
            int iOptInt2 = jSONObject.optInt("right_margin", 30);
            this.xt = iOptInt2;
            if (iOptInt2 < 0 || iOptInt2 > ff.this.i()) {
                this.xt = 30;
            }
            if (i == 2) {
                int iOptInt3 = jSONObject.optInt("top_margin", 40);
                this.cw = iOptInt3;
                if (iOptInt3 < 0 || iOptInt3 > ff.this.av()) {
                    this.cw = 40;
                }
                int iOptInt4 = jSONObject.optInt("bottom_margin", 20);
                this.r = iOptInt4;
                if (iOptInt4 < 0 || iOptInt4 > ff.this.av()) {
                    this.r = 20;
                    return;
                }
                return;
            }
            int iOptInt5 = jSONObject.optInt("top_margin", MediaPlayer.MEDIA_PLAYER_OPTION_GET_VIDEO_OUTPUT_FPS);
            this.cw = iOptInt5;
            if (iOptInt5 < 0 || iOptInt5 > ff.this.av()) {
                this.cw = MediaPlayer.MEDIA_PLAYER_OPTION_GET_VIDEO_OUTPUT_FPS;
            }
            int iOptInt6 = jSONObject.optInt("bottom_margin", 40);
            this.r = iOptInt6;
            if (iOptInt6 < 0 || iOptInt6 > ff.this.av()) {
                this.r = 40;
            }
        }

        public int cw() {
            return this.cw;
        }

        public int j() {
            return this.j;
        }

        public int r() {
            return this.r;
        }

        public JSONObject up() {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("left_margin", 30);
                jSONObject.put("right_margin", 30);
                jSONObject.put("top_margin", MediaPlayer.MEDIA_PLAYER_OPTION_GET_VIDEO_OUTPUT_FPS);
                jSONObject.put("bottom_margin", 40);
            } catch (Exception unused) {
            }
            return jSONObject;
        }

        public int xt() {
            return this.xt;
        }
    }

    public class xt {
        int j;

        public xt(JSONObject jSONObject, int i) {
            this.j = 14;
            if (jSONObject == null) {
                return;
            }
            this.j = jSONObject.optInt("font_size", i);
        }

        public JSONObject j() {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("font_size", this.j);
            } catch (Exception unused) {
            }
            return jSONObject;
        }

        public int xt() {
            return this.j;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int av() {
        return com.bytedance.sdk.openadsdk.core.rn.ed.r(com.bytedance.sdk.openadsdk.core.v.getContext(), com.bytedance.sdk.openadsdk.core.rn.ed.up(com.bytedance.sdk.openadsdk.core.v.getContext()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int i() {
        return com.bytedance.sdk.openadsdk.core.rn.ed.r(com.bytedance.sdk.openadsdk.core.v.getContext(), com.bytedance.sdk.openadsdk.core.rn.ed.r(com.bytedance.sdk.openadsdk.core.v.getContext()));
    }

    public int ae() {
        return this.tl;
    }

    public int az() {
        return this.jy;
    }

    public boolean cw() {
        return this.cw;
    }

    public int g() {
        if (this.r == 4 && !com.bytedance.sdk.openadsdk.core.oq.i().j(com.bytedance.sdk.openadsdk.core.v.getContext())) {
            this.r = 0;
        } else if (this.r == 7 && !com.bytedance.sdk.openadsdk.core.oq.i().xt(com.bytedance.sdk.openadsdk.core.v.getContext())) {
            this.r = 0;
        }
        return this.r;
    }

    public xt jy() {
        return this.vl;
    }

    public int m() {
        return this.ae;
    }

    public String oq() {
        return this.g;
    }

    public String qv() {
        return this.oq;
    }

    public int r() {
        return this.up;
    }

    public int tl() {
        return this.az;
    }

    public int up() {
        return this.m;
    }

    public xt vl() {
        return this.qv;
    }

    public j ws() {
        return this.ws;
    }

    public void ae(int i) {
        this.r = i;
    }

    public void cw(int i) {
        this.m = i;
    }

    public int j() {
        return this.j;
    }

    public void m(int i) {
        this.az = i;
    }

    public void r(int i) {
        this.ae = i;
    }

    public void tl(int i) {
        if (i <= 0 || i >= av()) {
            this.jy = 5;
        } else {
            this.jy = i;
        }
    }

    public void up(int i) {
        this.tl = i;
    }

    public String xt() {
        if (this.r == 4 && !com.bytedance.sdk.openadsdk.core.oq.i().j(com.bytedance.sdk.openadsdk.core.v.getContext())) {
            this.xt = "点击跳转至详情页或第三方应用";
        } else if (this.r == 7 && !com.bytedance.sdk.openadsdk.core.oq.i().xt(com.bytedance.sdk.openadsdk.core.v.getContext())) {
            this.xt = "点击跳转至详情页或第三方应用";
        }
        return this.xt;
    }

    public void cw(String str) {
        if (TextUtils.isEmpty(str)) {
            int i = this.r;
            if (i == 7) {
                this.oq = "扭动手机";
                return;
            } else if (i == 5) {
                this.oq = "向上滑动";
                return;
            } else {
                if (i == 4) {
                    this.oq = "摇一摇";
                    return;
                }
                return;
            }
        }
        this.oq = str;
    }

    public void j(int i) {
        this.j = i;
    }

    public void j(String str) {
        if (TextUtils.isEmpty(str)) {
            this.cw = true;
            int i = this.r;
            if (i == 3) {
                this.xt = "跳转至详情页或第三方应用";
                return;
            }
            if (i == 4) {
                this.xt = "前往详情页或第三方应用";
                return;
            } else if (i != 5 && i != 7) {
                this.xt = "点击跳转至详情页或第三方应用";
                return;
            } else {
                this.xt = "前往详情页或第三方应用";
                return;
            }
        }
        this.xt = str;
    }

    public void xt(int i) {
        this.up = i;
    }

    public void xt(String str) {
        try {
            Color.parseColor(str);
            this.g = str;
        } catch (Throwable unused) {
            this.g = "#008DEA";
        }
    }

    public void xt(JSONObject jSONObject) {
        this.vl = new xt(jSONObject, 20);
    }

    public void j(JSONObject jSONObject) {
        this.qv = new xt(jSONObject, 14);
    }

    public void j(JSONObject jSONObject, int i) {
        this.ws = new j(jSONObject, i);
    }
}
