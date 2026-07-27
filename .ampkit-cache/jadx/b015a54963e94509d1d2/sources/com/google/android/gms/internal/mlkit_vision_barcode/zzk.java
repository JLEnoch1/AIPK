package com.google.android.gms.internal.mlkit_vision_barcode;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.jb3;
import defpackage.mw6;

/* JADX INFO: loaded from: classes3.dex */
public final class zzk extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzk> CREATOR = new mw6();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f10705a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f10706b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f10707c;
    public String d;
    public String e;
    public zzj f;
    public zzj g;

    public zzk() {
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = jb3.a(parcel);
        jb3.q(parcel, 2, this.f10705a, false);
        jb3.q(parcel, 3, this.f10706b, false);
        jb3.q(parcel, 4, this.f10707c, false);
        jb3.q(parcel, 5, this.d, false);
        jb3.q(parcel, 6, this.e, false);
        jb3.o(parcel, 7, this.f, i, false);
        jb3.o(parcel, 8, this.g, i, false);
        jb3.b(parcel, iA);
    }

    public zzk(String str, String str2, String str3, String str4, String str5, zzj zzjVar, zzj zzjVar2) {
        this.f10705a = str;
        this.f10706b = str2;
        this.f10707c = str3;
        this.d = str4;
        this.e = str5;
        this.f = zzjVar;
        this.g = zzjVar2;
    }
}
