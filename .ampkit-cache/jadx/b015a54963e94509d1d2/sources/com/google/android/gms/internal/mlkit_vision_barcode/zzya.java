package com.google.android.gms.internal.mlkit_vision_barcode;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.jb3;
import defpackage.vx6;

/* JADX INFO: loaded from: classes3.dex */
public final class zzya extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzya> CREATOR = new vx6();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    private final String f10762a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    private final String f10763b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f10764c;

    public zzya(@Nullable String str, @Nullable String str2, int i) {
        this.f10762a = str;
        this.f10763b = str2;
        this.f10764c = i;
    }

    @Nullable
    public final String A() {
        return this.f10762a;
    }

    public final int q() {
        return this.f10764c;
    }

    @Nullable
    public final String w() {
        return this.f10763b;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        String str = this.f10762a;
        int iA = jb3.a(parcel);
        jb3.q(parcel, 1, str, false);
        jb3.q(parcel, 2, this.f10763b, false);
        jb3.j(parcel, 3, this.f10764c);
        jb3.b(parcel, iA);
    }
}
