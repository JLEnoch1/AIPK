package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.jb3;
import defpackage.vu5;

/* JADX INFO: loaded from: classes3.dex */
public final class zzas extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzas> CREATOR = new vu5();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final double f10909a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final double f10910b;

    public zzas(double d, double d2) {
        this.f10909a = d;
        this.f10910b = d2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        double d = this.f10909a;
        int iA = jb3.a(parcel);
        jb3.f(parcel, 1, d);
        jb3.f(parcel, 2, this.f10910b);
        jb3.b(parcel, iA);
    }
}
