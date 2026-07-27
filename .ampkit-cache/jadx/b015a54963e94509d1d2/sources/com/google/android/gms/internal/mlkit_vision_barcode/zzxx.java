package com.google.android.gms.internal.mlkit_vision_barcode;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.jb3;
import defpackage.sx6;

/* JADX INFO: loaded from: classes3.dex */
public final class zzxx extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzxx> CREATOR = new sx6();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f10756a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    private final String f10757b;

    public zzxx(int i, @Nullable String str) {
        this.f10756a = i;
        this.f10757b = str;
    }

    public final int q() {
        return this.f10756a;
    }

    @Nullable
    public final String w() {
        return this.f10757b;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = jb3.a(parcel);
        jb3.j(parcel, 1, this.f10756a);
        jb3.q(parcel, 2, this.f10757b, false);
        jb3.b(parcel, iA);
    }
}
