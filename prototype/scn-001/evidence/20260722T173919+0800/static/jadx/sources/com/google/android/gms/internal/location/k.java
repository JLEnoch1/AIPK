package com.google.android.gms.internal.location;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ClientIdentity;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.android.gms.location.zzj;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class k implements Parcelable.Creator<zzm> {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ zzm createFromParcel(Parcel parcel) {
        int iG = SafeParcelReader.G(parcel);
        zzj zzjVar = zzm.e;
        List<ClientIdentity> listS = zzm.d;
        String strO = null;
        while (parcel.dataPosition() < iG) {
            int iY = SafeParcelReader.y(parcel);
            int iU = SafeParcelReader.u(iY);
            if (iU == 1) {
                zzjVar = (zzj) SafeParcelReader.n(parcel, iY, zzj.CREATOR);
            } else if (iU == 2) {
                listS = SafeParcelReader.s(parcel, iY, ClientIdentity.CREATOR);
            } else if (iU != 3) {
                SafeParcelReader.F(parcel, iY);
            } else {
                strO = SafeParcelReader.o(parcel, iY);
            }
        }
        SafeParcelReader.t(parcel, iG);
        return new zzm(zzjVar, listS, strO);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ zzm[] newArray(int i) {
        return new zzm[i];
    }
}
