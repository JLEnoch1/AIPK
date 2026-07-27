package com.google.android.gms.common;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.jb3;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class zzq extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzq> CREATOR = new t();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f10600a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    private final String f10601b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f10602c;
    private final int d;

    zzq(boolean z, String str, int i, int i2) {
        this.f10600a = z;
        this.f10601b = str;
        this.f10602c = v.a(i) - 1;
        this.d = h.a(i2) - 1;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = jb3.a(parcel);
        jb3.c(parcel, 1, this.f10600a);
        jb3.q(parcel, 2, this.f10601b, false);
        jb3.j(parcel, 3, this.f10602c);
        jb3.j(parcel, 4, this.d);
        jb3.b(parcel, iA);
    }
}
