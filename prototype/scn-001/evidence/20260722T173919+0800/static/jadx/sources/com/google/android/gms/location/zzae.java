package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.jb3;

/* JADX INFO: loaded from: classes3.dex */
public final class zzae extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzae> CREATOR = new d();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f10988a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f10989b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f10990c;

    zzae(String str, String str2, String str3) {
        this.f10990c = str;
        this.f10988a = str2;
        this.f10989b = str3;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = jb3.a(parcel);
        jb3.q(parcel, 1, this.f10988a, false);
        jb3.q(parcel, 2, this.f10989b, false);
        jb3.q(parcel, 5, this.f10990c, false);
        jb3.b(parcel, iA);
    }
}
