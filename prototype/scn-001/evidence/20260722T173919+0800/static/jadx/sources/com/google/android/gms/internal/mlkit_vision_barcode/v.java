package com.google.android.gms.internal.mlkit_vision_barcode;

import defpackage.et5;
import defpackage.rw5;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes3.dex */
abstract class v implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int f10687a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f10688b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f10689c = -1;
    final /* synthetic */ zzci d;

    /* synthetic */ v(zzci zzciVar, rw5 rw5Var) {
        this.d = zzciVar;
        this.f10687a = zzciVar.zzf;
        this.f10688b = zzciVar.zze();
    }

    private final void b() {
        if (this.d.zzf != this.f10687a) {
            throw new ConcurrentModificationException();
        }
    }

    abstract Object a(int i);

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f10688b >= 0;
    }

    @Override // java.util.Iterator
    public final Object next() {
        b();
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        int i = this.f10688b;
        this.f10689c = i;
        Object objA = a(i);
        this.f10688b = this.d.zzf(this.f10688b);
        return objA;
    }

    @Override // java.util.Iterator
    public final void remove() {
        b();
        et5.e(this.f10689c >= 0, "no calls to next() since the last call to remove()");
        this.f10687a += 32;
        int i = this.f10689c;
        zzci zzciVar = this.d;
        zzciVar.remove(zzci.zzg(zzciVar, i));
        this.f10688b--;
        this.f10689c = -1;
    }
}
