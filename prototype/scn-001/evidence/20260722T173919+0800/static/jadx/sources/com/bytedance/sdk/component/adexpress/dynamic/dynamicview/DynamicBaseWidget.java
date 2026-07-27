package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.text.TextUtils;
import android.util.Pair;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.bykv.vk.component.ttvideo.player.MediaFormat;
import com.bytedance.component.sdk.annotation.ColorInt;
import com.bytedance.sdk.component.adexpress.dynamic.cw.ae;
import com.bytedance.sdk.component.adexpress.dynamic.cw.m;
import com.bytedance.sdk.component.adexpress.dynamic.cw.tl;
import com.bytedance.sdk.component.adexpress.xt.jy;
import com.bytedance.sdk.component.utils.f;
import com.bytedance.sdk.component.utils.vl;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public abstract class DynamicBaseWidget extends FrameLayout implements com.bytedance.sdk.component.adexpress.dynamic.animation.view.xt, r, up {
    private static final View.OnTouchListener v = new View.OnTouchListener() { // from class: com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicBaseWidget.1
        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            return true;
        }
    };
    private static final View.OnClickListener x = new View.OnClickListener() { // from class: com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicBaseWidget.2
        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
        }
    };
    protected int ae;
    protected boolean av;
    protected View az;
    protected float cw;
    private boolean f;
    protected int g;
    protected com.bytedance.sdk.component.adexpress.dynamic.animation.j.xt i;
    private float j;
    protected tl jy;
    private float kt;
    protected float m;
    private float mi;
    protected int oq;
    protected Context qv;
    protected float r;
    private f tj;
    protected int tl;
    protected float up;
    protected ae vl;
    com.bytedance.sdk.component.adexpress.dynamic.animation.view.j w;
    protected DynamicRootView ws;
    private float xt;

    public DynamicBaseWidget(Context context, DynamicRootView dynamicRootView, tl tlVar) {
        super(context);
        this.f = true;
        this.qv = context;
        this.ws = dynamicRootView;
        this.jy = tlVar;
        this.cw = tlVar.m();
        this.r = tlVar.ae();
        this.up = tlVar.tl();
        this.m = tlVar.g();
        this.g = (int) com.bytedance.sdk.component.adexpress.r.tl.j(this.qv, this.cw);
        this.oq = (int) com.bytedance.sdk.component.adexpress.r.tl.j(this.qv, this.r);
        this.ae = (int) com.bytedance.sdk.component.adexpress.r.tl.j(this.qv, this.up);
        this.tl = (int) com.bytedance.sdk.component.adexpress.r.tl.j(this.qv, this.m);
        ae aeVar = new ae(tlVar.oq());
        this.vl = aeVar;
        if (aeVar.w() > 0) {
            this.ae += this.vl.w() * 2;
            this.tl += this.vl.w() * 2;
            this.g -= this.vl.w();
            this.oq -= this.vl.w();
            List<tl> listQv = tlVar.qv();
            if (listQv != null) {
                for (tl tlVar2 : listQv) {
                    tlVar2.cw(tlVar2.m() + com.bytedance.sdk.component.adexpress.r.tl.xt(this.qv, this.vl.w()));
                    tlVar2.r(tlVar2.ae() + com.bytedance.sdk.component.adexpress.r.tl.xt(this.qv, this.vl.w()));
                    tlVar2.j(com.bytedance.sdk.component.adexpress.r.tl.xt(this.qv, this.vl.w()));
                    tlVar2.xt(com.bytedance.sdk.component.adexpress.r.tl.xt(this.qv, this.vl.w()));
                }
            }
        }
        this.av = this.vl.ws() > 0.0d;
        this.w = new com.bytedance.sdk.component.adexpress.dynamic.animation.view.j();
    }

    private void g() {
        if (isShown()) {
            int iJ = com.bytedance.sdk.component.adexpress.dynamic.xt.j.j(this.vl);
            if (iJ == 2) {
                if (this.tj == null) {
                    this.tj = new f(getContext().getApplicationContext(), 1, this.f);
                }
                this.tj.j(new f.j() { // from class: com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicBaseWidget.3
                    @Override // com.bytedance.sdk.component.utils.f.j
                    public void j(int i) {
                        if (i == 1 && DynamicBaseWidget.this.isShown()) {
                            DynamicBaseWidget.this.oq();
                        }
                    }
                });
                jy renderRequest = this.ws.getRenderRequest();
                if (renderRequest != null) {
                    this.tj.j(renderRequest.w());
                    this.tj.up(renderRequest.x());
                    this.tj.cw(renderRequest.f());
                    this.tj.xt(renderRequest.kt());
                    this.tj.m(renderRequest.ch());
                    this.tj.j(renderRequest.tj());
                    this.tj.xt(renderRequest.v());
                }
            } else if (iJ == 3) {
                if (this.tj == null) {
                    this.tj = new f(getContext().getApplicationContext(), 2, this.f);
                }
                this.tj.j(new f.j() { // from class: com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicBaseWidget.4
                    @Override // com.bytedance.sdk.component.utils.f.j
                    public void j(int i) {
                        if (i == 2 && DynamicBaseWidget.this.isShown()) {
                            DynamicBaseWidget.this.oq();
                        }
                    }
                });
                jy renderRequest2 = this.ws.getRenderRequest();
                if (renderRequest2 != null) {
                    this.tj.xt(renderRequest2.kt());
                    this.tj.m(renderRequest2.ch());
                    this.tj.j(renderRequest2.tj());
                    this.tj.xt(renderRequest2.v());
                }
            }
            f fVar = this.tj;
            if (fVar != null) {
                DynamicRootView dynamicRootView = this.ws;
                if (dynamicRootView == null) {
                    fVar.j(0);
                    return;
                }
                jy renderRequest3 = dynamicRootView.getRenderRequest();
                if (renderRequest3 != null) {
                    this.tj.j(renderRequest3.p());
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void oq() {
        try {
            View view = this.az;
            if (view == null) {
                view = this;
            }
            view.setOnClickListener((View.OnClickListener) getDynamicClickListener());
            view.performClick();
            view.setOnClickListener(x);
        } catch (Exception unused) {
        }
    }

    protected boolean ae() {
        tl tlVar = this.jy;
        return tlVar == null || tlVar.oq() == null || this.jy.oq().up() == null || this.jy.oq().up().qe() == null;
    }

    protected boolean cw() {
        View.OnTouchListener onTouchListener;
        View.OnClickListener onClickListener;
        View view = this.az;
        View view2 = view;
        if (view == null) {
            view2 = this;
        }
        if (r()) {
            onTouchListener = (View.OnTouchListener) getDynamicClickListener();
            onClickListener = (View.OnClickListener) getDynamicClickListener();
        } else {
            onTouchListener = v;
            onClickListener = x;
        }
        if (onTouchListener != null && onClickListener != null) {
            view2.setOnTouchListener(onTouchListener);
            view2.setOnClickListener(onClickListener);
            int iJ = com.bytedance.sdk.component.adexpress.dynamic.xt.j.j(this.vl);
            if (iJ == 2 || iJ == 3) {
                view2.setOnClickListener(x);
            } else {
                view2.setOnClickListener(onClickListener);
            }
        }
        j(view2);
        xt(view2);
        return true;
    }

    protected Drawable getBackgroundDrawable() {
        return j(false, "");
    }

    public boolean getBeginInvisibleAndShow() {
        return this.av;
    }

    public int getClickArea() {
        return this.vl.a();
    }

    protected GradientDrawable getDrawable() {
        return new GradientDrawable();
    }

    public com.bytedance.sdk.component.adexpress.dynamic.up.j getDynamicClickListener() {
        return this.ws.getDynamicClickListener();
    }

    public int getDynamicHeight() {
        return this.tl;
    }

    public m getDynamicLayoutBrickValue() {
        com.bytedance.sdk.component.adexpress.dynamic.cw.up upVarOq;
        tl tlVar = this.jy;
        if (tlVar == null || (upVarOq = tlVar.oq()) == null) {
            return null;
        }
        return upVarOq.up();
    }

    public int getDynamicWidth() {
        return this.ae;
    }

    public String getImageObjectFit() {
        return this.vl.qb();
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.animation.view.xt
    public float getMarqueeValue() {
        return this.mi;
    }

    protected Drawable getMutilBackgroundDrawable() {
        try {
            return new LayerDrawable(j(xt(this.vl.uf().replaceAll("/\\*.*\\*/", ""))));
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.animation.view.xt
    public float getRippleValue() {
        return this.j;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.animation.view.xt
    public float getShineValue() {
        return this.xt;
    }

    public float getStretchValue() {
        return this.kt;
    }

    public void m() {
        if (ae()) {
            return;
        }
        View view = this.az;
        if (view == null) {
            view = this;
        }
        com.bytedance.sdk.component.adexpress.dynamic.animation.j.xt xtVar = new com.bytedance.sdk.component.adexpress.dynamic.animation.j.xt(view, this.jy.oq().up().qe());
        this.i = xtVar;
        xtVar.j();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        m();
        g();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        xt();
        super.onDetachedFromWindow();
        if (this.tj != null) {
            DynamicRootView dynamicRootView = this.ws;
            if (dynamicRootView == null || dynamicRootView.getRenderRequest() == null) {
                this.tj.xt(0);
            } else {
                this.tj.xt(this.ws.getRenderRequest().p());
            }
        }
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        this.w.j(canvas, this, this);
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        com.bytedance.sdk.component.adexpress.dynamic.animation.view.j jVar = this.w;
        View view = this.az;
        if (view == null) {
            view = this;
        }
        jVar.j(view, i, i2);
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z) {
        if (this.tj != null) {
            DynamicRootView dynamicRootView = this.ws;
            if (dynamicRootView == null || dynamicRootView.getRenderRequest() == null) {
                if (z) {
                    this.tj.j(0);
                    return;
                } else {
                    this.tj.xt(0);
                    return;
                }
            }
            if (z) {
                this.tj.j(this.ws.getRenderRequest().p());
            } else {
                this.tj.xt(this.ws.getRenderRequest().p());
            }
        }
    }

    public boolean r() {
        ae aeVar = this.vl;
        return (aeVar == null || aeVar.a() == 0) ? false : true;
    }

    public void setCanUseSensor(boolean z) {
        this.f = z;
    }

    public void setMarqueeValue(float f) {
        this.mi = f;
        postInvalidate();
    }

    public void setRippleValue(float f) {
        this.j = f;
        postInvalidate();
    }

    public void setShineValue(float f) {
        this.xt = f;
        postInvalidate();
    }

    public void setShouldInvisible(boolean z) {
        this.av = z;
    }

    public void setStretchValue(float f) {
        this.kt = f;
        this.w.j(this, f);
    }

    public void up() {
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(this.ae, this.tl);
        layoutParams.topMargin = this.oq;
        int i = this.g;
        layoutParams.leftMargin = i;
        layoutParams.setMarginStart(i);
        layoutParams.setMarginEnd(layoutParams.rightMargin);
        setLayoutParams(layoutParams);
    }

    protected void xt(View view) {
        m mVarUp;
        tl tlVar = this.jy;
        if (tlVar == null || (mVarUp = tlVar.oq().up()) == null) {
            return;
        }
        view.setTag(2097610716, Boolean.valueOf(mVarUp.nu()));
    }

    public boolean j() {
        tl();
        up();
        cw();
        return true;
    }

    private List<String> xt(String str) {
        ArrayList arrayList = new ArrayList();
        int i = 0;
        boolean z = false;
        int i2 = 0;
        for (int i3 = 0; i3 < str.length(); i3++) {
            if (str.charAt(i3) == '(') {
                i++;
                z = true;
            } else if (str.charAt(i3) == ')' && i - 1 == 0 && z) {
                int i4 = i3 + 1;
                arrayList.add(str.substring(i2, i4));
                i2 = i4;
                z = false;
            }
        }
        return arrayList;
    }

    public void j(int i) {
        ae aeVar = this.vl;
        if (aeVar != null && aeVar.j(i)) {
            tl();
            int childCount = getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = getChildAt(i2);
                if (childAt != null && (getChildAt(i2) instanceof DynamicBaseWidget)) {
                    ((DynamicBaseWidget) childAt).j(i);
                }
            }
        }
    }

    public void xt() {
        com.bytedance.sdk.component.adexpress.dynamic.animation.j.xt xtVar = this.i;
        if (xtVar != null) {
            xtVar.xt();
        }
    }

    protected void j(View view) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(MediaFormat.KEY_WIDTH, this.jy.tl());
            jSONObject.put(MediaFormat.KEY_HEIGHT, this.jy.g());
            if (com.bytedance.sdk.component.adexpress.r.j()) {
                view.setTag(com.bytedance.sdk.component.adexpress.dynamic.j.kt, this.vl.ed());
                view.setTag(com.bytedance.sdk.component.adexpress.dynamic.j.tj, this.jy.oq().getType());
                view.setTag(com.bytedance.sdk.component.adexpress.dynamic.j.f, this.jy.cw());
                view.setTag(com.bytedance.sdk.component.adexpress.dynamic.j.v, jSONObject.toString());
                return;
            }
            view.setTag(2097610717, this.vl.ed());
            view.setTag(2097610715, this.jy.oq().getType());
            view.setTag(2097610714, this.jy.cw());
            view.setTag(2097610713, jSONObject.toString());
            int iJ = com.bytedance.sdk.component.adexpress.dynamic.xt.j.j(this.vl);
            if (iJ == 1) {
                view.setTag(2097610707, new Pair(this.vl.ch(), Long.valueOf(this.vl.s())));
                view.setTag(2097610708, Integer.valueOf(iJ));
            }
        } catch (JSONException e) {
            vl.j(e);
        }
    }

    protected Drawable j(boolean z, String str) {
        String[] strArrSplit;
        int[] iArr;
        int iL;
        if (!TextUtils.isEmpty(this.vl.uf())) {
            try {
                String strUf = this.vl.uf();
                String strSubstring = strUf.substring(strUf.indexOf("(") + 1, strUf.length() - 1);
                if (strSubstring.contains("rgba") && strSubstring.contains("%")) {
                    strArrSplit = new String[]{strSubstring.substring(0, strSubstring.indexOf(Constants.ACCEPT_TIME_SEPARATOR_SP)).trim(), strSubstring.substring(strSubstring.indexOf(Constants.ACCEPT_TIME_SEPARATOR_SP) + 1, strSubstring.indexOf("%") + 1).trim(), strSubstring.substring(strSubstring.indexOf("%") + 2).trim()};
                    iArr = new int[]{ae.j(strArrSplit[1]), ae.j(strArrSplit[2])};
                } else {
                    strArrSplit = strSubstring.split(", ");
                    iArr = new int[]{ae.j(strArrSplit[1].substring(0, 7)), ae.j(strArrSplit[2].substring(0, 7))};
                }
                try {
                    double d = Double.parseDouble(strSubstring.substring(strSubstring.indexOf("linear-gradient(") + 1, strSubstring.indexOf("deg")));
                    if (d > 225.0d && d < 315.0d) {
                        int i = iArr[1];
                        iArr[1] = iArr[0];
                        iArr[0] = i;
                    }
                } catch (Exception unused) {
                }
                GradientDrawable gradientDrawableJ = j(j(strArrSplit[0]), iArr);
                gradientDrawableJ.setShape(0);
                gradientDrawableJ.setCornerRadius(com.bytedance.sdk.component.adexpress.r.tl.j(this.qv, this.vl.az()));
                return gradientDrawableJ;
            } catch (Exception unused2) {
                Drawable mutilBackgroundDrawable = getMutilBackgroundDrawable();
                if (mutilBackgroundDrawable != null) {
                    return mutilBackgroundDrawable;
                }
            }
        }
        GradientDrawable drawable = getDrawable();
        drawable.setShape(0);
        float fJ = com.bytedance.sdk.component.adexpress.r.tl.j(this.qv, this.vl.az());
        drawable.setCornerRadius(fJ);
        if (fJ < 1.0f) {
            float fJ2 = com.bytedance.sdk.component.adexpress.r.tl.j(this.qv, this.vl.h());
            float fJ3 = com.bytedance.sdk.component.adexpress.r.tl.j(this.qv, this.vl.la());
            float fJ4 = com.bytedance.sdk.component.adexpress.r.tl.j(this.qv, this.vl.gq());
            float fJ5 = com.bytedance.sdk.component.adexpress.r.tl.j(this.qv, this.vl.rn());
            float[] fArr = new float[8];
            if (fJ2 > 0.0f) {
                fArr[0] = fJ2;
                fArr[1] = fJ2;
            }
            if (fJ3 > 0.0f) {
                fArr[2] = fJ3;
                fArr[3] = fJ3;
            }
            if (fJ4 > 0.0f) {
                fArr[4] = fJ4;
                fArr[5] = fJ4;
            }
            if (fJ5 > 0.0f) {
                fArr[6] = fJ5;
                fArr[7] = fJ5;
            }
            drawable.setCornerRadii(fArr);
        }
        if (z) {
            iL = Color.parseColor(str);
        } else {
            iL = this.vl.l();
        }
        drawable.setColor(iL);
        if (this.vl.i() > 0.0f) {
            drawable.setStroke((int) com.bytedance.sdk.component.adexpress.r.tl.j(this.qv, this.vl.i()), this.vl.av());
            return drawable;
        }
        if (this.vl.w() <= 0) {
            return drawable;
        }
        drawable.setStroke(this.vl.w(), this.vl.av());
        drawable.setAlpha(50);
        if (!TextUtils.equals(this.jy.oq().getType(), "video-vd")) {
            return drawable;
        }
        setLayerType(1, null);
        return new cw((int) fJ, this.vl.w());
    }

    protected xt j(Bitmap bitmap) {
        return new j(bitmap, null);
    }

    private Drawable[] j(List<String> list) {
        Drawable[] drawableArr = new Drawable[list.size()];
        for (int i = 0; i < list.size(); i++) {
            String str = list.get(i);
            if (str.contains("linear-gradient")) {
                String[] strArrSplit = str.substring(str.indexOf("(") + 1, str.length() - 1).split(", ");
                int length = strArrSplit.length - 1;
                int[] iArr = new int[length];
                int i2 = 0;
                while (i2 < length) {
                    int i3 = i2 + 1;
                    iArr[i2] = ae.j(strArrSplit[i3].substring(0, 7));
                    i2 = i3;
                }
                GradientDrawable gradientDrawableJ = j(j(strArrSplit[0]), iArr);
                gradientDrawableJ.setShape(0);
                gradientDrawableJ.setCornerRadius(com.bytedance.sdk.component.adexpress.r.tl.j(this.qv, this.vl.az()));
                drawableArr[(list.size() - 1) - i] = gradientDrawableJ;
            }
        }
        return drawableArr;
    }

    protected GradientDrawable j(GradientDrawable.Orientation orientation, @ColorInt int[] iArr) {
        if (iArr != null && iArr.length != 0) {
            if (iArr.length == 1) {
                GradientDrawable gradientDrawable = new GradientDrawable();
                gradientDrawable.setColor(iArr[0]);
                return gradientDrawable;
            }
            return new GradientDrawable(orientation, iArr);
        }
        return new GradientDrawable();
    }

    protected GradientDrawable.Orientation j(String str) {
        try {
            int i = (int) Float.parseFloat(str.substring(0, str.length() - 3));
            if (i <= 90) {
                return GradientDrawable.Orientation.LEFT_RIGHT;
            }
            if (i <= 180) {
                return GradientDrawable.Orientation.TOP_BOTTOM;
            }
            if (i <= 270) {
                return GradientDrawable.Orientation.RIGHT_LEFT;
            }
            return GradientDrawable.Orientation.BOTTOM_TOP;
        } catch (Exception unused) {
            return GradientDrawable.Orientation.LEFT_RIGHT;
        }
    }
}
