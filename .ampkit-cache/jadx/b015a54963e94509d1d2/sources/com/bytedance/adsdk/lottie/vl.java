package com.bytedance.adsdk.lottie;

import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public final class vl<V> {
    private final V j;
    private final Throwable xt;

    public vl(V v) {
        this.j = v;
        this.xt = null;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vl)) {
            return false;
        }
        vl vlVar = (vl) obj;
        if (j() != null && j().equals(vlVar.j())) {
            return true;
        }
        if (xt() == null || vlVar.xt() == null) {
            return false;
        }
        return xt().toString().equals(xt().toString());
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{j(), xt()});
    }

    public V j() {
        return this.j;
    }

    public Throwable xt() {
        return this.xt;
    }

    public vl(Throwable th) {
        this.xt = th;
        this.j = null;
    }
}
