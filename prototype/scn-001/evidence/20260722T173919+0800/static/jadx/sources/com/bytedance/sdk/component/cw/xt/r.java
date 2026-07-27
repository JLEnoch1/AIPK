package com.bytedance.sdk.component.cw.xt;

import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
public final class r {
    public static final r j = new j().j().cw();
    public static final r xt = new j().xt().j(Integer.MAX_VALUE, TimeUnit.SECONDS).cw();
    private final int ae;
    private final boolean az;
    String cw;
    private final boolean g;
    private final boolean jy;
    private final int m;
    private final boolean oq;
    private final int qv;
    private final boolean r;
    private final boolean tl;
    private final boolean up;
    private final int vl;
    private final boolean ws;

    public static final class j {
        boolean ae;
        boolean j;
        boolean m;
        boolean tl;
        boolean xt;
        int cw = -1;
        int r = -1;
        int up = -1;

        public r cw() {
            return new r(this);
        }

        public j j() {
            this.j = true;
            return this;
        }

        public j xt() {
            this.m = true;
            return this;
        }

        public j j(int i, TimeUnit timeUnit) {
            if (i < 0) {
                throw new IllegalArgumentException("maxStale < 0: ".concat(String.valueOf(i)));
            }
            long seconds = timeUnit.toSeconds(i);
            this.r = seconds > 2147483647L ? Integer.MAX_VALUE : (int) seconds;
            return this;
        }
    }

    private r(boolean z, boolean z2, int i, int i2, boolean z3, boolean z4, boolean z5, int i3, int i4, boolean z6, boolean z7, boolean z8, String str) {
        this.r = z;
        this.up = z2;
        this.m = i;
        this.ae = i2;
        this.tl = z3;
        this.g = z4;
        this.oq = z5;
        this.qv = i3;
        this.vl = i4;
        this.jy = z6;
        this.ws = z7;
        this.az = z8;
        this.cw = str;
    }

    private String qv() {
        StringBuilder sb = new StringBuilder();
        if (this.r) {
            sb.append("no-cache, ");
        }
        if (this.up) {
            sb.append("no-store, ");
        }
        if (this.m != -1) {
            sb.append("max-age=");
            sb.append(this.m);
            sb.append(", ");
        }
        if (this.ae != -1) {
            sb.append("s-maxage=");
            sb.append(this.ae);
            sb.append(", ");
        }
        if (this.tl) {
            sb.append("private, ");
        }
        if (this.g) {
            sb.append("public, ");
        }
        if (this.oq) {
            sb.append("must-revalidate, ");
        }
        if (this.qv != -1) {
            sb.append("max-stale=");
            sb.append(this.qv);
            sb.append(", ");
        }
        if (this.vl != -1) {
            sb.append("min-fresh=");
            sb.append(this.vl);
            sb.append(", ");
        }
        if (this.jy) {
            sb.append("only-if-cached, ");
        }
        if (this.ws) {
            sb.append("no-transform, ");
        }
        if (this.az) {
            sb.append("immutable, ");
        }
        if (sb.length() == 0) {
            return "";
        }
        sb.delete(sb.length() - 2, sb.length());
        return sb.toString();
    }

    public int ae() {
        return this.qv;
    }

    public int cw() {
        return this.m;
    }

    public boolean g() {
        return this.jy;
    }

    public boolean j() {
        return this.r;
    }

    public boolean m() {
        return this.oq;
    }

    public boolean oq() {
        return this.az;
    }

    public boolean r() {
        return this.tl;
    }

    public int tl() {
        return this.vl;
    }

    public String toString() {
        String str = this.cw;
        if (str != null) {
            return str;
        }
        String strQv = qv();
        this.cw = strQv;
        return strQv;
    }

    public boolean up() {
        return this.g;
    }

    public boolean xt() {
        return this.up;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0041  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.bytedance.sdk.component.cw.xt.r j(com.bytedance.sdk.component.cw.xt.w r22) {
        /*
            Method dump skipped, instruction units count: 324
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.component.cw.xt.r.j(com.bytedance.sdk.component.cw.xt.w):com.bytedance.sdk.component.cw.xt.r");
    }

    r(j jVar) {
        this.r = jVar.j;
        this.up = jVar.xt;
        this.m = jVar.cw;
        this.ae = -1;
        this.tl = false;
        this.g = false;
        this.oq = false;
        this.qv = jVar.r;
        this.vl = jVar.up;
        this.jy = jVar.m;
        this.ws = jVar.ae;
        this.az = jVar.tl;
    }
}
