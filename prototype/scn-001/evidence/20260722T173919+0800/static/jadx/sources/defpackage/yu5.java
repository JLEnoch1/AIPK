package defpackage;

import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzbc;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzbe;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzcc;
import defpackage.wf1;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public abstract class yu5 extends st5 implements cv5 {
    public yu5() {
        super("com.google.mlkit.vision.barcode.aidls.IBarcodeScanner");
    }

    @Override // defpackage.st5
    protected final boolean a(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
        if (i == 1) {
            D();
            parcel2.writeNoException();
        } else if (i == 2) {
            E();
            parcel2.writeNoException();
        } else if (i == 3) {
            wf1 wf1VarB = wf1.a.b(parcel.readStrongBinder());
            zzcc zzccVar = (zzcc) dw5.a(parcel, zzcc.CREATOR);
            dw5.b(parcel);
            List listP = P(wf1VarB, zzccVar);
            parcel2.writeNoException();
            parcel2.writeTypedList(listP);
        } else if (i == 4) {
            wf1 wf1VarB2 = wf1.a.b(parcel.readStrongBinder());
            zzcc zzccVar2 = (zzcc) dw5.a(parcel, zzcc.CREATOR);
            zzbc zzbcVar = (zzbc) dw5.a(parcel, zzbc.CREATOR);
            dw5.b(parcel);
            List listI = I(wf1VarB2, zzccVar2, zzbcVar);
            parcel2.writeNoException();
            parcel2.writeTypedList(listI);
        } else {
            if (i != 5) {
                return false;
            }
            zzbe zzbeVar = (zzbe) dw5.a(parcel, zzbe.CREATOR);
            dw5.b(parcel);
            F(zzbeVar);
            parcel2.writeNoException();
        }
        return true;
    }
}
