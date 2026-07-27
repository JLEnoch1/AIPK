package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.internal.mlkit_vision_barcode.zzah;

/* JADX INFO: loaded from: classes3.dex */
public final class ur5 extends tp5 implements es5 {
    ur5(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.vision.barcode.internal.client.INativeBarcodeDetectorCreator");
    }

    @Override // defpackage.es5
    public final pr5 J(wf1 wf1Var, zzah zzahVar) throws RemoteException {
        pr5 pr5Var;
        Parcel parcelF = f();
        cw5.b(parcelF, wf1Var);
        cw5.a(parcelF, zzahVar);
        Parcel parcelI = i(1, parcelF);
        IBinder strongBinder = parcelI.readStrongBinder();
        if (strongBinder == null) {
            pr5Var = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.vision.barcode.internal.client.INativeBarcodeDetector");
            pr5Var = iInterfaceQueryLocalInterface instanceof pr5 ? (pr5) iInterfaceQueryLocalInterface : new pr5(strongBinder);
        }
        parcelI.recycle();
        return pr5Var;
    }
}
