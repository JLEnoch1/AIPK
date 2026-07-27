package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import defpackage.d46;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes3.dex */
final class z1 implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ArrayDeque f10890a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private zzdd f10891b;

    /* synthetic */ z1(zzdf zzdfVar, d46 d46Var) {
        if (!(zzdfVar instanceof zzgd)) {
            this.f10890a = null;
            this.f10891b = (zzdd) zzdfVar;
            return;
        }
        zzgd zzgdVar = (zzgd) zzdfVar;
        ArrayDeque arrayDeque = new ArrayDeque(zzgdVar.zzf());
        this.f10890a = arrayDeque;
        arrayDeque.push(zzgdVar);
        this.f10891b = b(zzgdVar.zzd);
    }

    private final zzdd b(zzdf zzdfVar) {
        while (zzdfVar instanceof zzgd) {
            zzgd zzgdVar = (zzgd) zzdfVar;
            this.f10890a.push(zzgdVar);
            zzdfVar = zzgdVar.zzd;
        }
        return (zzdd) zzdfVar;
    }

    @Override // java.util.Iterator
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final zzdd next() {
        zzdd zzddVarB;
        zzdd zzddVar = this.f10891b;
        if (zzddVar == null) {
            throw new NoSuchElementException();
        }
        do {
            ArrayDeque arrayDeque = this.f10890a;
            zzddVarB = null;
            if (arrayDeque == null || arrayDeque.isEmpty()) {
                break;
            }
            zzddVarB = b(((zzgd) this.f10890a.pop()).zze);
        } while (zzddVarB.zzd() == 0);
        this.f10891b = zzddVarB;
        return zzddVar;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f10891b != null;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
