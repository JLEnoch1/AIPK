package com.bytedance.sdk.component.adexpress.widget;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Typeface;
import android.text.TextUtils;
import com.bytedance.adsdk.lottie.LottieAnimationView;
import com.bytedance.adsdk.lottie.cw;
import com.bytedance.adsdk.lottie.g;
import com.bytedance.adsdk.lottie.kt;
import com.bytedance.adsdk.lottie.r;
import com.bytedance.sdk.component.m.av;
import com.bytedance.sdk.component.m.qv;
import com.bytedance.sdk.component.m.tl;
import com.bytedance.sdk.openadsdk.ats.ATSMethod;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.qq.e.ads.nativ.NativeUnifiedADAppInfoImpl;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class DynamicLottieView extends LottieAnimationView {
    private int ae;
    private boolean cw;
    private Map<String, Bitmap> j;
    private int m;
    private boolean r;
    private Map<String, String> tl;
    private int up;
    private String xt;

    public DynamicLottieView(Context context) {
        super(context);
        this.j = new HashMap();
    }

    private void oq() {
        setAnimationFromUrl("https://sf3-fe-tos.pglstatp-toutiao.com/obj/ad-pattern/static/lotties/" + this.xt + ".json");
        setImageAssetDelegate(new r() { // from class: com.bytedance.sdk.component.adexpress.widget.DynamicLottieView.1
            @Override // com.bytedance.adsdk.lottie.r
            public Bitmap j(final g gVar) {
                final String strVl;
                strVl = gVar.vl();
                strVl.hashCode();
                switch (strVl) {
                    case "{appIcon}":
                        if (DynamicLottieView.this.tl != null) {
                            strVl = (String) DynamicLottieView.this.tl.get(RemoteMessageConst.Notification.ICON);
                            break;
                        }
                        break;
                    case "{adImage}":
                    case "{slot}":
                        if (DynamicLottieView.this.tl != null) {
                            strVl = (String) DynamicLottieView.this.tl.get("imageUrl");
                            break;
                        }
                        break;
                }
                Bitmap bitmap = (Bitmap) DynamicLottieView.this.j.get(strVl);
                if (bitmap != null) {
                    return bitmap;
                }
                com.bytedance.sdk.component.adexpress.j.j.j.j().up().j(strVl).cw(2).j(new tl() { // from class: com.bytedance.sdk.component.adexpress.widget.DynamicLottieView.1.2
                    @Override // com.bytedance.sdk.component.m.tl
                    @ATSMethod(1)
                    public Bitmap j(Bitmap bitmap2) {
                        Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmap2, gVar.j(), gVar.xt(), false);
                        DynamicLottieView.this.j.put(strVl, bitmapCreateScaledBitmap);
                        return bitmapCreateScaledBitmap;
                    }
                }).j(new av<Bitmap>() { // from class: com.bytedance.sdk.component.adexpress.widget.DynamicLottieView.1.1
                    @Override // com.bytedance.sdk.component.m.av
                    @ATSMethod(2)
                    public void j(int i, String str, Throwable th) {
                    }

                    @Override // com.bytedance.sdk.component.m.av
                    @ATSMethod(1)
                    public void j(qv<Bitmap> qvVar) {
                        Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(qvVar.cw(), gVar.j(), gVar.xt(), false);
                        DynamicLottieView.this.j.put(strVl, bitmapCreateScaledBitmap);
                        DynamicLottieView.this.j(gVar.qv(), bitmapCreateScaledBitmap);
                    }
                });
                return (Bitmap) DynamicLottieView.this.j.get(strVl);
            }
        });
        if (this.tl != null) {
            kt ktVar = new kt(this);
            String str = this.tl.get(NativeUnifiedADAppInfoImpl.Keys.APP_NAME);
            String str2 = this.tl.get("description");
            String str3 = this.tl.get("title");
            if (this.up > 0 && str.length() > this.up) {
                str = str.substring(0, this.up - 1) + "...";
            } else if (this.up <= 0) {
                str = "";
            }
            if (this.m > 0 && str3.length() > this.m) {
                str3 = str3.substring(0, this.m - 1) + "...";
            } else if (this.up <= 0) {
                str3 = "";
            }
            if (this.ae > 0 && str2.length() > this.ae) {
                str2 = str2.substring(0, this.ae - 1) + "...";
            } else if (this.up <= 0) {
                str2 = "";
            }
            ktVar.xt("{appName}", str);
            ktVar.xt("{adTitle}", str3);
            ktVar.xt("{adDesc}", str2);
            setTextDelegate(ktVar);
            setFontAssetDelegate(new cw() { // from class: com.bytedance.sdk.component.adexpress.widget.DynamicLottieView.2
                @Override // com.bytedance.adsdk.lottie.cw
                public Typeface j(String str4) {
                    return Typeface.MONOSPACE;
                }

                @Override // com.bytedance.adsdk.lottie.cw
                public String xt(String str4) {
                    return null;
                }
            });
        }
        j();
    }

    private void qv() {
        setAnimationFromUrl(this.xt);
        setImageAssetDelegate(new r() { // from class: com.bytedance.sdk.component.adexpress.widget.DynamicLottieView.3
            @Override // com.bytedance.adsdk.lottie.r
            public Bitmap j(final g gVar) {
                if (gVar == null) {
                    return null;
                }
                final String strJy = gVar.jy();
                String strVl = gVar.vl();
                if (TextUtils.isEmpty(strJy) || !TextUtils.isEmpty(strVl)) {
                    if (!TextUtils.isEmpty(strVl) && TextUtils.isEmpty(strJy)) {
                        strJy = strVl;
                    } else if (TextUtils.isEmpty(strVl) || TextUtils.isEmpty(strJy)) {
                        strJy = "";
                    } else {
                        strJy = strJy + strVl;
                    }
                }
                if (TextUtils.isEmpty(strJy)) {
                    return null;
                }
                Bitmap bitmap = DynamicLottieView.this.j == null ? null : (Bitmap) DynamicLottieView.this.j.get(strJy);
                if (bitmap != null) {
                    return bitmap;
                }
                com.bytedance.sdk.component.adexpress.j.j.j.j().up().j(strJy).j(new tl() { // from class: com.bytedance.sdk.component.adexpress.widget.DynamicLottieView.3.2
                    @Override // com.bytedance.sdk.component.m.tl
                    @ATSMethod(1)
                    public Bitmap j(Bitmap bitmap2) {
                        Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmap2, gVar.j(), gVar.xt(), false);
                        if (DynamicLottieView.this.j != null) {
                            DynamicLottieView.this.j.put(strJy, bitmapCreateScaledBitmap);
                        }
                        return bitmapCreateScaledBitmap;
                    }
                }).j(new av<Bitmap>() { // from class: com.bytedance.sdk.component.adexpress.widget.DynamicLottieView.3.1
                    @Override // com.bytedance.sdk.component.m.av
                    @ATSMethod(2)
                    public void j(int i, String str, Throwable th) {
                    }

                    @Override // com.bytedance.sdk.component.m.av
                    @ATSMethod(1)
                    public void j(qv<Bitmap> qvVar) {
                        Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(qvVar.cw(), gVar.j(), gVar.xt(), false);
                        if (DynamicLottieView.this.j != null) {
                            DynamicLottieView.this.j.put(strJy, bitmapCreateScaledBitmap);
                        }
                        DynamicLottieView.this.j(gVar.qv(), bitmapCreateScaledBitmap);
                    }
                });
                if (DynamicLottieView.this.j == null) {
                    return null;
                }
                return (Bitmap) DynamicLottieView.this.j.get(strJy);
            }
        });
        j();
    }

    public void g() {
        if (TextUtils.isEmpty(this.xt)) {
            return;
        }
        setProgress(0.0f);
        j(this.cw);
        if (this.r) {
            qv();
        } else {
            oq();
        }
    }

    @Override // com.bytedance.adsdk.lottie.LottieAnimationView, android.widget.ImageView, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        g();
    }

    @Override // com.bytedance.adsdk.lottie.LottieAnimationView, android.widget.ImageView, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        m();
    }

    public void setAnimationsLoop(boolean z) {
        this.cw = z;
    }

    public void setData(Map<String, String> map) {
        this.tl = map;
    }

    public void setImageLottieTosPath(String str) {
        this.xt = str;
    }

    public void setLottieAdDescMaxLength(int i) {
        this.ae = i;
    }

    public void setLottieAdTitleMaxLength(int i) {
        this.m = i;
    }

    public void setLottieAppNameMaxLength(int i) {
        this.up = i;
    }

    public void setOnlyLoadNetImage(boolean z) {
        this.r = z;
    }
}
