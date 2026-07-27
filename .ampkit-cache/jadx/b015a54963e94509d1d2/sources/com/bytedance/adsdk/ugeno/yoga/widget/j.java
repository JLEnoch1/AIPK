package com.bytedance.adsdk.ugeno.yoga.widget;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.bytedance.adsdk.ugeno.cw.ae;
import com.bytedance.adsdk.ugeno.j;
import com.bytedance.adsdk.ugeno.m.cw;
import com.bytedance.adsdk.ugeno.m.tl;
import com.bytedance.adsdk.ugeno.r;
import com.bytedance.adsdk.ugeno.xt.j;
import com.bytedance.adsdk.ugeno.yoga.jy;
import com.bytedance.adsdk.ugeno.yoga.m;
import com.bytedance.adsdk.ugeno.yoga.oq;
import com.bytedance.adsdk.ugeno.yoga.up;
import com.bytedance.adsdk.ugeno.yoga.widget.YogaLayout;
import com.bytedance.adsdk.ugeno.yoga.ws;

/* JADX INFO: loaded from: classes2.dex */
public class j extends com.bytedance.adsdk.ugeno.xt.j<YogaLayout> {
    private up ll;
    private ws oy;
    private com.bytedance.adsdk.ugeno.yoga.j px;
    private com.bytedance.adsdk.ugeno.yoga.j qe;
    private oq xw;
    private m yl;

    /* JADX INFO: renamed from: com.bytedance.adsdk.ugeno.yoga.widget.j$j, reason: collision with other inner class name */
    public static class C0208j extends j.C0206j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public float f8069a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f8070c;
        public float ed;
        public int gq;
        private boolean gx;
        public float h;
        public float l;
        public int la;
        private boolean n;
        private boolean nd;
        private boolean ol;
        public int p;
        private boolean rh;
        public int rn;
        public int s;
        public int uf;
        public int wq;

        public C0208j(com.bytedance.adsdk.ugeno.xt.j jVar) {
            super(jVar);
            this.s = 1;
            this.f8069a = 0.0f;
            this.l = 1.0f;
            this.p = com.bytedance.adsdk.ugeno.yoga.j.AUTO.j();
            this.h = -1.0f;
            this.la = jy.RELATIVE.j();
        }

        private void r() {
            com.bytedance.adsdk.ugeno.xt.j jVar = this.ch;
            if (jVar instanceof j) {
                if (((j) jVar).sm() == up.ROW && this.ch.rn() == -2 && this.j == -1.0f && !this.ch.ol()) {
                    this.j = -2.0f;
                    this.l = 1.0f;
                    this.f8069a = 1.0f;
                    this.f8070c = true;
                    this.h = -1.0f;
                }
                if (((j) this.ch).sm() == up.COLUMN && this.ch.wq() == -2 && this.xt == -1.0f && !this.ch.ol()) {
                    this.xt = -2.0f;
                    this.l = 1.0f;
                    this.f8069a = 1.0f;
                    this.f8070c = true;
                    this.h = -1.0f;
                }
            }
        }

        public boolean cw() {
            float f = this.j;
            if (f == -1.0f && this.xt == -1.0f) {
                return false;
            }
            return f == -2.0f || this.xt == -2.0f;
        }

        @Override // com.bytedance.adsdk.ugeno.xt.j.C0206j
        public String toString() {
            return "LayoutParams{mOrder=" + this.s + ", mFlexGrow=" + this.f8069a + ", mFlexShrink=" + this.l + ", mAlignSelf=" + this.p + ", mFlexBasis=" + this.h + ", mPosition=" + this.la + ", mTop=" + this.gq + ", mBottom=" + this.rn + ", mLeft=" + this.wq + ", mRight=" + this.uf + '}';
        }

