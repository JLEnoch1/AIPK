package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.jb3;
import defpackage.lv5;

/* JADX INFO: loaded from: classes3.dex */
public final class zzbr extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzbr> CREATOR = new lv5();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f10932a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final byte[] f10933b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f10934c;
    private final float d;
    private final boolean e;

    public zzbr(boolean z, byte[] bArr, boolean z2, float f, boolean z3) {
        this.f10932a = z;
        this.f10933b = bArr;
        this.f10934c = z2;
        this.d = f;
        this.e = z3;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        boolean z = this.f10932a;
        int iA = jb3.a(parcel);
        jb3.c(parcel, 1, z);
        jb3.e(parcel, 2, this.f10933b, false);
        jb3.c(parcel, 3, this.f10934c);
        jb3.g(parcel, 4, this.d);
        jb3.c(parcel, 5, this.e);
        jb3.b(parcel, iA);
    }
}
