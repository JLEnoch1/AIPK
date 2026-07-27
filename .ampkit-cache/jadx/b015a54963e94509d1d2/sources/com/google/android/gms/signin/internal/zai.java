package com.google.android.gms.signin.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.zat;
import defpackage.jb3;

/* JADX INFO: loaded from: classes3.dex */
public final class zai extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zai> CREATOR = new d();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final int f11005a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final zat f11006b;

    zai(int i, zat zatVar) {
        this.f11005a = i;
        this.f11006b = zatVar;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = jb3.a(parcel);
        jb3.j(parcel, 1, this.f11005a);
        jb3.o(parcel, 2, this.f11006b, i, false);
        jb3.b(parcel, iA);
    }
}