        @Override // com.bytedance.adsdk.ugeno.xt.j.C0206j
        /* JADX INFO: renamed from: xt, reason: merged with bridge method [inline-methods] */
        public YogaLayout.j j() {
            r();
            YogaLayout.j jVar = new YogaLayout.j((int) this.j, (int) this.xt);
            jVar.vl((int) (this.kt ? this.m : this.up));
            jVar.ws((int) (this.tj ? this.ae : this.up));
            jVar.qv((int) (this.f ? this.tl : this.up));
            jVar.jy((int) (this.v ? this.g : this.up));
            jVar.j(this.s);
            jVar.up(this.p);
            jVar.xt(this.f8069a);
            jVar.cw(this.l);
            jVar.av(this.cw);
            jVar.i(this.r);
            if (this.f8070c) {
                jVar.r(this.h);
            }
            jVar.m(this.la);
            if (this.gx) {
                jVar.ae(this.gq);
            }
            if (this.n) {
                jVar.g(this.rn);
            }
            if (this.nd) {
                jVar.tl(this.wq);
            }
            if (this.rh) {
                jVar.oq(this.uf);
            }
            if (this.ol && cw()) {
                float f = this.ed;
                if (f > 0.0f) {
                    jVar.az(f);
                    jVar.cw(0.0f);
                    jVar.xt(0.0f);
                }
            }
            return jVar;
        }

