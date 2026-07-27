package com.bytedance.sdk.openadsdk.upie.video.lottie;

import android.animation.Animator;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.SurfaceHolder;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.bykv.vk.openvk.component.video.api.renderview.SSRenderTextureView;
import com.bykv.vk.openvk.component.video.api.renderview.xt;
import com.bytedance.adsdk.lottie.LottieAnimationView;
import com.bytedance.adsdk.lottie.g;
import com.bytedance.adsdk.lottie.kt;
import com.bytedance.adsdk.lottie.r;
import com.bytedance.adsdk.lottie.tj;
import com.bytedance.sdk.openadsdk.upie.xt;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class UpieVideoView extends FrameLayout implements com.bykv.vk.openvk.component.video.api.renderview.xt {
    private xt.j ae;
    private final Map<String, Bitmap> cw;
    private final com.bykv.vk.openvk.component.video.api.renderview.xt j;
    private final Runnable m;
    private final Map<String, Integer> r;
    private final Handler up;
    private final LottieAnimationView xt;

    public UpieVideoView(final Context context, final com.bytedance.sdk.openadsdk.upie.j jVar) {
        super(context);
        this.cw = new HashMap();
        this.r = new HashMap();
        this.up = new Handler(Looper.getMainLooper());
        this.m = new Runnable() { // from class: com.bytedance.sdk.openadsdk.upie.video.lottie.UpieVideoView.6
            @Override // java.lang.Runnable
            public void run() {
                if (UpieVideoView.this.xt != null && UpieVideoView.this.xt.up()) {
                    UpieVideoView.this.xt.invalidate();
                }
                UpieVideoView.this.up.postDelayed(UpieVideoView.this.m, 40L);
            }
        };
        SSRenderTextureView sSRenderTextureView = new SSRenderTextureView(context);
        this.j = sSRenderTextureView;
        addView(sSRenderTextureView.getView());
        sSRenderTextureView.getView().setTranslationX(2.1474836E9f);
        LottieAnimationView lottieAnimationView = new LottieAnimationView(context);
        this.xt = lottieAnimationView;
        lottieAnimationView.setImageAssetDelegate(new r() { // from class: com.bytedance.sdk.openadsdk.upie.video.lottie.UpieVideoView.1
            /* JADX WARN: Code restructure failed: missing block: B:15:0x0035, code lost:
            
                if (r1.startsWith("http") != false) goto L17;
             */
            @Override // com.bytedance.adsdk.lottie.r
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public Bitmap j(g gVar) {
                if (gVar != null) {
                    String strVl = gVar.vl();
                    if (!TextUtils.isEmpty(strVl)) {
                        if (strVl.startsWith("${") && strVl.endsWith("}")) {
                            com.bytedance.sdk.openadsdk.upie.j jVar2 = jVar;
                            if (jVar2 != null) {
                                strVl = com.bytedance.sdk.openadsdk.upie.j.j.j(strVl, jVar2.ae());
                                if (!TextUtils.isEmpty(strVl)) {
                                }
                            }
                            return null;
                        }
                        Bitmap bitmap = (Bitmap) UpieVideoView.this.cw.get(strVl);
                        if (bitmap != null) {
                            return bitmap;
                        }
                        UpieVideoView.this.j(context, strVl, gVar.j(), gVar.xt());
                    }
                }
                return null;
            }
        });
        lottieAnimationView.setTextDelegate(new kt(lottieAnimationView) { // from class: com.bytedance.sdk.openadsdk.upie.video.lottie.UpieVideoView.2
            @Override // com.bytedance.adsdk.lottie.kt
            public String j(String str) {
                com.bytedance.sdk.openadsdk.upie.j jVar2 = jVar;
                return com.bytedance.sdk.openadsdk.upie.j.j.j(str, jVar2 != null ? jVar2.ae() : null);
            }
        });
        lottieAnimationView.setViewDelegate(new tj() { // from class: com.bytedance.sdk.openadsdk.upie.video.lottie.UpieVideoView.3
            @Override // com.bytedance.adsdk.lottie.tj
            public View j(String str, Map<String, Object> map) {
                if ("videoview:".equals(str)) {
                    return UpieVideoView.this.j.getView();
                }
                return null;
            }
        });
        lottieAnimationView.setRepeatMode(1);
        lottieAnimationView.setRepeatCount(-1);
        lottieAnimationView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        lottieAnimationView.setClickable(false);
        lottieAnimationView.j(new Animator.AnimatorListener() { // from class: com.bytedance.sdk.openadsdk.upie.video.lottie.UpieVideoView.4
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
                if (UpieVideoView.this.xt != null) {
                    UpieVideoView.this.xt.xt(this);
                }
                UpieVideoView.this.r();
            }
        });
        lottieAnimationView.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: com.bytedance.sdk.openadsdk.upie.video.lottie.UpieVideoView.5
            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewAttachedToWindow(View view) {
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewDetachedFromWindow(View view) {
                if (UpieVideoView.this.xt == view) {
                    UpieVideoView.this.cw();
                }
            }
        });
        addView(lottieAnimationView, new FrameLayout.LayoutParams(-1, -2));
    }

    @Override // com.bykv.vk.openvk.component.video.api.renderview.xt
    public SurfaceHolder getHolder() {
        return null;
    }

    public LottieAnimationView getLottieAnimationView() {
        return this.xt;
    }

    @Override // com.bykv.vk.openvk.component.video.api.renderview.xt
    public View getView() {
        return this;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        LottieAnimationView lottieAnimationView = this.xt;
        if (lottieAnimationView != null) {
            lottieAnimationView.invalidate();
        }
    }

    @Override // android.view.View
    protected void onWindowVisibilityChanged(int i) {
        super.onWindowVisibilityChanged(i);
    }

    public void setWindowVisibilityChangedListener(xt.j jVar) {
        this.ae = jVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void cw() {
        this.up.removeCallbacksAndMessages(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void r() {
        cw();
        if (this.xt != null) {
            this.up.postDelayed(this.m, 40L);
        }
    }

    public void xt() {
        com.bytedance.sdk.openadsdk.upie.j.xt.j(new Runnable() { // from class: com.bytedance.sdk.openadsdk.upie.video.lottie.UpieVideoView.9
            @Override // java.lang.Runnable
            public void run() {
                UpieVideoView.this.cw();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j(Context context, final String str, final int i, final int i2) {
        Integer num = this.r.get(str);
        if (num == null || num.intValue() != 1) {
            this.r.put(str, 1);
            com.bytedance.sdk.openadsdk.upie.xt.j().j(context, str, new xt.j<Bitmap>() { // from class: com.bytedance.sdk.openadsdk.upie.video.lottie.UpieVideoView.7
                @Override // com.bytedance.sdk.openadsdk.upie.xt.j
                public void j(Bitmap bitmap) {
                    if (bitmap != null) {
                        if (bitmap.getWidth() != i || bitmap.getHeight() != i2) {
                            bitmap = Bitmap.createScaledBitmap(bitmap, i, i2, false);
                        }
                        UpieVideoView.this.cw.put(str, bitmap);
                    }
                }

                @Override // com.bytedance.sdk.openadsdk.upie.xt.j
                public void j(int i3, String str2) {
                    UpieVideoView.this.r.put(str, 2);
                }
            });
        }
    }

    @Override // com.bykv.vk.openvk.component.video.api.renderview.xt
    public void j(com.bykv.vk.openvk.component.video.api.renderview.j jVar) {
        com.bykv.vk.openvk.component.video.api.renderview.xt xtVar = this.j;
        if (xtVar != null) {
            xtVar.j(jVar);
        }
    }

    @Override // com.bykv.vk.openvk.component.video.api.renderview.xt
    public void j(int i, int i2) {
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        layoutParams.height = i2;
        layoutParams.width = i;
        setLayoutParams(layoutParams);
    }

    public void j() {
        com.bytedance.sdk.openadsdk.upie.j.xt.j(new Runnable() { // from class: com.bytedance.sdk.openadsdk.upie.video.lottie.UpieVideoView.8
            @Override // java.lang.Runnable
            public void run() {
                UpieVideoView.this.r();
            }
        });
    }
}
