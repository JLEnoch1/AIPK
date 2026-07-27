package com.mob.apc.a;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes4.dex */
public abstract class d extends Binder implements IInterface {

    private static class a extends d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private IBinder f13218a;

        a(IBinder iBinder) {
            this.f13218a = iBinder;
        }

        @Override // com.mob.apc.a.d
        public e a(e eVar) throws RemoteException {
            Parcel parcelObtain = Parcel.obtain();
            Parcel parcelObtain2 = Parcel.obtain();
            try {
                parcelObtain.writeInterfaceToken("com.mob.apc.impl.IAidlInterface");
                if (eVar != null) {
                    eVar.a(parcelObtain, 0);
                } else {
                    parcelObtain.writeInt(0);
                }
                this.f13218a.transact(1, parcelObtain, parcelObtain2, 0);
                parcelObtain2.readException();
                return e.a(parcelObtain2);
            } finally {
                parcelObtain2.recycle();
                parcelObtain.recycle();
            }
        }

        @Override // com.mob.apc.a.d, android.os.IInterface
        public IBinder asBinder() {
            return this.f13218a;
        }

        @Override // android.os.Binder, android.os.IBinder
        public String getInterfaceDescriptor() {
            return "com.mob.apc.impl.IAidlInterface";
        }
    }

    public d() {
        attachInterface(this, "com.mob.apc.impl.IAidlInterface");
    }

    public static d a(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.mob.apc.impl.IAidlInterface");
        return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof d)) ? new a(iBinder) : (d) iInterfaceQueryLocalInterface;
    }

    public abstract e a(e eVar) throws RemoteException;

    @Override // android.os.IInterface
    public IBinder asBinder() {
        return this;
    }

    @Override // android.os.Binder
    public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
        if (i != 1) {
            if (i != 1598968902) {
                return super.onTransact(i, parcel, parcel2, i2);
            }
            parcel2.writeString("com.mob.apc.impl.IAidlInterface");
            return true;
        }
        parcel.enforceInterface("com.mob.apc.impl.IAidlInterface");
        e eVarA = a(e.a(parcel));
        parcel2.writeNoException();
        if (eVarA != null) {
            eVarA.a(parcel2, 1);
        } else {
            parcel2.writeInt(0);
        }
        return true;
    }
}
