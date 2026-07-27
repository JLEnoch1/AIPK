package com.google.android.gms.common.server.response;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.server.response.FastJsonResponse;
import defpackage.jb3;

/* JADX INFO: loaded from: classes3.dex */
public final class zam extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zam> CREATOR = new b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final int f10588a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final String f10589b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final FastJsonResponse.Field f10590c;

    zam(int i, String str, FastJsonResponse.Field field) {
        this.f10588a = i;
        this.f10589b = str;
        this.f10590c = field;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int i2 = this.f10588a;
        int iA = jb3.a(parcel);
        jb3.j(parcel, 1, i2);
        jb3.q(parcel, 2, this.f10589b, false);
        jb3.o(parcel, 3, this.f10590c, i, false);
        jb3.b(parcel, iA);
    }

    zam(String str, FastJsonResponse.Field field) {
        this.f10588a = 1;
        this.f10589b = str;
        this.f10590c = field;
    }
}
