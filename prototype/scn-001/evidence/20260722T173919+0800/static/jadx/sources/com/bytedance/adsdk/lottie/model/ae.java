package com.bytedance.adsdk.lottie.model;

import android.util.Pair;
import com.bytedance.component.sdk.annotation.RestrictTo;

/* JADX INFO: loaded from: classes2.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public class ae<T> {
    T j;
    T xt;

    private static boolean xt(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof Pair)) {
            return false;
        }
        Pair pair = (Pair) obj;
        return xt(pair.first, this.j) && xt(pair.second, this.xt);
    }

    public int hashCode() {
        T t = this.j;
        int iHashCode = t == null ? 0 : t.hashCode();
        T t2 = this.xt;
        return iHashCode ^ (t2 != null ? t2.hashCode() : 0);
    }

    public void j(T t, T t2) {
        this.j = t;
        this.xt = t2;
    }

    public String toString() {
        return "Pair{" + this.j + " " + this.xt + "}";
    }
}
