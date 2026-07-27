package com.google.mlkit.vision.common.internal;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.a46;
import defpackage.jb3;

/* JADX INFO: loaded from: classes4.dex */
public class VisionImageMetadataParcel extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<VisionImageMetadataParcel> CREATOR = new a46();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f11629a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f11630b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f11631c;
    public final int d;
    public final int e;

    public VisionImageMetadataParcel(int i, int i2, int i3, long j, int i4) {
        this.f11629a = i;
        this.f11630b = i2;
        this.e = i3;
        this.f11631c = j;
        this.d = i4;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i) {
        int iA = jb3.a(parcel);
        jb3.j(parcel, 1, this.f11629a);
        jb3.j(parcel, 2, this.f11630b);
        jb3.j(parcel, 3, this.e);
        jb3.l(parcel, 4, this.f11631c);
        jb3.j(parcel, 5, this.d);
        jb3.b(parcel, iA);
    }
}
