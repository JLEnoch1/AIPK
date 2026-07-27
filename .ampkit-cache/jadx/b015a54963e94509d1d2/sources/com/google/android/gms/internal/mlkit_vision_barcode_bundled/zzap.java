package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.jb3;
import defpackage.mu5;

/* JADX INFO: loaded from: classes3.dex */
public final class zzap extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzap> CREATOR = new mu5();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    private final zzat f10900a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    private final String f10901b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    private final String f10902c;

    @Nullable
    private final zzau[] d;

    @Nullable
    private final zzar[] e;

    @Nullable
    private final String[] f;

    @Nullable
    private final zzam[] g;

    public zzap(@Nullable zzat zzatVar, @Nullable String str, @Nullable String str2, @Nullable zzau[] zzauVarArr, @Nullable zzar[] zzarVarArr, @Nullable String[] strArr, @Nullable zzam[] zzamVarArr) {
        this.f10900a = zzatVar;
        this.f10901b = str;
        this.f10902c = str2;
        this.d = zzauVarArr;
        this.e = zzarVarArr;
        this.f = strArr;
        this.g = zzamVarArr;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        zzat zzatVar = this.f10900a;
        int iA = jb3.a(parcel);
        jb3.o(parcel, 1, zzatVar, i, false);
        jb3.q(parcel, 2, this.f10901b, false);
        jb3.q(parcel, 3, this.f10902c, false);
        jb3.t(parcel, 4, this.d, i, false);
        jb3.t(parcel, 5, this.e, i, false);
        jb3.r(parcel, 6, this.f, false);
        jb3.t(parcel, 7, this.g, i, false);
        jb3.b(parcel, iA);
    }
}
