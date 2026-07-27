package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.jb3;
import defpackage.ov5;

/* JADX INFO: loaded from: classes3.dex */
public final class zzbt extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzbt> CREATOR = new ov5();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float[] f10935a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f10936b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f10937c;

    public zzbt(float[] fArr, int i, boolean z) {
        this.f10935a = fArr;
        this.f10936b = i;
        this.f10937c = z;
    }

    public final float[] A() {
        return this.f10935a;
    }

    public final int q() {
        return this.f10936b;
    }

    public final boolean w() {
        return this.f10937c;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        float[] fArr = this.f10935a;
        int iA = jb3.a(parcel);
        jb3.h(parcel, 1, fArr, false);
        jb3.j(parcel, 2, this.f10936b);
        jb3.c(parcel, 3, this.f10937c);
        jb3.b(parcel, iA);
    }
}
