package com.bytedance.adsdk.lottie.j.j;

import android.graphics.Path;
import com.bytedance.adsdk.lottie.j.xt.j;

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
        To view partially-correct add '--show-bad-code' argument
    */
    public void j(java.util.List<com.bytedance.adsdk.lottie.j.j.cw> r6, java.util.List<com.bytedance.adsdk.lottie.j.j.cw> r7) {
        /*
            r5 = this;
            r7 = 0
            r0 = 0
        L2:
            int r1 = r6.size()
            if (r0 >= r1) goto L39
            java.lang.Object r1 = r6.get(r0)
            com.bytedance.adsdk.lottie.j.j.cw r1 = (com.bytedance.adsdk.lottie.j.j.cw) r1
            boolean r2 = r1 instanceof com.bytedance.adsdk.lottie.j.j.tj
            if (r2 == 0) goto L26
            r2 = r1
            com.bytedance.adsdk.lottie.j.j.tj r2 = (com.bytedance.adsdk.lottie.j.j.tj) r2
            com.bytedance.adsdk.lottie.model.xt.mi$j r3 = r2.getType()
            com.bytedance.adsdk.lottie.model.xt.mi$j r4 = com.bytedance.adsdk.lottie.model.xt.mi.j.SIMULTANEOUSLY
            if (r3 != r4) goto L26
            com.bytedance.adsdk.lottie.j.j.xt r1 = r5.ae
            r1.j(r2)
            r2.j(r5)
            goto L36
        L26:
            boolean r2 = r1 instanceof com.bytedance.adsdk.lottie.j.j.mi
            if (r2 == 0) goto L36
            if (r7 != 0) goto L31
            java.util.ArrayList r7 = new java.util.ArrayList
            r7.<init>()
        L31:
            com.bytedance.adsdk.lottie.j.j.mi r1 = (com.bytedance.adsdk.lottie.j.j.mi) r1
            r7.add(r1)
        L36:
            int r0 = r0 + 1
            goto L2
        L39:
            com.bytedance.adsdk.lottie.j.xt.jy r6 = r5.up
            r6.j(r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.adsdk.lottie.j.j.w.j(java.util.List, java.util.List):void");
    }
}
