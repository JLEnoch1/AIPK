package com.bytedance.adsdk.lottie;

import android.graphics.Bitmap;
import com.bytedance.component.sdk.annotation.RestrictTo;
import java.util.List;
import org.json.JSONArray;

/* JADX INFO: loaded from: classes2.dex */
public class g {
    private final String ae;
    private final String cw;
    private final List<xt> g;
    private final int j;
    private final j jy;
    private final String m;
    private final String oq;
    private final int[][] qv;
    private final String r;
    private final String tl;
    private final String up;
    private final JSONArray vl;
    private Bitmap ws;
    private final int xt;

    public static class j {
        public C0192j j = null;
        public boolean xt;

        /* JADX INFO: renamed from: com.bytedance.adsdk.lottie.g$j$j, reason: collision with other inner class name */
        public static class C0192j {
            public float j = 5.0f;
        }
    }

    public static class xt {
        public int ae;
        public String cw;
        public String g;
        public int j;
        public int m;
        public String r;
        public int tl;
        public String up;
        public int xt;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public g(int i, int i2, String str, String str2, String str3, String str4, List<xt> list, String str5, int[][] iArr, JSONArray jSONArray, String str6, String str7, j jVar) {
        this.j = i;
        this.xt = i2;
        this.cw = str;
        this.r = str2;
        this.up = str3;
        this.m = str4;
        this.ae = str6;
        this.tl = str7;
        this.g = list;
        this.oq = str5;
        this.qv = iArr;
        this.vl = jSONArray;
        this.jy = jVar;
    }

    public String ae() {
        return this.oq;
    }

    public List<xt> cw() {
        return this.g;
    }

    public JSONArray g() {
        return this.vl;
    }

    public int j() {
        return this.j;
    }

    public String jy() {
        return this.up;
    }

    public String m() {
        return this.tl;
    }

    public j oq() {
        return this.jy;
    }

    public String qv() {
        return this.cw;
    }

    public String r() {
        return this.m;
    }

    public int[][] tl() {
        return this.qv;
    }

    public String up() {
        return this.ae;
    }

    public String vl() {
        return this.r;
    }

    public Bitmap ws() {
        return this.ws;
    }

    public int xt() {
        return this.xt;
    }

    public void j(Bitmap bitmap) {
        this.ws = bitmap;
    }
}
