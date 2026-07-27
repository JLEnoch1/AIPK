package com.google.android.gms.internal.mlkit_vision_barcode;

import android.graphics.Point;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.fx6;
import defpackage.jb3;

/* JADX INFO: loaded from: classes3.dex */
public final class zzyb extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzyb> CREATOR = new fx6();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f10765a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    private final String f10766b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    private final String f10767c;

    @Nullable
    private final byte[] d;

    @Nullable
    private final Point[] e;
    private final int f;

    @Nullable
    private final zzxu g;

    @Nullable
    private final zzxx h;

    @Nullable
    private final zzxy i;

    @Nullable
    private final zzya j;

    @Nullable
    private final zzxz k;

    @Nullable
    private final zzxv l;

    @Nullable
    private final zzxr m;

    @Nullable
    private final zzxs n;

    @Nullable
    private final zzxt o;

    public zzyb(int i, @Nullable String str, @Nullable String str2, @Nullable byte[] bArr, @Nullable Point[] pointArr, int i2, @Nullable zzxu zzxuVar, @Nullable zzxx zzxxVar, @Nullable zzxy zzxyVar, @Nullable zzya zzyaVar, @Nullable zzxz zzxzVar, @Nullable zzxv zzxvVar, @Nullable zzxr zzxrVar, @Nullable zzxs zzxsVar, @Nullable zzxt zzxtVar) {
        this.f10765a = i;
        this.f10766b = str;
        this.f10767c = str2;
        this.d = bArr;
        this.e = pointArr;
        this.f = i2;
        this.g = zzxuVar;
        this.h = zzxxVar;
        this.i = zzxyVar;
        this.j = zzyaVar;
        this.k = zzxzVar;
        this.l = zzxvVar;
        this.m = zzxrVar;
        this.n = zzxsVar;
        this.o = zzxtVar;
    }

    @Nullable
    public final zzxr A() {
        return this.m;
    }

    @Nullable
    public final zzxs D() {
        return this.n;
    }

    @Nullable
    public final zzxt E() {
        return this.o;
    }

    @Nullable
    public final zzxu F() {
        return this.g;
    }

    @Nullable
    public final zzxv H() {
        return this.l;
    }

    @Nullable
    public final zzxx I() {
        return this.h;
    }

    @Nullable
    public final zzxy J() {
        return this.i;
    }

    @Nullable
    public final zzxz S() {
        return this.k;
    }

    @Nullable
    public final zzya T() {
        return this.j;
    }

    @Nullable
    public final String U() {
        return this.f10766b;
    }

    @Nullable
    public final String V() {
        return this.f10767c;
    }

    @Nullable
    public final byte[] b0() {
        return this.d;
    }

    @Nullable
    public final Point[] k0() {
        return this.e;
    }

    public final int q() {
        return this.f10765a;
    }

    public final int w() {
        return this.f;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = jb3.a(parcel);
        jb3.j(parcel, 1, this.f10765a);
        jb3.q(parcel, 2, this.f10766b, false);
        jb3.q(parcel, 3, this.f10767c, false);
        jb3.e(parcel, 4, this.d, false);
        jb3.t(parcel, 5, this.e, i, false);
        jb3.j(parcel, 6, this.f);
        jb3.o(parcel, 7, this.g, i, false);
        jb3.o(parcel, 8, this.h, i, false);
        jb3.o(parcel, 9, this.i, i, false);
        jb3.o(parcel, 10, this.j, i, false);
        jb3.o(parcel, 11, this.k, i, false);
        jb3.o(parcel, 12, this.l, i, false);
        jb3.o(parcel, 13, this.m, i, false);
        jb3.o(parcel, 14, this.n, i, false);
        jb3.o(parcel, 15, this.o, i, false);
        jb3.b(parcel, iA);
    }
}
