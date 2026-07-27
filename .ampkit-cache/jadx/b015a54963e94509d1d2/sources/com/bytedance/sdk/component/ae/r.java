package com.bytedance.sdk.component.ae;

import android.content.Context;
import com.bytedance.sdk.openadsdk.ats.AutoService;

/* JADX INFO: loaded from: classes2.dex */
public class r {

    public static class j {
        private volatile int cw;
        private volatile Context j;
        private volatile int m;
        private volatile boolean r;
        private volatile boolean up;
        private volatile String xt;

        private com.bytedance.sdk.component.r.j.xt cw() {
            com.bytedance.sdk.component.r.j.xt xtVarJ = com.bytedance.sdk.component.ae.xt.j.j.j(this.j, this.xt, this.r, this.m);
            this.up = true;
            if (xtVarJ != null) {
                return xtVarJ;
            }
            this.up = false;
            return xt();
        }

        public j j(Context context) {
            if (context == null) {
                return this;
            }
            this.j = context.getApplicationContext();
            cw.j(this.j);
            return this;
        }

        public j xt(int i) {
            this.m = i;
            return this;
        }

        private com.bytedance.sdk.component.r.j.xt xt() {
            return this.r ? com.bytedance.sdk.component.ae.cw.j.j.xt(this.xt) : ((com.bytedance.sdk.component.r.r) AutoService.j(com.bytedance.sdk.component.r.r.class)).j(this.xt);
        }

        public j j(String str) {
            this.xt = str;
            return this;
        }

        public j j(int i) {
            this.cw = i;
            return this;
        }

        public j j(boolean z) {
            this.r = z;
            return this;
        }

        public com.bytedance.sdk.component.r.j.xt j() {
            if (this.cw != 2) {
                return xt();
            }
            return cw();
        }
    }
}
