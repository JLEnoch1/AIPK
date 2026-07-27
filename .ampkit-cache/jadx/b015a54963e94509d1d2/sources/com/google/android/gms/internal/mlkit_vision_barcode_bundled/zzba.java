package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.au5;
import defpackage.jb3;

/* JADX INFO: loaded from: classes3.dex */
public final class zzba extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzba> CREATOR = new au5();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f10926a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f10927b;

    public zzba(int i, boolean z) {
        this.f10926a = i;
        this.f10927b = z;
    }

    public final int q() {
        return this.f10926a;
    }

    public final boolean w() {
        return this.f10927b;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = jb3.a(parcel);
        jb3.j(parcel, 1, this.f10926a);
        jb3.c(parcel, 2, this.f10927b);
        jb3.b(parcel, iA);
    }
}
