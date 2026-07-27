package defpackage;

import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import androidx.annotation.NonNull;
import com.google.android.gms.common.api.Status;

/* JADX INFO: loaded from: classes3.dex */
public interface jg1 extends IInterface {

    public static abstract class a extends sm5 implements jg1 {
        public a() {
            super("com.google.android.gms.common.api.internal.IStatusCallback");
        }

        @Override // defpackage.sm5
        protected final boolean c(int i, @NonNull Parcel parcel, @NonNull Parcel parcel2, int i2) throws RemoteException {
            if (i != 1) {
                return false;
            }
            Status status = (Status) dn5.a(parcel, Status.CREATOR);
            dn5.b(parcel);
            V(status);
            return true;
        }
    }

    void V(@NonNull Status status) throws RemoteException;
}
