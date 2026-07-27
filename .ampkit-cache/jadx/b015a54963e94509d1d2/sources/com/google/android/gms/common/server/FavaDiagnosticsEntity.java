package com.google.android.gms.common.server;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.im5;
import defpackage.jb3;

/* JADX INFO: loaded from: classes3.dex */
public class FavaDiagnosticsEntity extends AbstractSafeParcelable implements ReflectedParcelable {

    @NonNull
    public static final Parcelable.Creator<FavaDiagnosticsEntity> CREATOR = new im5();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final int f10568a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final String f10569b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f10570c;

    public FavaDiagnosticsEntity(int i, @NonNull String str, int i2) {
        this.f10568a = i;
        this.f10569b = str;
        this.f10570c = i2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i) {
        int i2 = this.f10568a;
        int iA = jb3.a(parcel);
        jb3.j(parcel, 1, i2);
        jb3.q(parcel, 2, this.f10569b, false);
        jb3.j(parcel, 3, this.f10570c);
        jb3.b(parcel, iA);
    }
}
