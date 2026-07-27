package com.bytedance.adsdk.ugeno.j;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import com.bytedance.adsdk.ugeno.j.cw;
import com.bytedance.adsdk.ugeno.j.j.j;
import java.util.ArrayList;
import java.util.Map;
import java.util.TreeMap;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class j extends AnimatorListenerAdapter {
    private com.bytedance.adsdk.ugeno.j.j.j ae;
    private ValueAnimator cw;
    private xt g;
    private com.bytedance.adsdk.ugeno.xt.cw j;
    private int m = 1;
    private Context r;
    private String tl;
    private int up;
    private cw xt;

    public j(Context context, com.bytedance.adsdk.ugeno.xt.cw cwVar, cw cwVar2) {
        this.j = cwVar;
        this.xt = cwVar2;
        this.r = context;
    }

    public void cw() {
        ValueAnimator valueAnimator = this.cw;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
    }

    public void j() {
        ValueAnimator valueAnimator = this.cw;
        if (valueAnimator == null || this.up == -2 || this.m == 0) {
            return;
        }
        valueAnimator.start();
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        super.onAnimationEnd(animator);
        xt xtVar = this.g;
        if (xtVar != null) {
            xtVar.xt();
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        super.onAnimationStart(animator);
        xt xtVar = this.g;
        if (xtVar != null) {
            xtVar.j();
        }
    }

    public ValueAnimator r() {
        String key;
        com.bytedance.adsdk.ugeno.j.xt.j cwVar;
        cw cwVar2 = this.xt;
        if (cwVar2 == null || this.j == null) {
            return null;
        }
        Map<String, TreeMap<Float, String>> mapXt = cwVar2.xt();
        ArrayList arrayList = new ArrayList();
        if (mapXt != null && !mapXt.isEmpty()) {
            for (Map.Entry<String, TreeMap<Float, String>> entry : mapXt.entrySet()) {
                if (entry != null) {
                    key = entry.getKey();
                    String strCw = up.j(key).cw();
                    strCw.hashCode();
                    switch (strCw) {
                        case "int":
                            cwVar = new com.bytedance.adsdk.ugeno.j.xt.cw(this.r, this.j, key, entry.getValue());
                            break;
                        case "float":
                            cwVar = new com.bytedance.adsdk.ugeno.j.xt.xt(this.r, this.j, key, entry.getValue());
                            break;
                        case "point":
                            cwVar = new com.bytedance.adsdk.ugeno.j.xt.r(this.r, this.j, key, entry.getValue());
                            break;
                        default:
                            cwVar = null;
                            break;
                    }
                    if (cwVar != null) {
                        arrayList.addAll(cwVar.up());
                    }
                }
            }
        }
        JSONObject jSONObjectJ = this.xt.j();
        if (jSONObjectJ != null) {
            com.bytedance.adsdk.ugeno.j.j.j jVarJ = j.C0199j.j(this.j, jSONObjectJ);
            this.ae = jVarJ;
            if (jVarJ != null) {
                arrayList.addAll(jVarJ.cw());
            }
        }
        final View viewG = this.j.g();
        if (viewG == null) {
            return null;
        }
        final cw.j jVarAe = this.xt.ae();
        if (jVarAe != null) {
            viewG.post(new Runnable() { // from class: com.bytedance.adsdk.ugeno.j.j.1
                @Override // java.lang.Runnable
                public void run() {
                    int width = viewG.getWidth();
                    int height = viewG.getHeight();
                    viewG.setPivotX(r.j(jVarAe.j, width));
                    viewG.setPivotY(r.j(jVarAe.xt, height));
                }
            });
        }
        ObjectAnimator objectAnimatorOfPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(viewG, (PropertyValuesHolder[]) arrayList.toArray(new PropertyValuesHolder[0]));
        this.up = r.j(this.xt.r());
        objectAnimatorOfPropertyValuesHolder.setDuration(this.xt.cw());
        int i = this.up;
        if (i != -2) {
            objectAnimatorOfPropertyValuesHolder.setRepeatCount(i);
        }
        this.m = this.xt.oq();
        this.tl = this.xt.g();
        objectAnimatorOfPropertyValuesHolder.setStartDelay(this.xt.m());
        objectAnimatorOfPropertyValuesHolder.setRepeatMode(r.j(this.xt.up()));
        objectAnimatorOfPropertyValuesHolder.setInterpolator(r.xt(this.xt.tl()));
        objectAnimatorOfPropertyValuesHolder.addListener(this);
        this.cw = objectAnimatorOfPropertyValuesHolder;
        return objectAnimatorOfPropertyValuesHolder;
    }

    public String up() {
        return this.tl;
    }

    public void xt() {
        ValueAnimator valueAnimator = this.cw;
        if (valueAnimator != null) {
            valueAnimator.start();
        }
    }

    public void j(xt xtVar) {
        this.g = xtVar;
    }

    public void j(Canvas canvas) {
        com.bytedance.adsdk.ugeno.j.j.j jVar = this.ae;
        if (jVar != null) {
            jVar.j(canvas);
        }
    }

    public void j(int i, int i2) {
        com.bytedance.adsdk.ugeno.j.j.j jVar = this.ae;
        if (jVar != null) {
            jVar.j(i, i2);
        }
    }
}
