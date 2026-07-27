package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

/* JADX INFO: loaded from: classes3.dex */
final class j0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f10814a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f10815b;

    j0(Object obj, int i) {
        this.f10814a = obj;
        this.f10815b = i;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof j0)) {
            return false;
        }
        j0 j0Var = (j0) obj;
        return this.f10814a == j0Var.f10814a && this.f10815b == j0Var.f10815b;
    }

    public final int hashCode() {
        return (System.identityHashCode(this.f10814a) * 65535) + this.f10815b;
    }
}
