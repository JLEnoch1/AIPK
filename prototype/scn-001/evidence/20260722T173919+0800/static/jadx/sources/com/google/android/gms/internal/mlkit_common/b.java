package com.google.android.gms.internal.mlkit_common;

/* JADX INFO: loaded from: classes3.dex */
final class b extends g {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final zzaf f10647c;

    b(zzaf zzafVar, int i) {
        super(zzafVar.size(), i);
        this.f10647c = zzafVar;
    }

    @Override // com.google.android.gms.internal.mlkit_common.g
    protected final Object a(int i) {
        return this.f10647c.get(i);
    }
}