        @Override // com.bytedance.adsdk.ugeno.xt.j.C0206j
        public void j(Context context, String str, String str2) {
            if (TextUtils.isEmpty(str)) {
            }
            super.j(context, str, str2);
            str.hashCode();
            switch (str) {
                case "flexBasis":
                    this.f8070c = true;
                    float fJ = cw.j(str2, -1.0f);
                    this.h = fJ;
                    this.h = tl.j(context, fJ);
                    break;
                case "bottom":
                    this.n = true;
                    this.rn = (int) tl.j(context, cw.j(str2, 0));
                    break;
                case "top":
                    this.gx = true;
                    this.gq = (int) tl.j(context, cw.j(str2, 0));
                    break;
                case "left":
                    this.nd = true;
                    this.wq = (int) tl.j(context, cw.j(str2, 0));
                    break;
                case "order":
                    this.s = cw.j(str2, 1);
                    break;
                case "ratio":
                    this.ol = true;
                    this.ed = cw.j(str2, 0.0f);
                    break;
                case "right":
                    this.rh = true;
                    this.uf = (int) tl.j(context, cw.j(str2, 0));
                    break;
                case "position":
                    this.la = jy.j(str2).j();
                    break;
                case "flexShrink":
                    this.l = cw.j(str2, 1.0f);
                    break;
                case "flexGrow":
                    this.f8069a = cw.j(str2, 0.0f);
                    break;
                case "alignSelf":
                    this.p = com.bytedance.adsdk.ugeno.yoga.j.j(str2).j();
                    break;
            }
        }
    }

    public j(Context context) {
        super(context);
        this.ll = up.ROW;
        this.oy = ws.NO_WRAP;
        this.yl = m.FLEX_START;
        com.bytedance.adsdk.ugeno.yoga.j jVar = com.bytedance.adsdk.ugeno.yoga.j.STRETCH;
        this.qe = jVar;
        this.px = jVar;
    }

    @Override // com.bytedance.adsdk.ugeno.xt.cw
    /* JADX INFO: renamed from: qb, reason: merged with bridge method [inline-methods] */
    public YogaLayout j() {
        YogaLayout yogaLayout = new YogaLayout(this.xt);
        yogaLayout.j(this);
        this.xw = yogaLayout.getYogaNode();
        return yogaLayout;
    }

    @Override // com.bytedance.adsdk.ugeno.xt.cw
    protected void s() {
        ImageView.ScaleType scaleType;
        if (this.nd) {
            ae aeVar = this.ik;
            if (aeVar != null) {
                aeVar.j();
            }
            r.j().xt().j(this.g, this.f8068c, new j.InterfaceC0198j() { // from class: com.bytedance.adsdk.ugeno.yoga.widget.j.1
                @Override // com.bytedance.adsdk.ugeno.j.InterfaceC0198j
                public void j(Bitmap bitmap) {
                    if (bitmap == null) {
                        if (((com.bytedance.adsdk.ugeno.xt.cw) j.this).ik != null) {
                            ae aeVar2 = ((com.bytedance.adsdk.ugeno.xt.cw) j.this).ik;
                            j jVar = j.this;
                            aeVar2.xt(jVar, ((com.bytedance.adsdk.ugeno.xt.cw) jVar).f8068c);
                            return;
                        }
                        return;
                    }
                    if (((com.bytedance.adsdk.ugeno.xt.cw) j.this).ik != null) {
                        ae aeVar3 = ((com.bytedance.adsdk.ugeno.xt.cw) j.this).ik;
                        j jVar2 = j.this;
                        aeVar3.j(jVar2, ((com.bytedance.adsdk.ugeno.xt.cw) jVar2).f8068c);
                    }
                    final Bitmap bitmapJ = tl.j(((com.bytedance.adsdk.ugeno.xt.cw) j.this).xt, bitmap, (int) ((com.bytedance.adsdk.ugeno.xt.cw) j.this).n);
                    if (bitmapJ != null) {
                        tl.j(new Runnable() { // from class: com.bytedance.adsdk.ugeno.yoga.widget.j.1.1
                            @Override // java.lang.Runnable
                            public void run() {
                                j.this.j(new BitmapDrawable(bitmapJ));
                            }
                        });
                    }
                }
            });
            return;
        }
        ae aeVar2 = this.ik;
        if (aeVar2 != null) {
            aeVar2.j();
        }
        ImageView imageView = new ImageView(this.xt);
        r.j().xt().j(this.g, this.f8068c, imageView, this.up.getWidth(), this.up.getHeight(), new j.InterfaceC0198j() { // from class: com.bytedance.adsdk.ugeno.yoga.widget.j.2
            @Override // com.bytedance.adsdk.ugeno.j.InterfaceC0198j
            public void j(Bitmap bitmap) {
                if (bitmap == null) {
                    if (((com.bytedance.adsdk.ugeno.xt.cw) j.this).ik != null) {
                        ae aeVar3 = ((com.bytedance.adsdk.ugeno.xt.cw) j.this).ik;
                        j jVar = j.this;
                        aeVar3.xt(jVar, ((com.bytedance.adsdk.ugeno.xt.cw) jVar).f8068c);
                        return;
                    }
                    return;
                }
                if (((com.bytedance.adsdk.ugeno.xt.cw) j.this).ik != null) {
                    ae aeVar4 = ((com.bytedance.adsdk.ugeno.xt.cw) j.this).ik;
                    j jVar2 = j.this;
                    aeVar4.j(jVar2, ((com.bytedance.adsdk.ugeno.xt.cw) jVar2).f8068c);
                }
            }
        });
        if (!this.rh || (scaleType = this.gx) == ImageView.ScaleType.FIT_XY) {
            imageView.setScaleType(ImageView.ScaleType.FIT_XY);
        } else {
            imageView.setScaleType(scaleType);
        }
        YogaLayout.j jVar = new YogaLayout.j(-1, -1);
        jVar.m(jy.ABSOLUTE.j());
        T t = this.up;
        if (t instanceof YogaLayout) {
            ((YogaLayout) t).addView(imageView, 0, jVar);
            j(imageView);
        }
    }

    public up sm() {
        return this.ll;
    }

    @Override // com.bytedance.adsdk.ugeno.xt.j
    /* JADX INFO: renamed from: ya, reason: merged with bridge method [inline-methods] */
    public C0208j tl() {
        return new C0208j(this);
    }

    @Override // com.bytedance.adsdk.ugeno.xt.cw
    protected void vl() {
        if (this.la) {
            this.xw.xt(com.bytedance.adsdk.ugeno.yoga.r.ALL, this.s);
        }
        if (this.gq) {
            this.xw.xt(com.bytedance.adsdk.ugeno.yoga.r.LEFT, this.f8066a);
        }
        if (this.rn) {
            this.xw.xt(com.bytedance.adsdk.ugeno.yoga.r.RIGHT, this.l);
        }
        if (this.wq) {
            this.xw.xt(com.bytedance.adsdk.ugeno.yoga.r.TOP, this.p);
        }
        if (this.uf) {
            this.xw.xt(com.bytedance.adsdk.ugeno.yoga.r.BOTTOM, this.h);
        }
    }

    @Override // com.bytedance.adsdk.ugeno.xt.j, com.bytedance.adsdk.ugeno.xt.cw
    public void xt() {
        super.xt();
        this.xw.j(this.ll);
        this.xw.j(this.oy);
        this.xw.j(this.yl);
        this.xw.j(this.qe);
        this.xw.cw(this.px);
        this.xw.j(true);
    }

    @Override // com.bytedance.adsdk.ugeno.xt.cw
    protected void j(Drawable drawable) {
        ImageView.ScaleType scaleType;
        ImageView imageView = new ImageView(this.xt);
        imageView.setImageDrawable(drawable);
        if (this.rh && (scaleType = this.gx) != ImageView.ScaleType.FIT_XY) {
            imageView.setScaleType(scaleType);
        } else {
            imageView.setScaleType(ImageView.ScaleType.FIT_XY);
        }
        YogaLayout.j jVar = new YogaLayout.j(-1, -1);
        jVar.m(jy.ABSOLUTE.j());
        T t = this.up;
        if (t instanceof YogaLayout) {
            ((YogaLayout) t).addView(imageView, 0, jVar);
            j(imageView);
        }
    }

    private void j(final ImageView imageView) {
        this.up.post(new Runnable() { // from class: com.bytedance.adsdk.ugeno.yoga.widget.j.3
            @Override // java.lang.Runnable
            public void run() {
                oq oqVarJ;
                if (((com.bytedance.adsdk.ugeno.xt.cw) j.this).up == null || (oqVarJ = ((YogaLayout) ((com.bytedance.adsdk.ugeno.xt.cw) j.this).up).j(imageView)) == null) {
                    return;
                }
                oqVarJ.r(((com.bytedance.adsdk.ugeno.xt.cw) j.this).up.getWidth());
                oqVarJ.m(((com.bytedance.adsdk.ugeno.xt.cw) j.this).up.getHeight());
                ((com.bytedance.adsdk.ugeno.xt.cw) j.this).up.requestLayout();
            }
        });
    }

    @Override // com.bytedance.adsdk.ugeno.xt.j
    public void j(com.bytedance.adsdk.ugeno.xt.cw cwVar) {
        super.j(cwVar);
    }

    @Override // com.bytedance.adsdk.ugeno.xt.j
    public void j(com.bytedance.adsdk.ugeno.xt.cw cwVar, ViewGroup.LayoutParams layoutParams) {
        if (cwVar == null) {
            return;
        }
        ((com.bytedance.adsdk.ugeno.xt.j) this).j.add(cwVar);
        View viewG = cwVar.g();
        if (viewG != null) {
            ((YogaLayout) this.up).addView(viewG, layoutParams);
        }
    }

    @Override // com.bytedance.adsdk.ugeno.xt.cw
    public void j(String str, String str2) {
        super.j(str, str2);
        str.hashCode();
        switch (str) {
            case "alignItems":
                this.qe = com.bytedance.adsdk.ugeno.yoga.j.j(str2);
                break;
            case "flexDirection":
                this.ll = up.j(str2);
                break;
            case "alignContent":
                this.px = com.bytedance.adsdk.ugeno.yoga.j.j(str2);
                break;
            case "flexWrap":
                this.oy = ws.j(str2);
                break;
            case "justifyContent":
                this.yl = m.j(str2);
                break;
        }
    }
}
