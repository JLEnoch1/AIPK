package com.bykv.vk.openvk.component.video.api.cw;

import android.text.TextUtils;
import com.umeng.analytics.pro.cj;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class cw {
    private String ae;
    private long cw;
    private String g;
    private int j;
    private int jy;
    private String m;
    private String oq;
    private double qv;
    private double r;
    private String tl;
    private String up;
    private int vl;
    private int xt;
    private float ws = -1.0f;
    private int az = 0;
    private int av = 0;
    private int i = 0;
    private int w = 0;
    private int mi = 307200;
    private int kt = 1;

    public double ae() {
        return this.qv;
    }

    public int av() {
        if (this.mi < 0) {
            this.mi = 307200;
        }
        long j = this.mi;
        long j2 = this.cw;
        if (j > j2) {
            this.mi = (int) j2;
        }
        return this.mi;
    }

    public String az() {
        if (TextUtils.isEmpty(this.oq)) {
            this.oq = com.bykv.vk.openvk.component.video.api.m.xt.j(this.ae);
        }
        return this.oq;
    }

    public int cw() {
        return this.xt;
    }

    public boolean f() {
        return this.w == 1;
    }

    public String g() {
        return this.up;
    }

    public int i() {
        return this.i;
    }

    public int j() {
        return this.vl;
    }

    public String jy() {
        return this.tl;
    }

    public int kt() {
        return this.az;
    }

    public double m() {
        return this.r;
    }

    public JSONObject mi() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("cover_height", xt());
            jSONObject.put("cover_url", qv());
            jSONObject.put("cover_width", cw());
            jSONObject.put("endcard", jy());
            jSONObject.put("file_hash", az());
            jSONObject.put("resolution", g());
            jSONObject.put("size", up());
            jSONObject.put("video_duration", m());
            jSONObject.put("video_url", vl());
            jSONObject.put("playable_download_url", ws());
            jSONObject.put("if_playable_loading_show", kt());
            jSONObject.put("remove_loading_page_type", tj());
            jSONObject.put("fallback_endcard_judge", j());
            jSONObject.put("video_preload_size", av());
            jSONObject.put("reward_video_cached_type", i());
            jSONObject.put("execute_cached_type", w());
            jSONObject.put("endcard_render", r());
            jSONObject.put("replay_time", x());
            jSONObject.put("play_speed_ratio", tl());
            if (ae() > 0.0d) {
                jSONObject.put(cj.r, ae());
            }
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    public int[] oq() {
        try {
            int iIndexOf = this.up.indexOf("x");
            return new int[]{Integer.parseInt(this.up.substring(0, iIndexOf).trim()), Integer.parseInt(this.up.substring(iIndexOf + 1).trim())};
        } catch (Throwable th) {
            com.bykv.vk.openvk.component.video.api.m.cw.cw("VideoInfo", "getWidthAndHeight error", th);
            return null;
        }
    }

    public String qv() {
        return this.m;
    }

    public int r() {
        return this.jy;
    }

    public int tj() {
        return this.av;
    }

    public float tl() {
        return this.ws;
    }

    public long up() {
        return this.cw;
    }

    public boolean v() {
        return this.i == 0;
    }

    public String vl() {
        return this.ae;
    }

    public int w() {
        return this.w;
    }

    public String ws() {
        return this.g;
    }

    public int x() {
        return this.kt;
    }

    public int xt() {
        return this.j;
    }

    public void cw(int i) {
        this.xt = i;
    }

    public void j(int i) {
        this.vl = i;
    }

    public void m(int i) {
        this.w = i;
    }

    public void r(String str) {
        this.tl = str;
    }

    public void up(String str) {
        this.oq = str;
    }

    public void xt(int i) {
        this.j = i;
    }

    public void cw(String str) {
        this.ae = str;
    }

    public void j(long j) {
        this.cw = j;
    }

    public void r(int i) {
        this.mi = i;
    }

    public void up(int i) {
        this.i = i;
    }

    public void xt(double d) {
        this.qv = d;
    }

    public void j(double d) {
        this.r = d;
    }

    public void xt(String str) {
        this.m = str;
    }

    public void j(float f) {
        this.ws = f;
    }

    public void j(String str) {
        this.up = str;
    }
}
