package com.google.android.gms.internal.location;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.f83;
import defpackage.jb3;
import defpackage.xq5;

/* JADX INFO: loaded from: classes3.dex */
public final class zzad extends AbstractSafeParcelable implements f83 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Status f10631a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final zzad f10630b = new zzad(Status.f);
    public static final Parcelable.Creator<zzad> CREATOR = new xq5();

    public zzad(Status status) {
        this.f10631a = status;
    }

    @Override // defpackage.f83
    public final Status getStatus() {
        return this.f10631a;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = jb3.a(parcel);
        jb3.o(parcel, 1, getStatus(), i, false);
        jb3.b(parcel, iA);
    }
}
