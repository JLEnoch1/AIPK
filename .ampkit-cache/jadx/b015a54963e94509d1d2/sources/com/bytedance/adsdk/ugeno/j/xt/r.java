package com.bytedance.adsdk.ugeno.j.xt;

import android.animation.FloatEvaluator;
import android.animation.Keyframe;
import android.animation.PropertyValuesHolder;
import android.animation.TypeEvaluator;
import android.content.Context;
import android.text.TextUtils;
import com.bytedance.adsdk.ugeno.j.up;
import com.bytedance.adsdk.ugeno.m.tl;
import com.bytedance.sdk.component.utils.vl;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;

/* JADX INFO: loaded from: classes2.dex */
public class r extends j {
    private List<Keyframe> tl;

    /* JADX INFO: renamed from: com.bytedance.adsdk.ugeno.j.xt.r$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] j;

        static {
            int[] iArr = new int[up.values().length];
            j = iArr;
            try {
                iArr[up.TRANSLATE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                j[up.SCALE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public r(Context context, com.bytedance.adsdk.ugeno.xt.cw cwVar, String str, Map<Float, String> map) {
        super(context, cwVar, str, map);
        this.tl = new ArrayList();
    }

    @Override // com.bytedance.adsdk.ugeno.j.xt.j
    public void j(float f, String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            JSONArray jSONArray = new JSONArray(str);
            if (jSONArray.length() != 2) {
                return;
            }
            float fOptDouble = (float) jSONArray.optDouble(0);
            float fOptDouble2 = (float) jSONArray.optDouble(1);
            if (this.r == up.TRANSLATE) {
                fOptDouble = tl.j(this.j, fOptDouble);
                fOptDouble2 = tl.j(this.j, fOptDouble2);
            }
            this.up.add(Keyframe.ofFloat(f, fOptDouble));
            this.tl.add(Keyframe.ofFloat(f, fOptDouble2));
        } catch (JSONException e) {
            vl.j(e);
        }
    }

    @Override // com.bytedance.adsdk.ugeno.j.xt.j
    public TypeEvaluator m() {
        return new FloatEvaluator();
    }

    @Override // com.bytedance.adsdk.ugeno.j.xt.j
    public List<PropertyValuesHolder> up() {
        String strXt = this.r.xt();
        r();
        PropertyValuesHolder propertyValuesHolderOfKeyframe = PropertyValuesHolder.ofKeyframe(strXt + "X", (Keyframe[]) this.up.toArray(new Keyframe[0]));
        this.m.add(propertyValuesHolderOfKeyframe);
        PropertyValuesHolder propertyValuesHolderOfKeyframe2 = PropertyValuesHolder.ofKeyframe(strXt + "Y", (Keyframe[]) this.tl.toArray(new Keyframe[0]));
        this.m.add(propertyValuesHolderOfKeyframe2);
        TypeEvaluator typeEvaluatorM = m();
        if (typeEvaluatorM != null) {
            propertyValuesHolderOfKeyframe.setEvaluator(typeEvaluatorM);
            propertyValuesHolderOfKeyframe2.setEvaluator(typeEvaluatorM);
        }
        return this.m;
    }

    @Override // com.bytedance.adsdk.ugeno.j.xt.j
    public void xt() {
        Keyframe keyframeOfFloat;
        Keyframe keyframeOfFloat2;
        int i = AnonymousClass1.j[this.r.ordinal()];
        if (i == 1) {
            keyframeOfFloat = Keyframe.ofFloat(0.0f, this.ae.jy());
            keyframeOfFloat2 = Keyframe.ofFloat(0.0f, this.ae.ws());
        } else if (i != 2) {
            keyframeOfFloat = null;
            keyframeOfFloat2 = null;
        } else {
            keyframeOfFloat = Keyframe.ofFloat(0.0f, this.ae.az());
            keyframeOfFloat2 = Keyframe.ofFloat(0.0f, this.ae.av());
        }
        if (keyframeOfFloat != null) {
            this.up.add(keyframeOfFloat);
        }
        if (keyframeOfFloat2 != null) {
            this.tl.add(keyframeOfFloat2);
        }
    }
}
