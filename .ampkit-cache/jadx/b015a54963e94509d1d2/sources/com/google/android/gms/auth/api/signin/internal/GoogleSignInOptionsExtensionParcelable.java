package com.google.android.gms.auth.api.signin.internal;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.jb3;

/* JADX INFO: loaded from: classes3.dex */
public class GoogleSignInOptionsExtensionParcelable extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<GoogleSignInOptionsExtensionParcelable> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final int f10322a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f10323b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Bundle f10324c;

    GoogleSignInOptionsExtensionParcelable(int i, int i2, Bundle bundle) {
        this.f10322a = i;
        this.f10323b = i2;
        this.f10324c = bundle;
    }

    public int getType() {
        return this.f10323b;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i) {
        int iA = jb3.a(parcel);
        jb3.j(parcel, 1, this.f10322a);
        jb3.j(parcel, 2, getType());
        jb3.d(parcel, 3, this.f10324c, false);
        jb3.b(parcel, iA);
    }
}
