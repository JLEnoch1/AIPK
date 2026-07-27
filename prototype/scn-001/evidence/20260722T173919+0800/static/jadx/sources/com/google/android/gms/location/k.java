package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: loaded from: classes3.dex */
public final class k implements Parcelable.Creator<zzj> {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ zzj createFromParcel(Parcel parcel) {
        int iG = SafeParcelReader.G(parcel);
        long jB = 50;
        long jB2 = Long.MAX_VALUE;
        boolean zV = true;
        float fX = 0.0f;
        int iA = Integer.MAX_VALUE;
        while (parcel.dataPosition() < iG) {
            int iY = SafeParcelReader.y(parcel);
            int iU = SafeParcelReader.u(iY);
            if (iU == 1) {
                zV = SafeParcelReader.v(parcel, iY);
            } else if (iU == 2) {
                jB = SafeParcelReader.B(parcel, iY);
            } else if (iU == 3) {
                fX = SafeParcelReader.x(parcel, iY);
            } else if (iU == 4) {
                jB2 = SafeParcelReader.B(parcel, iY);
            } else if (iU != 5) {
                SafeParcelReader.F(parcel, iY);
            } else {
                iA = SafeParcelReader.A(parcel, iY);
            }
        }
        SafeParcelReader.t(parcel, iG);
        return new zzj(zV, jB, fX, jB2, iA);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ zzj[] newArray(int i) {
        return new zzj[i];
    }
}
