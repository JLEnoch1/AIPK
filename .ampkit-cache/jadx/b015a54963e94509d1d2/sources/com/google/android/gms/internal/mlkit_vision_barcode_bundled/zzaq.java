package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.jb3;
import defpackage.pu5;

/* JADX INFO: loaded from: classes3.dex */
public final class zzaq extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzaq> CREATOR = new pu5();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    private final String f10903a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    private final String f10904b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    private final String f10905c;

    @Nullable
    private final String d;

    @Nullable
    private final String e;

    @Nullable
    private final String f;

    @Nullable
    private final String g;

    @Nullable
    private final String h;

    @Nullable
    private final String i;

    @Nullable
    private final String j;

    @Nullable
    private final String k;

    @Nullable
    private final String l;

    @Nullable
    private final String m;

    @Nullable
    private final String n;

    public zzaq(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7, @Nullable String str8, @Nullable String str9, @Nullable String str10, @Nullable String str11, @Nullable String str12, @Nullable String str13, @Nullable String str14) {
        this.f10903a = str;
        this.f10904b = str2;
        this.f10905c = str3;
        this.d = str4;
        this.e = str5;
        this.f = str6;
        this.g = str7;
        this.h = str8;
        this.i = str9;
        this.j = str10;
        this.k = str11;
        this.l = str12;
        this.m = str13;
        this.n = str14;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        String str = this.f10903a;
        int iA = jb3.a(parcel);
        jb3.q(parcel, 1, str, false);
        jb3.q(parcel, 2, this.f10904b, false);
        jb3.q(parcel, 3, this.f10905c, false);
        jb3.q(parcel, 4, this.d, false);
        jb3.q(parcel, 5, this.e, false);
        jb3.q(parcel, 6, this.f, false);
        jb3.q(parcel, 7, this.g, false);
        jb3.q(parcel, 8, this.h, false);
        jb3.q(parcel, 9, this.i, false);
        jb3.q(parcel, 10, this.j, false);
        jb3.q(parcel, 11, this.k, false);
        jb3.q(parcel, 12, this.l, false);
        jb3.q(parcel, 13, this.m, false);
        jb3.q(parcel, 14, this.n, false);
        jb3.b(parcel, iA);
    }
}
