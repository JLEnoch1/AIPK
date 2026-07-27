package com.google.android.gms.internal.mlkit_vision_barcode;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.gx6;
import defpackage.jb3;

/* JADX INFO: loaded from: classes3.dex */
public final class zzyd extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzyd> CREATOR = new gx6();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f10768a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f10769b;

    public zzyd(int i, boolean z) {
        this.f10768a = i;
        this.f10769b = z;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int i2 = this.f10768a;
        int iA = jb3.a(parcel);
        jb3.j(parcel, 1, i2);
        jb3.c(parcel, 2, this.f10769b);
        jb3.b(parcel, iA);
    }
}
