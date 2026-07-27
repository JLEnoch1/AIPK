package com.google.android.gms.internal.location;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: loaded from: classes3.dex */
public final class l implements Parcelable.Creator<zzo> {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ zzo createFromParcel(Parcel parcel) {
        int iG = SafeParcelReader.G(parcel);
        zzm zzmVar = null;
        IBinder iBinderZ = null;
        IBinder iBinderZ2 = null;
        int iA = 1;
        while (parcel.dataPosition() < iG) {
            int iY = SafeParcelReader.y(parcel);
            int iU = SafeParcelReader.u(iY);
            if (iU == 1) {
                iA = SafeParcelReader.A(parcel, iY);
            } else if (iU == 2) {
                zzmVar = (zzm) SafeParcelReader.n(parcel, iY, zzm.CREATOR);
            } else if (iU == 3) {
                iBinderZ = SafeParcelReader.z(parcel, iY);
            } else if (iU != 4) {
                SafeParcelReader.F(parcel, iY);
            } else {
                iBinderZ2 = SafeParcelReader.z(parcel, iY);
            }
        }
        SafeParcelReader.t(parcel, iG);
        return new zzo(iA, zzmVar, iBinderZ, iBinderZ2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ zzo[] newArray(int i) {
        return new zzo[i];
    }
}
