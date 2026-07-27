package com.google.android.gms.common.api.internal;

import androidx.annotation.Nullable;
import com.google.android.gms.common.Feature;
import defpackage.pb;
import defpackage.rl2;
import defpackage.wm5;

/* JADX INFO: loaded from: classes3.dex */
final class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final pb f10427a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Feature f10428b;

    /* synthetic */ u(pb pbVar, Feature feature, wm5 wm5Var) {
        this.f10427a = pbVar;
        this.f10428b = feature;
    }

    public final boolean equals(@Nullable Object obj) {
        if (obj != null && (obj instanceof u)) {
            u uVar = (u) obj;
            if (rl2.a(this.f10427a, uVar.f10427a) && rl2.a(this.f10428b, uVar.f10428b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return rl2.b(this.f10427a, this.f10428b);
    }

    public final String toString() {
        return rl2.c(this).a("key", this.f10427a).a("feature", this.f10428b).toString();
    }
}
