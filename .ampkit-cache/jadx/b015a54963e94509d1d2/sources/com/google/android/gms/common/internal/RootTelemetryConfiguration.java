package com.google.android.gms.common.internal;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.jb3;
import defpackage.sr5;

/* JADX INFO: loaded from: classes3.dex */
public class RootTelemetryConfiguration extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<RootTelemetryConfiguration> CREATOR = new sr5();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f10492a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f10493b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f10494c;
    private final int d;
    private final int e;

    public RootTelemetryConfiguration(int i, boolean z, boolean z2, int i2, int i3) {
        this.f10492a = i;
        this.f10493b = z;
        this.f10494c = z2;
        this.d = i2;
        this.e = i3;
    }

    public boolean A() {
        return this.f10493b;
    }

    public boolean D() {
        return this.f10494c;
    }

    public int E() {
        return this.f10492a;
    }

    public int q() {
        return this.d;
    }

    public int w() {
        return this.e;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i) {
        int iA = jb3.a(parcel);
        jb3.j(parcel, 1, E());
        jb3.c(parcel, 2, A());
        jb3.c(parcel, 3, D());
        jb3.j(parcel, 4, q());
        jb3.j(parcel, 5, w());
        jb3.b(parcel, iA);
    }
}
