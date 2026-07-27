package com.google.android.gms.internal.mlkit_vision_barcode;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.jb3;
import defpackage.xx6;

/* JADX INFO: loaded from: classes3.dex */
public final class zzm extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzm> CREATOR = new xx6();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f10711a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f10712b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f10713c;
    public String d;
    public String e;
    public String f;
    public String g;
    public String h;
    public String i;
    public String j;
    public String k;
    public String l;
    public String m;
    public String n;

    public zzm() {
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = jb3.a(parcel);
        jb3.q(parcel, 2, this.f10711a, false);
        jb3.q(parcel, 3, this.f10712b, false);
        jb3.q(parcel, 4, this.f10713c, false);
        jb3.q(parcel, 5, this.d, false);
        jb3.q(parcel, 6, this.e, false);
        jb3.q(parcel, 7, this.f, false);
        jb3.q(parcel, 8, this.g, false);
        jb3.q(parcel, 9, this.h, false);
        jb3.q(parcel, 10, this.i, false);
        jb3.q(parcel, 11, this.j, false);
        jb3.q(parcel, 12, this.k, false);
        jb3.q(parcel, 13, this.l, false);
        jb3.q(parcel, 14, this.m, false);
        jb3.q(parcel, 15, this.n, false);
        jb3.b(parcel, iA);
    }

    public zzm(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14) {
        this.f10711a = str;
        this.f10712b = str2;
        this.f10713c = str3;
        this.d = str4;
        this.e = str5;
        this.f = str6;
        this.g = str7;
        this.h = str8;
        this.i = str9;
        this.j = str10;
        this.k = str11;
        this.l = str12;
        this.m = str13;
        this.n = str14;
    }
}
