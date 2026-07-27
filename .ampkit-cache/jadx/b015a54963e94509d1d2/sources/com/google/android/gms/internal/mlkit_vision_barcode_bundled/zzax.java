package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.jb3;
import defpackage.nw5;

/* JADX INFO: loaded from: classes3.dex */
public final class zzax extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzax> CREATOR = new nw5();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    private final String f10920a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    private final String f10921b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f10922c;

    public zzax(@Nullable String str, @Nullable String str2, int i) {
        this.f10920a = str;
        this.f10921b = str2;
        this.f10922c = i;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        String str = this.f10920a;
        int iA = jb3.a(parcel);
        jb3.q(parcel, 1, str, false);
        jb3.q(parcel, 2, this.f10921b, false);
        jb3.j(parcel, 3, this.f10922c);
        jb3.b(parcel, iA);
    }
}
