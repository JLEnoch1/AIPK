package com.google.android.gms.internal.mlkit_vision_barcode;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.gq5;
import defpackage.jb3;

/* JADX INFO: loaded from: classes3.dex */
public final class zzo extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzo> CREATOR = new gq5();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public double f10717a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public double f10718b;

    public zzo() {
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = jb3.a(parcel);
        jb3.f(parcel, 2, this.f10717a);
        jb3.f(parcel, 3, this.f10718b);
        jb3.b(parcel, iA);
    }

    public zzo(double d, double d2) {
        this.f10717a = d;
        this.f10718b = d2;
    }
}
