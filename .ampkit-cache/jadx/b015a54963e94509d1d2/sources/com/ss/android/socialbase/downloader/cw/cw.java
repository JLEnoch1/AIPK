package com.ss.android.socialbase.downloader.cw;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.ss.android.socialbase.downloader.cw.xt;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public interface cw extends IInterface {
    com.ss.android.socialbase.downloader.ae.cw ae(int i) throws RemoteException;

    com.ss.android.socialbase.downloader.ae.cw cw(int i, long j2) throws RemoteException;

    List<com.ss.android.socialbase.downloader.ae.xt> cw(int i) throws RemoteException;

    List<com.ss.android.socialbase.downloader.ae.cw> cw(String str) throws RemoteException;

    void cw() throws RemoteException;

    com.ss.android.socialbase.downloader.ae.cw g(int i) throws RemoteException;

    com.ss.android.socialbase.downloader.ae.cw j(int i, int i2) throws RemoteException;

    com.ss.android.socialbase.downloader.ae.cw j(int i, long j2) throws RemoteException;

    com.ss.android.socialbase.downloader.ae.cw j(int i, long j2, String str, String str2) throws RemoteException;

    List<com.ss.android.socialbase.downloader.ae.cw> j(String str) throws RemoteException;

    void j() throws RemoteException;

    void j(int i, int i2, int i3, int i4) throws RemoteException;

    void j(int i, int i2, int i3, long j2) throws RemoteException;

    void j(int i, int i2, long j2) throws RemoteException;

    void j(int i, List<com.ss.android.socialbase.downloader.ae.xt> list) throws RemoteException;

    void j(com.ss.android.socialbase.downloader.ae.xt xtVar) throws RemoteException;

    void j(xt xtVar) throws RemoteException;

    boolean j(int i) throws RemoteException;

    boolean j(com.ss.android.socialbase.downloader.ae.cw cwVar) throws RemoteException;

    boolean m(int i) throws RemoteException;

    com.ss.android.socialbase.downloader.ae.cw oq(int i) throws RemoteException;

    com.ss.android.socialbase.downloader.ae.cw r(int i, long j2) throws RemoteException;

    List<com.ss.android.socialbase.downloader.ae.cw> r(String str) throws RemoteException;

    void r(int i) throws RemoteException;

    boolean r() throws RemoteException;

    com.ss.android.socialbase.downloader.ae.cw tl(int i) throws RemoteException;

    com.ss.android.socialbase.downloader.ae.cw up(int i, long j2) throws RemoteException;

    boolean up() throws RemoteException;

    boolean up(int i) throws RemoteException;

    com.ss.android.socialbase.downloader.ae.cw xt(int i) throws RemoteException;

    com.ss.android.socialbase.downloader.ae.cw xt(int i, long j2) throws RemoteException;

    List<com.ss.android.socialbase.downloader.ae.cw> xt() throws RemoteException;

    List<com.ss.android.socialbase.downloader.ae.cw> xt(String str) throws RemoteException;

    void xt(int i, List<com.ss.android.socialbase.downloader.ae.xt> list) throws RemoteException;

    void xt(com.ss.android.socialbase.downloader.ae.cw cwVar) throws RemoteException;

    void xt(com.ss.android.socialbase.downloader.ae.xt xtVar) throws RemoteException;

    public static abstract class j extends Binder implements cw {
        public j() {
            attachInterface(this, "com.ss.android.socialbase.downloader.db.ISqlDownloadCacheAidl");
        }

        public static cw j(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.ss.android.socialbase.downloader.db.ISqlDownloadCacheAidl");
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof cw)) ? new C0610j(iBinder) : (cw) iInterfaceQueryLocalInterface;
        }

        public static cw m() {
            return C0610j.j;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            if (i == 1598968902) {
                parcel2.writeString("com.ss.android.socialbase.downloader.db.ISqlDownloadCacheAidl");
                return true;
            }
            switch (i) {
                case 1:
                    parcel.enforceInterface("com.ss.android.socialbase.downloader.db.ISqlDownloadCacheAidl");
                    j();
                    parcel2.writeNoException();
                    return true;
                case 2:
                    parcel.enforceInterface("com.ss.android.socialbase.downloader.db.ISqlDownloadCacheAidl");
                    boolean zJ = j(parcel.readInt());
                    parcel2.writeNoException();
                    parcel2.writeInt(zJ ? 1 : 0);
                    return true;
                case 3:
                    parcel.enforceInterface("com.ss.android.socialbase.downloader.db.ISqlDownloadCacheAidl");
                    com.ss.android.socialbase.downloader.ae.cw cwVarXt = xt(parcel.readInt());
                    parcel2.writeNoException();
                    if (cwVarXt != null) {
                        parcel2.writeInt(1);
                        cwVarXt.writeToParcel(parcel2, 1);
                    } else {
                        parcel2.writeInt(0);
                    }
                    return true;
                case 4:
                    parcel.enforceInterface("com.ss.android.socialbase.downloader.db.ISqlDownloadCacheAidl");
                    List<com.ss.android.socialbase.downloader.ae.cw> listJ = j(parcel.readString());
                    parcel2.writeNoException();
                    parcel2.writeTypedList(listJ);
                    return true;
                case 5:
                    parcel.enforceInterface("com.ss.android.socialbase.downloader.db.ISqlDownloadCacheAidl");
                    List<com.ss.android.socialbase.downloader.ae.cw> listXt = xt(parcel.readString());
                    parcel2.writeNoException();
                    parcel2.writeTypedList(listXt);
                    return true;
                case 6:
                    parcel.enforceInterface("com.ss.android.socialbase.downloader.db.ISqlDownloadCacheAidl");
                    List<com.ss.android.socialbase.downloader.ae.cw> listCw = cw(parcel.readString());
                    parcel2.writeNoException();
                    parcel2.writeTypedList(listCw);
                    return true;
                case 7:
                    parcel.enforceInterface("com.ss.android.socialbase.downloader.db.ISqlDownloadCacheAidl");
                    List<com.ss.android.socialbase.downloader.ae.cw> listR = r(parcel.readString());
                    parcel2.writeNoException();
                    parcel2.writeTypedList(listR);
                    return true;
                case 8:
                    parcel.enforceInterface("com.ss.android.socialbase.downloader.db.ISqlDownloadCacheAidl");
                    List<com.ss.android.socialbase.downloader.ae.cw> listXt2 = xt();
                    parcel2.writeNoException();
                    parcel2.writeTypedList(listXt2);
                    return true;
                case 9:
                    parcel.enforceInterface("com.ss.android.socialbase.downloader.db.ISqlDownloadCacheAidl");
                    List<com.ss.android.socialbase.downloader.ae.xt> listCw2 = cw(parcel.readInt());
                    parcel2.writeNoException();
                    parcel2.writeTypedList(listCw2);
                    return true;
                case 10:
                    parcel.enforceInterface("com.ss.android.socialbase.downloader.db.ISqlDownloadCacheAidl");
                    r(parcel.readInt());
                    parcel2.writeNoException();
                    return true;
                case 11:
                    parcel.enforceInterface("com.ss.android.socialbase.downloader.db.ISqlDownloadCacheAidl");
                    j(parcel.readInt() != 0 ? com.ss.android.socialbase.downloader.ae.xt.CREATOR.createFromParcel(parcel) : null);
                    parcel2.writeNoException();
                    return true;
                case 12:
                    parcel.enforceInterface("com.ss.android.socialbase.downloader.db.ISqlDownloadCacheAidl");
                    xt(parcel.readInt() != 0 ? com.ss.android.socialbase.downloader.ae.xt.CREATOR.createFromParcel(parcel) : null);
                    parcel2.writeNoException();
                    return true;
                case 13:
                    parcel.enforceInterface("com.ss.android.socialbase.downloader.db.ISqlDownloadCacheAidl");
                    j(parcel.readInt(), parcel.readInt(), parcel.readLong());
                    parcel2.writeNoException();
                    return true;
                case 14:
                    parcel.enforceInterface("com.ss.android.socialbase.downloader.db.ISqlDownloadCacheAidl");
                    j(parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readLong());
                    parcel2.writeNoException();
                    return true;
                case 15:
                    parcel.enforceInterface("com.ss.android.socialbase.downloader.db.ISqlDownloadCacheAidl");
                    j(parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt());
                    parcel2.writeNoException();
                    return true;
                case 16:
                    parcel.enforceInterface("com.ss.android.socialbase.downloader.db.ISqlDownloadCacheAidl");
                    com.ss.android.socialbase.downloader.ae.cw cwVarJ = j(parcel.readInt(), parcel.readInt());
                    parcel2.writeNoException();
                    if (cwVarJ != null) {
                        parcel2.writeInt(1);
                        cwVarJ.writeToParcel(parcel2, 1);
                    } else {
                        parcel2.writeInt(0);
                    }
                    return true;
                case 17:
                    parcel.enforceInterface("com.ss.android.socialbase.downloader.db.ISqlDownloadCacheAidl");
                    boolean zJ2 = j(parcel.readInt() != 0 ? com.ss.android.socialbase.downloader.ae.cw.CREATOR.createFromParcel(parcel) : null);
                    parcel2.writeNoException();
                    parcel2.writeInt(zJ2 ? 1 : 0);
                    return true;
                case 18:
                    parcel.enforceInterface("com.ss.android.socialbase.downloader.db.ISqlDownloadCacheAidl");
                    boolean zUp = up(parcel.readInt());
                    parcel2.writeNoException();
                    parcel2.writeInt(zUp ? 1 : 0);
                    return true;
                case 19:
                    parcel.enforceInterface("com.ss.android.socialbase.downloader.db.ISqlDownloadCacheAidl");
                    boolean zM = m(parcel.readInt());
                    parcel2.writeNoException();
                    parcel2.writeInt(zM ? 1 : 0);
                    return true;
                case 20:
                    parcel.enforceInterface("com.ss.android.socialbase.downloader.db.ISqlDownloadCacheAidl");
                    cw();
                    parcel2.writeNoException();
                    return true;
                case 21:
                    parcel.enforceInterface("com.ss.android.socialbase.downloader.db.ISqlDownloadCacheAidl");
                    com.ss.android.socialbase.downloader.ae.cw cwVarAe = ae(parcel.readInt());
                    parcel2.writeNoException();
                    if (cwVarAe != null) {
                        parcel2.writeInt(1);
                        cwVarAe.writeToParcel(parcel2, 1);
                    } else {
                        parcel2.writeInt(0);
                    }
                    return true;
                case 22:
                    parcel.enforceInterface("com.ss.android.socialbase.downloader.db.ISqlDownloadCacheAidl");
                    com.ss.android.socialbase.downloader.ae.cw cwVarJ2 = j(parcel.readInt(), parcel.readLong(), parcel.readString(), parcel.readString());
                    parcel2.writeNoException();
                    if (cwVarJ2 != null) {
                        parcel2.writeInt(1);
                        cwVarJ2.writeToParcel(parcel2, 1);
                    } else {
                        parcel2.writeInt(0);
                    }
                    return true;
                case 23:
                    parcel.enforceInterface("com.ss.android.socialbase.downloader.db.ISqlDownloadCacheAidl");
                    com.ss.android.socialbase.downloader.ae.cw cwVarJ3 = j(parcel.readInt(), parcel.readLong());
                    parcel2.writeNoException();
                    if (cwVarJ3 != null) {
                        parcel2.writeInt(1);
                        cwVarJ3.writeToParcel(parcel2, 1);
                    } else {
                        parcel2.writeInt(0);
                    }
                    return true;
                case 24:
                    parcel.enforceInterface("com.ss.android.socialbase.downloader.db.ISqlDownloadCacheAidl");
                    com.ss.android.socialbase.downloader.ae.cw cwVarXt2 = xt(parcel.readInt(), parcel.readLong());
                    parcel2.writeNoException();
                    if (cwVarXt2 != null) {
                        parcel2.writeInt(1);
                        cwVarXt2.writeToParcel(parcel2, 1);
                    } else {
                        parcel2.writeInt(0);
                    }
                    return true;
                case 25:
                    parcel.enforceInterface("com.ss.android.socialbase.downloader.db.ISqlDownloadCacheAidl");
                    com.ss.android.socialbase.downloader.ae.cw cwVarTl = tl(parcel.readInt());
                    parcel2.writeNoException();
                    if (cwVarTl != null) {
                        parcel2.writeInt(1);
                        cwVarTl.writeToParcel(parcel2, 1);
                    } else {
                        parcel2.writeInt(0);
                    }
                    return true;
                case 26:
                    parcel.enforceInterface("com.ss.android.socialbase.downloader.db.ISqlDownloadCacheAidl");
                    com.ss.android.socialbase.downloader.ae.cw cwVarCw = cw(parcel.readInt(), parcel.readLong());
                    parcel2.writeNoException();
                    if (cwVarCw != null) {
                        parcel2.writeInt(1);
                        cwVarCw.writeToParcel(parcel2, 1);
                    } else {
                        parcel2.writeInt(0);
                    }
                    return true;
                case 27:
                    parcel.enforceInterface("com.ss.android.socialbase.downloader.db.ISqlDownloadCacheAidl");
                    com.ss.android.socialbase.downloader.ae.cw cwVarR = r(parcel.readInt(), parcel.readLong());
                    parcel2.writeNoException();
                    if (cwVarR != null) {
                        parcel2.writeInt(1);
                        cwVarR.writeToParcel(parcel2, 1);
                    } else {
                        parcel2.writeInt(0);
                    }
                    return true;
                case 28:
                    parcel.enforceInterface("com.ss.android.socialbase.downloader.db.ISqlDownloadCacheAidl");
                    com.ss.android.socialbase.downloader.ae.cw cwVarUp = up(parcel.readInt(), parcel.readLong());
                    parcel2.writeNoException();
                    if (cwVarUp != null) {
                        parcel2.writeInt(1);
                        cwVarUp.writeToParcel(parcel2, 1);
                    } else {
                        parcel2.writeInt(0);
                    }
                    return true;
                case 29:
                    parcel.enforceInterface("com.ss.android.socialbase.downloader.db.ISqlDownloadCacheAidl");
                    com.ss.android.socialbase.downloader.ae.cw cwVarG = g(parcel.readInt());
                    parcel2.writeNoException();
                    if (cwVarG != null) {
                        parcel2.writeInt(1);
                        cwVarG.writeToParcel(parcel2, 1);
                    } else {
                        parcel2.writeInt(0);
                    }
                    return true;
                case 30:
                    parcel.enforceInterface("com.ss.android.socialbase.downloader.db.ISqlDownloadCacheAidl");
                    com.ss.android.socialbase.downloader.ae.cw cwVarOq = oq(parcel.readInt());
                    parcel2.writeNoException();
                    if (cwVarOq != null) {
                        parcel2.writeInt(1);
                        cwVarOq.writeToParcel(parcel2, 1);
                    } else {
                        parcel2.writeInt(0);
                    }
                    return true;
                case 31:
                    parcel.enforceInterface("com.ss.android.socialbase.downloader.db.ISqlDownloadCacheAidl");
                    boolean zR = r();
                    parcel2.writeNoException();
                    parcel2.writeInt(zR ? 1 : 0);
                    return true;
                case 32:
                    parcel.enforceInterface("com.ss.android.socialbase.downloader.db.ISqlDownloadCacheAidl");
                    boolean zUp2 = up();
                    parcel2.writeNoException();
                    parcel2.writeInt(zUp2 ? 1 : 0);
                    return true;
                case 33:
                    parcel.enforceInterface("com.ss.android.socialbase.downloader.db.ISqlDownloadCacheAidl");
                    xt(parcel.readInt() != 0 ? com.ss.android.socialbase.downloader.ae.cw.CREATOR.createFromParcel(parcel) : null);
                    parcel2.writeNoException();
                    return true;
                case 34:
                    parcel.enforceInterface("com.ss.android.socialbase.downloader.db.ISqlDownloadCacheAidl");
                    j(parcel.readInt(), parcel.createTypedArrayList(com.ss.android.socialbase.downloader.ae.xt.CREATOR));
                    parcel2.writeNoException();
                    return true;
                case 35:
                    parcel.enforceInterface("com.ss.android.socialbase.downloader.db.ISqlDownloadCacheAidl");
                    xt(parcel.readInt(), parcel.createTypedArrayList(com.ss.android.socialbase.downloader.ae.xt.CREATOR));
                    parcel2.writeNoException();
                    return true;
                case 36:
                    parcel.enforceInterface("com.ss.android.socialbase.downloader.db.ISqlDownloadCacheAidl");
                    j(xt.j.j(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                default:
                    return super.onTransact(i, parcel, parcel2, i2);
            }
        }

        /* JADX INFO: renamed from: com.ss.android.socialbase.downloader.cw.cw$j$j, reason: collision with other inner class name */
        private static class C0610j implements cw {
            public static cw j;
            private IBinder xt;

            C0610j(IBinder iBinder) {
                this.xt = iBinder;
            }

            @Override // com.ss.android.socialbase.downloader.cw.cw
            public com.ss.android.socialbase.downloader.ae.cw ae(int i) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ss.android.socialbase.downloader.db.ISqlDownloadCacheAidl");
                    parcelObtain.writeInt(i);
                    if (!this.xt.transact(21, parcelObtain, parcelObtain2, 0) && j.m() != null) {
                        return j.m().ae(i);
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0 ? com.ss.android.socialbase.downloader.ae.cw.CREATOR.createFromParcel(parcelObtain2) : null;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.xt;
            }

            @Override // com.ss.android.socialbase.downloader.cw.cw
            public List<com.ss.android.socialbase.downloader.ae.cw> cw(String str) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ss.android.socialbase.downloader.db.ISqlDownloadCacheAidl");
                    parcelObtain.writeString(str);
                    if (!this.xt.transact(6, parcelObtain, parcelObtain2, 0) && j.m() != null) {
                        return j.m().cw(str);
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.createTypedArrayList(com.ss.android.socialbase.downloader.ae.cw.CREATOR);
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.ss.android.socialbase.downloader.cw.cw
            public com.ss.android.socialbase.downloader.ae.cw g(int i) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ss.android.socialbase.downloader.db.ISqlDownloadCacheAidl");
                    parcelObtain.writeInt(i);
                    if (!this.xt.transact(29, parcelObtain, parcelObtain2, 0) && j.m() != null) {
                        return j.m().g(i);
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0 ? com.ss.android.socialbase.downloader.ae.cw.CREATOR.createFromParcel(parcelObtain2) : null;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.ss.android.socialbase.downloader.cw.cw
            public void j() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ss.android.socialbase.downloader.db.ISqlDownloadCacheAidl");
                    if (this.xt.transact(1, parcelObtain, parcelObtain2, 0) || j.m() == null) {
                        parcelObtain2.readException();
                    } else {
                        j.m().j();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.ss.android.socialbase.downloader.cw.cw
            public boolean m(int i) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ss.android.socialbase.downloader.db.ISqlDownloadCacheAidl");
                    parcelObtain.writeInt(i);
                    if (!this.xt.transact(19, parcelObtain, parcelObtain2, 0) && j.m() != null) {
                        return j.m().m(i);
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.ss.android.socialbase.downloader.cw.cw
            public com.ss.android.socialbase.downloader.ae.cw oq(int i) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ss.android.socialbase.downloader.db.ISqlDownloadCacheAidl");
                    parcelObtain.writeInt(i);
                    if (!this.xt.transact(30, parcelObtain, parcelObtain2, 0) && j.m() != null) {
                        return j.m().oq(i);
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0 ? com.ss.android.socialbase.downloader.ae.cw.CREATOR.createFromParcel(parcelObtain2) : null;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.ss.android.socialbase.downloader.cw.cw
            public List<com.ss.android.socialbase.downloader.ae.cw> r(String str) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ss.android.socialbase.downloader.db.ISqlDownloadCacheAidl");
                    parcelObtain.writeString(str);
                    if (!this.xt.transact(7, parcelObtain, parcelObtain2, 0) && j.m() != null) {
                        return j.m().r(str);
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.createTypedArrayList(com.ss.android.socialbase.downloader.ae.cw.CREATOR);
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.ss.android.socialbase.downloader.cw.cw
            public com.ss.android.socialbase.downloader.ae.cw tl(int i) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ss.android.socialbase.downloader.db.ISqlDownloadCacheAidl");
                    parcelObtain.writeInt(i);
                    if (!this.xt.transact(25, parcelObtain, parcelObtain2, 0) && j.m() != null) {
                        return j.m().tl(i);
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0 ? com.ss.android.socialbase.downloader.ae.cw.CREATOR.createFromParcel(parcelObtain2) : null;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.ss.android.socialbase.downloader.cw.cw
            public boolean up(int i) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ss.android.socialbase.downloader.db.ISqlDownloadCacheAidl");
                    parcelObtain.writeInt(i);
                    if (!this.xt.transact(18, parcelObtain, parcelObtain2, 0) && j.m() != null) {
                        return j.m().up(i);
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.ss.android.socialbase.downloader.cw.cw
            public com.ss.android.socialbase.downloader.ae.cw xt(int i) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ss.android.socialbase.downloader.db.ISqlDownloadCacheAidl");
                    parcelObtain.writeInt(i);
                    if (!this.xt.transact(3, parcelObtain, parcelObtain2, 0) && j.m() != null) {
                        return j.m().xt(i);
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0 ? com.ss.android.socialbase.downloader.ae.cw.CREATOR.createFromParcel(parcelObtain2) : null;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.ss.android.socialbase.downloader.cw.cw
            public boolean j(int i) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ss.android.socialbase.downloader.db.ISqlDownloadCacheAidl");
                    parcelObtain.writeInt(i);
                    if (!this.xt.transact(2, parcelObtain, parcelObtain2, 0) && j.m() != null) {
                        return j.m().j(i);
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.ss.android.socialbase.downloader.cw.cw
            public List<com.ss.android.socialbase.downloader.ae.xt> cw(int i) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ss.android.socialbase.downloader.db.ISqlDownloadCacheAidl");
                    parcelObtain.writeInt(i);
                    if (!this.xt.transact(9, parcelObtain, parcelObtain2, 0) && j.m() != null) {
                        return j.m().cw(i);
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.createTypedArrayList(com.ss.android.socialbase.downloader.ae.xt.CREATOR);
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.ss.android.socialbase.downloader.cw.cw
            public void r(int i) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ss.android.socialbase.downloader.db.ISqlDownloadCacheAidl");
                    parcelObtain.writeInt(i);
                    if (!this.xt.transact(10, parcelObtain, parcelObtain2, 0) && j.m() != null) {
                        j.m().r(i);
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.ss.android.socialbase.downloader.cw.cw
            public com.ss.android.socialbase.downloader.ae.cw up(int i, long j2) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ss.android.socialbase.downloader.db.ISqlDownloadCacheAidl");
                    parcelObtain.writeInt(i);
                    parcelObtain.writeLong(j2);
                    if (!this.xt.transact(28, parcelObtain, parcelObtain2, 0) && j.m() != null) {
                        return j.m().up(i, j2);
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0 ? com.ss.android.socialbase.downloader.ae.cw.CREATOR.createFromParcel(parcelObtain2) : null;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.ss.android.socialbase.downloader.cw.cw
            public List<com.ss.android.socialbase.downloader.ae.cw> xt(String str) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ss.android.socialbase.downloader.db.ISqlDownloadCacheAidl");
                    parcelObtain.writeString(str);
                    if (!this.xt.transact(5, parcelObtain, parcelObtain2, 0) && j.m() != null) {
                        return j.m().xt(str);
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.createTypedArrayList(com.ss.android.socialbase.downloader.ae.cw.CREATOR);
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.ss.android.socialbase.downloader.cw.cw
            public List<com.ss.android.socialbase.downloader.ae.cw> j(String str) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ss.android.socialbase.downloader.db.ISqlDownloadCacheAidl");
                    parcelObtain.writeString(str);
                    if (!this.xt.transact(4, parcelObtain, parcelObtain2, 0) && j.m() != null) {
                        return j.m().j(str);
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.createTypedArrayList(com.ss.android.socialbase.downloader.ae.cw.CREATOR);
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.ss.android.socialbase.downloader.cw.cw
            public com.ss.android.socialbase.downloader.ae.cw r(int i, long j2) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ss.android.socialbase.downloader.db.ISqlDownloadCacheAidl");
                    parcelObtain.writeInt(i);
                    parcelObtain.writeLong(j2);
                    if (!this.xt.transact(27, parcelObtain, parcelObtain2, 0) && j.m() != null) {
                        return j.m().r(i, j2);
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0 ? com.ss.android.socialbase.downloader.ae.cw.CREATOR.createFromParcel(parcelObtain2) : null;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.ss.android.socialbase.downloader.cw.cw
            public void cw() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ss.android.socialbase.downloader.db.ISqlDownloadCacheAidl");
                    if (!this.xt.transact(20, parcelObtain, parcelObtain2, 0) && j.m() != null) {
                        j.m().cw();
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.ss.android.socialbase.downloader.cw.cw
            public List<com.ss.android.socialbase.downloader.ae.cw> xt() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ss.android.socialbase.downloader.db.ISqlDownloadCacheAidl");
                    if (!this.xt.transact(8, parcelObtain, parcelObtain2, 0) && j.m() != null) {
                        return j.m().xt();
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.createTypedArrayList(com.ss.android.socialbase.downloader.ae.cw.CREATOR);
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.ss.android.socialbase.downloader.cw.cw
            public boolean up() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ss.android.socialbase.downloader.db.ISqlDownloadCacheAidl");
                    if (!this.xt.transact(32, parcelObtain, parcelObtain2, 0) && j.m() != null) {
                        return j.m().up();
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.ss.android.socialbase.downloader.cw.cw
            public com.ss.android.socialbase.downloader.ae.cw cw(int i, long j2) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ss.android.socialbase.downloader.db.ISqlDownloadCacheAidl");
                    parcelObtain.writeInt(i);
                    parcelObtain.writeLong(j2);
                    if (!this.xt.transact(26, parcelObtain, parcelObtain2, 0) && j.m() != null) {
                        return j.m().cw(i, j2);
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0 ? com.ss.android.socialbase.downloader.ae.cw.CREATOR.createFromParcel(parcelObtain2) : null;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.ss.android.socialbase.downloader.cw.cw
            public void j(com.ss.android.socialbase.downloader.ae.xt xtVar) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ss.android.socialbase.downloader.db.ISqlDownloadCacheAidl");
                    if (xtVar != null) {
                        parcelObtain.writeInt(1);
                        xtVar.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    if (!this.xt.transact(11, parcelObtain, parcelObtain2, 0) && j.m() != null) {
                        j.m().j(xtVar);
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.ss.android.socialbase.downloader.cw.cw
            public boolean r() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ss.android.socialbase.downloader.db.ISqlDownloadCacheAidl");
                    if (!this.xt.transact(31, parcelObtain, parcelObtain2, 0) && j.m() != null) {
                        return j.m().r();
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.ss.android.socialbase.downloader.cw.cw
            public void xt(com.ss.android.socialbase.downloader.ae.xt xtVar) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ss.android.socialbase.downloader.db.ISqlDownloadCacheAidl");
                    if (xtVar != null) {
                        parcelObtain.writeInt(1);
                        xtVar.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    if (!this.xt.transact(12, parcelObtain, parcelObtain2, 0) && j.m() != null) {
                        j.m().xt(xtVar);
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.ss.android.socialbase.downloader.cw.cw
            public void j(int i, int i2, long j2) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ss.android.socialbase.downloader.db.ISqlDownloadCacheAidl");
                    parcelObtain.writeInt(i);
                    parcelObtain.writeInt(i2);
                    parcelObtain.writeLong(j2);
                    if (!this.xt.transact(13, parcelObtain, parcelObtain2, 0) && j.m() != null) {
                        j.m().j(i, i2, j2);
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.ss.android.socialbase.downloader.cw.cw
            public com.ss.android.socialbase.downloader.ae.cw xt(int i, long j2) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ss.android.socialbase.downloader.db.ISqlDownloadCacheAidl");
                    parcelObtain.writeInt(i);
                    parcelObtain.writeLong(j2);
                    if (!this.xt.transact(24, parcelObtain, parcelObtain2, 0) && j.m() != null) {
                        return j.m().xt(i, j2);
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0 ? com.ss.android.socialbase.downloader.ae.cw.CREATOR.createFromParcel(parcelObtain2) : null;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.ss.android.socialbase.downloader.cw.cw
            public void j(int i, int i2, int i3, long j2) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ss.android.socialbase.downloader.db.ISqlDownloadCacheAidl");
                    parcelObtain.writeInt(i);
                    parcelObtain.writeInt(i2);
                    parcelObtain.writeInt(i3);
                    parcelObtain.writeLong(j2);
                    if (!this.xt.transact(14, parcelObtain, parcelObtain2, 0) && j.m() != null) {
                        j.m().j(i, i2, i3, j2);
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.ss.android.socialbase.downloader.cw.cw
            public void xt(com.ss.android.socialbase.downloader.ae.cw cwVar) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ss.android.socialbase.downloader.db.ISqlDownloadCacheAidl");
                    if (cwVar != null) {
                        parcelObtain.writeInt(1);
                        cwVar.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    if (!this.xt.transact(33, parcelObtain, parcelObtain2, 0) && j.m() != null) {
                        j.m().xt(cwVar);
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.ss.android.socialbase.downloader.cw.cw
            public void j(int i, int i2, int i3, int i4) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ss.android.socialbase.downloader.db.ISqlDownloadCacheAidl");
                    parcelObtain.writeInt(i);
                    parcelObtain.writeInt(i2);
                    parcelObtain.writeInt(i3);
                    parcelObtain.writeInt(i4);
                    if (!this.xt.transact(15, parcelObtain, parcelObtain2, 0) && j.m() != null) {
                        j.m().j(i, i2, i3, i4);
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.ss.android.socialbase.downloader.cw.cw
            public void xt(int i, List<com.ss.android.socialbase.downloader.ae.xt> list) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ss.android.socialbase.downloader.db.ISqlDownloadCacheAidl");
                    parcelObtain.writeInt(i);
                    parcelObtain.writeTypedList(list);
                    if (!this.xt.transact(35, parcelObtain, parcelObtain2, 0) && j.m() != null) {
                        j.m().xt(i, list);
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.ss.android.socialbase.downloader.cw.cw
            public com.ss.android.socialbase.downloader.ae.cw j(int i, int i2) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ss.android.socialbase.downloader.db.ISqlDownloadCacheAidl");
                    parcelObtain.writeInt(i);
                    parcelObtain.writeInt(i2);
                    if (!this.xt.transact(16, parcelObtain, parcelObtain2, 0) && j.m() != null) {
                        return j.m().j(i, i2);
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0 ? com.ss.android.socialbase.downloader.ae.cw.CREATOR.createFromParcel(parcelObtain2) : null;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.ss.android.socialbase.downloader.cw.cw
            public boolean j(com.ss.android.socialbase.downloader.ae.cw cwVar) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ss.android.socialbase.downloader.db.ISqlDownloadCacheAidl");
                    if (cwVar != null) {
                        parcelObtain.writeInt(1);
                        cwVar.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    if (!this.xt.transact(17, parcelObtain, parcelObtain2, 0) && j.m() != null) {
                        return j.m().j(cwVar);
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.ss.android.socialbase.downloader.cw.cw
            public com.ss.android.socialbase.downloader.ae.cw j(int i, long j2, String str, String str2) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ss.android.socialbase.downloader.db.ISqlDownloadCacheAidl");
                    parcelObtain.writeInt(i);
                    parcelObtain.writeLong(j2);
                    parcelObtain.writeString(str);
                    parcelObtain.writeString(str2);
                    if (!this.xt.transact(22, parcelObtain, parcelObtain2, 0) && j.m() != null) {
                        return j.m().j(i, j2, str, str2);
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0 ? com.ss.android.socialbase.downloader.ae.cw.CREATOR.createFromParcel(parcelObtain2) : null;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.ss.android.socialbase.downloader.cw.cw
            public com.ss.android.socialbase.downloader.ae.cw j(int i, long j2) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ss.android.socialbase.downloader.db.ISqlDownloadCacheAidl");
                    parcelObtain.writeInt(i);
                    parcelObtain.writeLong(j2);
                    if (!this.xt.transact(23, parcelObtain, parcelObtain2, 0) && j.m() != null) {
                        return j.m().j(i, j2);
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0 ? com.ss.android.socialbase.downloader.ae.cw.CREATOR.createFromParcel(parcelObtain2) : null;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.ss.android.socialbase.downloader.cw.cw
            public void j(int i, List<com.ss.android.socialbase.downloader.ae.xt> list) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ss.android.socialbase.downloader.db.ISqlDownloadCacheAidl");
                    parcelObtain.writeInt(i);
                    parcelObtain.writeTypedList(list);
                    if (!this.xt.transact(34, parcelObtain, parcelObtain2, 0) && j.m() != null) {
                        j.m().j(i, list);
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.ss.android.socialbase.downloader.cw.cw
            public void j(xt xtVar) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ss.android.socialbase.downloader.db.ISqlDownloadCacheAidl");
                    parcelObtain.writeStrongBinder(xtVar != null ? xtVar.asBinder() : null);
                    if (!this.xt.transact(36, parcelObtain, parcelObtain2, 0) && j.m() != null) {
                        j.m().j(xtVar);
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }
    }
}
