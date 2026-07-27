package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.jb3;
import defpackage.su5;

/* JADX INFO: loaded from: classes3.dex */
public final class zzar extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzar> CREATOR = new su5();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f10906a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    private final String f10907b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    private final String f10908c;

    @Nullable
    private final String d;

    public zzar(int i, @Nullable String str, @Nullable String str2, @Nullable String str3) {
        this.f10906a = i;
        this.f10907b = str;
        this.f10908c = str2;
        this.d = str3;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int i2 = this.f10906a;
        int iA = jb3.a(parcel);
        jb3.j(parcel, 1, i2);
        jb3.q(parcel, 2, this.f10907b, false);
        jb3.q(parcel, 3, this.f10908c, false);
        jb3.q(parcel, 4, this.d, false);
        jb3.b(parcel, iA);
    }
}
