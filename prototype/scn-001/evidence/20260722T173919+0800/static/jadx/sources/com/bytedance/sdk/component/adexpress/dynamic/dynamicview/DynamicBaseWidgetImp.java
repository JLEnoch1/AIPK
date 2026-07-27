package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.bytedance.sdk.component.adexpress.dynamic.cw.ae;
import com.bytedance.sdk.component.adexpress.dynamic.cw.oq;
import com.bytedance.sdk.component.adexpress.dynamic.interact.InteractViewContainer;
import com.bytedance.sdk.component.adexpress.dynamic.r.g;
import com.bytedance.sdk.component.adexpress.r.m;
import com.bytedance.sdk.component.adexpress.widget.GifView;
import com.bytedance.sdk.component.adexpress.xt.jy;
import com.bytedance.sdk.component.m.av;
import com.bytedance.sdk.component.m.qv;
import com.bytedance.sdk.component.m.tl;
import com.bytedance.sdk.component.utils.x;
import com.bytedance.sdk.openadsdk.ats.ATSMethod;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class DynamicBaseWidgetImp extends DynamicBaseWidget {
    private static String kt = "";
    private ImageView f;
    private Runnable j;
    protected InteractViewContainer mi;
    private volatile boolean tj;
    private Runnable xt;

    private static class cw implements tl {
        private final WeakReference<Context> j;
        private final int xt;

        public cw(Context context, int i) {
            this.j = new WeakReference<>(context);
            this.xt = i;
        }

        @Override // com.bytedance.sdk.component.m.tl
        @ATSMethod(1)
        public Bitmap j(Bitmap bitmap) {
            Context context = this.j.get();
            if (context != null) {
                return com.bytedance.sdk.component.adexpress.r.xt.j(context, bitmap, this.xt);
            }
            return null;
        }
    }

    private static class j implements av<Bitmap> {
        private final com.bytedance.sdk.component.adexpress.dynamic.cw.tl cw;
        private final WeakReference<View> j;
        private final WeakReference<DynamicRootView> xt;

        public j(View view, DynamicRootView dynamicRootView, com.bytedance.sdk.component.adexpress.dynamic.cw.tl tlVar) {
            this.j = new WeakReference<>(view);
            this.xt = new WeakReference<>(dynamicRootView);
            this.cw = tlVar;
        }

        @Override // com.bytedance.sdk.component.m.av
        @ATSMethod(2)
        public void j(int i, String str, Throwable th) {
        }

        @Override // com.bytedance.sdk.component.m.av
        @ATSMethod(1)
        public void j(qv<Bitmap> qvVar) {
            View view = this.j.get();
            if (!com.bytedance.sdk.component.adexpress.r.j()) {
                DynamicRootView dynamicRootView = this.xt.get();
                if (dynamicRootView == null) {
                    return;
                }
                if ("open_ad".equals(dynamicRootView.getRenderRequest().m()) || "splash_ad".equals(dynamicRootView.getRenderRequest().m())) {
                    view.setBackground(new BitmapDrawable(qvVar.cw()));
                    return;
                } else {
                    view.setBackground(new BitmapDrawable(qvVar.cw()));
                    return;
                }
            }
            if (view == null) {
                return;
            }
            view.setBackground(new BitmapDrawable(qvVar.cw()));
            com.bytedance.sdk.component.adexpress.dynamic.cw.tl tlVar = this.cw;
            if (tlVar == null || tlVar.oq() == null || 6 != this.cw.oq().j() || view.getBackground() == null) {
                return;
            }
            view.getBackground().setAutoMirrored(true);
        }
    }

    private static class xt implements av<Bitmap> {
        private final WeakReference<View> j;
        private final WeakReference<DynamicBaseWidget> xt;

        public xt(View view, DynamicBaseWidget dynamicBaseWidget) {
            this.j = new WeakReference<>(view);
            this.xt = new WeakReference<>(dynamicBaseWidget);
        }

        @Override // com.bytedance.sdk.component.m.av
        @ATSMethod(2)
        public void j(int i, String str, Throwable th) {
        }

        @Override // com.bytedance.sdk.component.m.av
        @ATSMethod(1)
        public void j(qv<Bitmap> qvVar) {
            Bitmap bitmapCw;
            DynamicBaseWidget dynamicBaseWidget;
            View view = this.j.get();
            if (view == null || (bitmapCw = qvVar.cw()) == null || qvVar.r() == null || (dynamicBaseWidget = this.xt.get()) == null) {
                return;
            }
            view.setBackground(dynamicBaseWidget.j(bitmapCw));
        }
    }

    public DynamicBaseWidgetImp(Context context, DynamicRootView dynamicRootView, com.bytedance.sdk.component.adexpress.dynamic.cw.tl tlVar) {
        super(context, dynamicRootView, tlVar);
        this.tj = true;
        setTag(Integer.valueOf(getClickArea()));
        String type = tlVar.oq().getType();
        if ("logo-union".equals(type)) {
            dynamicRootView.setLogoUnionHeight(this.tl - ((int) com.bytedance.sdk.component.adexpress.r.tl.j(context, this.vl.xt() + this.vl.j())));
        } else if ("scoreCountWithIcon".equals(type)) {
            dynamicRootView.setScoreCountWithIcon(this.tl - ((int) com.bytedance.sdk.component.adexpress.r.tl.j(context, this.vl.xt() + this.vl.j())));
        }
    }

    private void g() {
        if (this.tj) {
            int iHl = this.vl.hl();
            int iB = this.vl.b();
            Runnable runnable = new Runnable() { // from class: com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicBaseWidgetImp.6
                @Override // java.lang.Runnable
                public void run() {
                    DynamicRootView dynamicRootView = DynamicBaseWidgetImp.this.ws;
                    if (dynamicRootView == null || dynamicRootView.getRenderRequest() == null) {
                        DynamicBaseWidgetImp dynamicBaseWidgetImp = DynamicBaseWidgetImp.this;
                        DynamicBaseWidgetImp dynamicBaseWidgetImp2 = DynamicBaseWidgetImp.this;
                        dynamicBaseWidgetImp.mi = new InteractViewContainer(dynamicBaseWidgetImp2.qv, dynamicBaseWidgetImp2, dynamicBaseWidgetImp2.vl);
                    } else {
                        jy renderRequest = DynamicBaseWidgetImp.this.ws.getRenderRequest();
                        oq oqVar = new oq();
                        oqVar.j(renderRequest.w());
                        oqVar.xt(renderRequest.mi());
                        oqVar.cw(renderRequest.kt());
                        oqVar.j(renderRequest.tj());
                        oqVar.xt(renderRequest.f());
                        oqVar.cw(renderRequest.v());
                        oqVar.r(renderRequest.x());
                        oqVar.up(renderRequest.ch());
                        DynamicBaseWidgetImp dynamicBaseWidgetImp3 = DynamicBaseWidgetImp.this;
                        DynamicBaseWidgetImp dynamicBaseWidgetImp4 = DynamicBaseWidgetImp.this;
                        dynamicBaseWidgetImp3.mi = new InteractViewContainer(dynamicBaseWidgetImp4.qv, dynamicBaseWidgetImp4, dynamicBaseWidgetImp4.vl, oqVar, renderRequest);
                    }
                    DynamicBaseWidgetImp dynamicBaseWidgetImp5 = DynamicBaseWidgetImp.this;
                    dynamicBaseWidgetImp5.xt(dynamicBaseWidgetImp5.mi);
                    if (DynamicBaseWidgetImp.this.getParent() instanceof ViewGroup) {
                        ((ViewGroup) DynamicBaseWidgetImp.this.getParent()).setClipChildren(false);
                    }
                    DynamicBaseWidgetImp.this.setClipChildren(false);
                    DynamicBaseWidgetImp.this.mi.setTag(2);
                    DynamicBaseWidgetImp dynamicBaseWidgetImp6 = DynamicBaseWidgetImp.this;
                    dynamicBaseWidgetImp6.j((ViewGroup) dynamicBaseWidgetImp6);
                    DynamicBaseWidgetImp dynamicBaseWidgetImp7 = DynamicBaseWidgetImp.this;
                    dynamicBaseWidgetImp7.addView(dynamicBaseWidgetImp7.mi, new FrameLayout.LayoutParams(-1, -1));
                    DynamicBaseWidgetImp.this.mi.cw();
                }
            };
            this.j = runnable;
            postDelayed(runnable, ((long) iHl) * 1000);
            if (this.vl.e() || iB >= Integer.MAX_VALUE || iHl >= iB) {
                return;
            }
            Runnable runnable2 = new Runnable() { // from class: com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicBaseWidgetImp.7
                @Override // java.lang.Runnable
                public void run() {
                    DynamicBaseWidgetImp dynamicBaseWidgetImp = DynamicBaseWidgetImp.this;
                    if (dynamicBaseWidgetImp.mi != null) {
                        dynamicBaseWidgetImp.tj = false;
                        DynamicBaseWidgetImp.this.mi.r();
                        DynamicBaseWidgetImp.this.mi.setVisibility(4);
                        DynamicBaseWidgetImp dynamicBaseWidgetImp2 = DynamicBaseWidgetImp.this;
                        dynamicBaseWidgetImp2.removeView(dynamicBaseWidgetImp2.mi);
                    }
                }
            };
            this.xt = runnable2;
            postDelayed(runnable2, ((long) iB) * 1000);
        }
    }

    private static String getBuildModel() {
        try {
            kt = x.j();
        } catch (Throwable unused) {
            kt = Build.MODEL;
        }
        if (TextUtils.isEmpty(kt)) {
            kt = Build.MODEL;
        }
        return kt;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Drawable xt(String str) {
        try {
            JSONArray jSONArray = new JSONArray(str);
            ArrayList arrayList = new ArrayList();
            String string = "";
            for (int i = 0; i < jSONArray.length(); i++) {
                if (jSONArray.getString(i).startsWith("#")) {
                    arrayList.add(jSONArray.getString(i));
                } else if (jSONArray.getString(i).endsWith("deg")) {
                    string = jSONArray.getString(i);
                }
            }
            if (arrayList.size() <= 0) {
                return null;
            }
            int[] iArr = new int[arrayList.size()];
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                iArr[i2] = ae.j(((String) arrayList.get(i2)).substring(0, 7));
            }
            GradientDrawable gradientDrawableJ = j(j(string), iArr);
            gradientDrawableJ.setShape(0);
            gradientDrawableJ.setCornerRadius(com.bytedance.sdk.component.adexpress.r.tl.j(this.qv, this.vl.az()));
            return gradientDrawableJ;
        } catch (Throwable unused) {
            return null;
        }
    }

    protected FrameLayout.LayoutParams getWidgetLayoutParams() {
        return new FrameLayout.LayoutParams(this.ae, this.tl);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicBaseWidget, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        View view = this.az;
        View view2 = view;
        if (view == null) {
            view2 = this;
        }
        double dKt = this.jy.oq().up().kt();
        if (dKt < 90.0d && dKt > 0.0d) {
            com.bytedance.sdk.component.utils.tl.xt().postDelayed(new Runnable() { // from class: com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicBaseWidgetImp.4
                @Override // java.lang.Runnable
                public void run() {
                    DynamicBaseWidgetImp.this.setVisibility(8);
                }
            }, (long) (dKt * 1000.0d));
        }
        j(this.jy.oq().up().mi(), view2);
        if (!TextUtils.isEmpty(this.vl.nd())) {
            g();
        }
        super.onAttachedToWindow();
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicBaseWidget, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        try {
            removeCallbacks(this.j);
            removeCallbacks(this.xt);
        } catch (Exception unused) {
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.r
    public boolean tl() {
        Drawable backgroundDrawable;
        DynamicRootView dynamicRootView;
        JSONObject jSONObjectOptJSONObject;
        View view = this.az;
        final View view2 = view;
        if (view == null) {
            view2 = this;
        }
        setContentDescription(this.jy.j(this.vl.a()));
        String strIm = this.vl.im();
        String strA = null;
        String strJ = (TextUtils.isEmpty(strIm) || (dynamicRootView = this.ws) == null || dynamicRootView.getRenderRequest() == null || this.ws.getRenderRequest().up() == null || (jSONObjectOptJSONObject = this.ws.getRenderRequest().up().optJSONObject("creative")) == null) ? null : j(jSONObjectOptJSONObject.opt(strIm));
        if (TextUtils.isEmpty(strJ)) {
            strJ = this.vl.tj();
        }
        if (this.vl.kt()) {
            com.bytedance.sdk.component.adexpress.j.j.j.j().up().j(this.vl.xt).cw(2).j(new cw(this.qv, this.vl.mi())).j(new xt(view2, this));
        } else if (!TextUtils.isEmpty(strJ)) {
            if (!strJ.startsWith("http:") && !strJ.startsWith("https:")) {
                DynamicRootView dynamicRootView2 = this.ws;
                if (dynamicRootView2 != null && dynamicRootView2.getRenderRequest() != null) {
                    strA = this.ws.getRenderRequest().a();
                }
                strJ = g.xt(strJ, strA);
            }
            com.bytedance.sdk.component.m.oq oqVarCw = com.bytedance.sdk.component.adexpress.j.j.j.j().up().j(strJ).cw(2);
            j(oqVarCw);
            if (com.bytedance.sdk.component.adexpress.r.j()) {
                oqVarCw.j(new j(view2, this.ws, this.jy));
            } else if ((view2 instanceof FrameLayout) && TextUtils.equals(this.jy.oq().getType(), "vessel")) {
                if (com.bytedance.sdk.component.adexpress.r.oq.xt(strJ)) {
                    this.f = new GifView(this.qv);
                } else {
                    this.f = new ImageView(this.qv);
                }
                ((FrameLayout) view2).addView(this.f, new FrameLayout.LayoutParams(-1, -1));
                oqVarCw.cw(3).j(new av() { // from class: com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicBaseWidgetImp.1
                    @Override // com.bytedance.sdk.component.m.av
                    @ATSMethod(2)
                    public void j(int i, String str, Throwable th) {
                    }

                    @Override // com.bytedance.sdk.component.m.av
                    @ATSMethod(1)
                    public void j(qv qvVar) {
                        Object objCw = qvVar.cw();
                        if (objCw instanceof byte[]) {
                            DynamicBaseWidgetImp dynamicBaseWidgetImp = DynamicBaseWidgetImp.this;
                            m.xt(DynamicBaseWidgetImp.this.f, (byte[]) objCw, dynamicBaseWidgetImp.ae, dynamicBaseWidgetImp.tl);
                        }
                    }
                }, 4);
            } else {
                j(oqVarCw, view2);
            }
        }
        if (getBackground() == null && (backgroundDrawable = getBackgroundDrawable()) != null) {
            view2.setBackground(backgroundDrawable);
        }
        if (this.vl.p() > 0.0d) {
            postDelayed(new Runnable() { // from class: com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicBaseWidgetImp.2
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        if (DynamicBaseWidgetImp.this.vl.wq() > 0) {
                            DynamicBaseWidgetImp dynamicBaseWidgetImp = DynamicBaseWidgetImp.this;
                            Drawable drawableXt = dynamicBaseWidgetImp.xt(dynamicBaseWidgetImp.ws.getBgMaterialCenterCalcColor().get(Integer.valueOf(DynamicBaseWidgetImp.this.vl.wq())));
                            if (drawableXt == null) {
                                DynamicBaseWidgetImp dynamicBaseWidgetImp2 = DynamicBaseWidgetImp.this;
                                drawableXt = dynamicBaseWidgetImp2.j(true, dynamicBaseWidgetImp2.ws.getBgMaterialCenterCalcColor().get(Integer.valueOf(DynamicBaseWidgetImp.this.vl.wq())));
                            }
                            if (drawableXt != null) {
                                view2.setBackground(drawableXt);
                                return;
                            }
                            View view3 = view2;
                            DynamicBaseWidgetImp dynamicBaseWidgetImp3 = DynamicBaseWidgetImp.this;
                            view3.setBackground(dynamicBaseWidgetImp3.j(true, dynamicBaseWidgetImp3.ws.getBgColor()));
                        }
                    } catch (Exception unused) {
                    }
                }
            }, (long) (this.vl.p() * 1000.0d));
        }
        View view3 = this.az;
        if (view3 != null) {
            view3.setPadding((int) com.bytedance.sdk.component.adexpress.r.tl.j(this.qv, this.vl.cw()), (int) com.bytedance.sdk.component.adexpress.r.tl.j(this.qv, this.vl.xt()), (int) com.bytedance.sdk.component.adexpress.r.tl.j(this.qv, this.vl.r()), (int) com.bytedance.sdk.component.adexpress.r.tl.j(this.qv, this.vl.j()));
        }
        if (this.av || this.vl.ws() > 0.0d) {
            setShouldInvisible(true);
            view2.setVisibility(4);
            setVisibility(4);
        }
        return true;
    }

    private String j(Object obj) {
        if (obj instanceof String) {
            return (String) obj;
        }
        if (obj instanceof JSONArray) {
            return j(((JSONArray) obj).opt(0));
        }
        if (obj instanceof JSONObject) {
            return j((Object) ((JSONObject) obj).optString("url"));
        }
        return null;
    }

    private void j(com.bytedance.sdk.component.m.oq oqVar, final View view) {
        oqVar.j(new av<Bitmap>() { // from class: com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicBaseWidgetImp.3
            @Override // com.bytedance.sdk.component.m.av
            @ATSMethod(2)
            public void j(int i, String str, Throwable th) {
            }

            @Override // com.bytedance.sdk.component.m.av
            @ATSMethod(1)
            public void j(qv<Bitmap> qvVar) {
                DynamicRootView dynamicRootView = DynamicBaseWidgetImp.this.ws;
                if (dynamicRootView == null) {
                    return;
                }
                if (!"open_ad".equals(dynamicRootView.getRenderRequest().m()) && !"splash_ad".equals(DynamicBaseWidgetImp.this.ws.getRenderRequest().m())) {
                    view.setBackground(new BitmapDrawable(qvVar.cw()));
                } else {
                    if (!com.bytedance.sdk.component.adexpress.r.j()) {
                        view.setBackground(new BitmapDrawable(qvVar.cw()));
                        return;
                    }
                    view.setBackground(new com.bytedance.sdk.component.adexpress.dynamic.dynamicview.j(qvVar.cw(), ((DynamicRoot) DynamicBaseWidgetImp.this.ws.getChildAt(0)).j));
                }
            }
        });
    }

    private static void j(com.bytedance.sdk.component.m.oq oqVar) {
        if ("SMARTISAN".equals(Build.BRAND) && "SM901".equals(getBuildModel())) {
            oqVar.j(Bitmap.Config.ARGB_8888);
        }
    }

    private void j(double d, final View view) {
        if (d > 0.0d) {
            com.bytedance.sdk.component.utils.tl.xt().postDelayed(new Runnable() { // from class: com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicBaseWidgetImp.5
                @Override // java.lang.Runnable
                public void run() {
                    if (DynamicBaseWidgetImp.this.jy.oq().up().qe() != null) {
                        return;
                    }
                    view.setVisibility(0);
                    DynamicBaseWidgetImp.this.setVisibility(0);
                }
            }, (long) (d * 1000.0d));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j(ViewGroup viewGroup) {
        if (viewGroup == null || viewGroup.getChildCount() <= 0) {
            return;
        }
        for (int i = 0; i < viewGroup.getChildCount(); i++) {
            if (viewGroup.getChildAt(i) instanceof InteractViewContainer) {
                viewGroup.removeViewAt(i);
            }
        }
    }
}
