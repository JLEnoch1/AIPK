package com.google.android.gms.common.internal;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.jb3;

/* JADX INFO: loaded from: classes3.dex */
public final class zzk extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzk> CREATOR = new w();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    Bundle f10533a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    Feature[] f10534b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f10535c;

    @Nullable
    ConnectionTelemetryConfiguration d;

    public zzk() {
    }

    zzk(Bundle bundle, Feature[] featureArr, int i, @Nullable ConnectionTelemetryConfiguration connectionTelemetryConfiguration) {
        this.f10533a = bundle;
        this.f10534b = featureArr;
        this.f10535c = i;
        this.d = connectionTelemetryConfiguration;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = jb3.a(parcel);
        jb3.d(parcel, 1, this.f10533a, false);
        jb3.t(parcel, 2, this.f10534b, i, false);
        jb3.j(parcel, 3, this.f10535c);
        jb3.o(parcel, 4, this.d, i, false);
        jb3.b(parcel, iA);
    }
}
