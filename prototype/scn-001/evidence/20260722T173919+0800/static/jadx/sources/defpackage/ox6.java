package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.internal.mlkit_vision_barcode.zzyd;

/* JADX INFO: loaded from: classes3.dex */
public final class ox6 extends tp5 implements qx6 {
    ox6(IBinder iBinder) {
        super(iBinder, "com.google.mlkit.vision.barcode.aidls.IBarcodeScannerCreator");
    }

    @Override // defpackage.qx6
    public final nx6 M(wf1 wf1Var, zzyd zzydVar) throws RemoteException {
        nx6 nx6Var;
        Parcel parcelF = f();
        cw5.b(parcelF, wf1Var);
        cw5.a(parcelF, zzydVar);
        Parcel parcelI = i(1, parcelF);
        IBinder strongBinder = parcelI.readStrongBinder();
        if (strongBinder == null) {
            nx6Var = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.mlkit.vision.barcode.aidls.IBarcodeScanner");
            nx6Var = iInterfaceQueryLocalInterface instanceof nx6 ? (nx6) iInterfaceQueryLocalInterface : new nx6(strongBinder);
        }
        parcelI.recycle();
        return nx6Var;
    }
}
