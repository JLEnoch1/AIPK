package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public final class e implements Parcelable.Creator<LocationSettingsRequest> {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ LocationSettingsRequest createFromParcel(Parcel parcel) {
        int iG = SafeParcelReader.G(parcel);
        ArrayList arrayListS = null;
        zzae zzaeVar = null;
        boolean zV = false;
        boolean zV2 = false;
        while (parcel.dataPosition() < iG) {
            int iY = SafeParcelReader.y(parcel);
            int iU = SafeParcelReader.u(iY);
            if (iU == 1) {
                arrayListS = SafeParcelReader.s(parcel, iY, LocationRequest.CREATOR);
            } else if (iU == 2) {
                zV = SafeParcelReader.v(parcel, iY);
            } else if (iU == 3) {
                zV2 = SafeParcelReader.v(parcel, iY);
            } else if (iU != 5) {
                SafeParcelReader.F(parcel, iY);
            } else {
                zzaeVar = (zzae) SafeParcelReader.n(parcel, iY, zzae.CREATOR);
            }
        }
        SafeParcelReader.t(parcel, iG);
        return new LocationSettingsRequest(arrayListS, zV, zV2, zzaeVar);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ LocationSettingsRequest[] newArray(int i) {
        return new LocationSettingsRequest[i];
    }
}
