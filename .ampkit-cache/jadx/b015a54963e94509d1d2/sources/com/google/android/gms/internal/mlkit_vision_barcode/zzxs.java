package com.google.android.gms.internal.mlkit_vision_barcode;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.jb3;
import defpackage.jx6;

/* JADX INFO: loaded from: classes3.dex */
public final class zzxs extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzxs> CREATOR = new jx6();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    private final zzxw f10742a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    private final String f10743b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    private final String f10744c;

    @Nullable
    private final zzxx[] d;

    @Nullable
    private final zzxu[] e;

    @Nullable
    private final String[] f;

    @Nullable
    private final zzxp[] g;

    public zzxs(@Nullable zzxw zzxwVar, @Nullable String str, @Nullable String str2, @Nullable zzxx[] zzxxVarArr, @Nullable zzxu[] zzxuVarArr, @Nullable String[] strArr, @Nullable zzxp[] zzxpVarArr) {
        this.f10742a = zzxwVar;
        this.f10743b = str;
        this.f10744c = str2;
        this.d = zzxxVarArr;
        this.e = zzxuVarArr;
        this.f = strArr;
        this.g = zzxpVarArr;
    }

    @Nullable
    public final String A() {
        return this.f10744c;
    }

    @Nullable
    public final zzxp[] D() {
        return this.g;
    }

    @Nullable
    public final zzxu[] E() {
        return this.e;
    }

    @Nullable
    public final zzxx[] F() {
        return this.d;
    }

    @Nullable
    public final String[] H() {
        return this.f;
    }

    @Nullable
    public final zzxw q() {
        return this.f10742a;
    }

    @Nullable
    public final String w() {
        return this.f10743b;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = jb3.a(parcel);
        jb3.o(parcel, 1, this.f10742a, i, false);
        jb3.q(parcel, 2, this.f10743b, false);
        jb3.q(parcel, 3, this.f10744c, false);
        jb3.t(parcel, 4, this.d, i, false);
        jb3.t(parcel, 5, this.e, i, false);
        jb3.r(parcel, 6, this.f, false);
        jb3.t(parcel, 7, this.g, i, false);
        jb3.b(parcel, iA);
    }
}
