package com.google.android.gms.internal.mlkit_vision_barcode;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.jb3;
import defpackage.tx6;

/* JADX INFO: loaded from: classes3.dex */
public final class zzxy extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzxy> CREATOR = new tx6();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    private final String f10758a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    private final String f10759b;

    public zzxy(@Nullable String str, @Nullable String str2) {
        this.f10758a = str;
        this.f10759b = str2;
    }

    @Nullable
    public final String q() {
        return this.f10758a;
    }

    @Nullable
    public final String w() {
        return this.f10759b;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        String str = this.f10758a;
        int iA = jb3.a(parcel);
        jb3.q(parcel, 1, str, false);
        jb3.q(parcel, 2, this.f10759b, false);
        jb3.b(parcel, iA);
    }
}
