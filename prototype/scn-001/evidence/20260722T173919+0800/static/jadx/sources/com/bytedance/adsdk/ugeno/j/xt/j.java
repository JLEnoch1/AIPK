package com.bytedance.adsdk.ugeno.j.xt;

import android.animation.Keyframe;
import android.animation.PropertyValuesHolder;
import android.animation.TypeEvaluator;
import android.content.Context;
import com.bytedance.adsdk.ugeno.j.up;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes2.dex */
public abstract class j {
    protected com.bytedance.adsdk.ugeno.xt.cw ae;
    protected Map<Float, String> cw;
    protected Context j;
    protected up r;
    protected String xt;
    protected List<PropertyValuesHolder> m = new ArrayList();
    protected List<Keyframe> up = new ArrayList();

    public j(Context context, com.bytedance.adsdk.ugeno.xt.cw cwVar, String str, Map<Float, String> map) {
        this.j = context;
        this.xt = str;
        this.cw = map;
        this.r = up.j(this.xt);
        this.ae = cwVar;
    }

    public void cw() {
        Map<Float, String> map = this.cw;
        if (map == null || map.size() <= 0) {
            return;
        }
        Map<Float, String> map2 = this.cw;
        if (map2 instanceof TreeMap) {
            float fFloatValue = ((Float) ((TreeMap) map2).lastKey()).floatValue();
            if (fFloatValue != 100.0f) {
                j(100.0f, this.cw.get(Float.valueOf(fFloatValue)));
            }
        }
    }

    public String getType() {
        return this.r.cw();
    }

    public abstract void j(float f, String str);

    public boolean j() {
        Map<Float, String> map = this.cw;
        if (map == null || map.size() <= 0) {
            return false;
        }
        return this.cw.containsKey(Float.valueOf(0.0f));
    }

    public abstract TypeEvaluator m();

    public void r() {
        Map<Float, String> map = this.cw;
        if (map == null || map.size() <= 0) {
            return;
        }
        if (!j()) {
            xt();
        }
        for (Map.Entry<Float, String> entry : this.cw.entrySet()) {
            if (entry != null) {
                j(entry.getKey().floatValue() / 100.0f, entry.getValue());
            }
        }
        cw();
    }

    public List<PropertyValuesHolder> up() {
        String strXt = this.r.xt();
        r();
        PropertyValuesHolder propertyValuesHolderOfKeyframe = PropertyValuesHolder.ofKeyframe(strXt, (Keyframe[]) this.up.toArray(new Keyframe[0]));
        TypeEvaluator typeEvaluatorM = m();
        if (typeEvaluatorM != null) {
            propertyValuesHolderOfKeyframe.setEvaluator(typeEvaluatorM);
        }
        this.m.add(propertyValuesHolderOfKeyframe);
        return this.m;
    }

    public abstract void xt();
}
