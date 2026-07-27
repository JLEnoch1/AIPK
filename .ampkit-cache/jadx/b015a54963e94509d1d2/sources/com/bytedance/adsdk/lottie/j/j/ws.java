package com.bytedance.adsdk.lottie.j.j;

import android.graphics.Path;
import android.graphics.PointF;
import com.bytedance.adsdk.lottie.j.xt.j;
import com.bytedance.adsdk.lottie.model.xt.mi;
import com.bytedance.adsdk.lottie.model.xt.oq;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class ws implements jy, qv, j.InterfaceC0194j {
    private final com.bytedance.adsdk.lottie.j.xt.j<?, Float> ae;
    private boolean az;
    private final com.bytedance.adsdk.lottie.tl cw;
    private final com.bytedance.adsdk.lottie.j.xt.j<?, Float> g;
    private final com.bytedance.adsdk.lottie.j.xt.j<?, Float> jy;
    private final boolean m;
    private final com.bytedance.adsdk.lottie.j.xt.j<?, Float> oq;
    private final com.bytedance.adsdk.lottie.j.xt.j<?, Float> qv;
    private final oq.j r;
    private final com.bytedance.adsdk.lottie.j.xt.j<?, PointF> tl;
    private final boolean up;
    private final com.bytedance.adsdk.lottie.j.xt.j<?, Float> vl;
    private final String xt;
    private final Path j = new Path();
    private final xt ws = new xt();

    /* JADX INFO: renamed from: com.bytedance.adsdk.lottie.j.j.ws$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] j;

        static {
            int[] iArr = new int[oq.j.values().length];
            j = iArr;
            try {
                iArr[oq.j.STAR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                j[oq.j.POLYGON.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public ws(com.bytedance.adsdk.lottie.tl tlVar, com.bytedance.adsdk.lottie.model.layer.cw cwVar, com.bytedance.adsdk.lottie.model.xt.oq oqVar) {
        this.cw = tlVar;
        this.xt = oqVar.j();
        oq.j type = oqVar.getType();
        this.r = type;
        this.up = oqVar.g();
        this.m = oqVar.oq();
        com.bytedance.adsdk.lottie.j.xt.j<Float, Float> jVarJ = oqVar.xt().j();
        this.ae = jVarJ;
        com.bytedance.adsdk.lottie.j.xt.j<PointF, PointF> jVarJ2 = oqVar.cw().j();
        this.tl = jVarJ2;
        com.bytedance.adsdk.lottie.j.xt.j<Float, Float> jVarJ3 = oqVar.r().j();
        this.g = jVarJ3;
        com.bytedance.adsdk.lottie.j.xt.j<Float, Float> jVarJ4 = oqVar.m().j();
        this.qv = jVarJ4;
        com.bytedance.adsdk.lottie.j.xt.j<Float, Float> jVarJ5 = oqVar.tl().j();
        this.jy = jVarJ5;
        oq.j jVar = oq.j.STAR;
        if (type == jVar) {
            this.oq = oqVar.up().j();
            this.vl = oqVar.ae().j();
        } else {
            this.oq = null;
            this.vl = null;
        }
        cwVar.j(jVarJ);
        cwVar.j(jVarJ2);
        cwVar.j(jVarJ3);
        cwVar.j(jVarJ4);
        cwVar.j(jVarJ5);
        if (type == jVar) {
            cwVar.j(this.oq);
            cwVar.j(this.vl);
        }
        jVarJ.j(this);
        jVarJ2.j(this);
        jVarJ3.j(this);
        jVarJ4.j(this);
        jVarJ5.j(this);
        if (type == jVar) {
            this.oq.j(this);
            this.vl.j(this);
        }
    }

    private void cw() {
        int i;
        float f;
        float f2;
        double d;
        float fSin;
        float f3;
        float f4;
        float f5;
        double d2;
        float f6;
        float f7;
        float f8;
        double d3;
        float fFloatValue = this.ae.ae().floatValue();
        double radians = Math.toRadians((this.g == null ? 0.0d : r2.ae().floatValue()) - 90.0d);
        double d4 = fFloatValue;
        float f9 = (float) (6.283185307179586d / d4);
        if (this.m) {
            f9 *= -1.0f;
        }
        float f10 = f9 / 2.0f;
        float f11 = fFloatValue - ((int) fFloatValue);
        int i2 = (f11 > 0.0f ? 1 : (f11 == 0.0f ? 0 : -1));
        if (i2 != 0) {
            radians += (double) ((1.0f - f11) * f10);
        }
        float fFloatValue2 = this.qv.ae().floatValue();
        float fFloatValue3 = this.oq.ae().floatValue();
        com.bytedance.adsdk.lottie.j.xt.j<?, Float> jVar = this.vl;
        float fFloatValue4 = jVar != null ? jVar.ae().floatValue() / 100.0f : 0.0f;
        com.bytedance.adsdk.lottie.j.xt.j<?, Float> jVar2 = this.jy;
        float fFloatValue5 = jVar2 != null ? jVar2.ae().floatValue() / 100.0f : 0.0f;
        if (i2 != 0) {
            f3 = ((fFloatValue2 - fFloatValue3) * f11) + fFloatValue3;
            i = i2;
            double d5 = f3;
            float fCos = (float) (d5 * Math.cos(radians));
            fSin = (float) (d5 * Math.sin(radians));
            this.j.moveTo(fCos, fSin);
            d = radians + ((double) ((f9 * f11) / 2.0f));
            f = fCos;
            f2 = f10;
        } else {
            i = i2;
            double d6 = fFloatValue2;
            float fCos2 = (float) (Math.cos(radians) * d6);
            float fSin2 = (float) (d6 * Math.sin(radians));
            this.j.moveTo(fCos2, fSin2);
            f = fCos2;
            f2 = f10;
            d = radians + ((double) f2);
            fSin = fSin2;
            f3 = 0.0f;
        }
        double dCeil = Math.ceil(d4) * 2.0d;
        int i3 = 0;
        float f12 = f2;
        float f13 = f;
        boolean z = false;
        while (true) {
            double d7 = i3;
            if (d7 >= dCeil) {
                PointF pointFAe = this.tl.ae();
                this.j.offset(pointFAe.x, pointFAe.y);
                this.j.close();
                return;
            }
            float f14 = z ? fFloatValue2 : fFloatValue3;
            if (f3 == 0.0f || d7 != dCeil - 2.0d) {
                f4 = f9;
                f5 = f12;
            } else {
                f4 = f9;
                f5 = (f9 * f11) / 2.0f;
            }
            if (f3 == 0.0f || d7 != dCeil - 1.0d) {
                d2 = d7;
                f6 = f3;
                f3 = f14;
            } else {
                d2 = d7;
                f6 = f3;
            }
            double d8 = f3;
            double d9 = dCeil;
            float fCos3 = (float) (d8 * Math.cos(d));
            float fSin3 = (float) (d8 * Math.sin(d));
            if (fFloatValue4 == 0.0f && fFloatValue5 == 0.0f) {
                this.j.lineTo(fCos3, fSin3);
                d3 = d;
                f7 = fFloatValue4;
                f8 = fFloatValue5;
            } else {
                f7 = fFloatValue4;
                double dAtan2 = (float) (Math.atan2(fSin, f13) - 1.5707963267948966d);
                float fCos4 = (float) Math.cos(dAtan2);
                float fSin4 = (float) Math.sin(dAtan2);
                f8 = fFloatValue5;
                d3 = d;
                double dAtan22 = (float) (Math.atan2(fSin3, fCos3) - 1.5707963267948966d);
                float fCos5 = (float) Math.cos(dAtan22);
                float fSin5 = (float) Math.sin(dAtan22);
                float f15 = z ? f7 : f8;
                float f16 = z ? f8 : f7;
                float f17 = (z ? fFloatValue3 : fFloatValue2) * f15 * 0.47829f;
                float f18 = fCos4 * f17;
                float f19 = f17 * fSin4;
                float f20 = (z ? fFloatValue2 : fFloatValue3) * f16 * 0.47829f;
                float f21 = fCos5 * f20;
                float f22 = f20 * fSin5;
                if (i != 0) {
                    if (i3 == 0) {
                        f18 *= f11;
                        f19 *= f11;
                    } else if (d2 == d9 - 1.0d) {
                        f21 *= f11;
                        f22 *= f11;
                    }
                }
                this.j.cubicTo(f13 - f18, fSin - f19, fCos3 + f21, fSin3 + f22, fCos3, fSin3);
            }
            d = d3 + ((double) f5);
            z = !z;
            i3++;
            f13 = fCos3;
            fSin = fSin3;
            fFloatValue5 = f8;
            fFloatValue4 = f7;
            f3 = f6;
            f9 = f4;
            dCeil = d9;
        }
    }

    private void up() {
        int i;
        double d;
        double d2;
        double d3;
        int iFloor = (int) Math.floor(this.ae.ae().floatValue());
        double radians = Math.toRadians((this.g == null ? 0.0d : r2.ae().floatValue()) - 90.0d);
        double d4 = iFloor;
        float fFloatValue = this.jy.ae().floatValue() / 100.0f;
        float fFloatValue2 = this.qv.ae().floatValue();
        double d5 = fFloatValue2;
        float fCos = (float) (Math.cos(radians) * d5);
        float fSin = (float) (Math.sin(radians) * d5);
        this.j.moveTo(fCos, fSin);
        double d6 = (float) (6.283185307179586d / d4);
        double d7 = radians + d6;
        double dCeil = Math.ceil(d4);
        int i2 = 0;
        while (i2 < dCeil) {
            float fCos2 = (float) (Math.cos(d7) * d5);
            double d8 = dCeil;
            float fSin2 = (float) (d5 * Math.sin(d7));
            if (fFloatValue != 0.0f) {
                d2 = d5;
                i = i2;
                d = d7;
                double dAtan2 = (float) (Math.atan2(fSin, fCos) - 1.5707963267948966d);
                float fCos3 = (float) Math.cos(dAtan2);
                float fSin3 = (float) Math.sin(dAtan2);
                d3 = d6;
                double dAtan22 = (float) (Math.atan2(fSin2, fCos2) - 1.5707963267948966d);
                float f = fFloatValue2 * fFloatValue * 0.25f;
                this.j.cubicTo(fCos - (fCos3 * f), fSin - (fSin3 * f), fCos2 + (((float) Math.cos(dAtan22)) * f), fSin2 + (f * ((float) Math.sin(dAtan22))), fCos2, fSin2);
            } else {
                i = i2;
                d = d7;
                d2 = d5;
                d3 = d6;
                this.j.lineTo(fCos2, fSin2);
            }
            d7 = d + d3;
            i2 = i + 1;
            fSin = fSin2;
            fCos = fCos2;
            dCeil = d8;
            d5 = d2;
            d6 = d3;
        }
        PointF pointFAe = this.tl.ae();
        this.j.offset(pointFAe.x, pointFAe.y);
        this.j.close();
    }

    private void xt() {
        this.az = false;
        this.cw.invalidateSelf();
    }

    @Override // com.bytedance.adsdk.lottie.j.xt.j.InterfaceC0194j
    public void j() {
        xt();
    }

    @Override // com.bytedance.adsdk.lottie.j.j.jy
    public Path r() {
        if (this.az) {
            return this.j;
        }
        this.j.reset();
        if (this.up) {
            this.az = true;
            return this.j;
        }
        int i = AnonymousClass1.j[this.r.ordinal()];
        if (i == 1) {
            cw();
        } else if (i == 2) {
            up();
        }
        this.j.close();
        this.ws.j(this.j);
        this.az = true;
        return this.j;
    }

    @Override // com.bytedance.adsdk.lottie.j.j.cw
    public void j(List<cw> list, List<cw> list2) {
        for (int i = 0; i < list.size(); i++) {
            cw cwVar = list.get(i);
            if (cwVar instanceof tj) {
                tj tjVar = (tj) cwVar;
                if (tjVar.getType() == mi.j.SIMULTANEOUSLY) {
                    this.ws.j(tjVar);
                    tjVar.j(this);
                }
            }
        }
    }
}
