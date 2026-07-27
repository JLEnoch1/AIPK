package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.jb3;
import defpackage.pw5;

/* JADX INFO: loaded from: classes3.dex */
public final class zzcc extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzcc> CREATOR = new pw5();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f10939a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f10940b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f10941c;
    private final int d;
    private final long e;

    public zzcc(int i, int i2, int i3, int i4, long j) {
        this.f10939a = i;
        this.f10940b = i2;
        this.f10941c = i3;
        this.d = i4;
        this.e = j;
    }

    public final int A() {
        return this.d;
    }

    public final int D() {
        return this.f10940b;
    }

    public final int q() {
        return this.f10941c;
    }

    public final int w() {
        return this.f10939a;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = jb3.a(parcel);
        jb3.j(parcel, 1, this.f10939a);
        jb3.j(parcel, 2, this.f10940b);
        jb3.j(parcel, 3, this.f10941c);
        jb3.j(parcel, 4, this.d);
        jb3.l(parcel, 5, this.e);
        jb3.b(parcel, iA);
    }
}
