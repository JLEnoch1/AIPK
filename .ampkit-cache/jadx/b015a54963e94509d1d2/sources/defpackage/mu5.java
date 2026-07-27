package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzam;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzap;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzar;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzat;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzau;

/* JADX INFO: loaded from: classes3.dex */
public final class mu5 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iG = SafeParcelReader.G(parcel);
        zzat zzatVar = null;
        String strO = null;
        String strO2 = null;
        zzau[] zzauVarArr = null;
        zzar[] zzarVarArr = null;
        String[] strArrP = null;
        zzam[] zzamVarArr = null;
        while (parcel.dataPosition() < iG) {
            int iY = SafeParcelReader.y(parcel);
            switch (SafeParcelReader.u(iY)) {
                case 1:
                    zzatVar = (zzat) SafeParcelReader.n(parcel, iY, zzat.CREATOR);
                    break;
                case 2:
                    strO = SafeParcelReader.o(parcel, iY);
                    break;
                case 3:
                    strO2 = SafeParcelReader.o(parcel, iY);
                    break;
                case 4:
                    zzauVarArr = (zzau[]) SafeParcelReader.r(parcel, iY, zzau.CREATOR);
                    break;
                case 5:
                    zzarVarArr = (zzar[]) SafeParcelReader.r(parcel, iY, zzar.CREATOR);
                    break;
                case 6:
                    strArrP = SafeParcelReader.p(parcel, iY);
                    break;
                case 7:
                    zzamVarArr = (zzam[]) SafeParcelReader.r(parcel, iY, zzam.CREATOR);
                    break;
                default:
                    SafeParcelReader.F(parcel, iY);
                    break;
            }
        }
        SafeParcelReader.t(parcel, iG);
        return new zzap(zzatVar, strO, strO2, zzauVarArr, zzarVarArr, strArrP, zzamVarArr);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new zzap[i];
    }
}
