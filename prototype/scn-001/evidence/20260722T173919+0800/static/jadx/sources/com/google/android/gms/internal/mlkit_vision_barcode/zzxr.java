package com.google.android.gms.internal.mlkit_vision_barcode;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.ix6;
import defpackage.jb3;

/* JADX INFO: loaded from: classes3.dex */
public final class zzxr extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzxr> CREATOR = new ix6();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    private final String f10739a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    private final String f10740b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    private final String f10741c;

    @Nullable
    private final String d;

    @Nullable
    private final String e;

    @Nullable
    private final zzxq f;

    @Nullable
    private final zzxq g;

    public zzxr(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable zzxq zzxqVar, @Nullable zzxq zzxqVar2) {
        this.f10739a = str;
        this.f10740b = str2;
        this.f10741c = str3;
        this.d = str4;
        this.e = str5;
        this.f = zzxqVar;
        this.g = zzxqVar2;
    }

    @Nullable
    public final String A() {
        return this.f10740b;
    }

    @Nullable
    public final String D() {
        return this.f10741c;
    }

    @Nullable
    public final String E() {
        return this.d;
    }

    @Nullable
    public final String F() {
        return this.e;
    }

    @Nullable
    public final String H() {
        return this.f10739a;
    }

    @Nullable
    public final zzxq q() {
        return this.g;
    }

    @Nullable
    public final zzxq w() {
        return this.f;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        String str = this.f10739a;
        int iA = jb3.a(parcel);
        jb3.q(parcel, 1, str, false);
        jb3.q(parcel, 2, this.f10740b, false);
        jb3.q(parcel, 3, this.f10741c, false);
        jb3.q(parcel, 4, this.d, false);
        jb3.q(parcel, 5, this.e, false);
        jb3.o(parcel, 6, this.f, i, false);
        jb3.o(parcel, 7, this.g, i, false);
        jb3.b(parcel, iA);
    }
}
