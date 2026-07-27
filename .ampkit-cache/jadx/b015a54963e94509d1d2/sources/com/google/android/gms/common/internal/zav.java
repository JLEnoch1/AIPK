package com.google.android.gms.common.internal;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.internal.e;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.jb3;
import defpackage.rl2;

/* JADX INFO: loaded from: classes3.dex */
public final class zav extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zav> CREATOR = new j();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final int f10526a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    final IBinder f10527b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ConnectionResult f10528c;
    private final boolean d;
    private final boolean e;

    zav(int i, @Nullable IBinder iBinder, ConnectionResult connectionResult, boolean z, boolean z2) {
        this.f10526a = i;
        this.f10527b = iBinder;
        this.f10528c = connectionResult;
        this.d = z;
        this.e = z2;
    }

    public final boolean equals(@Nullable Object obj) {
        if (obj == null) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zav)) {
            return false;
        }
        zav zavVar = (zav) obj;
        return this.f10528c.equals(zavVar.f10528c) && rl2.a(w(), zavVar.w());
    }

    public final ConnectionResult q() {
        return this.f10528c;
    }

    @Nullable
    public final e w() {
        IBinder iBinder = this.f10527b;
        if (iBinder == null) {
            return null;
        }
        return e.a.b(iBinder);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = jb3.a(parcel);
        jb3.j(parcel, 1, this.f10526a);
        jb3.i(parcel, 2, this.f10527b, false);
        jb3.o(parcel, 3, this.f10528c, i, false);
        jb3.c(parcel, 4, this.d);
        jb3.c(parcel, 5, this.e);
        jb3.b(parcel, iA);
    }
}
