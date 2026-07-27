package com.umeng.analytics.pro;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes5.dex */
public interface es extends IInterface {

    public static class a implements es {
        @Override // com.umeng.analytics.pro.es
        public String a() throws RemoteException {
            return null;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    String a() throws RemoteException;

    public static abstract class b extends Binder implements es {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final int f18477a = 1;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final String f18478b = "com.zui.deviceidservice.IDeviceidInterface";

        private static class a implements es {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static es f18479a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private IBinder f18480b;

            a(IBinder iBinder) {
                this.f18480b = iBinder;
            }

            @Override // com.umeng.analytics.pro.es
            public String a() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(b.f18478b);
                    if (!this.f18480b.transact(1, parcelObtain, parcelObtain2, 0) && b.b() != null) {
                        return b.b().a();
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f18480b;
            }

            public String b() {
                return b.f18478b;
            }
        }

        public b() {
            attachInterface(this, f18478b);
        }

        public static es a(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(f18478b);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof es)) ? new a(iBinder) : (es) iInterfaceQueryLocalInterface;
        }

        public static es b() {
            return a.f18479a;
        }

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
                parcel2.writeString(f18478b);
                return true;
            }
            parcel.enforceInterface(f18478b);
            String strA = a();
            parcel2.writeNoException();
            parcel2.writeString(strA);
            return true;
        }

        public static boolean a(es esVar) {
            if (a.f18479a != null || esVar == null) {
                return false;
            }
            a.f18479a = esVar;
            return true;
        }
    }
}
