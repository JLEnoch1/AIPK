package com.bytedance.embedapplog.util;

/* JADX INFO: loaded from: classes2.dex */
public class j {
    private final String ae;
    private final String[] cw;
    private final String j;
    private final String m;
    private final String r;
    private final String up;
    private final String[] xt;

    /* JADX INFO: renamed from: com.bytedance.embedapplog.util.j$j, reason: collision with other inner class name */
    public static class C0217j {
        private String ae;
        private String[] cw;
        private String j;
        private String m;
        private String r;
        private String up;
        private String[] xt;

        public C0217j cw(String str) {
            this.up = str;
            return this;
        }

        public C0217j j(String str) {
            this.j = str;
            return this;
        }

        public C0217j r(String str) {
            this.ae = str;
            return this;
        }

        public C0217j xt(String[] strArr) {
            this.cw = strArr;
            return this;
        }

        public C0217j j(String[] strArr) {
            this.xt = strArr;
            return this;
        }

        public C0217j xt(String str) {
            this.r = str;
            return this;
        }

        public j j() {
            return new j(this);
        }
    }

    public String cw() {
        return this.r;
    }

    public String j() {
        return this.j;
    }

    public String r() {
        return this.up;
    }

    public String[] xt() {
        return this.xt;
    }

    private j(C0217j c0217j) {
        this.j = c0217j.j;
        this.xt = c0217j.xt;
        this.cw = c0217j.cw;
        this.r = c0217j.r;
        this.up = c0217j.up;
        this.m = c0217j.m;
        this.ae = c0217j.ae;
    }

    public static j j(int i) {
        return xt.j(i);
    }
}
