package defpackage;

import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.signin.internal.zak;

/* JADX INFO: loaded from: classes3.dex */
public abstract class ao5 extends sm5 implements go5 {
    public ao5() {
        super("com.google.android.gms.signin.internal.ISignInCallbacks");
    }

    @Override // defpackage.sm5
    protected final boolean c(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
        switch (i) {
            case 3:
                dn5.b(parcel);
                break;
            case 4:
                dn5.b(parcel);
                break;
            case 5:
            default:
                return false;
            case 6:
                dn5.b(parcel);
                break;
            case 7:
                dn5.b(parcel);
                break;
            case 8:
                zak zakVar = (zak) dn5.a(parcel, zak.CREATOR);
                dn5.b(parcel);
                g(zakVar);
                break;
            case 9:
                dn5.b(parcel);
                break;
        }
        parcel2.writeNoException();
        return true;
    }
}
