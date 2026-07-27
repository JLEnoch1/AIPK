package com.bytedance.sdk.component.adexpress.dynamic.animation.j;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.view.View;
import android.view.animation.BounceInterpolator;
import android.view.animation.LinearInterpolator;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class up extends r {
    public up(View view, com.bytedance.sdk.component.adexpress.dynamic.cw.j jVar) {
        super(view, jVar);
    }

    private void cw(List<ObjectAnimator> list) {
        ObjectAnimator duration = ObjectAnimator.ofFloat(this.cw, "translationY", 0.0f, -com.bytedance.sdk.component.adexpress.r.tl.j(com.bytedance.sdk.component.adexpress.r.getContext(), this.xt.kt())).setDuration((int) (this.xt.oq() * 1000.0d));
        duration.setInterpolator(new BounceInterpolator());
        duration.addListener(new Animator.AnimatorListener() { // from class: com.bytedance.sdk.component.adexpress.dynamic.animation.j.up.2
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                up.this.cw.setTranslationY(0.0f);
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
            }
        });
        list.add(j(duration));
    }

    private void r(List<ObjectAnimator> list) {
        ObjectAnimator duration = ObjectAnimator.ofFloat(this.cw, "translationY", 0.0f, -com.bytedance.sdk.component.adexpress.r.tl.j(com.bytedance.sdk.component.adexpress.r.getContext(), this.xt.kt())).setDuration((int) (this.xt.oq() * 1000.0d));
        duration.setInterpolator(new BounceInterpolator());
        list.add(j(duration));
    }

    private void xt(List<ObjectAnimator> list) {
        ObjectAnimator duration = ObjectAnimator.ofFloat(this.cw, "translationY", 0.0f, -com.bytedance.sdk.component.adexpress.r.tl.j(com.bytedance.sdk.component.adexpress.r.getContext(), this.xt.kt())).setDuration((int) (this.xt.oq() * 1000.0d));
        duration.setInterpolator(new BounceInterpolator());
        duration.addListener(new Animator.AnimatorListener() { // from class: com.bytedance.sdk.component.adexpress.dynamic.animation.j.up.1
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                up.this.cw.setTranslationY(0.0f);
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
            }
        });
        list.add(j(duration));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:17:0x003d  */
    @Override // com.bytedance.sdk.component.adexpress.dynamic.animation.j.r
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    List<ObjectAnimator> j() {
        byte b2;
        ArrayList arrayList = new ArrayList();
        String strTj = this.xt.tj();
        switch (strTj.hashCode()) {
            case 3029889:
                b2 = !strTj.equals("both") ? (byte) -1 : (byte) 0;
                break;
            case 3387192:
                if (strTj.equals("none")) {
                    b2 = 3;
                    break;
                }
                break;
            case 483313230:
                if (strTj.equals("forwards")) {
                    b2 = 1;
                    break;
                }
                break;
            case 1356771568:
                if (strTj.equals("backwards")) {
                    b2 = 2;
                    break;
                }
                break;
        }
        if (b2 == 0) {
            j(arrayList);
        } else if (b2 == 1) {
            r(arrayList);
        } else if (b2 != 2) {
            cw(arrayList);
        } else {
            xt(arrayList);
        }
        return arrayList;
    }

    private void j(List<ObjectAnimator> list) {
        ObjectAnimator duration = ObjectAnimator.ofFloat(this.cw, "translationY", 0.0f, -com.bytedance.sdk.component.adexpress.r.tl.j(com.bytedance.sdk.component.adexpress.r.getContext(), this.xt.kt())).setDuration(((int) (this.xt.oq() * 1000.0d)) / 2);
        duration.setInterpolator(new LinearInterpolator());
        duration.setRepeatMode(2);
        com.bytedance.sdk.component.adexpress.dynamic.cw.j jVar = this.xt;
        jVar.m(jVar.az() * 2);
        list.add(j(duration));
    }
}
