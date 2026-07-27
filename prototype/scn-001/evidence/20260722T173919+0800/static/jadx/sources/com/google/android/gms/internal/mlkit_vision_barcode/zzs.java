package com.google.android.gms.internal.mlkit_vision_barcode;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.jb3;
import defpackage.yq5;

/* JADX INFO: loaded from: classes3.dex */
public final class zzs extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzs> CREATOR = new yq5();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f10726a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f10727b;

    public zzs() {
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = jb3.a(parcel);
        jb3.q(parcel, 2, this.f10726a, false);
        jb3.q(parcel, 3, this.f10727b, false);
        jb3.b(parcel, iA);
    }

    public zzs(String str, String str2) {
        this.f10726a = str;
        this.f10727b = str2;
    }
}
