package com.bytedance.adsdk.ugeno.j.xt;

import android.animation.FloatEvaluator;
import android.animation.Keyframe;
import android.animation.TypeEvaluator;
import android.content.Context;
import com.bytedance.adsdk.ugeno.j.up;
import com.bytedance.adsdk.ugeno.m.tl;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes2.dex */
public class xt extends j {

    /* JADX INFO: renamed from: com.bytedance.adsdk.ugeno.j.xt.xt$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] j;

        static {
            int[] iArr = new int[up.values().length];
            j = iArr;
            try {
                iArr[up.TRANSLATE_X.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                j[up.TRANSLATE_Y.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                j[up.SCALE_X.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                j[up.SCALE_Y.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                j[up.ROTATE_X.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                j[up.ROTATE_Y.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                j[up.ROTATE_Z.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                j[up.ALPHA.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                j[up.BORDER_RADIUS.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
        }
    }

    public xt(Context context, com.bytedance.adsdk.ugeno.xt.cw cwVar, String str, TreeMap<Float, String> treeMap) {
        super(context, cwVar, str, treeMap);
    }

    @Override // com.bytedance.adsdk.ugeno.j.xt.j
    public void j(float f, String str) {
        this.up.add(Keyframe.ofFloat(f, (this.xt.startsWith(up.TRANSLATE.j()) || this.r == up.BORDER_RADIUS) ? tl.j(this.j, com.bytedance.adsdk.ugeno.m.cw.j(str, 0.0f)) : com.bytedance.adsdk.ugeno.m.cw.j(str, 0.0f)));
    }

    @Override // com.bytedance.adsdk.ugeno.j.xt.j
    public TypeEvaluator m() {
        return new FloatEvaluator();
    }

    @Override // com.bytedance.adsdk.ugeno.j.xt.j
    public void xt() {
        float fJy;
        switch (AnonymousClass1.j[this.r.ordinal()]) {
            case 1:
                fJy = this.ae.jy();
                break;
            case 2:
                fJy = this.ae.ws();
                break;
            case 3:
                fJy = this.ae.az();
                break;
            case 4:
                fJy = this.ae.av();
                break;
            case 5:
                fJy = this.ae.i();
                break;
            case 6:
                fJy = this.ae.w();
                break;
            case 7:
                fJy = this.ae.mi();
                break;
            case 8:
                fJy = this.ae.kt();
                break;
            case 9:
                fJy = this.ae.tj();
                break;
            default:
                fJy = 0.0f;
                break;
        }
        this.up.add(Keyframe.ofFloat(0.0f, fJy));
    }
}
