package com.google.android.gms.internal.mlkit_vision_barcode;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.jb3;
import defpackage.m66;

/* JADX INFO: loaded from: classes3.dex */
public final class zzi extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzi> CREATOR = new m66();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f10700a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String[] f10701b;

    public zzi() {
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = jb3.a(parcel);
        jb3.j(parcel, 2, this.f10700a);
        jb3.r(parcel, 3, this.f10701b, false);
        jb3.b(parcel, iA);
    }

    public zzi(int i, String[] strArr) {
        this.f10700a = i;
        this.f10701b = strArr;
    }
}
