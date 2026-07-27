package com.google.common.collect;

/* JADX INFO: loaded from: classes.dex */
public abstract class u0 {
    static boolean a(t0 t0Var, Object obj) {
        if (obj == t0Var) {
            return true;
        }
        if (obj instanceof t0) {
            return t0Var.asMap().equals(((t0) obj).asMap());
        }
        return false;
    }
}
