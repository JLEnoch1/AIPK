package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzbt;

/* JADX INFO: loaded from: classes3.dex */
public final class ov5 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iG = SafeParcelReader.G(parcel);
        int iA = 0;
        float[] fArrI = null;
        boolean zV = false;
        while (parcel.dataPosition() < iG) {
            int iY = SafeParcelReader.y(parcel);
            int iU = SafeParcelReader.u(iY);
            if (iU == 1) {
                fArrI = SafeParcelReader.i(parcel, iY);
            } else if (iU == 2) {
                iA = SafeParcelReader.A(parcel, iY);
            } else if (iU != 3) {
                SafeParcelReader.F(parcel, iY);
            } else {
                zV = SafeParcelReader.v(parcel, iY);
            }
        }
        SafeParcelReader.t(parcel, iG);
        return new zzbt(fArrI, iA, zV);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new zzbt[i];
    }
}
