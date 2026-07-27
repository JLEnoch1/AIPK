package com.google.android.gms.internal.mlkit_vision_barcode;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.hx6;
import defpackage.jb3;

/* JADX INFO: loaded from: classes3.dex */
public final class zzxq extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzxq> CREATOR = new hx6();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f10736a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f10737b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f10738c;
    private final int d;
    private final int e;
    private final int f;
    private final boolean g;

    @Nullable
    private final String h;

    public zzxq(int i, int i2, int i3, int i4, int i5, int i6, boolean z, @Nullable String str) {
        this.f10736a = i;
        this.f10737b = i2;
        this.f10738c = i3;
        this.d = i4;
        this.e = i5;
        this.f = i6;
        this.g = z;
        this.h = str;
    }

    public final int A() {
        return this.e;
    }

    public final int D() {
        return this.f10737b;
    }

    public final int E() {
        return this.f;
    }

    public final int F() {
        return this.f10736a;
    }

    @Nullable
    public final String H() {
        return this.h;
    }

    public final boolean I() {
        return this.g;
    }

    public final int q() {
        return this.f10738c;
    }

    public final int w() {
        return this.d;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = jb3.a(parcel);
        jb3.j(parcel, 1, this.f10736a);
        jb3.j(parcel, 2, this.f10737b);
        jb3.j(parcel, 3, this.f10738c);
        jb3.j(parcel, 4, this.d);
        jb3.j(parcel, 5, this.e);
        jb3.j(parcel, 6, this.f);
        jb3.c(parcel, 7, this.g);
        jb3.q(parcel, 8, this.h, false);
        jb3.b(parcel, iA);
    }
}
