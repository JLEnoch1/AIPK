package com.bytedance.sdk.component.adexpress.dynamic.animation.j;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.beizi.fusion.widget.ScrollClickView;
import com.bykv.vk.component.ttvideo.player.MediaFormat;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicBaseWidget;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class oq extends r {
    private float m;
    private j r;
    private float up;

    private class j {
        private View xt;

        public j(View view) {
            this.xt = view;
        }

        public void j(int i) {
            if (!"top".equals(oq.this.xt.j())) {
                ViewGroup.LayoutParams layoutParams = this.xt.getLayoutParams();
                layoutParams.height = i;
                this.xt.setLayoutParams(layoutParams);
                this.xt.requestLayout();
                return;
            }
            if (oq.this.cw instanceof ViewGroup) {
                for (int i2 = 0; i2 < ((ViewGroup) oq.this.cw).getChildCount(); i2++) {
                    ((ViewGroup) oq.this.cw).getChildAt(i2).setTranslationY(i - oq.this.up);
                }
            }
            oq oqVar = oq.this;
            oqVar.cw.setTranslationY(oqVar.up - i);
        }
    }

    public oq(View view, com.bytedance.sdk.component.adexpress.dynamic.cw.j jVar) {
        super(view, jVar);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.animation.j.r
    List<ObjectAnimator> j() {
        int i;
        String str;
        View view = this.cw;
        if ((view instanceof ImageView) && (view.getParent() instanceof DynamicBaseWidget)) {
            this.cw = (View) this.cw.getParent();
        }
        this.cw.setAlpha(0.0f);
        ObjectAnimator duration = ObjectAnimator.ofFloat(this.cw, "alpha", 0.0f, 1.0f).setDuration((int) (this.xt.oq() * 1000.0d));
        this.r = new j(this.cw);
        final int i2 = this.cw.getLayoutParams().height;
        this.up = i2;
        this.m = this.cw.getLayoutParams().width;
        if (ScrollClickView.DIR_LEFT.equals(this.xt.j()) || ScrollClickView.DIR_RIGHT.equals(this.xt.j())) {
            i = (int) this.m;
            str = MediaFormat.KEY_WIDTH;
        } else {
            str = MediaFormat.KEY_HEIGHT;
            i = i2;
        }
        ObjectAnimator duration2 = ObjectAnimator.ofInt(this.r, str, 0, i).setDuration((int) (this.xt.oq() * 1000.0d));
        ArrayList arrayList = new ArrayList();
        arrayList.add(j(duration));
        arrayList.add(j(duration2));
        ((ObjectAnimator) arrayList.get(0)).addListener(new Animator.AnimatorListener() { // from class: com.bytedance.sdk.component.adexpress.dynamic.animation.j.oq.1
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                oq.this.r.j(i2);
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator, boolean z) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator, boolean z) {
            }
        });
        return arrayList;
    }
}
