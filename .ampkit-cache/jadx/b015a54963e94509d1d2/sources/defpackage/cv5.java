package defpackage;

import android.os.IInterface;
import android.os.RemoteException;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzbc;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzbe;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzcc;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public interface cv5 extends IInterface {
    void D() throws RemoteException;

    void E() throws RemoteException;

    void F(zzbe zzbeVar) throws RemoteException;

    List I(wf1 wf1Var, zzcc zzccVar, zzbc zzbcVar) throws RemoteException;

    List P(wf1 wf1Var, zzcc zzccVar) throws RemoteException;
}
