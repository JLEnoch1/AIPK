package com.google.android.gms.internal.mlkit_common;

import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    Object[] f10651a = new Object[8];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f10652b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    c f10653c;

    public final d a(Object obj, Object obj2) {
        int i = this.f10652b + 1;
        Object[] objArr = this.f10651a;
        int length = objArr.length;
        int i2 = i + i;
        if (i2 > length) {
            this.f10651a = Arrays.copyOf(objArr, a.a(length, i2));
        }
        h.a(obj, obj2);
        Object[] objArr2 = this.f10651a;
        int i3 = this.f10652b;
        int i4 = i3 + i3;
        objArr2[i4] = obj;
        objArr2[i4 + 1] = obj2;
        this.f10652b = i3 + 1;
        return this;
    }

    public final zzai b() {
        c cVar = this.f10653c;
        if (cVar != null) {
            throw cVar.a();
        }
        zzaq zzaqVarZzg = zzaq.zzg(this.f10652b, this.f10651a, this);
        c cVar2 = this.f10653c;
        if (cVar2 == null) {
            return zzaqVarZzg;
        }
        throw cVar2.a();
    }
}
