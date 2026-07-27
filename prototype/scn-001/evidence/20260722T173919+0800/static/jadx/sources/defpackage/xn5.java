package defpackage;

import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.moduleinstall.ModuleAvailabilityResponse;
import com.google.android.gms.common.moduleinstall.ModuleInstallIntentResponse;
import com.google.android.gms.common.moduleinstall.ModuleInstallResponse;

/* JADX INFO: loaded from: classes3.dex */
public abstract class xn5 extends sm5 implements do5 {
    public xn5() {
        super("com.google.android.gms.common.moduleinstall.internal.IModuleInstallCallbacks");
    }

    @Override // defpackage.sm5
    protected final boolean c(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
        if (i == 1) {
            Status status = (Status) dn5.a(parcel, Status.CREATOR);
            ModuleAvailabilityResponse moduleAvailabilityResponse = (ModuleAvailabilityResponse) dn5.a(parcel, ModuleAvailabilityResponse.CREATOR);
            dn5.b(parcel);
            p0(status, moduleAvailabilityResponse);
        } else if (i == 2) {
            Status status2 = (Status) dn5.a(parcel, Status.CREATOR);
            ModuleInstallResponse moduleInstallResponse = (ModuleInstallResponse) dn5.a(parcel, ModuleInstallResponse.CREATOR);
            dn5.b(parcel);
            o0(status2, moduleInstallResponse);
        } else if (i == 3) {
            Status status3 = (Status) dn5.a(parcel, Status.CREATOR);
            ModuleInstallIntentResponse moduleInstallIntentResponse = (ModuleInstallIntentResponse) dn5.a(parcel, ModuleInstallIntentResponse.CREATOR);
            dn5.b(parcel);
            h(status3, moduleInstallIntentResponse);
        } else {
            if (i != 4) {
                return false;
            }
            Status status4 = (Status) dn5.a(parcel, Status.CREATOR);
            dn5.b(parcel);
            C0(status4);
        }
        return true;
    }
}
