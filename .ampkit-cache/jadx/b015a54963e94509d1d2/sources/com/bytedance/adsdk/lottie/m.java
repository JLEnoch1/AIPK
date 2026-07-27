package com.bytedance.adsdk.lottie;

import android.graphics.Rect;
import android.util.LongSparseArray;
import android.util.SparseArray;
import com.bytedance.component.sdk.annotation.RestrictTo;
import com.xiaomi.mipush.sdk.Constants;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;

/* JADX INFO: loaded from: classes2.dex */
public class m {
    private SparseArray<com.bytedance.adsdk.lottie.model.r> ae;
    private r av;
    private Map<String, List<com.bytedance.adsdk.lottie.model.layer.tl>> cw;
    private List<com.bytedance.adsdk.lottie.model.layer.tl> g;
    private float jy;
    private j kt;
    private List<com.bytedance.adsdk.lottie.model.m> m;
    private cw mi;
    private Rect oq;
    private float qv;
    private Map<String, g> r;
    private LongSparseArray<com.bytedance.adsdk.lottie.model.layer.tl> tl;
    private Map<String, com.bytedance.adsdk.lottie.model.cw> up;
    private float vl;
    private xt w;
    private boolean ws;
    private final w j = new w();
    private final HashSet<String> xt = new HashSet<>();
    private int az = 0;
    private String i = "";

    public static class cw {
        public JSONArray cw;
        public String j;
        public int[][] xt;
    }

    public static class j {
        public String cw;
        public String j;
        public String r;
        public String xt;
        public float up = -1.0f;
        public float m = -1.0f;
        public float ae = -1.0f;
        public float tl = -1.0f;

        public String toString() {
            return "area[" + this.j + Constants.ACCEPT_TIME_SEPARATOR_SP + this.xt + Constants.ACCEPT_TIME_SEPARATOR_SP + this.cw + Constants.ACCEPT_TIME_SEPARATOR_SP + this.r + "]->[" + this.up + Constants.ACCEPT_TIME_SEPARATOR_SP + this.m + Constants.ACCEPT_TIME_SEPARATOR_SP + this.ae + Constants.ACCEPT_TIME_SEPARATOR_SP + this.tl + "]";
        }
    }

    public static class r {
        public JSONArray ae;
        public String cw;
        public int j;
        public String m;
        public String r;
        public int[] up;
        public String xt;
    }

    public static class xt {
        public JSONArray ae;
        public Map<String, Object> cw;
        public int j;
        public String m;
        public int r;
        public int up;
        public Map<String, Object> xt;
    }

    public float ae() {
        return this.vl;
    }

    public Map<String, com.bytedance.adsdk.lottie.model.cw> av() {
        return this.up;
    }

    public SparseArray<com.bytedance.adsdk.lottie.model.r> az() {
        return this.ae;
    }

    public w cw() {
        return this.j;
    }

    public String g() {
        return this.i;
    }

    public Map<String, g> i() {
        return this.r;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public void j(Rect rect, float f, float f2, float f3, List<com.bytedance.adsdk.lottie.model.layer.tl> list, LongSparseArray<com.bytedance.adsdk.lottie.model.layer.tl> longSparseArray, Map<String, List<com.bytedance.adsdk.lottie.model.layer.tl>> map, Map<String, g> map2, SparseArray<com.bytedance.adsdk.lottie.model.r> sparseArray, Map<String, com.bytedance.adsdk.lottie.model.cw> map3, List<com.bytedance.adsdk.lottie.model.m> list2, r rVar, String str, xt xtVar, cw cwVar, j jVar) {
        this.oq = rect;
        this.qv = f;
        this.vl = f2;
        this.jy = f3;
        this.g = list;
        this.tl = longSparseArray;
        this.cw = map;
        this.r = map2;
        this.ae = sparseArray;
        this.up = map3;
        this.m = list2;
        this.av = rVar;
        this.i = str;
        this.w = xtVar;
        this.mi = cwVar;
        this.kt = jVar;
    }

    public float jy() {
        return this.jy;
    }

    public float m() {
        return this.qv;
    }

    public j oq() {
        return this.kt;
    }

    public cw qv() {
        return this.mi;
    }

    public Rect r() {
        return this.oq;
    }

    public r tl() {
        return this.av;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("LottieComposition:\n");
        Iterator<com.bytedance.adsdk.lottie.model.layer.tl> it = this.g.iterator();
        while (it.hasNext()) {
            sb.append(it.next().j("\t"));
        }
        return sb.toString();
    }

    public float up() {
        return (long) ((w() / this.jy) * 1000.0f);
    }

    public xt vl() {
        return this.w;
    }

    public float w() {
        return this.vl - this.qv;
    }

    public List<com.bytedance.adsdk.lottie.model.layer.tl> ws() {
        return this.g;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public int xt() {
        return this.az;
    }

    public com.bytedance.adsdk.lottie.model.m cw(String str) {
        int size = this.m.size();
        for (int i = 0; i < size; i++) {
            com.bytedance.adsdk.lottie.model.m mVar = this.m.get(i);
            if (mVar.j(str)) {
                return mVar;
            }
        }
        return null;
    }

    public void xt(boolean z) {
        this.j.j(z);
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public List<com.bytedance.adsdk.lottie.model.layer.tl> xt(String str) {
        return this.cw.get(str);
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public void j(String str) {
        com.bytedance.adsdk.lottie.up.up.xt(str);
        this.xt.add(str);
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public void j(boolean z) {
        this.ws = z;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public void j(int i) {
        this.az += i;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public boolean j() {
        return this.ws;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public com.bytedance.adsdk.lottie.model.layer.tl j(long j2) {
        return this.tl.get(j2);
    }

    public float j(float f) {
        return com.bytedance.adsdk.lottie.up.tl.j(this.qv, this.vl, f);
    }
}
