package com.bytedance.sdk.openadsdk.upie.image.lottie;

import android.animation.Animator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.os.SystemClock;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.bykv.vk.openvk.component.video.api.cw.xt;
import com.bytedance.adsdk.lottie.LottieAnimationView;
import com.bytedance.adsdk.lottie.g;
import com.bytedance.adsdk.lottie.kt;
import com.bytedance.adsdk.lottie.r;
import com.bytedance.sdk.component.utils.vl;
import com.bytedance.sdk.openadsdk.upie.xt;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class UpieImageView extends FrameLayout {
    private final Map<String, Integer> ae;
    private volatile LottieAnimationView cw;
    private int g;
    private final Context j;
    private final Map<String, Bitmap> m;
    private j oq;
    private long qv;
    private String r;
    private int tl;
    private Bitmap up;
    private ImageView xt;

    public UpieImageView(Context context, com.bytedance.sdk.openadsdk.upie.j jVar, j jVar2) {
        super(context);
        this.m = new HashMap();
        this.ae = new HashMap();
        this.tl = 0;
        this.g = 0;
        this.j = context;
        this.oq = jVar2;
        j(jVar, jVar2);
    }

    static /* synthetic */ int cw(UpieImageView upieImageView) {
        int i = upieImageView.g;
        upieImageView.g = i + 1;
        return i;
    }

    static /* synthetic */ int tl(UpieImageView upieImageView) {
        int i = upieImageView.tl;
        upieImageView.tl = i + 1;
        return i;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.cw == null || this.r == null) {
            return;
        }
        this.cw.j();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.cw != null) {
            this.cw.m();
        }
    }

    public void setScaleType(ImageView.ScaleType scaleType) {
        if (scaleType != null) {
            if (this.cw != null) {
                this.cw.setScaleType(scaleType);
                return;
            }
            ImageView imageView = this.xt;
            if (imageView != null) {
                imageView.setScaleType(scaleType);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void xt(final String str) {
        if (TextUtils.isEmpty(str)) {
            new xt(60008, 10002, "广告主图url为空");
        } else {
            com.bytedance.sdk.openadsdk.upie.xt.j().xt(str, new xt.j<Bitmap>() { // from class: com.bytedance.sdk.openadsdk.upie.image.lottie.UpieImageView.4
                @Override // com.bytedance.sdk.openadsdk.upie.xt.j
                public void j(Bitmap bitmap) {
                    UpieImageView.this.up = bitmap;
                    final Bitmap bitmapJ = com.bytedance.sdk.component.adexpress.r.xt.j(UpieImageView.this.j, UpieImageView.this.up, 25);
                    com.bytedance.sdk.openadsdk.upie.j.xt.xt(new Runnable() { // from class: com.bytedance.sdk.openadsdk.upie.image.lottie.UpieImageView.4.1
                        @Override // java.lang.Runnable
                        public void run() {
                            if (UpieImageView.this.cw != null) {
                                UpieImageView.this.cw.invalidate();
                            }
                            UpieImageView.this.xt.setImageBitmap(UpieImageView.this.up);
                            UpieImageView.this.xt.setScaleType(ImageView.ScaleType.FIT_CENTER);
                            if (bitmapJ != null) {
                                UpieImageView.this.xt.setBackground(new BitmapDrawable(bitmapJ));
                            }
                        }
                    });
                }

                @Override // com.bytedance.sdk.openadsdk.upie.xt.j
                public void j(int i, String str2) {
                    UpieImageView.tl(UpieImageView.this);
                    if (UpieImageView.this.tl <= 3) {
                        UpieImageView.this.xt(str);
                    } else {
                        new com.bykv.vk.openvk.component.video.api.cw.xt(60008, 10003, "广告主图url加载失败");
                    }
                }
            });
        }
    }

    public synchronized void j(final com.bytedance.sdk.openadsdk.upie.j jVar, j jVar2) {
        if (jVar == null) {
            return;
        }
        if (this.cw != null) {
            return;
        }
        this.oq = jVar2;
        final String strCw = jVar.cw();
        String strJ = jVar.j();
        if (!TextUtils.isEmpty(strJ)) {
            this.cw = new LottieAnimationView(this.j);
            this.cw.setRepeatCount(-1);
            this.cw.setRepeatMode(1);
            this.cw.setClickable(false);
            this.cw.setImageAssetDelegate(new r() { // from class: com.bytedance.sdk.openadsdk.upie.image.lottie.UpieImageView.1
                @Override // com.bytedance.adsdk.lottie.r
                public Bitmap j(g gVar) {
                    if (gVar != null) {
                        String strVl = gVar.vl();
                        if (!TextUtils.isEmpty(strVl)) {
                            if (strVl.startsWith("${") && strVl.endsWith("}")) {
                                strVl = com.bytedance.sdk.openadsdk.upie.j.j.j(strVl, jVar.ae());
                                if (TextUtils.isEmpty(strVl)) {
                                    return null;
                                }
                                if (TextUtils.equals(strCw, strVl)) {
                                    Bitmap bitmap = UpieImageView.this.up;
                                    if (bitmap != null && (bitmap.getWidth() != gVar.j() || bitmap.getHeight() != gVar.xt())) {
                                        UpieImageView.this.up = Bitmap.createScaledBitmap(bitmap, gVar.j(), gVar.xt(), false);
                                    }
                                    return UpieImageView.this.up;
                                }
                            }
                            Bitmap bitmap2 = (Bitmap) UpieImageView.this.m.get(strVl);
                            if (bitmap2 != null) {
                                return bitmap2;
                            }
                            UpieImageView.this.j(strVl, gVar.j(), gVar.xt());
                        }
                    }
                    return null;
                }
            });
            this.cw.setTextDelegate(new kt(this.cw) { // from class: com.bytedance.sdk.openadsdk.upie.image.lottie.UpieImageView.2
                @Override // com.bytedance.adsdk.lottie.kt
                public String j(String str) {
                    return com.bytedance.sdk.openadsdk.upie.j.j.j(str, jVar.ae());
                }
            });
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.gravity = 17;
        ImageView imageView = new ImageView(this.j);
        this.xt = imageView;
        addView(imageView, layoutParams);
        if (this.cw != null) {
            addView(this.cw, layoutParams);
        }
        this.qv = SystemClock.elapsedRealtime();
        j(strJ);
        xt(strCw);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j(final String str) {
        if (TextUtils.isEmpty(str)) {
            j(10000, "lottieJsonUrl为空");
        } else {
            com.bytedance.sdk.openadsdk.upie.j.xt.cw(new Runnable() { // from class: com.bytedance.sdk.openadsdk.upie.image.lottie.UpieImageView.3
                @Override // java.lang.Runnable
                public void run() {
                    String strJ = com.bytedance.sdk.openadsdk.upie.xt.j().j(str);
                    if (TextUtils.isEmpty(strJ)) {
                        com.bytedance.sdk.openadsdk.upie.xt.j().j(str, new xt.j<String>() { // from class: com.bytedance.sdk.openadsdk.upie.image.lottie.UpieImageView.3.1
                            @Override // com.bytedance.sdk.openadsdk.upie.xt.j
                            public void j(String str2) {
                                vl.j("UpieImageView", "--==-- lottie jsonStr ok");
                                AnonymousClass3 anonymousClass3 = AnonymousClass3.this;
                                UpieImageView.this.j(str2, str);
                            }

                            @Override // com.bytedance.sdk.openadsdk.upie.xt.j
                            public void j(int i, String str2) {
                                vl.j("UpieImageView", "--==-- lottie jsonStr load fail: " + i + ", " + str2);
                                if (i == 10006) {
                                    UpieImageView.this.j(i, str2);
                                    return;
                                }
                                UpieImageView.cw(UpieImageView.this);
                                if (UpieImageView.this.g > 3) {
                                    UpieImageView.this.j(i, str2);
                                } else {
                                    AnonymousClass3 anonymousClass3 = AnonymousClass3.this;
                                    UpieImageView.this.j(str);
                                }
                            }
                        });
                    } else {
                        UpieImageView.this.j(strJ, str);
                    }
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j(final String str, final int i, final int i2) {
        Integer num = this.ae.get(str);
        if (num == null || num.intValue() != 1) {
            this.ae.put(str, 1);
            com.bytedance.sdk.openadsdk.upie.xt.j().j(this.j, str, new xt.j<Bitmap>() { // from class: com.bytedance.sdk.openadsdk.upie.image.lottie.UpieImageView.5
                @Override // com.bytedance.sdk.openadsdk.upie.xt.j
                public void j(Bitmap bitmap) {
                    if (bitmap != null) {
                        if (bitmap.getWidth() != i || bitmap.getHeight() != i2) {
                            bitmap = Bitmap.createScaledBitmap(bitmap, i, i2, false);
                        }
                        UpieImageView.this.m.put(str, bitmap);
                        com.bytedance.sdk.openadsdk.upie.j.xt.j(new Runnable() { // from class: com.bytedance.sdk.openadsdk.upie.image.lottie.UpieImageView.5.1
                            @Override // java.lang.Runnable
                            public void run() {
                                if (UpieImageView.this.cw != null) {
                                    UpieImageView.this.cw.invalidate();
                                }
                            }
                        });
                    }
                }

                @Override // com.bytedance.sdk.openadsdk.upie.xt.j
                public void j(int i3, String str2) {
                    UpieImageView.this.ae.put(str, 2);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j(int i, String str) {
        j jVar = this.oq;
        if (jVar != null) {
            jVar.j(i, str);
        }
        com.bytedance.sdk.openadsdk.upie.j.xt.j(new Runnable() { // from class: com.bytedance.sdk.openadsdk.upie.image.lottie.UpieImageView.6
            @Override // java.lang.Runnable
            public void run() {
                if (UpieImageView.this.cw != null) {
                    UpieImageView upieImageView = UpieImageView.this;
                    upieImageView.removeView(upieImageView.cw);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j(long j) {
        if (this.oq != null) {
            HashMap map = new HashMap();
            map.put("duration", Long.valueOf(j - this.qv));
            this.oq.j(map);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j(final String str, final String str2) {
        this.r = str;
        com.bytedance.sdk.openadsdk.upie.j.xt.j(new Runnable() { // from class: com.bytedance.sdk.openadsdk.upie.image.lottie.UpieImageView.7
            @Override // java.lang.Runnable
            public void run() {
                if (UpieImageView.this.cw != null) {
                    UpieImageView.this.cw.j(str, str2);
                    UpieImageView.this.cw.j(new Animator.AnimatorListener() { // from class: com.bytedance.sdk.openadsdk.upie.image.lottie.UpieImageView.7.1
                        @Override // android.animation.Animator.AnimatorListener
                        public void onAnimationCancel(Animator animator) {
                        }

                        @Override // android.animation.Animator.AnimatorListener
                        public void onAnimationEnd(Animator animator) {
                        }

                        @Override // android.animation.Animator.AnimatorListener
                        public void onAnimationRepeat(Animator animator) {
                        }

                        @Override // android.animation.Animator.AnimatorListener
                        public void onAnimationStart(Animator animator) {
                            UpieImageView.this.cw.xt(this);
                            UpieImageView.this.j(SystemClock.elapsedRealtime());
                        }
                    });
                    UpieImageView.this.cw.j();
                }
            }
        });
    }
}
