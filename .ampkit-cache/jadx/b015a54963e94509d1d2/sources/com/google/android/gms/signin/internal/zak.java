package com.google.android.gms.signin.internal;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.zav;
import defpackage.jb3;

/* JADX INFO: loaded from: classes3.dex */
public final class zak extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zak> CREATOR = new e();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final int f11007a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ConnectionResult f11008b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    private final zav f11009c;

    zak(int i, ConnectionResult connectionResult, @Nullable zav zavVar) {
        this.f11007a = i;
        this.f11008b = connectionResult;
        this.f11009c = zavVar;
    }

    public final ConnectionResult q() {
        return this.f11008b;
    }

    @Nullable
    public final zav w() {
        return this.f11009c;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = jb3.a(parcel);
        jb3.j(parcel, 1, this.f11007a);
        jb3.o(parcel, 2, this.f11008b, i, false);
        jb3.o(parcel, 3, this.f11009c, i, false);
        jb3.b(parcel, iA);
    }
}
