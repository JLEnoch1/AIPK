package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.jb3;
import defpackage.lu5;

/* JADX INFO: loaded from: classes3.dex */
public final class zzao extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzao> CREATOR = new lu5();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    private final String f10897a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    private final String f10898b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    private final String f10899c;

    @Nullable
    private final String d;

    @Nullable
    private final String e;

    @Nullable
    private final zzan f;

    @Nullable
    private final zzan g;

    public zzao(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable zzan zzanVar, @Nullable zzan zzanVar2) {
        this.f10897a = str;
        this.f10898b = str2;
        this.f10899c = str3;
        this.d = str4;
        this.e = str5;
        this.f = zzanVar;
        this.g = zzanVar2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        String str = this.f10897a;
        int iA = jb3.a(parcel);
        jb3.q(parcel, 1, str, false);
        jb3.q(parcel, 2, this.f10898b, false);
        jb3.q(parcel, 3, this.f10899c, false);
        jb3.q(parcel, 4, this.d, false);
        jb3.q(parcel, 5, this.e, false);
        jb3.o(parcel, 6, this.f, i, false);
        jb3.o(parcel, 7, this.g, i, false);
        jb3.b(parcel, iA);
    }
}
