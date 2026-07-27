package com.bykv.vk.openvk.component.video.api.cw;

import android.text.TextUtils;
import com.umeng.analytics.pro.cj;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class j {
    private String j;
    private int tl;
    private String xt;
    private long cw = -2147483648L;
    private int r = Integer.MIN_VALUE;
    private long up = -2147483648L;
    private double m = -2.147483648E9d;
    private double ae = -2.147483648E9d;

    public int ae() {
        return this.tl;
    }

    public long cw() {
        return this.cw;
    }

    public JSONObject j() {
        try {
            JSONObject jSONObject = new JSONObject();
            if (!TextUtils.isEmpty(this.xt)) {
                jSONObject.putOpt("audio_url", this.xt);
            }
            if (!TextUtils.isEmpty(this.j)) {
                jSONObject.putOpt("file_hash", this.j);
            }
            long j = this.cw;
            if (j > 0) {
                jSONObject.put("size", j);
            }
            int i = this.r;
            if (i >= 0) {
                jSONObject.put("reward_audio_cached_type", i);
            }
            long j2 = this.up;
            if (j2 >= 0) {
                jSONObject.put("audio_preload_size", j2);
            }
            double d = this.m;
            if (d > 0.0d) {
                jSONObject.put("audio_duration", d);
            }
            double d2 = this.ae;
            if (d2 > 0.0d) {
                jSONObject.put(cj.r, d2);
            }
            int i2 = this.tl;
            if (i2 > 0) {
                jSONObject.put("repeat_count", i2);
            }
            return jSONObject;
        } catch (Exception e) {
            e.getMessage();
            return null;
        }
    }

    public double m() {
        return this.m;
    }

    public double r() {
        return this.ae;
    }

    public String up() {
        return this.xt;
    }

    public String xt() {
        return this.j;
    }

    public void xt(long j) {
        this.up = j;
    }

    public void xt(String str) {
        this.xt = str;
    }

    public void xt(double d) {
        this.m = d;
    }

    public void xt(int i) {
        if (i < 0) {
            i = 0;
        }
        this.tl = i;
    }

    public void j(String str) {
        this.j = str;
    }

    public void j(long j) {
        this.cw = j;
    }

    public void j(int i) {
        this.r = i;
    }

    public void j(double d) {
        this.ae = d;
    }
}
