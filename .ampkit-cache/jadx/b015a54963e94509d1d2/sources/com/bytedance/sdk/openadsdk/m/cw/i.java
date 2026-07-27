package com.bytedance.sdk.openadsdk.m.cw;

import com.bytedance.sdk.openadsdk.core.tj.n;
import java.util.Map;
import org.json.JSONArray;

/* JADX INFO: loaded from: classes3.dex */
public class i {
    private int cw;
    private long j;
    private com.bykv.vk.openvk.component.video.api.cw.r r;
    private n up;
    private String xt;

    public static class j {
        private Map<String, Object> az;
        private int g;
        private int oq;
        private int qv;
        private int tl;
        private int vl;
        private JSONArray ws;
        private long j = 0;
        private long xt = 0;
        private long cw = 0;
        private boolean r = false;
        private boolean up = false;
        private int m = 0;
        private int ae = 0;
        private boolean jy = false;

        public int ae() {
            return this.tl;
        }

        public Map<String, Object> av() {
            return this.az;
        }

        public boolean az() {
            return this.up;
        }

        public long cw() {
            return this.xt;
        }

        public int g() {
            long j = this.cw;
            if (j <= 0) {
                return 0;
            }
            return Math.min((int) ((this.j * 100) / j), 100);
        }

        public void j(JSONArray jSONArray) {
            this.ws = jSONArray;
        }

        public boolean jy() {
            return this.jy;
        }

        public int m() {
            return this.ae;
        }

        public int oq() {
            return this.oq;
        }

        public int qv() {
            return this.qv;
        }

        public long r() {
            return this.cw;
        }

        public int tl() {
            return this.g;
        }

        public int up() {
            return this.m;
        }

        public int vl() {
            return this.vl;
        }

        public boolean ws() {
            return this.r;
        }

        public long xt() {
            return this.j;
        }

        public void cw(long j) {
            this.cw = j;
        }

        public JSONArray j() {
            return this.ws;
        }

        public void m(int i) {
            this.vl = i;
        }

        public void r(int i) {
            this.g = i;
        }

        public void up(int i) {
            this.oq = i;
        }

        public void xt(long j) {
            this.xt = j;
        }

        public void cw(int i) {
            this.tl = i;
        }

        public void j(long j) {
            this.j = j;
        }

        public void xt(int i) {
            this.ae = i;
        }

        public void cw(boolean z) {
            this.up = z;
        }

        public void j(int i) {
            this.m = i;
        }

        public void xt(boolean z) {
            this.r = z;
        }

        public void j(boolean z) {
            this.jy = z;
        }

        public void j(Map<String, Object> map) {
            this.az = map;
        }
    }

    public i(long j2, String str, int i, com.bykv.vk.openvk.component.video.api.cw.r rVar, n nVar) {
        this.j = j2;
        this.xt = str;
        this.cw = i;
        this.r = rVar;
        this.up = nVar;
    }

    public int cw() {
        return this.cw;
    }

    public long j() {
        return this.j;
    }

    public com.bykv.vk.openvk.component.video.api.cw.r r() {
        return this.r;
    }

    public n up() {
        return this.up;
    }

    public String xt() {
        return this.xt;
    }
}
