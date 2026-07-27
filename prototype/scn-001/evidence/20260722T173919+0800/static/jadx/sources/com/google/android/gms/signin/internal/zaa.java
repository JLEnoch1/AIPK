package com.google.android.gms.signin.internal;

import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.f83;
import defpackage.jb3;

/* JADX INFO: loaded from: classes3.dex */
public final class zaa extends AbstractSafeParcelable implements f83 {
    public static final Parcelable.Creator<zaa> CREATOR = new b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final int f11000a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f11001b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    private Intent f11002c;

    public zaa() {
        this(2, 0, null);
    }

    @Override // defpackage.f83
    public final Status getStatus() {
        return this.f11001b == 0 ? Status.f : Status.j;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int i2 = this.f11000a;
        int iA = jb3.a(parcel);
        jb3.j(parcel, 1, i2);
        jb3.j(parcel, 2, this.f11001b);
        jb3.o(parcel, 3, this.f11002c, i, false);
        jb3.b(parcel, iA);
    }

    zaa(int i, int i2, @Nullable Intent intent) {
        this.f11000a = i;
        this.f11001b = i2;
        this.f11002c = intent;
    }
}
