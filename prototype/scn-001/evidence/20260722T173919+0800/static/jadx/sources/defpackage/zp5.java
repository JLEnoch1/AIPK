package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.android.gms.internal.mlkit_vision_barcode.zzn;

/* JADX INFO: loaded from: classes3.dex */
public final class zp5 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iG = SafeParcelReader.G(parcel);
        String strO = null;
        String strO2 = null;
        String strO3 = null;
        int iA = 0;
        while (parcel.dataPosition() < iG) {
            int iY = SafeParcelReader.y(parcel);
            int iU = SafeParcelReader.u(iY);
            if (iU == 2) {
                iA = SafeParcelReader.A(parcel, iY);
            } else if (iU == 3) {
                strO = SafeParcelReader.o(parcel, iY);
            } else if (iU == 4) {
                strO2 = SafeParcelReader.o(parcel, iY);
            } else if (iU != 5) {
                SafeParcelReader.F(parcel, iY);
            } else {
                strO3 = SafeParcelReader.o(parcel, iY);
            }
        }
        SafeParcelReader.t(parcel, iG);
        return new zzn(iA, strO, strO2, strO3);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new zzn[i];
    }
}
