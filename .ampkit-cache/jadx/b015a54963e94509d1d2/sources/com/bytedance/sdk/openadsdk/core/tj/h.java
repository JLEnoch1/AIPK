package com.bytedance.sdk.openadsdk.core.tj;

import android.text.TextUtils;

/* JADX INFO: loaded from: classes3.dex */
public class h {
    private int cw;
    private String j;
    private String m;
    private double r;
    private boolean up;
    private int xt;

    private static final class j extends com.bytedance.sdk.openadsdk.i.cw.xt.vl {
        private String cw;
        private int j;
        private double r;
        private int xt;

        public j(int i, int i2, String str, double d) {
            this.j = i;
            this.xt = i2;
            this.cw = str;
            this.r = d;
        }

        @Override // com.bytedance.sdk.openadsdk.i.cw.xt.vl
        public String cw() {
            return this.cw;
        }

        @Override // com.bytedance.sdk.openadsdk.i.cw.xt.vl
        public int j() {
            return this.j;
        }

        @Override // com.bytedance.sdk.openadsdk.i.cw.xt.vl
        public double r() {
            return this.r;
        }

        @Override // com.bytedance.sdk.openadsdk.i.cw.xt.vl
        public boolean up() {
            String str;
            return this.j > 0 && this.xt > 0 && (str = this.cw) != null && str.length() > 0;
        }

        @Override // com.bytedance.sdk.openadsdk.i.cw.xt.vl
        public int xt() {
            return this.xt;
        }
    }

    public String ae() {
        return this.m;
    }

    public int cw() {
        return this.cw;
    }

    public String j() {
        return this.j;
    }

    public boolean m() {
        return this.up;
    }

    public double r() {
        return this.r;
    }

    public boolean up() {
        return !TextUtils.isEmpty(this.j) && this.xt > 0 && this.cw > 0;
    }

    public int xt() {
        return this.xt;
    }

    public void j(String str) {
        this.j = str;
    }

    public void xt(int i) {
        this.cw = i;
    }

    public void j(int i) {
        this.xt = i;
    }

    public void xt(String str) {
        this.m = str;
    }

    public void j(double d) {
        this.r = d;
    }

    public void j(boolean z) {
        this.up = z;
    }

    public static com.bytedance.sdk.openadsdk.i.cw.xt.vl j(h hVar) {
        if (hVar == null || !hVar.up()) {
            return null;
        }
        return new j(hVar.cw(), hVar.xt(), hVar.j(), hVar.r());
    }

    public static final com.bytedance.sdk.openadsdk.i.cw.xt.vl j(int i, int i2, String str, double d) {
        return new j(i, i2, str, d);
    }
}
