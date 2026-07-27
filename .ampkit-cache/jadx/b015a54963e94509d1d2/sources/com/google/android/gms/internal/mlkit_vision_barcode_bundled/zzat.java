package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.jb3;
import defpackage.tv5;

/* JADX INFO: loaded from: classes3.dex */
public final class zzat extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzat> CREATOR = new tv5();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    private final String f10911a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    private final String f10912b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    private final String f10913c;

    @Nullable
    private final String d;

    @Nullable
    private final String e;

    @Nullable
    private final String f;

    @Nullable
    private final String g;

    public zzat(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7) {
        this.f10911a = str;
        this.f10912b = str2;
        this.f10913c = str3;
        this.d = str4;
        this.e = str5;
        this.f = str6;
        this.g = str7;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        String str = this.f10911a;
        int iA = jb3.a(parcel);
        jb3.q(parcel, 1, str, false);
        jb3.q(parcel, 2, this.f10912b, false);
        jb3.q(parcel, 3, this.f10913c, false);
        jb3.q(parcel, 4, this.d, false);
        jb3.q(parcel, 5, this.e, false);
        jb3.q(parcel, 6, this.f, false);
        jb3.q(parcel, 7, this.g, false);
        jb3.b(parcel, iA);
    }
}
