package com.google.android.gms.common.internal;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.jb3;
import defpackage.mh6;

/* JADX INFO: loaded from: classes3.dex */
public class ConnectionTelemetryConfiguration extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<ConnectionTelemetryConfiguration> CREATOR = new mh6();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final RootTelemetryConfiguration f10481a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f10482b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f10483c;

    @Nullable
    private final int[] d;
    private final int e;

    @Nullable
    private final int[] f;

    public ConnectionTelemetryConfiguration(@NonNull RootTelemetryConfiguration rootTelemetryConfiguration, boolean z, boolean z2, @Nullable int[] iArr, int i, @Nullable int[] iArr2) {
        this.f10481a = rootTelemetryConfiguration;
        this.f10482b = z;
        this.f10483c = z2;
        this.d = iArr;
        this.e = i;
        this.f = iArr2;
    }

    @Nullable
    public int[] A() {
        return this.f;
    }

    public boolean D() {
        return this.f10482b;
    }

    public boolean E() {
        return this.f10483c;
    }

    @NonNull
    public final RootTelemetryConfiguration F() {
        return this.f10481a;
    }

    public int q() {
        return this.e;
    }

    @Nullable
    public int[] w() {
        return this.d;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i) {
        int iA = jb3.a(parcel);
        jb3.o(parcel, 1, this.f10481a, i, false);
        jb3.c(parcel, 2, D());
        jb3.c(parcel, 3, E());
        jb3.k(parcel, 4, w(), false);
        jb3.j(parcel, 5, q());
        jb3.k(parcel, 6, A(), false);
        jb3.b(parcel, iA);
    }
}
