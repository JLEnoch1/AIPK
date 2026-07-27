package com.google.android.gms.internal.mlkit_vision_barcode;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.jb3;
import defpackage.tq5;

/* JADX INFO: loaded from: classes3.dex */
public final class zzr extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzr> CREATOR = new tq5();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f10724a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f10725b;

    public zzr() {
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = jb3.a(parcel);
        jb3.q(parcel, 2, this.f10724a, false);
        jb3.q(parcel, 3, this.f10725b, false);
        jb3.b(parcel, iA);
    }

    public zzr(String str, String str2) {
        this.f10724a = str;
        this.f10725b = str2;
    }
}
