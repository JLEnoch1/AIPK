package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.jb3;
import defpackage.rv5;

/* JADX INFO: loaded from: classes3.dex */
public final class zzbv extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzbv> CREATOR = new rv5();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float[] f10938a;

    public zzbv(float[] fArr) {
        this.f10938a = fArr;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        float[] fArr = this.f10938a;
        int iA = jb3.a(parcel);
        jb3.h(parcel, 1, fArr, false);
        jb3.b(parcel, iA);
    }
}
