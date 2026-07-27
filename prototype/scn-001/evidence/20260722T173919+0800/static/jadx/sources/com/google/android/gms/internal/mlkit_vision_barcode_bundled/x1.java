package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import defpackage.i46;
import defpackage.q36;
import java.util.ArrayDeque;
import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
final class x1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ArrayDeque f10879a = new ArrayDeque();

    /* synthetic */ x1(q36 q36Var) {
    }

    static /* bridge */ /* synthetic */ zzdf a(x1 x1Var, zzdf zzdfVar, zzdf zzdfVar2) {
        x1Var.b(zzdfVar);
        x1Var.b(zzdfVar2);
        zzdf zzgdVar = (zzdf) x1Var.f10879a.pop();
        while (!x1Var.f10879a.isEmpty()) {
            zzgdVar = new zzgd((zzdf) x1Var.f10879a.pop(), zzgdVar);
        }
        return zzgdVar;
    }

    private final void b(zzdf zzdfVar) {
        i46 i46Var;
        if (!zzdfVar.zzh()) {
            if (!(zzdfVar instanceof zzgd)) {
                throw new IllegalArgumentException("Has a new type of ByteString been created? Found ".concat(String.valueOf(zzdfVar.getClass())));
            }
            zzgd zzgdVar = (zzgd) zzdfVar;
            b(zzgdVar.zzd);
            b(zzgdVar.zze);
            return;
        }
        int iC = c(zzdfVar.zzd());
        ArrayDeque arrayDeque = this.f10879a;
        int iZzc = zzgd.zzc(iC + 1);
        if (arrayDeque.isEmpty() || ((zzdf) this.f10879a.peek()).zzd() >= iZzc) {
            this.f10879a.push(zzdfVar);
            return;
        }
        int iZzc2 = zzgd.zzc(iC);
        zzdf zzgdVar2 = (zzdf) this.f10879a.pop();
        while (true) {
            i46Var = null;
            if (this.f10879a.isEmpty() || ((zzdf) this.f10879a.peek()).zzd() >= iZzc2) {
                break;
            } else {
                zzgdVar2 = new zzgd((zzdf) this.f10879a.pop(), zzgdVar2);
            }
        }
        zzgd zzgdVar3 = new zzgd(zzgdVar2, zzdfVar);
        while (!this.f10879a.isEmpty()) {
            int iC2 = c(zzgdVar3.zzd()) + 1;
            ArrayDeque arrayDeque2 = this.f10879a;
            if (((zzdf) arrayDeque2.peek()).zzd() >= zzgd.zzc(iC2)) {
                break;
            } else {
                zzgdVar3 = new zzgd((zzdf) this.f10879a.pop(), zzgdVar3);
            }
        }
        this.f10879a.push(zzgdVar3);
    }

    private static final int c(int i) {
        int iBinarySearch = Arrays.binarySearch(zzgd.zza, i);
        return iBinarySearch < 0 ? (-(iBinarySearch + 1)) - 1 : iBinarySearch;
    }
}
