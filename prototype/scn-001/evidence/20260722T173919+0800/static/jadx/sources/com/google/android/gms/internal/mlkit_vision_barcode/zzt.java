package com.google.android.gms.internal.mlkit_vision_barcode;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.er5;
import defpackage.jb3;

/* JADX INFO: loaded from: classes3.dex */
public final class zzt extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzt> CREATOR = new er5();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f10728a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f10729b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f10730c;

    public zzt() {
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = jb3.a(parcel);
        jb3.q(parcel, 2, this.f10728a, false);
        jb3.q(parcel, 3, this.f10729b, false);
        jb3.j(parcel, 4, this.f10730c);
        jb3.b(parcel, iA);
    }

    public zzt(String str, String str2, int i) {
        this.f10728a = str;
        this.f10729b = str2;
        this.f10730c = i;
    }
}
