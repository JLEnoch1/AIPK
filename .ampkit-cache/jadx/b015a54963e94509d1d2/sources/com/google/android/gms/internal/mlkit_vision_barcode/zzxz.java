package com.google.android.gms.internal.mlkit_vision_barcode;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.jb3;
import defpackage.ux6;

/* JADX INFO: loaded from: classes3.dex */
public final class zzxz extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzxz> CREATOR = new ux6();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    private final String f10760a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    private final String f10761b;

    public zzxz(@Nullable String str, @Nullable String str2) {
        this.f10760a = str;
        this.f10761b = str2;
    }

    @Nullable
    public final String q() {
        return this.f10760a;
    }

    @Nullable
    public final String w() {
        return this.f10761b;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        String str = this.f10760a;
        int iA = jb3.a(parcel);
        jb3.q(parcel, 1, str, false);
        jb3.q(parcel, 2, this.f10761b, false);
        jb3.b(parcel, iA);
    }
}
