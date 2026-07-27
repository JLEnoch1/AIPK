package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.android.gms.location.ActivityRecognitionResult;
import com.google.android.gms.location.DetectedActivity;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public final class ut5 implements Parcelable.Creator<ActivityRecognitionResult> {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ ActivityRecognitionResult createFromParcel(Parcel parcel) {
        int iG = SafeParcelReader.G(parcel);
        ArrayList arrayListS = null;
        Bundle bundleF = null;
        long jB = 0;
        long jB2 = 0;
        int iA = 0;
        while (parcel.dataPosition() < iG) {
            int iY = SafeParcelReader.y(parcel);
            int iU = SafeParcelReader.u(iY);
            if (iU == 1) {
                arrayListS = SafeParcelReader.s(parcel, iY, DetectedActivity.CREATOR);
            } else if (iU == 2) {
                jB = SafeParcelReader.B(parcel, iY);
            } else if (iU == 3) {
                jB2 = SafeParcelReader.B(parcel, iY);
            } else if (iU == 4) {
                iA = SafeParcelReader.A(parcel, iY);
            } else if (iU != 5) {
                SafeParcelReader.F(parcel, iY);
            } else {
                bundleF = SafeParcelReader.f(parcel, iY);
            }
        }
        SafeParcelReader.t(parcel, iG);
        return new ActivityRecognitionResult(arrayListS, jB, jB2, iA, bundleF);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ ActivityRecognitionResult[] newArray(int i) {
        return new ActivityRecognitionResult[i];
    }
}
