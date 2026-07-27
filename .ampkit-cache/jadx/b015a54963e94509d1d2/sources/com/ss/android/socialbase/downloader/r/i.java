package com.ss.android.socialbase.downloader.r;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.ss.android.socialbase.downloader.r.av;

/* JADX INFO: loaded from: classes5.dex */
public interface i extends IInterface {
    boolean j(long j2, long j3, av avVar) throws RemoteException;

    public static abstract class j extends Binder implements i {

        /* JADX INFO: renamed from: com.ss.android.socialbase.downloader.r.i$j$j, reason: collision with other inner class name */
        private static class C0627j implements i {
            public static i j;
            private IBinder xt;

            C0627j(IBinder iBinder) {
                this.xt = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.xt;
            }

            @Override // com.ss.android.socialbase.downloader.r.i
            public boolean j(long j2, long j3, av avVar) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ss.android.socialbase.downloader.depend.IDownloadDiskSpaceAidlHandler");
                    parcelObtain.writeLong(j2);
                    parcelObtain.writeLong(j3);
                    parcelObtain.writeStrongBinder(avVar != null ? avVar.asBinder() : null);
                    if (!this.xt.transact(1, parcelObtain, parcelObtain2, 0) && j.j() != null) {
                        return j.j().j(j2, j3, avVar);
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }

        public j() {
            attachInterface(this, "com.ss.android.socialbase.downloader.depend.IDownloadDiskSpaceAidlHandler");
        }

        public static i j(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.ss.android.socialbase.downloader.depend.IDownloadDiskSpaceAidlHandler");
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof i)) ? new C0627j(iBinder) : (i) iInterfaceQueryLocalInterface;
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
                parcel2.writeString("com.ss.android.socialbase.downloader.depend.IDownloadDiskSpaceAidlHandler");
                return true;
            }
            parcel.enforceInterface("com.ss.android.socialbase.downloader.depend.IDownloadDiskSpaceAidlHandler");
            boolean zJ = j(parcel.readLong(), parcel.readLong(), av.j.j(parcel.readStrongBinder()));
            parcel2.writeNoException();
            parcel2.writeInt(zJ ? 1 : 0);
            return true;
        }

        public static i j() {
            return C0627j.j;
        }
    }
}
