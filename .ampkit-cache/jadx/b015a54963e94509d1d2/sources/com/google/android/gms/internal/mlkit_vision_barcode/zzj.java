package com.google.android.gms.internal.mlkit_vision_barcode;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.jb3;
import defpackage.lv6;

/* JADX INFO: loaded from: classes3.dex */
public final class zzj extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzj> CREATOR = new lv6();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f10702a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f10703b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f10704c;
    public int d;
    public int e;
    public int f;
    public boolean g;
    public String h;

    public zzj() {
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = jb3.a(parcel);
        jb3.j(parcel, 2, this.f10702a);
        jb3.j(parcel, 3, this.f10703b);
        jb3.j(parcel, 4, this.f10704c);
        jb3.j(parcel, 5, this.d);
        jb3.j(parcel, 6, this.e);
        jb3.j(parcel, 7, this.f);
        jb3.c(parcel, 8, this.g);
        jb3.q(parcel, 9, this.h, false);
        jb3.b(parcel, iA);
    }

    public zzj(int i, int i2, int i3, int i4, int i5, int i6, boolean z, String str) {
        this.f10702a = i;
        this.f10703b = i2;
        this.f10704c = i3;
        this.d = i4;
        this.e = i5;
        this.f = i6;
        this.g = z;
        this.h = str;
    }
}
