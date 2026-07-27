package com.google.android.gms.internal.mlkit_vision_barcode;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.hs5;
import defpackage.jb3;

/* JADX INFO: loaded from: classes3.dex */
public final class zzan extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzan> CREATOR = new hs5();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f10697a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f10698b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f10699c;
    public long d;
    public int e;

    public zzan() {
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = jb3.a(parcel);
        jb3.j(parcel, 2, this.f10697a);
        jb3.j(parcel, 3, this.f10698b);
        jb3.j(parcel, 4, this.f10699c);
        jb3.l(parcel, 5, this.d);
        jb3.j(parcel, 6, this.e);
        jb3.b(parcel, iA);
    }

    public zzan(int i, int i2, int i3, long j, int i4) {
        this.f10697a = i;
        this.f10698b = i2;
        this.f10699c = i3;
        this.d = j;
        this.e = i4;
    }
}
