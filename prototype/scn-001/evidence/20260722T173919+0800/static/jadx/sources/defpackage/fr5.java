package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.android.gms.location.LocationSettingsResult;
import com.google.android.gms.location.LocationSettingsStates;

/* JADX INFO: loaded from: classes3.dex */
public final class fr5 implements Parcelable.Creator<LocationSettingsResult> {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ LocationSettingsResult createFromParcel(Parcel parcel) {
        int iG = SafeParcelReader.G(parcel);
        Status status = null;
        LocationSettingsStates locationSettingsStates = null;
        while (parcel.dataPosition() < iG) {
            int iY = SafeParcelReader.y(parcel);
            int iU = SafeParcelReader.u(iY);
            if (iU == 1) {
                status = (Status) SafeParcelReader.n(parcel, iY, Status.CREATOR);
            } else if (iU != 2) {
                SafeParcelReader.F(parcel, iY);
            } else {
                locationSettingsStates = (LocationSettingsStates) SafeParcelReader.n(parcel, iY, LocationSettingsStates.CREATOR);
            }
        }
        SafeParcelReader.t(parcel, iG);
        return new LocationSettingsResult(status, locationSettingsStates);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ LocationSettingsResult[] newArray(int i) {
        return new LocationSettingsResult[i];
    }
}
