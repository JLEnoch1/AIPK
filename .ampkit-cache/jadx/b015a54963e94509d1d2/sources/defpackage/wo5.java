package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.MethodInvocation;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: loaded from: classes3.dex */
public final class wo5 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iG = SafeParcelReader.G(parcel);
        String strO = null;
        String strO2 = null;
        long jB = 0;
        long jB2 = 0;
        int iA = 0;
        int iA2 = 0;
        int iA3 = 0;
        int iA4 = 0;
        int iA5 = -1;
        while (parcel.dataPosition() < iG) {
            int iY = SafeParcelReader.y(parcel);
            switch (SafeParcelReader.u(iY)) {
                case 1:
                    iA = SafeParcelReader.A(parcel, iY);
                    break;
                case 2:
                    iA2 = SafeParcelReader.A(parcel, iY);
                    break;
                case 3:
                    iA3 = SafeParcelReader.A(parcel, iY);
                    break;
                case 4:
                    jB = SafeParcelReader.B(parcel, iY);
                    break;
                case 5:
                    jB2 = SafeParcelReader.B(parcel, iY);
                    break;
                case 6:
                    strO = SafeParcelReader.o(parcel, iY);
                    break;
                case 7:
                    strO2 = SafeParcelReader.o(parcel, iY);
                    break;
                case 8:
                    iA4 = SafeParcelReader.A(parcel, iY);
                    break;
                case 9:
                    iA5 = SafeParcelReader.A(parcel, iY);
                    break;
                default:
                    SafeParcelReader.F(parcel, iY);
                    break;
            }
        }
        SafeParcelReader.t(parcel, iG);
        return new MethodInvocation(iA, iA2, iA3, jB, jB2, strO, strO2, iA4, iA5);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new MethodInvocation[i];
    }
}
