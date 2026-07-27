package com.google.android.gms.internal.mlkit_vision_barcode;

import android.graphics.Point;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.gu6;
import defpackage.jb3;

/* JADX INFO: loaded from: classes3.dex */
public final class zzu extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzu> CREATOR = new gu6();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f10731a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f10732b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f10733c;
    public int d;
    public Point[] e;
    public zzn f;
    public zzq g;
    public zzr h;
    public zzt i;
    public zzs j;
    public zzo k;
    public zzk l;
    public zzl m;
    public zzm n;
    public byte[] o;
    public boolean p;
    public double q;

    public zzu() {
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = jb3.a(parcel);
        jb3.j(parcel, 2, this.f10731a);
        jb3.q(parcel, 3, this.f10732b, false);
        jb3.q(parcel, 4, this.f10733c, false);
        jb3.j(parcel, 5, this.d);
        jb3.t(parcel, 6, this.e, i, false);
        jb3.o(parcel, 7, this.f, i, false);
        jb3.o(parcel, 8, this.g, i, false);
        jb3.o(parcel, 9, this.h, i, false);
        jb3.o(parcel, 10, this.i, i, false);
        jb3.o(parcel, 11, this.j, i, false);
        jb3.o(parcel, 12, this.k, i, false);
        jb3.o(parcel, 13, this.l, i, false);
        jb3.o(parcel, 14, this.m, i, false);
        jb3.o(parcel, 15, this.n, i, false);
        jb3.e(parcel, 16, this.o, false);
        jb3.c(parcel, 17, this.p);
        jb3.f(parcel, 18, this.q);
        jb3.b(parcel, iA);
    }

    public zzu(int i, String str, String str2, int i2, Point[] pointArr, zzn zznVar, zzq zzqVar, zzr zzrVar, zzt zztVar, zzs zzsVar, zzo zzoVar, zzk zzkVar, zzl zzlVar, zzm zzmVar, byte[] bArr, boolean z, double d) {
        this.f10731a = i;
        this.f10732b = str;
        this.o = bArr;
        this.f10733c = str2;
        this.d = i2;
        this.e = pointArr;
        this.p = z;
        this.q = d;
        this.f = zznVar;
        this.g = zzqVar;
        this.h = zzrVar;
        this.i = zztVar;
        this.j = zzsVar;
        this.k = zzoVar;
        this.l = zzkVar;
        this.m = zzlVar;
        this.n = zzmVar;
    }
}
