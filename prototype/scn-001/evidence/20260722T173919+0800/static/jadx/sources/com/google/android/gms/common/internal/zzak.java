package com.google.android.gms.common.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.jb3;

/* JADX INFO: loaded from: classes3.dex */
@Deprecated
public final class zzak extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzak> CREATOR = new o();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final int f10532a;

    zzak(int i) {
        this.f10532a = i;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int i2 = this.f10532a;
        int iA = jb3.a(parcel);
        jb3.j(parcel, 1, i2);
        jb3.b(parcel, iA);
    }
}
