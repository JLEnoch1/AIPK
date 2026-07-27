package com.google.android.gms.common.server.converter;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.server.response.FastJsonResponse;
import defpackage.jb3;

/* JADX INFO: loaded from: classes3.dex */
public final class zaa extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zaa> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final int f10574a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final StringToIntConverter f10575b;

    zaa(int i, StringToIntConverter stringToIntConverter) {
        this.f10574a = i;
        this.f10575b = stringToIntConverter;
    }

    public static zaa d(FastJsonResponse.a aVar) {
        if (aVar instanceof StringToIntConverter) {
            return new zaa((StringToIntConverter) aVar);
        }
        throw new IllegalArgumentException("Unsupported safe parcelable field converter class.");
    }

    public final FastJsonResponse.a q() {
        StringToIntConverter stringToIntConverter = this.f10575b;
        if (stringToIntConverter != null) {
            return stringToIntConverter;
        }
        throw new IllegalStateException("There was no converter wrapped in this ConverterWrapper.");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int i2 = this.f10574a;
        int iA = jb3.a(parcel);
        jb3.j(parcel, 1, i2);
        jb3.o(parcel, 2, this.f10575b, i, false);
        jb3.b(parcel, iA);
    }

    private zaa(StringToIntConverter stringToIntConverter) {
        this.f10574a = 1;
        this.f10575b = stringToIntConverter;
    }
}
