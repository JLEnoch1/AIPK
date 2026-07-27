package com.google.android.gms.internal.mlkit_vision_barcode;

import defpackage.bt5;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
final class x extends n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f10691a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f10692b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ zzci f10693c;

    x(zzci zzciVar, int i) {
        this.f10693c = zzciVar;
        this.f10691a = zzci.zzg(zzciVar, i);
        this.f10692b = i;
    }

    private final void f() {
        int i = this.f10692b;
        if (i == -1 || i >= this.f10693c.size() || !bt5.a(this.f10691a, zzci.zzg(this.f10693c, this.f10692b))) {
            this.f10692b = this.f10693c.zzw(this.f10691a);
        }
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.n, java.util.Map.Entry
    public final Object getKey() {
        return this.f10691a;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.n, java.util.Map.Entry
    public final Object getValue() {
        Map mapZzl = this.f10693c.zzl();
        if (mapZzl != null) {
            return mapZzl.get(this.f10691a);
        }
        f();
        int i = this.f10692b;
        if (i == -1) {
            return null;
        }
        return zzci.zzj(this.f10693c, i);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.n, java.util.Map.Entry
    public final Object setValue(Object obj) {
        Map mapZzl = this.f10693c.zzl();
        if (mapZzl != null) {
            return mapZzl.put(this.f10691a, obj);
        }
        f();
        int i = this.f10692b;
        if (i == -1) {
            this.f10693c.put(this.f10691a, obj);
            return null;
        }
        zzci zzciVar = this.f10693c;
        Object objZzj = zzci.zzj(zzciVar, i);
        zzci.zzn(zzciVar, this.f10692b, obj);
        return objZzj;
    }
}
