package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.jb3;
import defpackage.vv5;

/* JADX INFO: loaded from: classes3.dex */
public final class zzau extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzau> CREATOR = new vv5();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f10914a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    private final String f10915b;

    public zzau(int i, @Nullable String str) {
        this.f10914a = i;
        this.f10915b = str;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int i2 = this.f10914a;
        int iA = jb3.a(parcel);
        jb3.j(parcel, 1, i2);
        jb3.q(parcel, 2, this.f10915b, false);
        jb3.b(parcel, iA);
    }
}
