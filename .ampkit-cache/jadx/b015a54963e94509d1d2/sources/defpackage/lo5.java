package defpackage;

import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.common.moduleinstall.ModuleInstallStatusUpdate;

/* JADX INFO: loaded from: classes3.dex */
public abstract class lo5 extends sm5 implements oo5 {
    public lo5() {
        super("com.google.android.gms.common.moduleinstall.internal.IModuleInstallStatusListener");
    }

    @Override // defpackage.sm5
    protected final boolean c(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
        if (i != 1) {
            return false;
        }
        ModuleInstallStatusUpdate moduleInstallStatusUpdate = (ModuleInstallStatusUpdate) dn5.a(parcel, ModuleInstallStatusUpdate.CREATOR);
        dn5.b(parcel);
        A0(moduleInstallStatusUpdate);
        return true;
    }
}
