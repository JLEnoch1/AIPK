package com.google.android.gms.internal.common;

/* JADX INFO: loaded from: classes3.dex */
final class d extends f {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final zzag f10619c;

    d(zzag zzagVar, int i) {
        super(zzagVar.size(), i);
        this.f10619c = zzagVar;
    }

    @Override // com.google.android.gms.internal.common.f
    protected final Object a(int i) {
        return this.f10619c.get(i);
    }
}
