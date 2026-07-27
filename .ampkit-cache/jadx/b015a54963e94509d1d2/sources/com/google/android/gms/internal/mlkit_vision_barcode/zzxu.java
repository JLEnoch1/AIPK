package com.google.android.gms.internal.mlkit_vision_barcode;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.jb3;
import defpackage.lx6;

/* JADX INFO: loaded from: classes3.dex */
public final class zzxu extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzxu> CREATOR = new lx6();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f10748a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    private final String f10749b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    private final String f10750c;

    @Nullable
    private final String d;

    public zzxu(int i, @Nullable String str, @Nullable String str2, @Nullable String str3) {
        this.f10748a = i;
        this.f10749b = str;
        this.f10750c = str2;
        this.d = str3;
    }

    @Nullable
    public final String A() {
        return this.d;
    }

    @Nullable
    public final String D() {
        return this.f10750c;
    }

    public final int q() {
        return this.f10748a;
    }

    @Nullable
    public final String w() {
        return this.f10749b;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = jb3.a(parcel);
        jb3.j(parcel, 1, this.f10748a);
        jb3.q(parcel, 2, this.f10749b, false);
        jb3.q(parcel, 3, this.f10750c, false);
        jb3.q(parcel, 4, this.d, false);
        jb3.b(parcel, iA);
    }
}
