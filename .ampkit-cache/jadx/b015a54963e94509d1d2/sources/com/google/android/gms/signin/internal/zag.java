package com.google.android.gms.signin.internal;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.f83;
import defpackage.jb3;
import defpackage.no5;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class zag extends AbstractSafeParcelable implements f83 {
    public static final Parcelable.Creator<zag> CREATOR = new no5();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f11003a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    private final String f11004b;

    public zag(List list, @Nullable String str) {
        this.f11003a = list;
        this.f11004b = str;
    }

    @Override // defpackage.f83
    public final Status getStatus() {
        return this.f11004b != null ? Status.f : Status.j;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        List list = this.f11003a;
        int iA = jb3.a(parcel);
        jb3.s(parcel, 1, list, false);
        jb3.q(parcel, 2, this.f11004b, false);
        jb3.b(parcel, iA);
    }
}
