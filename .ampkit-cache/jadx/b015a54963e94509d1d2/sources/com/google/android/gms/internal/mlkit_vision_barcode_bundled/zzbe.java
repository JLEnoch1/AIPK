package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.hu5;
import defpackage.jb3;

/* JADX INFO: loaded from: classes3.dex */
public final class zzbe extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzbe> CREATOR = new hu5();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final zzbr f10931a;

    public zzbe(zzbr zzbrVar) {
        this.f10931a = zzbrVar;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        zzbr zzbrVar = this.f10931a;
        int iA = jb3.a(parcel);
        jb3.o(parcel, 1, zzbrVar, i, false);
        jb3.b(parcel, iA);
    }
}
