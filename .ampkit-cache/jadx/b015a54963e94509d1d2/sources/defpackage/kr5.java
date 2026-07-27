package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.android.gms.location.LocationSettingsStates;

/* JADX INFO: loaded from: classes3.dex */
public final class kr5 implements Parcelable.Creator<LocationSettingsStates> {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ LocationSettingsStates createFromParcel(Parcel parcel) {
        int iG = SafeParcelReader.G(parcel);
        boolean zV = false;
        boolean zV2 = false;
        boolean zV3 = false;
        boolean zV4 = false;
        boolean zV5 = false;
        boolean zV6 = false;
        while (parcel.dataPosition() < iG) {
            int iY = SafeParcelReader.y(parcel);
            switch (SafeParcelReader.u(iY)) {
                case 1:
                    zV = SafeParcelReader.v(parcel, iY);
                    break;
                case 2:
                    zV2 = SafeParcelReader.v(parcel, iY);
                    break;
                case 3:
                    zV3 = SafeParcelReader.v(parcel, iY);
                    break;
                case 4:
                    zV4 = SafeParcelReader.v(parcel, iY);
                    break;
                case 5:
                    zV5 = SafeParcelReader.v(parcel, iY);
                    break;
                case 6:
                    zV6 = SafeParcelReader.v(parcel, iY);
                    break;
                default:
                    SafeParcelReader.F(parcel, iY);
                    break;
            }
        }
        SafeParcelReader.t(parcel, iG);
        return new LocationSettingsStates(zV, zV2, zV3, zV4, zV5, zV6);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ LocationSettingsStates[] newArray(int i) {
        return new LocationSettingsStates[i];
    }
}
