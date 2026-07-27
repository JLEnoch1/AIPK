package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.jb3;
import defpackage.xv5;

/* JADX INFO: loaded from: classes3.dex */
public final class zzav extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzav> CREATOR = new xv5();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    private final String f10916a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    private final String f10917b;

    public zzav(@Nullable String str, @Nullable String str2) {
        this.f10916a = str;
        this.f10917b = str2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        String str = this.f10916a;
        int iA = jb3.a(parcel);
        jb3.q(parcel, 1, str, false);
        jb3.q(parcel, 2, this.f10917b, false);
        jb3.b(parcel, iA);
    }
}
