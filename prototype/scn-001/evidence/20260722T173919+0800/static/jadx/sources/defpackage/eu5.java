package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzbc;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzbt;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzbv;

/* JADX INFO: loaded from: classes3.dex */
public final class eu5 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iG = SafeParcelReader.G(parcel);
        boolean zV = false;
        zzbt zzbtVar = null;
        zzbv zzbvVar = null;
        boolean zV2 = false;
        while (parcel.dataPosition() < iG) {
            int iY = SafeParcelReader.y(parcel);
            int iU = SafeParcelReader.u(iY);
            if (iU == 1) {
                zzbtVar = (zzbt) SafeParcelReader.n(parcel, iY, zzbt.CREATOR);
            } else if (iU == 2) {
                zzbvVar = (zzbv) SafeParcelReader.n(parcel, iY, zzbv.CREATOR);
            } else if (iU == 3) {
                zV = SafeParcelReader.v(parcel, iY);
            } else if (iU != 4) {
                SafeParcelReader.F(parcel, iY);
            } else {
                zV2 = SafeParcelReader.v(parcel, iY);
            }
        }
        SafeParcelReader.t(parcel, iG);
        return new zzbc(zzbtVar, zzbvVar, zV, zV2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new zzbc[i];
    }
}
