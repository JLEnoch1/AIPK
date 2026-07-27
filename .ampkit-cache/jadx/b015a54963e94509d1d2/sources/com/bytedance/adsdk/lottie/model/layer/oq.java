package com.bytedance.adsdk.lottie.model.layer;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.RectF;
import com.bytedance.adsdk.lottie.model.xt.av;
import java.util.Collections;

/* JADX INFO: loaded from: classes2.dex */
public class oq extends cw {
    private final com.bytedance.adsdk.lottie.j.j.r ae;
    private final r tl;

    oq(com.bytedance.adsdk.lottie.tl tlVar, tl tlVar2, r rVar, com.bytedance.adsdk.lottie.m mVar) {
        super(tlVar, tlVar2);
        this.tl = rVar;
        com.bytedance.adsdk.lottie.j.j.r rVar2 = new com.bytedance.adsdk.lottie.j.j.r(tlVar, this, new av("__container", tlVar2.ws(), false), mVar);
        this.ae = rVar2;
        rVar2.j(Collections.emptyList(), Collections.emptyList());
    }

    @Override // com.bytedance.adsdk.lottie.model.layer.cw, com.bytedance.adsdk.lottie.j.j.up
    public void j(RectF rectF, Matrix matrix, boolean z) {
        super.j(rectF, matrix, z);
        this.ae.j(rectF, this.j, z);
    }

    @Override // com.bytedance.adsdk.lottie.model.layer.cw
    public com.bytedance.adsdk.lottie.r.oq jy() {
        com.bytedance.adsdk.lottie.r.oq oqVarJy = super.jy();
        return oqVarJy != null ? oqVarJy : this.tl.jy();
    }

    @Override // com.bytedance.adsdk.lottie.model.layer.cw
    public com.bytedance.adsdk.lottie.model.xt.j vl() {
        com.bytedance.adsdk.lottie.model.xt.j jVarVl = super.vl();
        return jVarVl != null ? jVarVl : this.tl.vl();
    }

    @Override // com.bytedance.adsdk.lottie.model.layer.cw
    public void xt(Canvas canvas, Matrix matrix, int i) {
        super.xt(canvas, matrix, i);
        this.ae.j(canvas, matrix, i);
    }
}
