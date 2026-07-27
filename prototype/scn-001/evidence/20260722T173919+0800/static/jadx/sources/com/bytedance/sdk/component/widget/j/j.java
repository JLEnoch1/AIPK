package com.bytedance.sdk.component.widget.j;

/* JADX INFO: loaded from: classes2.dex */
public class j {
    private static volatile j xt;
    private volatile xt j;

    private j() {
    }

    public static j j() {
        if (xt == null) {
            synchronized (j.class) {
                if (xt == null) {
                    xt = new j();
                }
            }
        }
        return xt;
    }

    public xt xt() {
        return this.j;
    }
}
