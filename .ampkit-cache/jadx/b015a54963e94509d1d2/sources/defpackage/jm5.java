package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes3.dex */
public class jm5 implements IInterface {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final IBinder f23120a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f23121b;

    protected jm5(IBinder iBinder, String str) {
        this.f23120a = iBinder;
        this.f23121b = str;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f23120a;
    }

    protected final Parcel f() {
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeInterfaceToken(this.f23121b);
        return parcelObtain;
    }

    protected final Parcel i(int i, Parcel parcel) throws RemoteException {
        Parcel parcelObtain = Parcel.obtain();
        try {
            try {
                this.f23120a.transact(2, parcel, parcelObtain, 0);
                parcelObtain.readException();
                return parcelObtain;
            } catch (RuntimeException e) {
                parcelObtain.recycle();
                throw e;
            }
        } finally {
            parcel.recycle();
        }
    }

    protected final void j(int i, Parcel parcel) throws RemoteException {
        Parcel parcelObtain = Parcel.obtain();
        try {
            this.f23120a.transact(i, parcel, parcelObtain, 0);
            parcelObtain.readException();
        } finally {
            parcel.recycle();
            parcelObtain.recycle();
        }
    }

    protected final void k(int i, Parcel parcel) throws RemoteException {
        try {
            this.f23120a.transact(1, parcel, null, 1);
        } finally {
            parcel.recycle();
        }
    }
}
