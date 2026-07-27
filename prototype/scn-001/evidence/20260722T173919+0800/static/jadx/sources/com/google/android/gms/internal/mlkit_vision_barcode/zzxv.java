package com.google.android.gms.internal.mlkit_vision_barcode;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.jb3;
import defpackage.mx6;

/* JADX INFO: loaded from: classes3.dex */
public final class zzxv extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzxv> CREATOR = new mx6();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final double f10751a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final double f10752b;

    public zzxv(double d, double d2) {
        this.f10751a = d;
        this.f10752b = d2;
    }

    public final double q() {
        return this.f10751a;
    }

    public final double w() {
        return this.f10752b;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = jb3.a(parcel);
        jb3.f(parcel, 1, this.f10751a);
        jb3.f(parcel, 2, this.f10752b);
        jb3.b(parcel, iA);
    }
}
