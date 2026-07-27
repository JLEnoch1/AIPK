package com.bytedance.sdk.component.adexpress.dynamic.animation.j;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicBaseWidgetImp;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
public abstract class r implements com.bytedance.sdk.component.adexpress.dynamic.dynamicview.up {
    public View cw;
    com.bytedance.sdk.component.adexpress.dynamic.cw.j xt;
    private Set<ScheduledFuture<?>> r = new HashSet();
    public List<ObjectAnimator> j = j();

    public class j implements Runnable {
        ObjectAnimator j;
        ScheduledFuture<?> xt;

        j(ObjectAnimator objectAnimator) {
            this.j = objectAnimator;
        }

        public void j(ScheduledFuture<?> scheduledFuture) {
            this.xt = scheduledFuture;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (com.bytedance.sdk.component.adexpress.j.j.j.j().cw() != null) {
                com.bytedance.sdk.component.adexpress.j.j.j.j().cw().xt().post(new Runnable() { // from class: com.bytedance.sdk.component.adexpress.dynamic.animation.j.r.j.1
                    @Override // java.lang.Runnable
                    public void run() {
                        j.this.j.resume();
                    }
                });
                if (this.xt != null) {
                    r.this.r.remove(this.xt);
                }
            }
        }
    }

    public r(View view, com.bytedance.sdk.component.adexpress.dynamic.cw.j jVar) {
        this.cw = view;
        this.xt = jVar;
    }

    public void cw() {
        List<ObjectAnimator> list = this.j;
        if (list == null) {
            return;
        }
        for (final ObjectAnimator objectAnimator : list) {
            objectAnimator.start();
            if (this.xt.i() > 0.0d) {
                objectAnimator.addListener(new Animator.AnimatorListener() { // from class: com.bytedance.sdk.component.adexpress.dynamic.animation.j.r.1
                    @Override // android.animation.Animator.AnimatorListener
                    public void onAnimationCancel(Animator animator) {
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public void onAnimationEnd(Animator animator) {
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public void onAnimationRepeat(Animator animator) {
                        objectAnimator.pause();
                        j jVar = r.this.new j(objectAnimator);
                        ScheduledFuture<?> scheduledFutureJ = com.bytedance.sdk.component.adexpress.r.up.j(jVar, (long) (r.this.xt.i() * 1000.0d), TimeUnit.MILLISECONDS);
                        jVar.j(scheduledFutureJ);
                        r.this.r.add(scheduledFutureJ);
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public void onAnimationStart(Animator animator) {
                    }
                });
            }
        }
    }

    abstract List<ObjectAnimator> j();

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.up
    public void xt() {
        List<ObjectAnimator> list = this.j;
        if (list == null) {
            return;
        }
        for (ObjectAnimator objectAnimator : list) {
            objectAnimator.cancel();
            objectAnimator.removeAllUpdateListeners();
        }
        Iterator<ScheduledFuture<?>> it = this.r.iterator();
        while (it.hasNext()) {
            it.next().cancel(true);
        }
    }

    ObjectAnimator j(final ObjectAnimator objectAnimator) {
        objectAnimator.setStartDelay((long) (this.xt.ws() * 1000.0d));
        if (this.xt.az() > 0) {
            objectAnimator.setRepeatCount(this.xt.az() - 1);
        } else {
            objectAnimator.setRepeatCount(-1);
        }
        if (!"normal".equals(this.xt.av())) {
            if ("alternate".equals(this.xt.av()) || "alternate-reverse".equals(this.xt.av())) {
                objectAnimator.setRepeatMode(2);
            } else {
                objectAnimator.setRepeatMode(1);
            }
        }
        if ("ease-in-out".equals(this.xt.jy())) {
            objectAnimator.setInterpolator(new AccelerateDecelerateInterpolator());
        } else if ("ease-in".equals(this.xt.av())) {
            objectAnimator.setInterpolator(new AccelerateInterpolator());
        } else if ("ease-out".equals(this.xt.av())) {
            objectAnimator.setInterpolator(new DecelerateInterpolator());
        } else {
            objectAnimator.setInterpolator(new LinearInterpolator());
        }
        objectAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.bytedance.sdk.component.adexpress.dynamic.animation.j.r.2
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                if (valueAnimator.getCurrentPlayTime() > 0) {
                    r.this.cw.setVisibility(0);
                    if (r.this.cw.getParent() instanceof DynamicBaseWidgetImp) {
                        ((View) r.this.cw.getParent()).setVisibility(0);
                    }
                    objectAnimator.removeAllUpdateListeners();
                }
            }
        });
        return objectAnimator;
    }
}
