package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: loaded from: classes3.dex */
public final class a implements Parcelable.Creator<LocationAvailability> {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ LocationAvailability createFromParcel(Parcel parcel) {
        int iG = SafeParcelReader.G(parcel);
        long jB = 0;
        zzaj[] zzajVarArr = null;
        int iA = 1000;
        int iA2 = 1;
        int iA3 = 1;
        while (parcel.dataPosition() < iG) {
            int iY = SafeParcelReader.y(parcel);
            int iU = SafeParcelReader.u(iY);
            if (iU == 1) {
                iA2 = SafeParcelReader.A(parcel, iY);
            } else if (iU == 2) {
                iA3 = SafeParcelReader.A(parcel, iY);
            } else if (iU == 3) {
                jB = SafeParcelReader.B(parcel, iY);
            } else if (iU == 4) {
                iA = SafeParcelReader.A(parcel, iY);
            } else if (iU != 5) {
                SafeParcelReader.F(parcel, iY);
            } else {
                zzajVarArr = (zzaj[]) SafeParcelReader.r(parcel, iY, zzaj.CREATOR);
            }
        }
        SafeParcelReader.t(parcel, iG);
        return new LocationAvailability(iA, iA2, iA3, jB, zzajVarArr);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ LocationAvailability[] newArray(int i) {
        return new LocationAvailability[i];
    }
}
