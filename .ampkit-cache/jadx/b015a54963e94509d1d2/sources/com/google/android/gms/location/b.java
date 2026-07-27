package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: loaded from: classes3.dex */
public final class b implements Parcelable.Creator<LocationRequest> {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ LocationRequest createFromParcel(Parcel parcel) {
        int iG = SafeParcelReader.G(parcel);
        long jB = 3600000;
        long jB2 = 600000;
        long jB3 = Long.MAX_VALUE;
        long jB4 = 0;
        int iA = 102;
        boolean zV = false;
        int iA2 = Integer.MAX_VALUE;
        float fX = 0.0f;
        while (parcel.dataPosition() < iG) {
            int iY = SafeParcelReader.y(parcel);
            switch (SafeParcelReader.u(iY)) {
                case 1:
                    iA = SafeParcelReader.A(parcel, iY);
                    break;
                case 2:
                    jB = SafeParcelReader.B(parcel, iY);
                    break;
                case 3:
                    jB2 = SafeParcelReader.B(parcel, iY);
                    break;
                case 4:
                    zV = SafeParcelReader.v(parcel, iY);
                    break;
                case 5:
                    jB3 = SafeParcelReader.B(parcel, iY);
                    break;
                case 6:
                    iA2 = SafeParcelReader.A(parcel, iY);
                    break;
                case 7:
                    fX = SafeParcelReader.x(parcel, iY);
                    break;
                case 8:
                    jB4 = SafeParcelReader.B(parcel, iY);
                    break;
                default:
                    SafeParcelReader.F(parcel, iY);
                    break;
            }
        }
        SafeParcelReader.t(parcel, iG);
        return new LocationRequest(iA, jB, jB2, zV, jB3, iA2, fX, jB4);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ LocationRequest[] newArray(int i) {
        return new LocationRequest[i];
    }
}
