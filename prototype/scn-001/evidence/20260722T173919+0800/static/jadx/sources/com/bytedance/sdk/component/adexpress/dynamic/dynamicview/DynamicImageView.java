package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.AnimatedImageDrawable;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.bykv.vk.component.ttvideo.player.MediaFormat;
import com.bytedance.sdk.component.adexpress.dynamic.animation.view.AnimationImageView;
import com.bytedance.sdk.component.adexpress.dynamic.r.g;
import com.bytedance.sdk.component.adexpress.r.m;
import com.bytedance.sdk.component.adexpress.r.oq;
import com.bytedance.sdk.component.adexpress.widget.DynamicLottieView;
import com.bytedance.sdk.component.adexpress.widget.GifView;
import com.bytedance.sdk.component.adexpress.widget.TTRoundRectImageView;
import com.bytedance.sdk.component.adexpress.xt.jy;
import com.bytedance.sdk.component.m.av;
import com.bytedance.sdk.component.m.az;
import com.bytedance.sdk.component.m.qv;
import com.bytedance.sdk.component.m.tl;
import com.bytedance.sdk.component.utils.kt;
import com.bytedance.sdk.component.utils.vl;
import com.bytedance.sdk.openadsdk.ats.ATSMethod;
import com.bytedance.sdk.openadsdk.upie.image.lottie.UpieImageView;
import com.umeng.analytics.pro.bd;
import java.lang.ref.WeakReference;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class DynamicImageView extends DynamicBaseWidgetImp {
    private String j;

    private static class j implements tl {
        private final WeakReference<Context> j;

        public j(Context context) {
            this.j = new WeakReference<>(context);
        }

        @Override // com.bytedance.sdk.component.m.tl
        @ATSMethod(1)
        public Bitmap j(Bitmap bitmap) {
            Context context = this.j.get();
            if (context != null) {
                return com.bytedance.sdk.component.adexpress.r.xt.j(context, bitmap, 25);
            }
            return null;
        }
    }

    private static class xt implements av<Bitmap> {
        private WeakReference<View> j;
        private Resources xt;

        public xt(View view, Resources resources) {
            this.j = new WeakReference<>(view);
            this.xt = resources;
        }

        @Override // com.bytedance.sdk.component.m.av
        @ATSMethod(2)
        public void j(int i, String str, Throwable th) {
        }

        @Override // com.bytedance.sdk.component.m.av
        @ATSMethod(1)
        public void j(qv<Bitmap> qvVar) {
            Bitmap bitmapCw;
            View view = this.j.get();
            if (view == null || (bitmapCw = qvVar.cw()) == null || qvVar.r() == null) {
                return;
            }
            view.setBackground(new BitmapDrawable(this.xt, bitmapCw));
        }
    }

    public DynamicImageView(Context context, DynamicRootView dynamicRootView, com.bytedance.sdk.component.adexpress.dynamic.cw.tl tlVar) {
        super(context, dynamicRootView, tlVar);
        if (!TextUtils.isEmpty(this.vl.st()) && tlVar.mi()) {
            DynamicLottieView dynamicLottieView = new DynamicLottieView(context);
            dynamicLottieView.setAnimationsLoop(this.vl.pz());
            dynamicLottieView.setImageLottieTosPath(this.vl.st());
            dynamicLottieView.setLottieAppNameMaxLength(this.vl.ln());
            dynamicLottieView.setLottieAdTitleMaxLength(this.vl.wf());
            dynamicLottieView.setLottieAdDescMaxLength(this.vl.qa());
            dynamicLottieView.setData(tlVar.kt());
            this.az = dynamicLottieView;
        } else if (this.vl.az() > 0.0f) {
            TTRoundRectImageView tTRoundRectImageView = new TTRoundRectImageView(context);
            this.az = tTRoundRectImageView;
            tTRoundRectImageView.setXRound((int) com.bytedance.sdk.component.adexpress.r.tl.j(context, this.vl.az()));
            ((TTRoundRectImageView) this.az).setYRound((int) com.bytedance.sdk.component.adexpress.r.tl.j(context, this.vl.az()));
        } else if (!ae() && "arrowButton".equals(tlVar.oq().getType())) {
            AnimationImageView animationImageView = new AnimationImageView(context);
            animationImageView.setBrickNativeValue(this.vl);
            this.az = animationImageView;
        } else if (oq.xt(this.vl.qv())) {
            this.az = new GifView(context);
        } else {
            String strQv = this.vl.qv();
            jy renderRequest = dynamicRootView.getRenderRequest();
            if (renderRequest == null || renderRequest.xt() == null || !TextUtils.equals(strQv, renderRequest.j())) {
                this.az = new ImageView(context);
            } else {
                this.az = renderRequest.xt();
            }
        }
        this.j = xt(this.vl.qv());
        this.az.setTag(Integer.valueOf(getClickArea()));
        if ("arrowButton".equals(tlVar.oq().getType())) {
            if (this.vl.xt() > 0 || this.vl.j() > 0) {
                int iMin = Math.min(this.ae, this.tl);
                this.ae = iMin;
                this.tl = Math.min(iMin, this.tl);
                this.g = (int) (this.g + com.bytedance.sdk.component.adexpress.r.tl.j(context, this.vl.xt() + (this.vl.j() / 2) + 0.5f));
            } else {
                int iMax = Math.max(this.ae, this.tl);
                this.ae = iMax;
                this.tl = Math.max(iMax, this.tl);
            }
            this.vl.j(this.ae / 2);
        }
        addView(this.az, new FrameLayout.LayoutParams(this.ae, this.tl));
    }

    private boolean g() {
        String strVl = this.vl.vl();
        if (this.vl.kt()) {
            return true;
        }
        if (TextUtils.isEmpty(strVl)) {
            return false;
        }
        try {
            JSONObject jSONObject = new JSONObject(strVl);
            return Math.abs((((float) this.ae) / (((float) this.tl) * 1.0f)) - (((float) jSONObject.optInt(MediaFormat.KEY_WIDTH)) / (((float) jSONObject.optInt(MediaFormat.KEY_HEIGHT)) * 1.0f))) > 0.01f;
        } catch (JSONException e) {
            vl.j(e);
            return false;
        }
    }

    private void j(com.bytedance.sdk.component.m.oq oqVar) {
        oqVar.cw(3).j(new av() { // from class: com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicImageView.1
            @Override // com.bytedance.sdk.component.m.av
            @ATSMethod(2)
            public void j(int i, String str, Throwable th) {
            }

            @Override // com.bytedance.sdk.component.m.av
            @ATSMethod(1)
            public void j(qv qvVar) {
                Object objCw = qvVar.cw();
                if (objCw instanceof byte[]) {
                    DynamicImageView dynamicImageView = DynamicImageView.this;
                    View view = dynamicImageView.az;
                    if (view instanceof ImageView) {
                        m.xt((ImageView) view, (byte[]) objCw, dynamicImageView.ae, dynamicImageView.tl);
                    }
                }
            }
        }, 4);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicBaseWidgetImp, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicBaseWidget, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        View view = this.az;
        if (view instanceof ImageView) {
            Drawable drawable = ((ImageView) view).getDrawable();
            if (Build.VERSION.SDK_INT < 28 || !(drawable instanceof AnimatedImageDrawable)) {
                return;
            }
            ((AnimatedImageDrawable) drawable).start();
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicBaseWidgetImp, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicBaseWidget, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        View view = this.az;
        if (view instanceof ImageView) {
            Drawable drawable = ((ImageView) view).getDrawable();
            if (Build.VERSION.SDK_INT < 28 || !(drawable instanceof AnimatedImageDrawable)) {
                return;
            }
            ((AnimatedImageDrawable) drawable).stop();
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicBaseWidgetImp, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.r
    public boolean tl() {
        super.tl();
        try {
            View view = this.az;
            if (view instanceof UpieImageView) {
                view.setBackgroundColor(this.vl.l());
                if (g()) {
                    ((UpieImageView) this.az).setScaleType(ImageView.ScaleType.FIT_CENTER);
                } else {
                    ((UpieImageView) this.az).setScaleType(ImageView.ScaleType.FIT_XY);
                }
                if ("cover".equals(getImageObjectFit())) {
                    ((UpieImageView) this.az).setScaleType(ImageView.ScaleType.CENTER_CROP);
                }
                return true;
            }
        } catch (Throwable th) {
            vl.j(th);
        }
        if (!TextUtils.isEmpty(this.vl.st())) {
            ((ImageView) this.az).setScaleType(ImageView.ScaleType.CENTER_CROP);
            return true;
        }
        if ("arrowButton".equals(this.jy.oq().getType())) {
            ((ImageView) this.az).setImageResource(kt.up(this.qv, "tt_white_righterbackicon_titlebar"));
            if (((ImageView) this.az).getDrawable() != null) {
                ((ImageView) this.az).getDrawable().setAutoMirrored(true);
            }
            this.az.setPadding(0, 0, 0, 0);
            ((ImageView) this.az).setScaleType(ImageView.ScaleType.FIT_XY);
            return true;
        }
        this.az.setBackgroundColor(this.vl.l());
        String strXt = this.jy.oq().xt();
        if (bd.m.equals(strXt)) {
            ((ImageView) this.az).setScaleType(ImageView.ScaleType.CENTER_INSIDE);
            ((ImageView) this.az).setColorFilter(this.vl.ae());
            kt.j(getContext(), "tt_user", (ImageView) this.az);
            ImageView imageView = (ImageView) this.az;
            int i = this.ae;
            imageView.setPadding(i / 10, this.tl / 5, i / 10, 0);
        } else if (strXt != null && strXt.startsWith("@")) {
            try {
                ((ImageView) this.az).setImageResource(Integer.parseInt(strXt.substring(1)));
            } catch (Exception e) {
                vl.j(e);
            }
        }
        az azVarUp = com.bytedance.sdk.component.adexpress.j.j.j.j().up();
        String strQv = this.vl.qv();
        if (!TextUtils.isEmpty(strQv) && !strQv.startsWith("http:") && !strQv.startsWith("https:")) {
            DynamicRootView dynamicRootView = this.ws;
            strQv = g.xt(strQv, (dynamicRootView == null || dynamicRootView.getRenderRequest() == null) ? null : this.ws.getRenderRequest().a());
        }
        com.bytedance.sdk.component.m.oq oqVarXt = azVarUp.j(strQv).xt(this.j);
        String strI = this.ws.getRenderRequest().i();
        if (!TextUtils.isEmpty(strI)) {
            oqVarXt.cw(strI);
        }
        if (g()) {
            ((ImageView) this.az).setScaleType(ImageView.ScaleType.FIT_CENTER);
            oqVarXt.j(Bitmap.Config.ARGB_4444).cw(2).j(new j(this.qv)).j(new xt(this.az, getResources()));
        } else {
            if (com.bytedance.sdk.component.adexpress.r.j()) {
                oqVarXt.j((ImageView) this.az);
            }
            ((ImageView) this.az).setScaleType(ImageView.ScaleType.FIT_XY);
        }
        if ((this.az instanceof ImageView) && "cover".equals(getImageObjectFit())) {
            ((ImageView) this.az).setScaleType(ImageView.ScaleType.CENTER_CROP);
        }
        if (!com.bytedance.sdk.component.adexpress.r.j()) {
            j(oqVarXt);
        }
        return true;
    }

    protected String xt(String str) {
        Map<String, String> mapWs = this.ws.getRenderRequest().ws();
        if (mapWs == null || mapWs.size() <= 0) {
            return null;
        }
        return mapWs.get(str);
    }
}
