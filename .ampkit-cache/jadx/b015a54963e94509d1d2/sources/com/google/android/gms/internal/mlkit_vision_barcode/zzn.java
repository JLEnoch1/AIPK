package com.google.android.gms.internal.mlkit_vision_barcode;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.jb3;
import defpackage.zp5;

/* JADX INFO: loaded from: classes3.dex */
public final class zzn extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzn> CREATOR = new zp5();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f10714a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f10715b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f10716c;
    public String d;

    public zzn() {
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = jb3.a(parcel);
        jb3.j(parcel, 2, this.f10714a);
        jb3.q(parcel, 3, this.f10715b, false);
        jb3.q(parcel, 4, this.f10716c, false);
        jb3.q(parcel, 5, this.d, false);
        jb3.b(parcel, iA);
    }

    public zzn(int i, String str, String str2, String str3) {
        this.f10714a = i;
        this.f10715b = str;
        this.f10716c = str2;
        this.d = str3;
    }
}
