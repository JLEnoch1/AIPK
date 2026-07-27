package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.jb3;
import defpackage.kr5;

/* JADX INFO: loaded from: classes3.dex */
public final class LocationSettingsStates extends AbstractSafeParcelable {
    public static final Parcelable.Creator<LocationSettingsStates> CREATOR = new kr5();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f10982a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f10983b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f10984c;
    private final boolean d;
    private final boolean e;
    private final boolean f;

    public LocationSettingsStates(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6) {
        this.f10982a = z;
        this.f10983b = z2;
        this.f10984c = z3;
        this.d = z4;
        this.e = z5;
        this.f = z6;
    }

    public final boolean A() {
        return this.d;
    }

    public final boolean D() {
        return this.f10982a;
    }

    public final boolean E() {
        return this.e;
    }

    public final boolean F() {
        return this.f10983b;
    }

    public final boolean q() {
        return this.f;
    }

    public final boolean w() {
        return this.f10984c;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = jb3.a(parcel);
        jb3.c(parcel, 1, D());
        jb3.c(parcel, 2, F());
        jb3.c(parcel, 3, w());
        jb3.c(parcel, 4, A());
        jb3.c(parcel, 5, E());
        jb3.c(parcel, 6, q());
        jb3.b(parcel, iA);
    }
}
