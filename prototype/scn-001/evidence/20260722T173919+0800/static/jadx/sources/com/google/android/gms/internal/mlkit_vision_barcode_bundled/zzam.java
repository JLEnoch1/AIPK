package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.jb3;
import defpackage.yr5;

/* JADX INFO: loaded from: classes3.dex */
public final class zzam extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzam> CREATOR = new yr5();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f10892a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String[] f10893b;

    public zzam(int i, String[] strArr) {
        this.f10892a = i;
        this.f10893b = strArr;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = jb3.a(parcel);
        jb3.j(parcel, 1, this.f10892a);
        jb3.r(parcel, 2, this.f10893b, false);
        jb3.b(parcel, iA);
    }
}
