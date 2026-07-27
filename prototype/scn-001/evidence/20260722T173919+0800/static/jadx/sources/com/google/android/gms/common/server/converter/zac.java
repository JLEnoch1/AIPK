package com.google.android.gms.common.server.converter;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.jb3;

/* JADX INFO: loaded from: classes3.dex */
public final class zac extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zac> CREATOR = new c();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final int f10576a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final String f10577b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final int f10578c;

    zac(int i, String str, int i2) {
        this.f10576a = i;
        this.f10577b = str;
        this.f10578c = i2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int i2 = this.f10576a;
        int iA = jb3.a(parcel);
        jb3.j(parcel, 1, i2);
        jb3.q(parcel, 2, this.f10577b, false);
        jb3.j(parcel, 3, this.f10578c);
        jb3.b(parcel, iA);
    }

    zac(String str, int i) {
        this.f10576a = 1;
        this.f10577b = str;
        this.f10578c = i;
    }
}
