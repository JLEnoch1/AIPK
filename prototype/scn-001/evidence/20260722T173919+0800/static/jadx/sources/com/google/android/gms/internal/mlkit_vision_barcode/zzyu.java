package com.google.android.gms.internal.mlkit_vision_barcode;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.jb3;
import defpackage.wx6;

/* JADX INFO: loaded from: classes3.dex */
public final class zzyu extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzyu> CREATOR = new wx6();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f10770a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f10771b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f10772c;
    private final int d;
    private final long e;

    public zzyu(int i, int i2, int i3, int i4, long j) {
        this.f10770a = i;
        this.f10771b = i2;
        this.f10772c = i3;
        this.d = i4;
        this.e = j;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int i2 = this.f10770a;
        int iA = jb3.a(parcel);
        jb3.j(parcel, 1, i2);
        jb3.j(parcel, 2, this.f10771b);
        jb3.j(parcel, 3, this.f10772c);
        jb3.j(parcel, 4, this.d);
        jb3.l(parcel, 5, this.e);
        jb3.b(parcel, iA);
    }
}
