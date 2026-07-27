package com.google.android.gms.internal.mlkit_vision_barcode;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.jb3;
import defpackage.rx6;

/* JADX INFO: loaded from: classes3.dex */
public final class zzxw extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzxw> CREATOR = new rx6();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    private final String f10753a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    private final String f10754b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    private final String f10755c;

    @Nullable
    private final String d;

    @Nullable
    private final String e;

    @Nullable
    private final String f;

    @Nullable
    private final String g;

    public zzxw(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7) {
        this.f10753a = str;
        this.f10754b = str2;
        this.f10755c = str3;
        this.d = str4;
        this.e = str5;
        this.f = str6;
        this.g = str7;
    }

    @Nullable
    public final String A() {
        return this.f;
    }

    @Nullable
    public final String D() {
        return this.e;
    }

    @Nullable
    public final String E() {
        return this.f10755c;
    }

    @Nullable
    public final String F() {
        return this.f10754b;
    }

    @Nullable
    public final String H() {
        return this.g;
    }

    @Nullable
    public final String q() {
        return this.d;
    }

    @Nullable
    public final String w() {
        return this.f10753a;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        String str = this.f10753a;
        int iA = jb3.a(parcel);
        jb3.q(parcel, 1, str, false);
        jb3.q(parcel, 2, this.f10754b, false);
        jb3.q(parcel, 3, this.f10755c, false);
        jb3.q(parcel, 4, this.d, false);
        jb3.q(parcel, 5, this.e, false);
        jb3.q(parcel, 6, this.f, false);
        jb3.q(parcel, 7, this.g, false);
        jb3.b(parcel, iA);
    }
}
