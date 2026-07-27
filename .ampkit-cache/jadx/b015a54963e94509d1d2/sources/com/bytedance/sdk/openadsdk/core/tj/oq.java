package com.bytedance.sdk.openadsdk.core.tj;

import android.util.SparseArray;
import com.bykv.vk.component.ttvideo.player.MediaFormat;
import com.bytedance.sdk.openadsdk.core.xt.r;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class oq {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f8168a;
    private final float ae;
    private final float av;
    private final int az;
    private String ch;
    private final int[] cw;
    private SparseArray<r.j> f;
    private final long g;
    private final int i;
    private final int[] j;
    private final int jy;
    private final String kt;
    private final float m;
    private final String mi;
    private final long oq;
    private final int qv;
    private final int[] r;
    private int s;
    private final String tj;
    private final float tl;
    private final float up;
    private int v;
    private final int vl;
    private final String w;
    private final float ws;
    private int x;
    private final int[] xt;

    public static class j {
        private String ch;
        float cw;
        private String f;
        private SparseArray<r.j> i;
        float j;
        private int[] jy;
        private String kt;
        private String mi;
        private int[] oq;
        private int[] qv;
        private String tj;
        private int[] vl;
        private int w;
        int xt;
        private long r = -1;
        private long up = -1;
        private float m = -1.0f;
        private float ae = -1.0f;
        private float tl = -1.0f;
        private float g = -1.0f;
        private int ws = -1;
        private int az = -1;
        private int av = -1024;
        private int v = -1;
        private int x = -1;
        private int s = -1;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f8169a = false;

        public j ae(int i) {
            this.x = i;
            return this;
        }

        public j cw(float f) {
            this.m = f;
            return this;
        }

        public j j(float f) {
            this.j = f;
            return this;
        }

        public j m(float f) {
            this.g = f;
            return this;
        }

        public j r(float f) {
            this.ae = f;
            return this;
        }

        public j tl(int i) {
            this.s = i;
            return this;
        }

        public j up(float f) {
            this.tl = f;
            return this;
        }

        public j xt(float f) {
            this.cw = f;
            return this;
        }

        public j cw(int[] iArr) {
            this.vl = iArr;
            return this;
        }

        public j j(int i) {
            this.xt = i;
            return this;
        }

        public j m(int i) {
            this.v = i;
            return this;
        }

        public j r(int[] iArr) {
            this.jy = iArr;
            return this;
        }

        public j up(int i) {
            this.av = i;
            return this;
        }

        public j xt(int i) {
            this.w = i;
            return this;
        }

        public j cw(int i) {
            this.ws = i;
            return this;
        }

        public j j(SparseArray<r.j> sparseArray) {
            this.i = sparseArray;
            return this;
        }

        public j r(int i) {
            this.az = i;
            return this;
        }

        public j up(String str) {
            this.ch = str;
            return this;
        }

        public j xt(long j) {
            this.up = j;
            return this;
        }

        public j cw(String str) {
            this.tj = str;
            return this;
        }

        public j j(long j) {
            this.r = j;
            return this;
        }

        public j r(String str) {
            this.f = str;
            return this;
        }

        public j xt(int[] iArr) {
            this.qv = iArr;
            return this;
        }

        public j j(int[] iArr) {
            this.oq = iArr;
            return this;
        }

        public j xt(String str) {
            this.kt = str;
            return this;
        }

        public j j(String str) {
            this.mi = str;
            return this;
        }

        public j j(boolean z) {
            this.f8169a = z;
            return this;
        }

        public oq j() {
            return new oq(this);
        }
    }

    public JSONObject j() {
        JSONObject jSONObject = new JSONObject();
        try {
            int[] iArr = this.j;
            if (iArr != null && iArr.length == 2) {
                jSONObject.putOpt("ad_x", Integer.valueOf(iArr[0])).putOpt("ad_y", Integer.valueOf(this.j[1]));
            }
            int[] iArr2 = this.xt;
            if (iArr2 != null && iArr2.length == 2) {
                jSONObject.putOpt(MediaFormat.KEY_WIDTH, Integer.valueOf(iArr2[0])).putOpt(MediaFormat.KEY_HEIGHT, Integer.valueOf(this.xt[1]));
            }
            int[] iArr3 = this.cw;
            if (iArr3 != null && iArr3.length == 2) {
                jSONObject.putOpt("button_x", Integer.valueOf(iArr3[0])).putOpt("button_y", Integer.valueOf(this.cw[1]));
            }
            int[] iArr4 = this.r;
            if (iArr4 != null && iArr4.length == 2) {
                jSONObject.putOpt("button_width", Integer.valueOf(iArr4[0])).putOpt("button_height", Integer.valueOf(this.r[1]));
            }
            JSONObject jSONObject2 = new JSONObject();
            JSONArray jSONArray = new JSONArray();
            if (this.f != null) {
                for (int i = 0; i < this.f.size(); i++) {
                    r.j jVarValueAt = this.f.valueAt(i);
                    if (jVarValueAt != null) {
                        JSONObject jSONObject3 = new JSONObject();
                        jSONObject3.putOpt("force", Double.valueOf(jVarValueAt.cw)).putOpt("mr", Double.valueOf(jVarValueAt.xt)).putOpt("phase", Integer.valueOf(jVarValueAt.j)).putOpt("ts", Long.valueOf(jVarValueAt.r));
                        jSONArray.put(jSONObject3);
                    }
                }
            }
            jSONObject2.putOpt("ftc", Integer.valueOf(this.i)).putOpt("info", jSONArray);
            jSONObject.putOpt("down_x", Float.toString(this.up)).putOpt("down_y", Float.toString(this.m)).putOpt("up_x", Float.toString(this.ae)).putOpt("up_y", Float.toString(this.tl)).putOpt("down_time", Long.valueOf(this.g)).putOpt("up_time", Long.valueOf(this.oq)).putOpt("toolType", Integer.valueOf(this.qv)).putOpt("deviceId", Integer.valueOf(this.vl)).putOpt("source", Integer.valueOf(this.jy)).putOpt("density", Float.valueOf(this.ws)).putOpt("densityDpi", Integer.valueOf(this.az)).putOpt("scaleDensity", Float.valueOf(this.av)).putOpt("ft", jSONObject2).putOpt("click_area_type", this.w).putOpt("areaType", this.mi).putOpt("rectInfo", this.tj).putOpt("click_area_id", this.kt);
            int i2 = this.v;
            if (i2 != -1) {
                jSONObject.putOpt("if_shake", Integer.valueOf(i2));
            }
            int i3 = this.x;
            if (i3 != -1) {
                jSONObject.putOpt("if_twist", Integer.valueOf(i3));
            }
            int i4 = this.s;
            if (i4 != -1) {
                jSONObject.putOpt("dpa_position", Integer.valueOf(i4)).putOpt("dpa_pid", this.ch);
            }
            if (this.f8168a) {
                jSONObject.put("referer", "directDownload");
            }
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    private oq(j jVar) {
        this.x = -1;
        this.s = -1;
        this.j = jVar.qv;
        this.xt = jVar.vl;
        this.r = jVar.jy;
        this.cw = jVar.oq;
        this.up = jVar.g;
        this.m = jVar.tl;
        this.ae = jVar.ae;
        this.tl = jVar.m;
        this.g = jVar.up;
        this.oq = jVar.r;
        this.qv = jVar.ws;
        this.vl = jVar.az;
        this.jy = jVar.av;
        this.ws = jVar.j;
        this.w = jVar.mi;
        this.mi = jVar.kt;
        this.tj = jVar.f;
        this.kt = jVar.tj;
        this.az = jVar.xt;
        this.av = jVar.cw;
        this.i = jVar.w;
        this.f = jVar.i;
        this.v = jVar.v;
        this.x = jVar.x;
        this.ch = jVar.ch;
        this.s = jVar.s;
        this.f8168a = jVar.f8169a;
    }
}
