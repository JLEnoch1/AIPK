package com.bytedance.sdk.openadsdk.i.cw.cw;

import android.util.SparseArray;
import com.bykv.vk.openvk.api.proto.PluginValueSet;
import defpackage.o95;

/* JADX INFO: loaded from: classes3.dex */
public class cw {
    public PluginValueSet j;

    public static class j {
        private final com.bytedance.sdk.openadsdk.i.r j = com.bytedance.sdk.openadsdk.i.r.j();

        public j j(double d) {
            this.j.j(262001, Double.valueOf(d));
            return this;
        }

        public j xt(double d) {
            this.j.j(262002, Double.valueOf(d));
            return this;
        }

        public cw j() {
            return new cw(this.j.xt());
        }
    }

    public cw(SparseArray<Object> sparseArray) {
        this.j = o95.i(sparseArray).k();
    }

    public double j() {
        return this.j.doubleValue(262001);
    }

    public double xt() {
        return this.j.doubleValue(262002);
    }
}
