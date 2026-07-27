package com.huawei.hms.core.aidl;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes4.dex */
public interface d extends IInterface {
    void a(b bVar, c cVar) throws RemoteException;

    public static abstract class a extends Binder implements d {

        /* JADX INFO: renamed from: com.huawei.hms.core.aidl.d$a$a, reason: collision with other inner class name */
        private static class C0480a implements d {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public static d f12221b;

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private IBinder f12222a;

            C0480a(IBinder iBinder) {
                this.f12222a = iBinder;
            }

            @Override // com.huawei.hms.core.aidl.d
            public void a(b bVar, c cVar) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.huawei.hms.core.aidl.IAIDLInvoke");
                    if (bVar != null) {
                        parcelObtain.writeInt(1);
                        bVar.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    parcelObtain.writeStrongBinder(cVar != null ? cVar.asBinder() : null);
                    if (this.f12222a.transact(2, parcelObtain, null, 1) || a.a() == null) {
                        return;
                    }
                    a.a().a(bVar, cVar);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f12222a;
            }
        }

        public static d a(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.huawei.hms.core.aidl.IAIDLInvoke");
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof d)) ? new C0480a(iBinder) : (d) iInterfaceQueryLocalInterface;
        }

        public static d a() {
            return C0480a.f12221b;
        }
    }
}
