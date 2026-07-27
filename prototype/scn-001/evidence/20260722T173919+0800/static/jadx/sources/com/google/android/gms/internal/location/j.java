package com.google.android.gms.internal.location;

import android.app.PendingIntent;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: loaded from: classes3.dex */
public final class j implements Parcelable.Creator<zzbf> {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ zzbf createFromParcel(Parcel parcel) {
        int iG = SafeParcelReader.G(parcel);
        zzbd zzbdVar = null;
        IBinder iBinderZ = null;
        PendingIntent pendingIntent = null;
        IBinder iBinderZ2 = null;
        IBinder iBinderZ3 = null;
        int iA = 1;
        while (parcel.dataPosition() < iG) {
            int iY = SafeParcelReader.y(parcel);
            switch (SafeParcelReader.u(iY)) {
                case 1:
                    iA = SafeParcelReader.A(parcel, iY);
                    break;
                case 2:
                    zzbdVar = (zzbd) SafeParcelReader.n(parcel, iY, zzbd.CREATOR);
                    break;
                case 3:
                    iBinderZ = SafeParcelReader.z(parcel, iY);
                    break;
                case 4:
                    pendingIntent = (PendingIntent) SafeParcelReader.n(parcel, iY, PendingIntent.CREATOR);
                    break;
                case 5:
                    iBinderZ2 = SafeParcelReader.z(parcel, iY);
                    break;
                case 6:
                    iBinderZ3 = SafeParcelReader.z(parcel, iY);
                    break;
                default:
                    SafeParcelReader.F(parcel, iY);
                    break;
            }
        }
        SafeParcelReader.t(parcel, iG);
        return new zzbf(iA, zzbdVar, iBinderZ, pendingIntent, iBinderZ2, iBinderZ3);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ zzbf[] newArray(int i) {
        return new zzbf[i];
    }
}
