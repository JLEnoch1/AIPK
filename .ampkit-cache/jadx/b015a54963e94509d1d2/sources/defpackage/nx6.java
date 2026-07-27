package defpackage;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.internal.mlkit_vision_barcode.zzyb;
import com.google.android.gms.internal.mlkit_vision_barcode.zzyu;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class nx6 extends tp5 {
    nx6(IBinder iBinder) {
        super(iBinder, "com.google.mlkit.vision.barcode.aidls.IBarcodeScanner");
    }

    public final void E() throws RemoteException {
        j(2, f());
    }

    public final List k(wf1 wf1Var, zzyu zzyuVar) throws RemoteException {
        Parcel parcelF = f();
        cw5.b(parcelF, wf1Var);
        cw5.a(parcelF, zzyuVar);
        Parcel parcelI = i(3, parcelF);
        ArrayList arrayListCreateTypedArrayList = parcelI.createTypedArrayList(zzyb.CREATOR);
        parcelI.recycle();
        return arrayListCreateTypedArrayList;
    }

    public final void l() throws RemoteException {
        j(1, f());
    }
}
