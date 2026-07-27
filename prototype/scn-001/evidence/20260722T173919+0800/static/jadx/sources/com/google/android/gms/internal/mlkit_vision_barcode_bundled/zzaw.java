package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.jb3;
import defpackage.lw5;

/* JADX INFO: loaded from: classes3.dex */
public final class zzaw extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzaw> CREATOR = new lw5();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    private final String f10918a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    private final String f10919b;

    public zzaw(@Nullable String str, @Nullable String str2) {
        this.f10918a = str;
        this.f10919b = str2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        String str = this.f10918a;
        int iA = jb3.a(parcel);
        jb3.q(parcel, 1, str, false);
        jb3.q(parcel, 2, this.f10919b, false);
        jb3.b(parcel, iA);
    }
}
