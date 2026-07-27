package com.bytedance.adsdk.ugeno.widget.image;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.AnimatedImageDrawable;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.TextUtils;
import android.widget.ImageView;
import com.bytedance.adsdk.ugeno.cw.ae;
import com.bytedance.adsdk.ugeno.cw.ws;
import com.bytedance.adsdk.ugeno.j;
import com.bytedance.adsdk.ugeno.m.r;
import com.bytedance.adsdk.ugeno.m.tl;
import com.bytedance.adsdk.ugeno.xt.cw;
import com.bytedance.sdk.component.utils.vl;
import xyz.adscope.common.v2.dev.info.ResIdentify;

/* JADX INFO: loaded from: classes2.dex */
public class xt extends cw<RoundImageView> {
    protected String j;
    protected ImageView.ScaleType ll;
    protected boolean oy;
    private float px;
    private int qe;
    private float xw;
    protected String yl;

    public xt(Context context) {
        super(context);
        this.ll = ImageView.ScaleType.FIT_XY;
        this.qe = -1;
        this.px = -1.0f;
        this.xw = -1.0f;
    }

    private void qb() {
        if (TextUtils.isEmpty(this.j)) {
            return;
        }
        ((RoundImageView) this.up).setImageDrawable(null);
        if (this.j.startsWith("local://")) {
            try {
                String strReplace = this.j.replace("local://", "");
                if (TextUtils.equals(ae(), ResIdentify.RES_TYPE_RAW)) {
                    ((RoundImageView) this.up).setImageResource(r.j(this.xt, strReplace));
                    return;
                } else {
                    ((RoundImageView) this.up).setImageResource(r.xt(this.xt, strReplace));
                    return;
                }
            } catch (Throwable unused) {
                return;
            }
        }
        if (!this.j.startsWith("@")) {
            ya();
            return;
        }
        try {
            ((RoundImageView) this.up).setImageResource(Integer.parseInt(this.j.substring(1)));
        } catch (Exception e) {
            vl.j(e);
        }
    }

    private void ya() {
        if (this.px > 0.0f) {
            ae aeVar = this.ik;
            if (aeVar != null) {
                aeVar.j();
            }
            com.bytedance.adsdk.ugeno.r.j().xt().j(this.g, this.j, new j.InterfaceC0198j() { // from class: com.bytedance.adsdk.ugeno.widget.image.xt.1
                @Override // com.bytedance.adsdk.ugeno.j.InterfaceC0198j
                public void j(Bitmap bitmap) {
                    if (bitmap == null) {
                        if (((cw) xt.this).ik != null) {
                            ae aeVar2 = ((cw) xt.this).ik;
                            xt xtVar = xt.this;
                            aeVar2.xt(xtVar, xtVar.j);
                            return;
                        }
                        return;
                    }
                    if (((cw) xt.this).ik != null) {
                        ae aeVar3 = ((cw) xt.this).ik;
                        xt xtVar2 = xt.this;
                        aeVar3.j(xtVar2, xtVar2.j);
                    }
                    final Bitmap bitmapJ = tl.j(((cw) xt.this).xt, bitmap, (int) xt.this.px);
                    if (bitmapJ != null) {
                        tl.j(new Runnable() { // from class: com.bytedance.adsdk.ugeno.widget.image.xt.1.1
                            @Override // java.lang.Runnable
                            public void run() {
                                ((RoundImageView) ((cw) xt.this).up).setImageBitmap(bitmapJ);
                            }
                        });
                    }
                    xt xtVar3 = xt.this;
                    if (xtVar3.oy || xtVar3.xw > 0.0f) {
                        Bitmap bitmapJ2 = tl.j(((cw) xt.this).xt, bitmap, xt.this.xw > 0.0f ? (int) xt.this.xw : 10);
                        if (bitmapJ2 != null) {
                            final BitmapDrawable bitmapDrawable = new BitmapDrawable(((cw) xt.this).xt.getResources(), bitmapJ2);
                            tl.j(new Runnable() { // from class: com.bytedance.adsdk.ugeno.widget.image.xt.1.2
                                @Override // java.lang.Runnable
                                public void run() {
                                    ((RoundImageView) ((cw) xt.this).up).setBackground(bitmapDrawable);
                                }
                            });
                        }
                    }
                }
            });
            return;
        }
        ae aeVar2 = this.ik;
        if (aeVar2 != null) {
            aeVar2.j();
        }
        com.bytedance.adsdk.ugeno.j jVarXt = com.bytedance.adsdk.ugeno.r.j().xt();
        ws wsVar = this.g;
        String str = this.j;
        T t = this.up;
        jVarXt.j(wsVar, str, (ImageView) t, ((RoundImageView) t).getWidth(), ((RoundImageView) this.up).getHeight(), new j.InterfaceC0198j() { // from class: com.bytedance.adsdk.ugeno.widget.image.xt.2
            @Override // com.bytedance.adsdk.ugeno.j.InterfaceC0198j
            public void j(Bitmap bitmap) {
                if (bitmap == null) {
                    if (((cw) xt.this).ik != null) {
                        ae aeVar3 = ((cw) xt.this).ik;
                        xt xtVar = xt.this;
                        aeVar3.xt(xtVar, xtVar.j);
                        return;
                    }
                    return;
                }
                if (((cw) xt.this).ik != null) {
                    ae aeVar4 = ((cw) xt.this).ik;
                    xt xtVar2 = xt.this;
                    aeVar4.j(xtVar2, xtVar2.j);
                }
            }
        });
        if (this.oy || this.xw > 0.0f) {
            com.bytedance.adsdk.ugeno.r.j().xt().j(this.g, this.j, new j.InterfaceC0198j() { // from class: com.bytedance.adsdk.ugeno.widget.image.xt.3
                @Override // com.bytedance.adsdk.ugeno.j.InterfaceC0198j
                public void j(Bitmap bitmap) {
                    if (bitmap == null) {
                        return;
                    }
                    final Bitmap bitmapJ = tl.j(((cw) xt.this).xt, bitmap, xt.this.xw > 0.0f ? (int) xt.this.xw : 10);
                    tl.j(new Runnable() { // from class: com.bytedance.adsdk.ugeno.widget.image.xt.3.1
                        @Override // java.lang.Runnable
                        public void run() {
                            if (bitmapJ != null) {
                                ((RoundImageView) ((cw) xt.this).up).setBackground(new BitmapDrawable(((cw) xt.this).xt.getResources(), bitmapJ));
                            }
                        }
                    });
                }
            });
        }
    }

