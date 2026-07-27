package com.bytedance.adsdk.lottie.model.layer;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.view.View;
import com.bytedance.adsdk.lottie.tj;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class jy extends ae {
    private int g;
    private final Map<String, Object> oq;
    private int tl;

    public jy(com.bytedance.adsdk.lottie.tl tlVar, tl tlVar2, Context context) {
        super(tlVar, tlVar2);
        this.tl = -1;
        this.g = -1;
        HashMap map = new HashMap();
        this.oq = map;
        if (((ae) this).ae != null) {
            float fJ = com.bytedance.adsdk.lottie.up.g.j();
            this.tl = (int) (((ae) this).ae.j() * fJ);
            this.g = (int) (((ae) this).ae.xt() * fJ);
            map.put("ugen_url", ((ae) this).ae.r());
            map.put("ugen_md5", ((ae) this).ae.up());
            map.put("ugen_v", ((ae) this).ae.m());
            map.put("ugen_w", Integer.valueOf(this.tl));
            map.put("ugen_h", Integer.valueOf(this.g));
        }
    }

    private static void j(View view, int i, int i2) {
        view.layout(0, 0, i, i2);
        view.measure(View.MeasureSpec.makeMeasureSpec(i, 1073741824), View.MeasureSpec.makeMeasureSpec(i2, 1073741824));
        view.layout(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight());
    }

    @Override // com.bytedance.adsdk.lottie.model.layer.ae, com.bytedance.adsdk.lottie.model.layer.cw
    public void xt(Canvas canvas, Matrix matrix, int i) {
        tj tjVarJ = this.xt.j();
        View viewJ = tjVarJ != null ? tjVarJ.j("view:", this.oq) : null;
        if (this.tl <= 0 || viewJ == null) {
            return;
        }
        canvas.save();
        canvas.concat(matrix);
        j(i);
        float fTl = tl();
        j(viewJ, this.tl, this.g);
        viewJ.setAlpha(fTl);
        viewJ.draw(canvas);
        canvas.restore();
    }
}
