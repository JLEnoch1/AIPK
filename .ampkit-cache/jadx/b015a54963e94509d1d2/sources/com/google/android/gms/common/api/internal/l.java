package com.google.android.gms.common.api.internal;

import androidx.annotation.Nullable;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.Status;
import defpackage.ns3;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes3.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f10401a = Collections.synchronizedMap(new WeakHashMap());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map f10402b = Collections.synchronizedMap(new WeakHashMap());

    private final void h(boolean z, Status status) {
        HashMap map;
        HashMap map2;
        synchronized (this.f10401a) {
            map = new HashMap(this.f10401a);
        }
        synchronized (this.f10402b) {
            map2 = new HashMap(this.f10402b);
        }
        for (Map.Entry entry : map.entrySet()) {
            if (z || ((Boolean) entry.getValue()).booleanValue()) {
                ((BasePendingResult) entry.getKey()).d(status);
            }
        }
        for (Map.Entry entry2 : map2.entrySet()) {
            if (z || ((Boolean) entry2.getValue()).booleanValue()) {
                ((ns3) entry2.getKey()).c(new ApiException(status));
            }
        }
    }

    final void c(BasePendingResult basePendingResult, boolean z) {
        this.f10401a.put(basePendingResult, Boolean.valueOf(z));
        basePendingResult.a(new j(this, basePendingResult));
    }

    final void d(ns3 ns3Var, boolean z) {
        this.f10402b.put(ns3Var, Boolean.valueOf(z));
        ns3Var.a().b(new k(this, ns3Var));
    }

    final void e(int i, @Nullable String str) {
        StringBuilder sb = new StringBuilder("The connection to Google Play services was lost");
        if (i == 1) {
            sb.append(" due to service disconnection.");
        } else if (i == 3) {
            sb.append(" due to dead object exception.");
        }
        if (str != null) {
            sb.append(" Last reason for disconnect: ");
            sb.append(str);
        }
        h(true, new Status(20, sb.toString()));
    }

    public final void f() {
        h(false, c.p);
    }

    final boolean g() {
        return (this.f10401a.isEmpty() && this.f10402b.isEmpty()) ? false : true;
    }
}
