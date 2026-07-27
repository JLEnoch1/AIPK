package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import android.graphics.Point;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.ft5;
import defpackage.jb3;

/* JADX INFO: loaded from: classes3.dex */
public final class zzay extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzay> CREATOR = new ft5();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f10923a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    private final String f10924b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    private final String f10925c;

    @Nullable
    private final byte[] d;

    @Nullable
    private final Point[] e;
    private final int f;

    @Nullable
    private final zzar g;

    @Nullable
    private final zzau h;

    @Nullable
    private final zzav i;

    @Nullable
    private final zzax j;

    @Nullable
    private final zzaw k;

    @Nullable
    private final zzas l;

    @Nullable
    private final zzao m;

    @Nullable
    private final zzap n;

    @Nullable
    private final zzaq o;

    public zzay(int i, @Nullable String str, @Nullable String str2, @Nullable byte[] bArr, @Nullable Point[] pointArr, int i2, @Nullable zzar zzarVar, @Nullable zzau zzauVar, @Nullable zzav zzavVar, @Nullable zzax zzaxVar, @Nullable zzaw zzawVar, @Nullable zzas zzasVar, @Nullable zzao zzaoVar, @Nullable zzap zzapVar, @Nullable zzaq zzaqVar) {
        this.f10923a = i;
        this.f10924b = str;
        this.f10925c = str2;
        this.d = bArr;
        this.e = pointArr;
        this.f = i2;
        this.g = zzarVar;
        this.h = zzauVar;
        this.i = zzavVar;
        this.j = zzaxVar;
        this.k = zzawVar;
        this.l = zzasVar;
        this.m = zzaoVar;
        this.n = zzapVar;
        this.o = zzaqVar;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int i2 = this.f10923a;
        int iA = jb3.a(parcel);
        jb3.j(parcel, 1, i2);
        jb3.q(parcel, 2, this.f10924b, false);
        jb3.q(parcel, 3, this.f10925c, false);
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
