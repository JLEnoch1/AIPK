package com.bytedance.adsdk.lottie.j.j;

import android.graphics.PointF;
import com.bytedance.adsdk.lottie.j.xt.j;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class i implements mi, j.InterfaceC0194j {
    private final com.bytedance.adsdk.lottie.j.xt.j<Float, Float> cw;
    private final com.bytedance.adsdk.lottie.tl j;
    private com.bytedance.adsdk.lottie.model.xt.ws r;
    private final String xt;

    public i(com.bytedance.adsdk.lottie.tl tlVar, com.bytedance.adsdk.lottie.model.layer.cw cwVar, com.bytedance.adsdk.lottie.model.xt.jy jyVar) {
        this.j = tlVar;
        this.xt = jyVar.j();
        com.bytedance.adsdk.lottie.j.xt.j<Float, Float> jVarJ = jyVar.xt().j();
        this.cw = jVarJ;
        cwVar.j(jVarJ);
        jVarJ.j(this);
    }

    @Override // com.bytedance.adsdk.lottie.j.xt.j.InterfaceC0194j
    public void j() {
        this.j.invalidateSelf();
    }

    @Override // com.bytedance.adsdk.lottie.j.j.cw
    public void j(List<cw> list, List<cw> list2) {
    }

    public com.bytedance.adsdk.lottie.j.xt.j<Float, Float> xt() {
        return this.cw;
    }

    private com.bytedance.adsdk.lottie.model.xt.ws xt(com.bytedance.adsdk.lottie.model.xt.ws wsVar) {
        List<com.bytedance.adsdk.lottie.model.j> listCw = wsVar.cw();
        boolean zXt = wsVar.xt();
        int size = listCw.size() - 1;
        int i = 0;
        while (size >= 0) {
            com.bytedance.adsdk.lottie.model.j jVar = listCw.get(size);
            com.bytedance.adsdk.lottie.model.j jVar2 = listCw.get(j(size - 1, listCw.size()));
            PointF pointFCw = (size != 0 || zXt) ? jVar2.cw() : wsVar.j();
            i = (((size != 0 || zXt) ? jVar2.xt() : pointFCw).equals(pointFCw) && jVar.j().equals(pointFCw) && !(!wsVar.xt() && size == 0 && size == listCw.size() - 1)) ? i + 2 : i + 1;
            size--;
        }
        com.bytedance.adsdk.lottie.model.xt.ws wsVar2 = this.r;
        if (wsVar2 == null || wsVar2.cw().size() != i) {
            ArrayList arrayList = new ArrayList(i);
            for (int i2 = 0; i2 < i; i2++) {
                arrayList.add(new com.bytedance.adsdk.lottie.model.j());
            }
            this.r = new com.bytedance.adsdk.lottie.model.xt.ws(new PointF(0.0f, 0.0f), false, arrayList);
        }
        this.r.j(zXt);
        return this.r;
    }

    @Override // com.bytedance.adsdk.lottie.j.j.mi
    public com.bytedance.adsdk.lottie.model.xt.ws j(com.bytedance.adsdk.lottie.model.xt.ws wsVar) {
        List<com.bytedance.adsdk.lottie.model.j> list;
        List<com.bytedance.adsdk.lottie.model.j> listCw = wsVar.cw();
        if (listCw.size() <= 2) {
            return wsVar;
        }
        float fFloatValue = this.cw.ae().floatValue();
        if (fFloatValue == 0.0f) {
            return wsVar;
        }
        com.bytedance.adsdk.lottie.model.xt.ws wsVarXt = xt(wsVar);
        wsVarXt.j(wsVar.j().x, wsVar.j().y);
        List<com.bytedance.adsdk.lottie.model.j> listCw2 = wsVarXt.cw();
        boolean zXt = wsVar.xt();
        int i = 0;
        int i2 = 0;
        while (i < listCw.size()) {
            com.bytedance.adsdk.lottie.model.j jVar = listCw.get(i);
            com.bytedance.adsdk.lottie.model.j jVar2 = listCw.get(j(i - 1, listCw.size()));
            com.bytedance.adsdk.lottie.model.j jVar3 = listCw.get(j(i - 2, listCw.size()));
            PointF pointFCw = (i != 0 || zXt) ? jVar2.cw() : wsVar.j();
            PointF pointFXt = (i != 0 || zXt) ? jVar2.xt() : pointFCw;
            PointF pointFJ = jVar.j();
            PointF pointFCw2 = jVar3.cw();
            PointF pointFCw3 = jVar.cw();
            boolean z = !wsVar.xt() && i == 0 && i == listCw.size() + (-1);
            if (pointFXt.equals(pointFCw) && pointFJ.equals(pointFCw) && !z) {
                float f = pointFCw.x;
                float f2 = f - pointFCw2.x;
                float f3 = pointFCw.y;
                float f4 = f3 - pointFCw2.y;
                float f5 = pointFCw3.x - f;
                float f6 = pointFCw3.y - f3;
                list = listCw;
                float fHypot = (float) Math.hypot(f2, f4);
                float fHypot2 = (float) Math.hypot(f5, f6);
                float fMin = Math.min(fFloatValue / fHypot, 0.5f);
                float fMin2 = Math.min(fFloatValue / fHypot2, 0.5f);
                float f7 = pointFCw.x;
                float f8 = ((pointFCw2.x - f7) * fMin) + f7;
                float f9 = pointFCw.y;
                float f10 = ((pointFCw2.y - f9) * fMin) + f9;
                float f11 = ((pointFCw3.x - f7) * fMin2) + f7;
                float f12 = ((pointFCw3.y - f9) * fMin2) + f9;
                float f13 = f8 - ((f8 - f7) * 0.5519f);
                float f14 = f10 - ((f10 - f9) * 0.5519f);
                float f15 = f11 - ((f11 - f7) * 0.5519f);
                float f16 = f12 - ((f12 - f9) * 0.5519f);
                com.bytedance.adsdk.lottie.model.j jVar4 = listCw2.get(j(i2 - 1, listCw2.size()));
                com.bytedance.adsdk.lottie.model.j jVar5 = listCw2.get(i2);
                jVar4.xt(f8, f10);
                jVar4.cw(f8, f10);
                if (i == 0) {
                    wsVarXt.j(f8, f10);
                }
                jVar5.j(f13, f14);
                i2++;
                com.bytedance.adsdk.lottie.model.j jVar6 = listCw2.get(i2);
                jVar5.xt(f15, f16);
                jVar5.cw(f11, f12);
                jVar6.j(f11, f12);
            } else {
                list = listCw;
                com.bytedance.adsdk.lottie.model.j jVar7 = listCw2.get(j(i2 - 1, listCw2.size()));
                com.bytedance.adsdk.lottie.model.j jVar8 = listCw2.get(i2);
                jVar7.xt(jVar2.xt().x, jVar2.xt().y);
                jVar7.cw(jVar2.cw().x, jVar2.cw().y);
                jVar8.j(jVar.j().x, jVar.j().y);
            }
            i2++;
            i++;
            listCw = list;
        }
        return wsVarXt;
    }

    private static int xt(int i, int i2) {
        int i3 = i / i2;
        return ((i ^ i2) >= 0 || i2 * i3 == i) ? i3 : i3 - 1;
    }

    private static int j(int i, int i2) {
        return i - (xt(i, i2) * i2);
    }
}
