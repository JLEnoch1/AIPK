package com.bytedance.adsdk.ugeno.xt;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import com.bykv.vk.component.ttvideo.player.MediaFormat;
import com.bytedance.adsdk.ugeno.m.tl;
import com.umeng.analytics.pro.ei;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class j<E extends ViewGroup> extends cw {
    protected List<cw<View>> j;

    public j(Context context) {
        this(context, null);
    }

    public List<cw<View>> ae() {
        return this.j;
    }

    @Override // com.bytedance.adsdk.ugeno.xt.cw
    protected cw cw(String str) {
        cw<T> cwVarM;
        if (!TextUtils.isEmpty(str) && oq(str) != null) {
            return this;
        }
        for (cw<View> cwVar : this.j) {
            if (cwVar != null && (cwVarM = cwVar.m(str)) != 0) {
                return cwVarM;
            }
        }
        return null;
    }

    public void j(cw cwVar) {
        if (cwVar == null) {
            return;
        }
        this.j.add(cwVar);
        View viewG = cwVar.g();
        if (viewG != null) {
            ((ViewGroup) this.up).addView(viewG);
        }
    }

    public C0206j tl() {
        return new C0206j(this);
    }

    @Override // com.bytedance.adsdk.ugeno.xt.cw
    public void xt() {
        super.xt();
    }

    public j(Context context, j jVar) {
        super(context, jVar);
        this.j = new ArrayList();
    }

    @Override // com.bytedance.adsdk.ugeno.xt.cw
    public cw xt(String str) {
        cw<T> cwVarUp;
        if (!TextUtils.isEmpty(str) && TextUtils.equals(str, this.vl)) {
            return this;
        }
        for (cw<View> cwVar : this.j) {
            if (cwVar != null && (cwVarUp = cwVar.up(str)) != 0) {
                return cwVarUp;
            }
        }
        return null;
    }

    public void j(cw cwVar, ViewGroup.LayoutParams layoutParams) {
        if (cwVar == null) {
            return;
        }
        this.j.add(cwVar);
        View viewG = cwVar.g();
        if (viewG != null) {
            ((ViewGroup) this.up).addView(viewG, layoutParams);
        }
    }

    @Override // com.bytedance.adsdk.ugeno.xt.cw
    public cw j(String str) {
        cw<T> cwVarR;
        if (!TextUtils.isEmpty(str) && TextUtils.equals(str, this.qv)) {
            return this;
        }
        for (cw<View> cwVar : this.j) {
            if (cwVar != null && (cwVarR = cwVar.r(str)) != 0) {
                return cwVarR;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: com.bytedance.adsdk.ugeno.xt.j$j, reason: collision with other inner class name */
    public static class C0206j {
        protected float ae;
        protected boolean av;
        protected boolean az;
        protected j ch;
        protected boolean f;
        protected float g;
        protected boolean i;
        protected float jy;
        protected boolean kt;
        protected float m;
        protected boolean mi;
        protected float oq;
        protected float qv;
        protected boolean tj;
        protected float tl;
        protected float up;
        protected boolean v;
        protected float vl;
        protected boolean w;
        protected float ws;
        protected ViewGroup.LayoutParams x;
        protected float j = -2.0f;
        protected float xt = -2.0f;
        protected float cw = 0.0f;
        protected float r = 0.0f;

        public C0206j(j jVar) {
            this.ch = jVar;
        }

        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        public void j(Context context, String str, String str2) {
            if (TextUtils.isEmpty(str)) {
            }
            str.hashCode();
            byte b2 = -1;
            switch (str.hashCode()) {
                case -1501175880:
                    if (str.equals("paddingLeft")) {
                        b2 = 0;
                    }
                    break;
                case -1375815020:
                    if (str.equals("minWidth")) {
                        b2 = 1;
                    }
                    break;
                case -1221029593:
                    if (str.equals(MediaFormat.KEY_HEIGHT)) {
                        b2 = 2;
                    }
                    break;
                case -1081309778:
                    if (str.equals("margin")) {
                        b2 = 3;
                    }
                    break;
                case -1044792121:
                    if (str.equals("marginTop")) {
                        b2 = 4;
                    }
                    break;
                case -806339567:
                    if (str.equals("padding")) {
                        b2 = 5;
                    }
                    break;
                case -289173127:
                    if (str.equals("marginBottom")) {
                        b2 = 6;
                    }
                    break;
                case -133587431:
                    if (str.equals("minHeight")) {
                        b2 = 7;
                    }
                    break;
                case 90130308:
                    if (str.equals("paddingTop")) {
                        b2 = 8;
                    }
                    break;
                case 113126854:
                    if (str.equals(MediaFormat.KEY_WIDTH)) {
                        b2 = 9;
                    }
                    break;
                case 202355100:
                    if (str.equals("paddingBottom")) {
                        b2 = 10;
                    }
                    break;
                case 713848971:
                    if (str.equals("paddingRight")) {
                        b2 = 11;
                    }
                    break;
                case 975087886:
                    if (str.equals("marginRight")) {
                        b2 = 12;
                    }
                    break;
                case 1970934485:
                    if (str.equals("marginLeft")) {
                        b2 = ei.k;
                    }
                    break;
            }
            switch (b2) {
                case 0:
                    this.qv = tl.j(context, str2);
                    this.av = true;
                    break;
                case 1:
                    this.cw = tl.j(context, str2);
                    break;
                case 2:
                    if (TextUtils.equals(str2, "match_parent")) {
                        this.xt = -1.0f;
                    } else if (!TextUtils.equals(str2, "wrap_content")) {
                        this.xt = tl.j(context, str2);
                    } else {
                        this.xt = -2.0f;
                    }
                    break;
                case 3:
                    this.up = tl.j(context, str2);
                    break;
                case 4:
                    this.tl = tl.j(context, str2);
                    this.f = true;
                    break;
                case 5:
                    this.oq = tl.j(context, str2);
                    this.az = true;
                    break;
                case 6:
                    this.g = tl.j(context, str2);
                    this.v = true;
                    break;
                case 7:
                    this.r = tl.j(context, str2);
                    break;
                case 8:
                    this.vl = tl.j(context, str2);
                    this.w = true;
                    break;
                case 9:
                    if (TextUtils.equals(str2, "match_parent")) {
                        this.j = -1.0f;
                    } else if (!TextUtils.equals(str2, "wrap_content")) {
                        this.j = tl.j(context, str2);
                    } else {
                        this.j = -2.0f;
                    }
                    break;
                case 10:
                    this.ws = tl.j(context, str2);
                    this.mi = true;
                    break;
                case 11:
                    this.jy = tl.j(context, str2);
                    this.i = true;
                    break;
                case 12:
                    this.ae = tl.j(context, str2);
                    this.tj = true;
                    break;
                case 13:
                    this.m = tl.j(context, str2);
                    this.kt = true;
                    break;
            }
        }

        public String toString() {
            return "LayoutParams{mWidth=" + this.j + ", mHeight=" + this.xt + ", mMargin=" + this.up + ", mMarginLeft=" + this.m + ", mMarginRight=" + this.ae + ", mMarginTop=" + this.tl + ", mMarginBottom=" + this.g + ", mParams=" + this.x + '}';
        }

        public ViewGroup.LayoutParams j() {
            ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams((int) this.j, (int) this.xt);
            marginLayoutParams.leftMargin = (int) (this.kt ? this.m : this.up);
            marginLayoutParams.rightMargin = (int) (this.tj ? this.ae : this.up);
            marginLayoutParams.topMargin = (int) (this.f ? this.tl : this.up);
            marginLayoutParams.bottomMargin = (int) (this.v ? this.g : this.up);
            return marginLayoutParams;
        }
    }
}
