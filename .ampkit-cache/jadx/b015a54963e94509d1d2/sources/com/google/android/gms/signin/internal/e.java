package com.google.android.gms.signin.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.android.gms.common.internal.zav;

/* JADX INFO: loaded from: classes3.dex */
public final class e implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iG = SafeParcelReader.G(parcel);
        ConnectionResult connectionResult = null;
        zav zavVar = null;
        int iA = 0;
        while (parcel.dataPosition() < iG) {
            int iY = SafeParcelReader.y(parcel);
            int iU = SafeParcelReader.u(iY);
            if (iU == 1) {
                iA = SafeParcelReader.A(parcel, iY);
            } else if (iU == 2) {
                connectionResult = (ConnectionResult) SafeParcelReader.n(parcel, iY, ConnectionResult.CREATOR);
            } else if (iU != 3) {
                SafeParcelReader.F(parcel, iY);
            } else {
                zavVar = (zav) SafeParcelReader.n(parcel, iY, zav.CREATOR);
            }
        }
        SafeParcelReader.t(parcel, iG);
        return new zak(iA, connectionResult, zavVar);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new zak[i];
    }
}
