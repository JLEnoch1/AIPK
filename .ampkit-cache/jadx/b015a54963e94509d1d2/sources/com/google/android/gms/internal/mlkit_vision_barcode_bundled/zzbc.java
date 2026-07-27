package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.eu5;
import defpackage.jb3;

/* JADX INFO: loaded from: classes3.dex */
public final class zzbc extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzbc> CREATOR = new eu5();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final zzbt f10928a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final zzbv f10929b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f10930c = true;
    private final boolean d;

    public zzbc(zzbt zzbtVar, zzbv zzbvVar, boolean z, boolean z2) {
        this.f10928a = zzbtVar;
        this.f10929b = zzbvVar;
        this.d = z2;
    }

    public final zzbt q() {
        return this.f10928a;
    }

    public final boolean w() {
        return this.d;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = jb3.a(parcel);
        jb3.o(parcel, 1, this.f10928a, i, false);
        jb3.o(parcel, 2, this.f10929b, i, false);
        jb3.c(parcel, 3, this.f10930c);
        jb3.c(parcel, 4, this.d);
        jb3.b(parcel, iA);
    }
}
