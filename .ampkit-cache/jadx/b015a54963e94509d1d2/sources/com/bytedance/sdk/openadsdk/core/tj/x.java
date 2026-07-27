package com.bytedance.sdk.openadsdk.core.tj;

import android.util.SparseArray;
import com.bytedance.sdk.openadsdk.core.xt.r;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class x implements com.bytedance.sdk.component.adexpress.cw {
    public final int ae;
    public SparseArray<r.j> av;
    public final boolean az;
    public final float cw;
    public final int g;
    public String i;
    public final float j;
    public final String jy;
    public final long m;
    private JSONObject mi;
    public final int oq;
    public final String qv;
    public final float r;
    public final int tl;
    public final long up;
    public final String vl;
    public int w;
    public final String ws;
    public final float xt;

    public static class j {
        private float ae;
        private boolean av;
        private String az;
        private long cw;
        private int g;
        private JSONObject i;
        private String jy;
        private float m;
        private int oq;
        private int qv;
        private float r;
        private int tl;
        private float up;
        private String vl;
        private String w;
        private String ws;
        private long xt;
        protected SparseArray<r.j> j = new SparseArray<>();
        private int mi = -1;

        public j cw(float f) {
            this.m = f;
            return this;
        }

        public j j(boolean z) {
            this.av = z;
            return this;
        }

        public j r(float f) {
            this.ae = f;
            return this;
        }

        public j up(String str) {
            this.w = str;
            return this;
        }

        public j xt(long j) {
            this.cw = j;
            return this;
        }

        public j cw(int i) {
            this.oq = i;
            return this;
        }

        public j j(long j) {
            this.xt = j;
            return this;
        }

        public j r(int i) {
            this.qv = i;
            return this;
        }

        public j up(int i) {
            this.mi = i;
            return this;
        }

        public j xt(float f) {
            this.up = f;
            return this;
        }

        public j cw(String str) {
            this.ws = str;
            return this;
        }

        public j j(float f) {
            this.r = f;
            return this;
        }

        public j r(String str) {
            this.az = str;
            return this;
        }

        public j xt(int i) {
            this.g = i;
            return this;
        }

        public j j(int i) {
            this.tl = i;
            return this;
        }

        public j xt(String str) {
            this.jy = str;
            return this;
        }

        public j j(String str) {
            this.vl = str;
            return this;
        }

        public j j(SparseArray<r.j> sparseArray) {
            this.j = sparseArray;
            return this;
        }

        public j j(JSONObject jSONObject) {
            this.i = jSONObject;
            return this;
        }

        public x j() {
            return new x(this);
        }
    }

    public JSONObject j() {
        if (this.mi == null) {
            this.mi = new JSONObject();
        }
        return this.mi;
    }

    private x(j jVar) {
        this.w = -1;
        this.j = jVar.ae;
        this.xt = jVar.m;
        this.cw = jVar.up;
        this.r = jVar.r;
        this.up = jVar.cw;
        this.m = jVar.xt;
        this.ae = jVar.tl;
        this.tl = jVar.g;
        this.g = jVar.oq;
        this.oq = jVar.qv;
        this.qv = jVar.vl;
        this.av = jVar.j;
        this.az = jVar.av;
        this.mi = jVar.i;
        this.vl = jVar.jy;
        this.jy = jVar.ws;
        this.ws = jVar.az;
        this.i = jVar.w;
        this.w = jVar.mi;
    }
}
