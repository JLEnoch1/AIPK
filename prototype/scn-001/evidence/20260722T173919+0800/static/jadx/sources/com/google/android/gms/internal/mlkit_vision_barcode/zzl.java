package com.google.android.gms.internal.mlkit_vision_barcode;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.ax6;
import defpackage.jb3;

/* JADX INFO: loaded from: classes3.dex */
public final class zzl extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzl> CREATOR = new ax6();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public zzp f10708a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f10709b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f10710c;
    public zzq[] d;
    public zzn[] e;
    public String[] f;
    public zzi[] g;

    public zzl() {
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = jb3.a(parcel);
        jb3.o(parcel, 2, this.f10708a, i, false);
        jb3.q(parcel, 3, this.f10709b, false);
        jb3.q(parcel, 4, this.f10710c, false);
        jb3.t(parcel, 5, this.d, i, false);
        jb3.t(parcel, 6, this.e, i, false);
        jb3.r(parcel, 7, this.f, false);
        jb3.t(parcel, 8, this.g, i, false);
        jb3.b(parcel, iA);
    }

    public zzl(zzp zzpVar, String str, String str2, zzq[] zzqVarArr, zzn[] zznVarArr, String[] strArr, zzi[] zziVarArr) {
        this.f10708a = zzpVar;
        this.f10709b = str;
        this.f10710c = str2;
        this.d = zzqVarArr;
        this.e = zznVarArr;
        this.f = strArr;
        this.g = zziVarArr;
    }
}
