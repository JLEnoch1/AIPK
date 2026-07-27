package com.bytedance.adsdk.lottie.model.layer;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.bytedance.adsdk.lottie.LottieAnimationView;
import com.bytedance.adsdk.lottie.g;
import com.bytedance.adsdk.lottie.tj;

/* JADX INFO: loaded from: classes2.dex */
public class up extends ae {
    private float g;
    private VideoFrame oq;
    private LottieAnimationView qv;
    private float tl;
    private g.j.C0192j vl;

    public up(com.bytedance.adsdk.lottie.tl tlVar, tl tlVar2, Context context, g.j.C0192j c0192j) {
        super(tlVar, tlVar2);
        this.tl = -1.0f;
        this.g = -1.0f;
        this.vl = c0192j;
        if (((ae) this).ae == null || tlVar == null) {
            return;
        }
        LottieAnimationView lottieAnimationViewXt = tlVar.xt();
        this.qv = lottieAnimationViewXt;
        if (lottieAnimationViewXt == null) {
            return;
        }
        float fJ = com.bytedance.adsdk.lottie.up.g.j();
        this.tl = (int) (((ae) this).ae.j() * fJ);
        this.g = (int) (((ae) this).ae.xt() * fJ);
        tj tjVarJ = tlVar.j();
        View viewJ = tjVarJ != null ? tjVarJ.j("videoview:", null) : null;
        if (viewJ instanceof TextureView) {
            this.oq = new VideoFrame(context, (TextureView) viewJ, c0192j);
        }
        this.qv.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: com.bytedance.adsdk.lottie.model.layer.up.1
            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewAttachedToWindow(View view) {
                if (up.this.qv == view) {
                    up.this.ws();
                }
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewDetachedFromWindow(View view) {
            }
        });
        ws();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ws() {
        VideoFrame videoFrame = this.oq;
        if (videoFrame != null) {
            ViewParent parent = videoFrame.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(this.oq);
            }
            ViewParent parent2 = this.qv.getParent();
            if (parent2 instanceof ViewGroup) {
                this.oq.setTranslationX(2.1474836E9f);
                ((ViewGroup) parent2).addView(this.oq);
            }
        }
    }

    private static void j(View view, int i, int i2) {
        view.layout(0, 0, i, i2);
        view.measure(View.MeasureSpec.makeMeasureSpec(i, 1073741824), View.MeasureSpec.makeMeasureSpec(i2, 1073741824));
        view.layout(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight());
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
        this.oq.draw(canvas);
        canvas.restore();
    }
}
