package com.google.android.gms.internal.mlkit_vision_barcode;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.jb3;
import defpackage.sq5;

/* JADX INFO: loaded from: classes3.dex */
public final class zzq extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzq> CREATOR = new sq5();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f10722a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f10723b;

    public zzq() {
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = jb3.a(parcel);
        jb3.j(parcel, 2, this.f10722a);
        jb3.q(parcel, 3, this.f10723b, false);
        jb3.b(parcel, iA);
    }

    public zzq(int i, String str) {
        this.f10722a = i;
        this.f10723b = str;
    }
}
