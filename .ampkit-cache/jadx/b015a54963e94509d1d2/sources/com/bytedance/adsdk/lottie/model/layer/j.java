package com.bytedance.adsdk.lottie.model.layer;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ImageDecoder;
import android.graphics.Matrix;
import android.graphics.drawable.AnimatedImageDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageView;
import com.bytedance.adsdk.lottie.LottieAnimationView;
import com.bytedance.adsdk.lottie.kt;
import com.bytedance.adsdk.lottie.up.xt;
import java.io.File;
import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
public class j extends ae {
    private float g;
    private final Handler jy;
    private ImageView oq;
    private Drawable qv;
    private float tl;
    private LottieAnimationView vl;
    private final Runnable ws;

    public j(com.bytedance.adsdk.lottie.tl tlVar, tl tlVar2, Context context) {
        super(tlVar, tlVar2);
        this.tl = -1.0f;
        this.g = -1.0f;
        this.jy = new Handler(Looper.getMainLooper());
        this.ws = new Runnable() { // from class: com.bytedance.adsdk.lottie.model.layer.j.5
            @Override // java.lang.Runnable
            public void run() {
                if (j.this.vl != null && j.this.vl.up()) {
                    j.this.vl.invalidate();
                }
                j.this.jy.postDelayed(j.this.ws, 40L);
            }
        };
        if (((ae) this).ae == null || tlVar == null) {
            return;
        }
        LottieAnimationView lottieAnimationViewXt = tlVar.xt();
        this.vl = lottieAnimationViewXt;
        if (lottieAnimationViewXt == null) {
            return;
        }
        float fJ = com.bytedance.adsdk.lottie.up.g.j();
        this.tl = (int) (((ae) this).ae.j() * fJ);
        this.g = (int) (((ae) this).ae.xt() * fJ);
        kt ktVarCh = tlVar.ch();
        String strJ = ktVarCh != null ? ktVarCh.j(((ae) this).ae.vl()) : null;
        if (TextUtils.isEmpty(strJ)) {
            return;
        }
        ImageView imageView = new ImageView(context);
        this.oq = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
        this.oq.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: com.bytedance.adsdk.lottie.model.layer.j.1
            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewAttachedToWindow(View view) {
                if (j.this.oq == view) {
                    j.this.av();
                }
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewDetachedFromWindow(View view) {
                if (j.this.oq == view) {
                    j.this.ws();
                    if (Build.VERSION.SDK_INT < 28 || !(j.this.qv instanceof AnimatedImageDrawable)) {
                        return;
                    }
                    ((AnimatedImageDrawable) j.this.qv).stop();
                }
            }
        });
        this.vl.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: com.bytedance.adsdk.lottie.model.layer.j.2
            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewAttachedToWindow(View view) {
                if (j.this.vl == view) {
                    if (j.this.xt()) {
                        j.this.vl.removeOnAttachStateChangeListener(this);
                    } else {
                        j.this.j(new Runnable() { // from class: com.bytedance.adsdk.lottie.model.layer.j.2.1
                            @Override // java.lang.Runnable
                            public void run() {
                                j.this.i();
                            }
                        });
                    }
                }
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewDetachedFromWindow(View view) {
                if (j.this.vl == view) {
                    j.this.j(new Runnable() { // from class: com.bytedance.adsdk.lottie.model.layer.j.2.2
                        @Override // java.lang.Runnable
                        public void run() {
                            ViewParent parent = j.this.oq.getParent();
                            if (parent instanceof ViewGroup) {
                                ((ViewGroup) parent).removeView(j.this.oq);
                            }
                        }
                    });
                }
            }
        });
        j(strJ, context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void av() {
        if (Build.VERSION.SDK_INT >= 28) {
            Drawable drawable = this.qv;
            if (!(drawable instanceof AnimatedImageDrawable) || ((AnimatedImageDrawable) drawable).isRunning()) {
                return;
            }
            ((AnimatedImageDrawable) this.qv).setRepeatCount(-1);
            ((AnimatedImageDrawable) this.qv).start();
            az();
        }
    }

    private void az() {
        ws();
        if (this.vl != null) {
            this.jy.postDelayed(this.ws, 40L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i() {
        if (this.qv != null) {
            ViewParent parent = this.oq.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(this.oq);
            }
            ViewParent parent2 = this.vl.getParent();
            if (parent2 instanceof ViewGroup) {
                this.oq.setTranslationX(2.1474836E9f);
                this.oq.setImageDrawable(this.qv);
                ((ViewGroup) parent2).addView(this.oq);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ws() {
        this.jy.removeCallbacksAndMessages(null);
    }

    @Override // com.bytedance.adsdk.lottie.model.layer.ae, com.bytedance.adsdk.lottie.model.layer.cw
    public void xt(Canvas canvas, Matrix matrix, int i) {
        if (this.tl <= 0.0f || this.oq == null) {
            return;
        }
        canvas.save();
        canvas.concat(matrix);
        j(i);
        float fTl = tl();
        j(this.oq, (int) this.tl, (int) this.g);
        this.oq.setAlpha(fTl);
        canvas.clipRect(0.0f, 0.0f, this.tl, this.g);
        this.oq.draw(canvas);
        canvas.restore();
    }

    private void j(String str, Context context) {
        File file = new File(com.bytedance.adsdk.lottie.up.xt.j(context), com.bytedance.sdk.component.utils.up.xt(str));
        if (file.exists()) {
            j(file);
        } else {
            com.bytedance.adsdk.lottie.up.xt.j(str, context, new xt.j<File>() { // from class: com.bytedance.adsdk.lottie.model.layer.j.3
                @Override // com.bytedance.adsdk.lottie.up.xt.j
                public void j(File file2) {
                    j.this.j(file2);
                }

                @Override // com.bytedance.adsdk.lottie.up.xt.j
                public void j(int i, String str2) {
                    com.bytedance.sdk.component.utils.vl.j("TMe", "--==--- webp: " + i + ", " + str2);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j(File file) {
        if (Build.VERSION.SDK_INT >= 28) {
            try {
                Drawable drawable = this.qv;
                if (drawable instanceof AnimatedImageDrawable) {
                    ((AnimatedImageDrawable) drawable).stop();
                }
                this.qv = ImageDecoder.decodeDrawable(ImageDecoder.createSource(file));
                this.jy.post(new Runnable() { // from class: com.bytedance.adsdk.lottie.model.layer.j.4
                    @Override // java.lang.Runnable
                    public void run() {
                        j.this.i();
                    }
                });
            } catch (IOException e) {
                com.bytedance.sdk.component.utils.vl.j(e);
            }
        }
    }

    private static void j(View view, int i, int i2) {
        view.layout(0, 0, i, i2);
        view.measure(View.MeasureSpec.makeMeasureSpec(i, 1073741824), View.MeasureSpec.makeMeasureSpec(i2, 1073741824));
        view.layout(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight());
    }
}
