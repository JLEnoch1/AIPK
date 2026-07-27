package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.jb3;
import defpackage.ju5;

/* JADX INFO: loaded from: classes3.dex */
public final class zzan extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzan> CREATOR = new ju5();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f10894a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f10895b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f10896c;
    private final int d;
    private final int e;
    private final int f;
    private final boolean g;

    @Nullable
    private final String h;

    public zzan(int i, int i2, int i3, int i4, int i5, int i6, boolean z, @Nullable String str) {
        this.f10894a = i;
        this.f10895b = i2;
        this.f10896c = i3;
        this.d = i4;
        this.e = i5;
        this.f = i6;
        this.g = z;
        this.h = str;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int i2 = this.f10894a;
        int iA = jb3.a(parcel);
        jb3.j(parcel, 1, i2);
        jb3.j(parcel, 2, this.f10895b);
        jb3.j(parcel, 3, this.f10896c);
        jb3.j(parcel, 4, this.d);
        jb3.j(parcel, 5, this.e);
        jb3.j(parcel, 6, this.f);
        jb3.c(parcel, 7, this.g);
        jb3.q(parcel, 8, this.h, false);
        jb3.b(parcel, iA);
    }
}
