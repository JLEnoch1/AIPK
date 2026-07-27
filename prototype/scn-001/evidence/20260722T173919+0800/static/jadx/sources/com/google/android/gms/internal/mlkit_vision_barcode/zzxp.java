package com.google.android.gms.internal.mlkit_vision_barcode;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.jb3;
import defpackage.yw6;

/* JADX INFO: loaded from: classes3.dex */
public final class zzxp extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzxp> CREATOR = new yw6();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f10734a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String[] f10735b;

    public zzxp(int i, String[] strArr) {
        this.f10734a = i;
        this.f10735b = strArr;
    }

    public final int q() {
        return this.f10734a;
    }

    public final String[] w() {
        return this.f10735b;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = jb3.a(parcel);
        jb3.j(parcel, 1, this.f10734a);
        jb3.r(parcel, 2, this.f10735b, false);
        jb3.b(parcel, iA);
    }
}
