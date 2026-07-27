package com.bytedance.adsdk.ugeno.yoga;

/* JADX INFO: loaded from: classes2.dex */
public class vl extends YogaNodeJNIBase {
    protected void finalize() throws Throwable {
        try {
            jy();
        } finally {
            super.finalize();
        }
    }

    public void jy() {
        long j = this.j;
        if (j != 0) {
            this.j = 0L;
            YogaNative.jni_YGNodeFinalizeJNI(j);
        }
    }
}
