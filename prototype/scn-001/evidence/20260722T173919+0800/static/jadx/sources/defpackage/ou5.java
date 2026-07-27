package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.android.gms.internal.location.zzbh;

/* JADX INFO: loaded from: classes3.dex */
public final class ou5 implements Parcelable.Creator<zzbh> {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ zzbh createFromParcel(Parcel parcel) {
        int iG = SafeParcelReader.G(parcel);
        String strO = null;
        double dW = 0.0d;
        double dW2 = 0.0d;
        long jB = 0;
        int iA = 0;
        short sD = 0;
        float fX = 0.0f;
        int iA2 = 0;
        int iA3 = -1;
        while (parcel.dataPosition() < iG) {
            int iY = SafeParcelReader.y(parcel);
            switch (SafeParcelReader.u(iY)) {
                case 1:
                    strO = SafeParcelReader.o(parcel, iY);
                    break;
                case 2:
                    jB = SafeParcelReader.B(parcel, iY);
                    break;
                case 3:
                    sD = SafeParcelReader.D(parcel, iY);
                    break;
                case 4:
                    dW = SafeParcelReader.w(parcel, iY);
                    break;
                case 5:
                    dW2 = SafeParcelReader.w(parcel, iY);
                    break;
                case 6:
                    fX = SafeParcelReader.x(parcel, iY);
                    break;
                case 7:
                    iA = SafeParcelReader.A(parcel, iY);
                    break;
                case 8:
                    iA2 = SafeParcelReader.A(parcel, iY);
                    break;
                case 9:
                    iA3 = SafeParcelReader.A(parcel, iY);
                    break;
                default:
                    SafeParcelReader.F(parcel, iY);
                    break;
            }
        }
        SafeParcelReader.t(parcel, iG);
        return new zzbh(strO, iA, sD, dW, dW2, fX, jB, iA2, iA3);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ zzbh[] newArray(int i) {
        return new zzbh[i];
    }
}
