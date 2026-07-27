package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.f83;
import defpackage.fr5;
import defpackage.jb3;

/* JADX INFO: loaded from: classes3.dex */
public final class LocationSettingsResult extends AbstractSafeParcelable implements f83 {
    public static final Parcelable.Creator<LocationSettingsResult> CREATOR = new fr5();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Status f10980a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final LocationSettingsStates f10981b;

    public LocationSettingsResult(Status status) {
        this(status, null);
    }

    public LocationSettingsResult(Status status, LocationSettingsStates locationSettingsStates) {
        this.f10980a = status;
        this.f10981b = locationSettingsStates;
    }

    @Override // defpackage.f83
    public final Status getStatus() {
        return this.f10980a;
    }

    public final LocationSettingsStates q() {
        return this.f10981b;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = jb3.a(parcel);
        jb3.o(parcel, 1, getStatus(), i, false);
        jb3.o(parcel, 2, q(), i, false);
        jb3.b(parcel, iA);
    }
}
