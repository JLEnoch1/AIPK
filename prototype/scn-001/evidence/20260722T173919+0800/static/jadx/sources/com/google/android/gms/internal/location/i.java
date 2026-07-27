package com.google.android.gms.internal.location;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ClientIdentity;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.android.gms.location.LocationRequest;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class i implements Parcelable.Creator<zzbd> {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ zzbd createFromParcel(Parcel parcel) {
        int iG = SafeParcelReader.G(parcel);
        List<ClientIdentity> listS = zzbd.i;
        LocationRequest locationRequest = null;
        String strO = null;
        String strO2 = null;
        boolean zV = false;
        boolean zV2 = false;
        boolean zV3 = false;
        while (parcel.dataPosition() < iG) {
            int iY = SafeParcelReader.y(parcel);
            int iU = SafeParcelReader.u(iY);
            if (iU != 1) {
                switch (iU) {
                    case 5:
                        listS = SafeParcelReader.s(parcel, iY, ClientIdentity.CREATOR);
                        break;
                    case 6:
                        strO = SafeParcelReader.o(parcel, iY);
                        break;
                    case 7:
                        zV = SafeParcelReader.v(parcel, iY);
                        break;
                    case 8:
                        zV2 = SafeParcelReader.v(parcel, iY);
                        break;
                    case 9:
                        zV3 = SafeParcelReader.v(parcel, iY);
                        break;
                    case 10:
                        strO2 = SafeParcelReader.o(parcel, iY);
                        break;
                    default:
                        SafeParcelReader.F(parcel, iY);
                        break;
                }
            } else {
                locationRequest = (LocationRequest) SafeParcelReader.n(parcel, iY, LocationRequest.CREATOR);
            }
        }
        SafeParcelReader.t(parcel, iG);
        return new zzbd(locationRequest, listS, strO, zV, zV2, zV3, strO2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ zzbd[] newArray(int i) {
        return new zzbd[i];
    }
}
