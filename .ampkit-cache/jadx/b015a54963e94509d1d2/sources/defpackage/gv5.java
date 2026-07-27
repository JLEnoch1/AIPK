package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzba;
import defpackage.wf1;

/* JADX INFO: loaded from: classes3.dex */
public abstract class gv5 extends st5 implements iv5 {
    public gv5() {
        super("com.google.mlkit.vision.barcode.aidls.IBarcodeScannerCreator");
    }

    public static iv5 asInterface(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.mlkit.vision.barcode.aidls.IBarcodeScannerCreator");
        return iInterfaceQueryLocalInterface instanceof iv5 ? (iv5) iInterfaceQueryLocalInterface : new ev5(iBinder);
    }

    @Override // defpackage.st5
    protected final boolean a(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
        if (i != 1) {
            return false;
        }
        wf1 wf1VarB = wf1.a.b(parcel.readStrongBinder());
        zzba zzbaVar = (zzba) dw5.a(parcel, zzba.CREATOR);
        dw5.b(parcel);
        cv5 cv5VarNewBarcodeScanner = newBarcodeScanner(wf1VarB, zzbaVar);
        parcel2.writeNoException();
        if (cv5VarNewBarcodeScanner == null) {
            parcel2.writeStrongBinder(null);
        } else {
            parcel2.writeStrongBinder(cv5VarNewBarcodeScanner.asBinder());
        }
        return true;
    }
}
