package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ClientIdentity;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.android.gms.location.ActivityTransition;
import com.google.android.gms.location.ActivityTransitionRequest;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public final class k16 implements Parcelable.Creator<ActivityTransitionRequest> {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ ActivityTransitionRequest createFromParcel(Parcel parcel) {
        int iG = SafeParcelReader.G(parcel);
        ArrayList arrayListS = null;
        String strO = null;
        ArrayList arrayListS2 = null;
        while (parcel.dataPosition() < iG) {
            int iY = SafeParcelReader.y(parcel);
            int iU = SafeParcelReader.u(iY);
            if (iU == 1) {
                arrayListS = SafeParcelReader.s(parcel, iY, ActivityTransition.CREATOR);
            } else if (iU == 2) {
                strO = SafeParcelReader.o(parcel, iY);
            } else if (iU != 3) {
                SafeParcelReader.F(parcel, iY);
            } else {
                arrayListS2 = SafeParcelReader.s(parcel, iY, ClientIdentity.CREATOR);
            }
        }
        SafeParcelReader.t(parcel, iG);
        return new ActivityTransitionRequest(arrayListS, strO, arrayListS2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ ActivityTransitionRequest[] newArray(int i) {
        return new ActivityTransitionRequest[i];
    }
}
