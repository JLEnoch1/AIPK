package defpackage;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.zzk;

/* JADX INFO: loaded from: classes3.dex */
public interface if1 extends IInterface {
    void F0(int i, IBinder iBinder, zzk zzkVar) throws RemoteException;

    void b0(int i, @NonNull Bundle bundle) throws RemoteException;

    void r(int i, @NonNull IBinder iBinder, @NonNull Bundle bundle) throws RemoteException;
}