    private ImageView.ScaleType qv(String str) {
        ImageView.ScaleType scaleType;
        scaleType = ImageView.ScaleType.FIT_XY;
        str.hashCode();
        switch (str) {
            case "center":
                return ImageView.ScaleType.CENTER;
            case "fitEnd":
                return ImageView.ScaleType.FIT_END;
            case "fitStart":
                return ImageView.ScaleType.FIT_START;
            case "centerInside":
                return ImageView.ScaleType.CENTER_INSIDE;
            case "fit":
            case "fitCenter":
                return ImageView.ScaleType.FIT_CENTER;
            case "crop":
            case "centerCrop":
                return ImageView.ScaleType.CENTER_CROP;
            case "fill":
            case "fitXY":
                return ImageView.ScaleType.FIT_XY;
            default:
                return scaleType;
        }
    }

    protected String ae() {
        return this.yl;
    }

    @Override // com.bytedance.adsdk.ugeno.xt.cw, com.bytedance.adsdk.ugeno.cw
    public void m() {
        super.m();
        Drawable drawable = ((RoundImageView) this.up).getDrawable();
        if (Build.VERSION.SDK_INT < 28 || !(drawable instanceof AnimatedImageDrawable)) {
            return;
        }
        ((AnimatedImageDrawable) drawable).stop();
    }

    @Override // com.bytedance.adsdk.ugeno.xt.cw
    /* JADX INFO: renamed from: tl, reason: merged with bridge method [inline-methods] */
    public RoundImageView j() {
        RoundImageView roundImageView = new RoundImageView(this.xt);
        roundImageView.j(this);
        return roundImageView;
    }

    @Override // com.bytedance.adsdk.ugeno.xt.cw, com.bytedance.adsdk.ugeno.cw
    public void up() {
        super.up();
        ((RoundImageView) this.up).post(new Runnable() { // from class: com.bytedance.adsdk.ugeno.widget.image.xt.4
            @Override // java.lang.Runnable
            public void run() {
                Drawable drawable = ((RoundImageView) ((cw) xt.this).up).getDrawable();
                if (Build.VERSION.SDK_INT < 28 || !(drawable instanceof AnimatedImageDrawable)) {
                    return;
                }
                ((AnimatedImageDrawable) drawable).start();
            }
        });
    }

    public void vl(String str) {
        this.j = str;
    }

    @Override // com.bytedance.adsdk.ugeno.xt.cw
    public void xt() {
        super.xt();
        qb();
        ((RoundImageView) this.up).setScaleType(this.ll);
        ((RoundImageView) this.up).setBorderColor(this.xq);
        ((RoundImageView) this.up).setCornerRadius(this.ol);
        ((RoundImageView) this.up).setBorderWidth(this.sm);
        int i = this.qe;
        if (i != -1) {
            ((RoundImageView) this.up).setColorFilter(i);
        }
    }

    @Override // com.bytedance.adsdk.ugeno.xt.cw
    public void j(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
        }
        super.j(str, str2);
        str.hashCode();
        switch (str) {
            case "scaleMode":
            case "scaleType":
                this.ll = qv(str2);
                break;
            case "imageBlur":
                this.px = com.bytedance.adsdk.ugeno.m.cw.j(str2, -1.0f);
                break;
            case "isBgGaussianBlur":
                this.oy = com.bytedance.adsdk.ugeno.m.cw.j(str2, false);
                break;
            case "src":
                this.j = str2;
                break;
            case "tintColor":
                this.qe = com.bytedance.adsdk.ugeno.m.j.j(str2);
                break;
            case "imageBgBlur":
                this.xw = com.bytedance.adsdk.ugeno.m.cw.j(str2, -1.0f);
                break;
        }
    }

    public void xt(Drawable drawable) {
        ((RoundImageView) this.up).setImageDrawable(drawable);
    }
}
