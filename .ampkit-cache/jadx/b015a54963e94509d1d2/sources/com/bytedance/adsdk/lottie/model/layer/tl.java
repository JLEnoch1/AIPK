package com.bytedance.adsdk.lottie.model.layer;

import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
public class tl {
    private final String ae;
    private final float av;
    private final float az;
    private final String cw;
    private final boolean f;
    private final com.bytedance.adsdk.lottie.model.j.vl g;
    private final com.bytedance.adsdk.lottie.model.j.oq i;
    private final List<com.bytedance.adsdk.lottie.model.xt.cw> j;
    private final float jy;
    private final List<com.bytedance.adsdk.lottie.m.j<Float>> kt;
    private final long m;
    private final com.bytedance.adsdk.lottie.model.j.xt mi;
    private final int oq;
    private final int qv;
    private final long r;
    private final xt tj;
    private final List<com.bytedance.adsdk.lottie.model.xt.tl> tl;
    private final j up;
    private final com.bytedance.adsdk.lottie.model.xt.j v;
    private final int vl;
    private final com.bytedance.adsdk.lottie.model.j.qv w;
    private final float ws;
    private final com.bytedance.adsdk.lottie.r.oq x;
    private final com.bytedance.adsdk.lottie.m xt;

    public enum j {
        PRE_COMP,
        SOLID,
        IMAGE,
        NULL,
        SHAPE,
        TEXT,
        UNKNOWN
    }

    public enum xt {
        NONE,
        ADD,
        INVERT,
        LUMA,
        LUMA_INVERTED,
        UNKNOWN
    }

    public tl(List<com.bytedance.adsdk.lottie.model.xt.cw> list, com.bytedance.adsdk.lottie.m mVar, String str, long j2, j jVar, long j3, String str2, List<com.bytedance.adsdk.lottie.model.xt.tl> list2, com.bytedance.adsdk.lottie.model.j.vl vlVar, int i, int i2, int i3, float f, float f2, float f3, float f4, com.bytedance.adsdk.lottie.model.j.oq oqVar, com.bytedance.adsdk.lottie.model.j.qv qvVar, List<com.bytedance.adsdk.lottie.m.j<Float>> list3, xt xtVar, com.bytedance.adsdk.lottie.model.j.xt xtVar2, boolean z, com.bytedance.adsdk.lottie.model.xt.j jVar2, com.bytedance.adsdk.lottie.r.oq oqVar2) {
        this.j = list;
        this.xt = mVar;
        this.cw = str;
        this.r = j2;
        this.up = jVar;
        this.m = j3;
        this.ae = str2;
        this.tl = list2;
        this.g = vlVar;
        this.oq = i;
        this.qv = i2;
        this.vl = i3;
        this.jy = f;
        this.ws = f2;
        this.az = f3;
        this.av = f4;
        this.i = oqVar;
        this.w = qvVar;
        this.kt = list3;
        this.tj = xtVar;
        this.mi = xtVar2;
        this.f = z;
        this.v = jVar2;
        this.x = oqVar2;
    }

    public String ae() {
        return this.ae;
    }

    int av() {
        return this.vl;
    }

    com.bytedance.adsdk.lottie.model.j.vl az() {
        return this.g;
    }

    float cw() {
        return this.ws / this.xt.w();
    }

    public boolean f() {
        return this.f;
    }

    float g() {
        return this.av;
    }

    int i() {
        return this.qv;
    }

    com.bytedance.adsdk.lottie.m j() {
        return this.xt;
    }

    long jy() {
        return this.m;
    }

    com.bytedance.adsdk.lottie.model.j.qv kt() {
        return this.w;
    }

    public String m() {
        return this.cw;
    }

    com.bytedance.adsdk.lottie.model.j.oq mi() {
        return this.i;
    }

    List<com.bytedance.adsdk.lottie.model.xt.tl> oq() {
        return this.tl;
    }

    public j qv() {
        return this.up;
    }

    List<com.bytedance.adsdk.lottie.m.j<Float>> r() {
        return this.kt;
    }

    com.bytedance.adsdk.lottie.model.j.xt tj() {
        return this.mi;
    }

    float tl() {
        return this.az;
    }

    public String toString() {
        return j("");
    }

    public long up() {
        return this.r;
    }

    public com.bytedance.adsdk.lottie.model.xt.j v() {
        return this.v;
    }

    xt vl() {
        return this.tj;
    }

    int w() {
        return this.oq;
    }

    List<com.bytedance.adsdk.lottie.model.xt.cw> ws() {
        return this.j;
    }

    public com.bytedance.adsdk.lottie.r.oq x() {
        return this.x;
    }

    float xt() {
        return this.jy;
    }

    public String j(String str) {
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(m());
        sb.append("\n");
        tl tlVarJ = this.xt.j(jy());
        if (tlVarJ != null) {
            sb.append("\t\tParents: ");
            sb.append(tlVarJ.m());
            tl tlVarJ2 = this.xt.j(tlVarJ.jy());
            while (tlVarJ2 != null) {
                sb.append("->");
                sb.append(tlVarJ2.m());
                tlVarJ2 = this.xt.j(tlVarJ2.jy());
            }
            sb.append(str);
            sb.append("\n");
        }
        if (!oq().isEmpty()) {
            sb.append(str);
            sb.append("\tMasks: ");
            sb.append(oq().size());
            sb.append("\n");
        }
        if (w() != 0 && i() != 0) {
            sb.append(str);
            sb.append("\tBackground: ");
            sb.append(String.format(Locale.US, "%dx%d %X\n", Integer.valueOf(w()), Integer.valueOf(i()), Integer.valueOf(av())));
        }
        if (!this.j.isEmpty()) {
            sb.append(str);
            sb.append("\tShapes:\n");
            for (com.bytedance.adsdk.lottie.model.xt.cw cwVar : this.j) {
                sb.append(str);
                sb.append("\t\t");
                sb.append(cwVar);
                sb.append("\n");
            }
        }
        return sb.toString();
    }
}
