package com.bytedance.adsdk.lottie.j.xt;

import android.graphics.Color;
import android.graphics.Paint;
import com.bytedance.adsdk.lottie.j.xt.j;

/* JADX INFO: loaded from: classes2.dex */
public class cw implements j.InterfaceC0194j {
    private boolean ae = true;
    private final j<Float, Float> cw;
    private final j.InterfaceC0194j j;
    private final j<Float, Float> m;
    private final j<Float, Float> r;
    private final j<Float, Float> up;
    private final j<Integer, Integer> xt;

    public cw(j.InterfaceC0194j interfaceC0194j, com.bytedance.adsdk.lottie.model.layer.cw cwVar, com.bytedance.adsdk.lottie.r.oq oqVar) {
        this.j = interfaceC0194j;
        j<Integer, Integer> jVarJ = oqVar.j().j();
        this.xt = jVarJ;
        jVarJ.j(this);
        cwVar.j(jVarJ);
        j<Float, Float> jVarJ2 = oqVar.xt().j();
        this.cw = jVarJ2;
        jVarJ2.j(this);
        cwVar.j(jVarJ2);
        j<Float, Float> jVarJ3 = oqVar.cw().j();
        this.r = jVarJ3;
        jVarJ3.j(this);
        cwVar.j(jVarJ3);
        j<Float, Float> jVarJ4 = oqVar.r().j();
        this.up = jVarJ4;
        jVarJ4.j(this);
        cwVar.j(jVarJ4);
        j<Float, Float> jVarJ5 = oqVar.up().j();
        this.m = jVarJ5;
        jVarJ5.j(this);
        cwVar.j(jVarJ5);
    }

    @Override // com.bytedance.adsdk.lottie.j.xt.j.InterfaceC0194j
    public void j() {
        this.ae = true;
        this.j.j();
    }

    public void j(Paint paint) {
        if (this.ae) {
            this.ae = false;
            double dFloatValue = ((double) this.r.ae().floatValue()) * 0.017453292519943295d;
            float fFloatValue = this.up.ae().floatValue();
            float fSin = ((float) Math.sin(dFloatValue)) * fFloatValue;
            float fCos = ((float) Math.cos(dFloatValue + 3.141592653589793d)) * fFloatValue;
            int iIntValue = this.xt.ae().intValue();
            paint.setShadowLayer(this.m.ae().floatValue(), fSin, fCos, Color.argb(Math.round(this.cw.ae().floatValue()), Color.red(iIntValue), Color.green(iIntValue), Color.blue(iIntValue)));
        }
    }
}
