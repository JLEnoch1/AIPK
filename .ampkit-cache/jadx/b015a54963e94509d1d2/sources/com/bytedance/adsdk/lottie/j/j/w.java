package com.bytedance.adsdk.lottie.j.j;

import android.graphics.Path;
import com.bytedance.adsdk.lottie.j.xt.j;
import com.bytedance.adsdk.lottie.model.xt.mi;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class w implements jy, j.InterfaceC0194j {
    private final boolean cw;
    private boolean m;
    private final com.bytedance.adsdk.lottie.tl r;
    private final com.bytedance.adsdk.lottie.j.xt.jy up;
    private final String xt;
    private final Path j = new Path();
    private final xt ae = new xt();

    public w(com.bytedance.adsdk.lottie.tl tlVar, com.bytedance.adsdk.lottie.model.layer.cw cwVar, com.bytedance.adsdk.lottie.model.xt.i iVar) {
        this.xt = iVar.j();
        this.cw = iVar.cw();
        this.r = tlVar;
        com.bytedance.adsdk.lottie.j.xt.jy jyVarJ = iVar.xt().j();
        this.up = jyVarJ;
        cwVar.j(jyVarJ);
        jyVarJ.j(this);
    }

    private void xt() {
        this.m = false;
        this.r.invalidateSelf();
    }

    @Override // com.bytedance.adsdk.lottie.j.xt.j.InterfaceC0194j
    public void j() {
        xt();
    }

    @Override // com.bytedance.adsdk.lottie.j.j.jy
    public Path r() {
        if (this.m) {
            return this.j;
        }
        this.j.reset();
        if (this.cw) {
            this.m = true;
            return this.j;
        }
        Path pathAe = this.up.ae();
        if (pathAe == null) {
            return this.j;
        }
        this.j.set(pathAe);
        this.j.setFillType(Path.FillType.EVEN_ODD);
        this.ae.j(this.j);
        this.m = true;
        return this.j;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0026  */
    @Override // com.bytedance.adsdk.lottie.j.j.cw
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void j(List<cw> list, List<cw> list2) {
        ArrayList arrayList = null;
        for (int i = 0; i < list.size(); i++) {
            cw cwVar = list.get(i);
            if (cwVar instanceof tj) {
                tj tjVar = (tj) cwVar;
                if (tjVar.getType() == mi.j.SIMULTANEOUSLY) {
                    this.ae.j(tjVar);
                    tjVar.j(this);
                } else if (cwVar instanceof mi) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add((mi) cwVar);
                }
            }
        }
        this.up.j((List<mi>) arrayList);
    }
}
