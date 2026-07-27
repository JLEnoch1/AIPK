package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes3.dex */
final class a0 extends b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f10773a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f10774b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ zzdf f10775c;

    a0(zzdf zzdfVar) {
        this.f10775c = zzdfVar;
        this.f10774b = zzdfVar.zzd();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f10773a < this.f10774b;
    }

    @Override // defpackage.fy5
    public final byte zza() {
        int i = this.f10773a;
        if (i >= this.f10774b) {
            throw new NoSuchElementException();
        }
        this.f10773a = i + 1;
        return this.f10775c.zzb(i);
    }
}
