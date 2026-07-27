package defpackage;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.internal.mlkit_vision_barcode.zzan;
import com.google.android.gms.internal.mlkit_vision_barcode.zzu;

/* JADX INFO: loaded from: classes3.dex */
public final class pr5 extends tp5 {
    pr5(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.vision.barcode.internal.client.INativeBarcodeDetector");
    }

    public final void D() throws RemoteException {
        j(3, f());
    }

    public final zzu[] k(wf1 wf1Var, zzan zzanVar) throws RemoteException {
        Parcel parcelF = f();
        cw5.b(parcelF, wf1Var);
        cw5.a(parcelF, zzanVar);
        Parcel parcelI = i(1, parcelF);
        zzu[] zzuVarArr = (zzu[]) parcelI.createTypedArray(zzu.CREATOR);
        parcelI.recycle();
        return zzuVarArr;
    }

    public final zzu[] l(wf1 wf1Var, zzan zzanVar) throws RemoteException {
        Parcel parcelF = f();
        cw5.b(parcelF, wf1Var);
        cw5.a(parcelF, zzanVar);
        Parcel parcelI = i(2, parcelF);
        zzu[] zzuVarArr = (zzu[]) parcelI.createTypedArray(zzu.CREATOR);
        parcelI.recycle();
        return zzuVarArr;
    }
}
