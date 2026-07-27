package com.bytedance.adsdk.lottie.j.xt;

import android.graphics.Path;
import com.bytedance.adsdk.lottie.j.j.mi;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class jy extends j<com.bytedance.adsdk.lottie.model.xt.ws, Path> {
    private List<mi> m;
    private final com.bytedance.adsdk.lottie.model.xt.ws r;
    private final Path up;

    public jy(List<com.bytedance.adsdk.lottie.m.j<com.bytedance.adsdk.lottie.model.xt.ws>> list) {
        super(list);
        this.r = new com.bytedance.adsdk.lottie.model.xt.ws();
        this.up = new Path();
    }

    @Override // com.bytedance.adsdk.lottie.j.xt.j
    /* JADX INFO: renamed from: xt, reason: merged with bridge method [inline-methods] */
    public Path j(com.bytedance.adsdk.lottie.m.j<com.bytedance.adsdk.lottie.model.xt.ws> jVar, float f) {
        this.r.j(jVar.j, jVar.xt, f);
        com.bytedance.adsdk.lottie.model.xt.ws wsVarJ = this.r;
        List<mi> list = this.m;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                wsVarJ = this.m.get(size).j(wsVarJ);
            }
        }
        com.bytedance.adsdk.lottie.up.tl.j(wsVarJ, this.up);
        return this.up;
    }

    public void j(List<mi> list) {
        this.m = list;
    }
}
