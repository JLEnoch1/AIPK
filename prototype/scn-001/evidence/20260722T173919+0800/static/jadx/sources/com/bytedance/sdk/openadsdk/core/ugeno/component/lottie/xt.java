package com.bytedance.sdk.openadsdk.core.ugeno.component.lottie;

import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.widget.ImageView;
import com.bytedance.adsdk.lottie.g;
import com.bytedance.adsdk.lottie.r;
import com.bytedance.adsdk.ugeno.j;
import com.bytedance.adsdk.ugeno.m.tl;
import com.bytedance.adsdk.ugeno.xt.cw;
import java.util.HashMap;
import org.android.agoo.common.AgooConstants;

/* JADX INFO: loaded from: classes3.dex */
public class xt extends cw<UgenLottieView> {
    private int d;
    private float fx;
    protected String j;
    protected HashMap<String, Bitmap> ll;
    protected ImageView.ScaleType oy;
    private boolean px;
    private String qe;
    private float tk;
    private boolean wi;

    @Deprecated
    private boolean xw;
    protected ImageView.ScaleType yl;

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.ugeno.component.lottie.xt$1, reason: invalid class name */
    class AnonymousClass1 implements r {
        AnonymousClass1() {
        }

        @Override // com.bytedance.adsdk.lottie.r
        public Bitmap j(final g gVar) {
            final String strJ;
            if (gVar == null) {
                return null;
            }
            String strJy = gVar.jy();
            String strVl = gVar.vl();
            if (!TextUtils.isEmpty(strJy) && TextUtils.isEmpty(strVl)) {
                strJ = com.bytedance.adsdk.ugeno.r.xt.j(strJy, ((cw) xt.this).r);
            } else if (!TextUtils.isEmpty(strVl) && TextUtils.isEmpty(strJy)) {
                strJ = com.bytedance.adsdk.ugeno.r.xt.j(strVl, ((cw) xt.this).r);
            } else if (TextUtils.isEmpty(strVl) || TextUtils.isEmpty(strJy)) {
                strJ = null;
            } else {
                strJ = com.bytedance.adsdk.ugeno.r.xt.j(strJy, ((cw) xt.this).r) + com.bytedance.adsdk.ugeno.r.xt.j(strVl, ((cw) xt.this).r);
            }
            if (TextUtils.isEmpty(strJ)) {
                return null;
            }
            Bitmap bitmap = xt.this.ll.get(strJ);
            if (bitmap != null) {
                return bitmap;
            }
            com.bytedance.adsdk.ugeno.r.j().xt().j(((cw) xt.this).g, strJ, new j.InterfaceC0198j() { // from class: com.bytedance.sdk.openadsdk.core.ugeno.component.lottie.xt.1.1
                @Override // com.bytedance.adsdk.ugeno.j.InterfaceC0198j
                public void j(Bitmap bitmap2) {
                    if (bitmap2 != null) {
                        final Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmap2, gVar.j(), gVar.xt(), false);
                        xt.this.ll.put(strJ, bitmapCreateScaledBitmap);
                        tl.j(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.ugeno.component.lottie.xt.1.1.1
                            @Override // java.lang.Runnable
                            public void run() {
                                ((UgenLottieView) ((cw) xt.this).up).j(gVar.qv(), bitmapCreateScaledBitmap);
                            }
                        });
                    }
                }
            });
            return xt.this.ll.get(strJ);
        }
    }

    public xt(Context context) {
        super(context);
        this.qe = "images";
        this.fx = 1.0f;
        this.oy = ImageView.ScaleType.FIT_CENTER;
        this.yl = ImageView.ScaleType.FIT_XY;
        this.ll = new HashMap<>();
    }

    private ImageView.ScaleType jy(String str) {
        ImageView.ScaleType scaleType;
        scaleType = ImageView.ScaleType.FIT_XY;
        str.hashCode();
        switch (str) {
            case "center":
            case "none":
                return ImageView.ScaleType.CENTER;
            case "fit":
                return ImageView.ScaleType.FIT_CENTER;
            case "crop":
                return ImageView.ScaleType.CENTER_CROP;
            case "fill":
                return ImageView.ScaleType.FIT_XY;
            default:
                return scaleType;
        }
    }

    private String qv(String str) {
        return (!TextUtils.isEmpty(str) && str.contains(AgooConstants.MESSAGE_LOCAL)) ? str.contains("shake_phone") ? "lottie_json/shake_phone.json" : str.contains("swipe_right") ? "lottie_json/swipe_right.json" : "" : "";
    }

    private ImageView.ScaleType vl(String str) {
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
            case "fitXY":
                return ImageView.ScaleType.FIT_XY;
            case "fitCenter":
                return ImageView.ScaleType.FIT_CENTER;
            case "centerCrop":
                return ImageView.ScaleType.CENTER_CROP;
            default:
                return scaleType;
        }
    }

    @Override // com.bytedance.adsdk.ugeno.xt.cw
    /* JADX INFO: renamed from: ae, reason: merged with bridge method [inline-methods] */
    public UgenLottieView j() {
        UgenLottieView ugenLottieView = new UgenLottieView(this.xt);
        ugenLottieView.j(this);
        return ugenLottieView;
    }

    protected void tl() {
        ((UgenLottieView) this.up).j();
    }

    @Override // com.bytedance.adsdk.ugeno.xt.cw
    public void xt() {
        super.xt();
        ((UgenLottieView) this.up).setProgress(this.tk);
        if (this.fx <= 0.0f) {
            this.fx = 1.0f;
        }
        ((UgenLottieView) this.up).setSpeed(this.fx);
        if (this.j.startsWith(AgooConstants.MESSAGE_LOCAL)) {
            ((UgenLottieView) this.up).setAnimation(qv(this.j));
            ((UgenLottieView) this.up).setImageAssetsFolder(this.qe);
        } else {
            ((UgenLottieView) this.up).setAnimationFromUrl(this.j);
        }
        ((UgenLottieView) this.up).setImageAssetDelegate(new AnonymousClass1());
        if (p()) {
            ((UgenLottieView) this.up).setScaleType(this.yl);
        } else {
            ((UgenLottieView) this.up).setScaleType(this.oy);
        }
        if (p()) {
            ((UgenLottieView) this.up).setRepeatCount(this.d);
        } else {
            ((UgenLottieView) this.up).j(this.xw);
        }
        tl();
    }

    @Override // com.bytedance.adsdk.ugeno.xt.cw
    public void j(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
        }
        super.j(str, str2);
        str.hashCode();
        switch (str) {
            case "scaleMode":
                this.yl = jy(str2);
                break;
            case "scaleType":
                this.oy = vl(str2);
                break;
            case "progress":
                this.tk = com.bytedance.adsdk.ugeno.m.cw.j(str2, 0.0f);
                break;
            case "imagePath":
                this.qe = str2;
                break;
            case "autoReverse":
                this.px = com.bytedance.adsdk.ugeno.m.cw.j(str2, false);
                break;
            case "src":
                this.j = str2;
                break;
            case "loop":
                if (p()) {
                    this.d = com.bytedance.adsdk.ugeno.m.cw.j(str2, 0);
                    break;
                } else {
                    this.xw = com.bytedance.adsdk.ugeno.m.cw.j(str2, false);
                    break;
                }
                break;
            case "speed":
                this.fx = com.bytedance.adsdk.ugeno.m.cw.j(str2, 1.0f);
                break;
            case "autoPlay":
                this.wi = com.bytedance.adsdk.ugeno.m.cw.j(str2, false);
                break;
            case "autoplay":
                this.wi = com.bytedance.adsdk.ugeno.m.cw.j(str2, true);
                break;
        }
    }
}
