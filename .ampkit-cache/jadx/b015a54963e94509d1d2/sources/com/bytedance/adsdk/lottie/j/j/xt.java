package com.bytedance.adsdk.lottie.j.j;

import android.graphics.Path;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class xt {
    private final List<tj> j = new ArrayList();

    void j(tj tjVar) {
        this.j.add(tjVar);
    }

    public void j(Path path) {
        for (int size = this.j.size() - 1; size >= 0; size--) {
            com.bytedance.adsdk.lottie.up.g.j(path, this.j.get(size));
        }
    }
}
