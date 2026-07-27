package com.bytedance.sdk.openadsdk.core.component.reward.business.insertad;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class cw {
    JSONArray ae;
    int cw;
    String g;
    String j;
    boolean m;
    int oq;
    private boolean qv;
    int r;
    boolean tl;
    boolean up;
    int xt;

    public static class j {
        int ae;
        int cw;
        boolean g;
        String j;
        boolean m;
        com.bytedance.sdk.openadsdk.core.component.reward.business.xt.j oq;
        boolean r;
        int tl;
        JSONArray up;
        int xt;

        public j cw(int i) {
            this.ae = i;
            return this;
        }

        public cw j() {
            return new cw(this.j, this.xt, this.cw, this.tl, this.r, this.up, this.m, this.oq, this.ae, this.g);
        }

        public j r(int i) {
            this.tl = i;
            return this;
        }

        public j xt(int i) {
            this.cw = i;
            return this;
        }

        public j cw(boolean z) {
            this.g = z;
            return this;
        }

        public j j(String str) {
            this.j = str;
            return this;
        }

        public j xt(boolean z) {
            this.m = z;
            return this;
        }

        public j j(int i) {
            this.xt = i;
            return this;
        }

        public j j(boolean z) {
            this.r = z;
            return this;
        }

        public j j(Set<Integer> set) {
            this.up = new JSONArray((Collection) set);
            return this;
        }

        public j j(com.bytedance.sdk.openadsdk.core.component.reward.business.xt.j jVar) {
            this.oq = jVar;
            return this;
        }
    }

    public int ae() {
        return this.oq;
    }

    public int cw() {
        return this.cw;
    }

    public JSONObject g() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("meta_md5", this.j);
            jSONObject.put("consume_time", this.xt);
            jSONObject.put("reduce_time", this.cw);
            jSONObject.put("is_video_completed", this.up);
            jSONObject.put("is_user_interacted", this.m);
            jSONObject.put("reward_verify_array", this.ae);
            jSONObject.put("is_mute", this.tl);
            jSONObject.put("play_again_string", this.g);
            jSONObject.put("carousel_type", this.oq);
            jSONObject.put("eternal_global_time", this.r);
            jSONObject.put("first_ad_is_video", this.qv);
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    public String j() {
        return this.j;
    }

    public String m() {
        return this.g;
    }

    public int oq() {
        return this.r;
    }

    public boolean qv() {
        return this.qv;
    }

    public boolean r() {
        return this.up;
    }

    public Map<Integer, Boolean> tl() {
        HashMap map = new HashMap();
        for (int i = 0; i < this.ae.length(); i++) {
            try {
                map.put((Integer) this.ae.get(i), Boolean.TRUE);
            } catch (Exception unused) {
            }
        }
        return map;
    }

    public boolean up() {
        return this.tl;
    }

    public int xt() {
        return this.xt;
    }

    private cw(String str, int i, int i2, int i3, boolean z, JSONArray jSONArray, boolean z2, com.bytedance.sdk.openadsdk.core.component.reward.business.xt.j jVar, int i4, boolean z3) {
        this.j = str;
        this.xt = i;
        this.cw = i2;
        this.r = i3;
        this.up = z;
        this.ae = jSONArray;
        this.tl = z2;
        this.g = jVar.tl();
        this.oq = i4;
        this.qv = z3;
    }

    public cw(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            this.j = jSONObject.optString("meta_md5");
            this.xt = jSONObject.optInt("consume_time");
            this.cw = jSONObject.optInt("reduce_time");
            this.up = jSONObject.optBoolean("is_video_completed");
            this.ae = jSONObject.optJSONArray("reward_verify_array");
            this.tl = jSONObject.optBoolean("is_mute");
            this.g = jSONObject.optString("play_again_string");
            this.oq = jSONObject.optInt("carousel_type");
            this.r = jSONObject.optInt("eternal_global_time");
            this.qv = jSONObject.optBoolean("first_ad_is_video");
        } catch (Exception unused) {
        }
    }
}
