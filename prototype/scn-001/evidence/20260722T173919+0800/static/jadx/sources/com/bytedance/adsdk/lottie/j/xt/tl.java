package com.bytedance.adsdk.lottie.j.xt;

import android.graphics.Path;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class tl {
    private final List<com.bytedance.adsdk.lottie.model.xt.tl> cw;
    private final List<j<com.bytedance.adsdk.lottie.model.xt.ws, Path>> j;
    private final List<j<Integer, Integer>> xt;

    public tl(List<com.bytedance.adsdk.lottie.model.xt.tl> list) {
        this.cw = list;
        this.j = new ArrayList(list.size());
        this.xt = new ArrayList(list.size());
        for (int i = 0; i < list.size(); i++) {
            this.j.add(list.get(i).xt().j());
            this.xt.add(list.get(i).cw().j());
        }
    }

    public List<j<Integer, Integer>> cw() {
        return this.xt;
    }

    public List<com.bytedance.adsdk.lottie.model.xt.tl> j() {
        return this.cw;
    }

    public List<j<com.bytedance.adsdk.lottie.model.xt.ws, Path>> xt() {
        return this.j;
    }
}
