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
    */
    public static r j(w wVar) {
        int i;
        int iJ;
        String strTrim;
        w wVar2 = wVar;
        int iJ2 = wVar.j();
        int i2 = 0;
        boolean z = true;
        String str = null;
        boolean z2 = false;
        boolean z3 = false;
        int iXt = -1;
        int iXt2 = -1;
        boolean z4 = false;
        boolean z5 = false;
        boolean z6 = false;
        int iXt3 = -1;
        int iXt4 = -1;
        boolean z7 = false;
        boolean z8 = false;
        boolean z9 = false;
        while (i2 < iJ2) {
            String strJ = wVar2.j(i2);
            String strXt = wVar2.xt(i2);
            if (strJ.equalsIgnoreCase("Cache-Control")) {
                if (str == null) {
                    str = strXt;
                }
                for (i = 0; i < strXt.length(); i = iJ) {
                    int iJ3 = com.bytedance.sdk.component.cw.xt.j.cw.up.j(strXt, i, "=,;");
                    String strTrim2 = strXt.substring(i, iJ3).trim();
                    if (iJ3 == strXt.length() || strXt.charAt(iJ3) == ',' || strXt.charAt(iJ3) == ';') {
                        iJ = iJ3 + 1;
                        strTrim = null;
                    } else {
                        int iJ4 = com.bytedance.sdk.component.cw.xt.j.cw.up.j(strXt, iJ3 + 1);
                        if (iJ4 >= strXt.length() || strXt.charAt(iJ4) != '\"') {
                            iJ = com.bytedance.sdk.component.cw.xt.j.cw.up.j(strXt, iJ4, ",;");
                            strTrim = strXt.substring(iJ4, iJ).trim();
                        } else {
                            int i3 = iJ4 + 1;
                            int iJ5 = com.bytedance.sdk.component.cw.xt.j.cw.up.j(strXt, i3, "\"");
                            strTrim = strXt.substring(i3, iJ5);
                            iJ = iJ5 + 1;
                        }
                    }
                    if ("no-cache".equalsIgnoreCase(strTrim2)) {
                        z2 = true;
                    } else if ("no-store".equalsIgnoreCase(strTrim2)) {
                        z3 = true;
                    } else if ("max-age".equalsIgnoreCase(strTrim2)) {
                        iXt = com.bytedance.sdk.component.cw.xt.j.cw.up.xt(strTrim, -1);
                    } else if ("s-maxage".equalsIgnoreCase(strTrim2)) {
                        iXt2 = com.bytedance.sdk.component.cw.xt.j.cw.up.xt(strTrim, -1);
                    } else if ("private".equalsIgnoreCase(strTrim2)) {
                        z4 = true;
                    } else if ("public".equalsIgnoreCase(strTrim2)) {
                        z5 = true;
                    } else if ("must-revalidate".equalsIgnoreCase(strTrim2)) {
                        z6 = true;
                    } else if ("max-stale".equalsIgnoreCase(strTrim2)) {
                        iXt3 = com.bytedance.sdk.component.cw.xt.j.cw.up.xt(strTrim, Integer.MAX_VALUE);
                    } else if ("min-fresh".equalsIgnoreCase(strTrim2)) {
                        iXt4 = com.bytedance.sdk.component.cw.xt.j.cw.up.xt(strTrim, -1);
                    } else if ("only-if-cached".equalsIgnoreCase(strTrim2)) {
                        z7 = true;
                    } else if ("no-transform".equalsIgnoreCase(strTrim2)) {
                        z8 = true;
                    } else if ("immutable".equalsIgnoreCase(strTrim2)) {
                        z9 = true;
                    }
                }
                i2++;
                wVar2 = wVar;
            } else if (!strJ.equalsIgnoreCase("Pragma")) {
                i2++;
                wVar2 = wVar;
            }
            z = false;
            while (i < strXt.length()) {
            }
            i2++;
            wVar2 = wVar;
        }
        return new r(z2, z3, iXt, iXt2, z4, z5, z6, iXt3, iXt4, z7, z8, z9, !z ? null : str);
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
