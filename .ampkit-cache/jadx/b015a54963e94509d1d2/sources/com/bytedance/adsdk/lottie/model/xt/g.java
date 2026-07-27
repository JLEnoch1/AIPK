package com.bytedance.adsdk.lottie.model.xt;

/* JADX INFO: loaded from: classes2.dex */
public class g implements cw {
    private final boolean cw;
    private final String j;
    private final j xt;

    public enum j {
        MERGE,
        ADD,
        SUBTRACT,
        INTERSECT,
        EXCLUDE_INTERSECTIONS;

        public static j j(int i) {
            return i != 1 ? i != 2 ? i != 3 ? i != 4 ? i != 5 ? MERGE : EXCLUDE_INTERSECTIONS : INTERSECT : SUBTRACT : ADD : MERGE;
        }
    }

    public g(String str, j jVar, boolean z) {
        this.j = str;
        this.xt = jVar;
        this.cw = z;
    }

    public boolean cw() {
        return this.cw;
    }

    public String j() {
        return this.j;
    }

    public String toString() {
        return "MergePaths{mode=" + this.xt + '}';
    }

    public j xt() {
        return this.xt;
    }

    @Override // com.bytedance.adsdk.lottie.model.xt.cw
    public com.bytedance.adsdk.lottie.j.j.cw j(com.bytedance.adsdk.lottie.tl tlVar, com.bytedance.adsdk.lottie.m mVar, com.bytedance.adsdk.lottie.model.layer.cw cwVar) {
        return new com.bytedance.adsdk.lottie.j.j.vl(this);
    }
}
