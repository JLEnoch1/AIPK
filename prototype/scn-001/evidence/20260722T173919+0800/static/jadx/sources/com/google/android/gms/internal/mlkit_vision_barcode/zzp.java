package com.google.android.gms.internal.mlkit_vision_barcode;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.iq5;
import defpackage.jb3;

/* JADX INFO: loaded from: classes3.dex */
public final class zzp extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzp> CREATOR = new iq5();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f10719a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f10720b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f10721c;
    public String d;
    public String e;
    public String f;
    public String g;

    public zzp() {
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = jb3.a(parcel);
        jb3.q(parcel, 2, this.f10719a, false);
        jb3.q(parcel, 3, this.f10720b, false);
        jb3.q(parcel, 4, this.f10721c, false);
        jb3.q(parcel, 5, this.d, false);
        jb3.q(parcel, 6, this.e, false);
        jb3.q(parcel, 7, this.f, false);
        jb3.q(parcel, 8, this.g, false);
        jb3.b(parcel, iA);
    }

    public zzp(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        this.f10719a = str;
        this.f10720b = str2;
        this.f10721c = str3;
        this.d = str4;
        this.e = str5;
        this.f = str6;
        this.g = str7;
    }
}
