package com.ss.android.socialbase.downloader.ae;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.ss.android.socialbase.downloader.r.ae;
import com.ss.android.socialbase.downloader.r.ed;
import com.ss.android.socialbase.downloader.r.g;
import com.ss.android.socialbase.downloader.r.i;
import com.ss.android.socialbase.downloader.r.jy;
import com.ss.android.socialbase.downloader.r.m;
import com.ss.android.socialbase.downloader.r.oq;
import com.ss.android.socialbase.downloader.r.p;
import com.ss.android.socialbase.downloader.r.qv;
import com.ss.android.socialbase.downloader.r.rn;
import com.ss.android.socialbase.downloader.r.tl;
import com.ss.android.socialbase.downloader.r.v;

/* JADX INFO: loaded from: classes5.dex */
public interface j extends IInterface {
    v ae() throws RemoteException;

    jy cw(int i) throws RemoteException;

    p cw() throws RemoteException;

    i g() throws RemoteException;

    int j(int i) throws RemoteException;

    cw j() throws RemoteException;

    oq j(int i, int i2) throws RemoteException;

    com.ss.android.socialbase.downloader.r.ae m() throws RemoteException;

    qv oq() throws RemoteException;

    tl qv() throws RemoteException;

    rn r() throws RemoteException;

    ed tl() throws RemoteException;

    g up() throws RemoteException;

    int vl() throws RemoteException;

    com.ss.android.socialbase.downloader.r.m xt() throws RemoteException;

    oq xt(int i) throws RemoteException;

    /* JADX INFO: renamed from: com.ss.android.socialbase.downloader.ae.j$j, reason: collision with other inner class name */
    public static abstract class AbstractBinderC0607j extends Binder implements j {
        public AbstractBinderC0607j() {
            attachInterface(this, "com.ss.android.socialbase.downloader.model.DownloadAidlTask");
        }

        public static j j(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.ss.android.socialbase.downloader.model.DownloadAidlTask");
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof j)) ? new C0608j(iBinder) : (j) iInterfaceQueryLocalInterface;
        }

        public static j jy() {
            return C0608j.j;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            if (i == 1598968902) {
                parcel2.writeString("com.ss.android.socialbase.downloader.model.DownloadAidlTask");
                return true;
            }
            switch (i) {
                case 1:
                    parcel.enforceInterface("com.ss.android.socialbase.downloader.model.DownloadAidlTask");
                    cw cwVarJ = j();
                    parcel2.writeNoException();
                    if (cwVarJ != null) {
                        parcel2.writeInt(1);
                        cwVarJ.writeToParcel(parcel2, 1);
                    } else {
                        parcel2.writeInt(0);
                    }
                    return true;
                case 2:
                    parcel.enforceInterface("com.ss.android.socialbase.downloader.model.DownloadAidlTask");
                    com.ss.android.socialbase.downloader.r.m mVarXt = xt();
                    parcel2.writeNoException();
                    parcel2.writeStrongBinder(mVarXt != null ? mVarXt.asBinder() : null);
                    return true;
                case 3:
                    parcel.enforceInterface("com.ss.android.socialbase.downloader.model.DownloadAidlTask");
                    int iJ = j(parcel.readInt());
                    parcel2.writeNoException();
                    parcel2.writeInt(iJ);
                    return true;
                case 4:
                    parcel.enforceInterface("com.ss.android.socialbase.downloader.model.DownloadAidlTask");
                    oq oqVarJ = j(parcel.readInt(), parcel.readInt());
                    parcel2.writeNoException();
                    parcel2.writeStrongBinder(oqVarJ != null ? oqVarJ.asBinder() : null);
                    return true;
                case 5:
                    parcel.enforceInterface("com.ss.android.socialbase.downloader.model.DownloadAidlTask");
                    oq oqVarXt = xt(parcel.readInt());
                    parcel2.writeNoException();
                    parcel2.writeStrongBinder(oqVarXt != null ? oqVarXt.asBinder() : null);
                    return true;
                case 6:
                    parcel.enforceInterface("com.ss.android.socialbase.downloader.model.DownloadAidlTask");
                    p pVarCw = cw();
                    parcel2.writeNoException();
                    parcel2.writeStrongBinder(pVarCw != null ? pVarCw.asBinder() : null);
                    return true;
                case 7:
                    parcel.enforceInterface("com.ss.android.socialbase.downloader.model.DownloadAidlTask");
                    rn rnVarR = r();
                    parcel2.writeNoException();
                    parcel2.writeStrongBinder(rnVarR != null ? rnVarR.asBinder() : null);
                    return true;
                case 8:
                    parcel.enforceInterface("com.ss.android.socialbase.downloader.model.DownloadAidlTask");
                    g gVarUp = up();
                    parcel2.writeNoException();
                    parcel2.writeStrongBinder(gVarUp != null ? gVarUp.asBinder() : null);
                    return true;
                case 9:
                    parcel.enforceInterface("com.ss.android.socialbase.downloader.model.DownloadAidlTask");
                    com.ss.android.socialbase.downloader.r.ae aeVarM = m();
                    parcel2.writeNoException();
                    parcel2.writeStrongBinder(aeVarM != null ? aeVarM.asBinder() : null);
                    return true;
                case 10:
                    parcel.enforceInterface("com.ss.android.socialbase.downloader.model.DownloadAidlTask");
                    v vVarAe = ae();
                    parcel2.writeNoException();
                    parcel2.writeStrongBinder(vVarAe != null ? vVarAe.asBinder() : null);
                    return true;
                case 11:
                    parcel.enforceInterface("com.ss.android.socialbase.downloader.model.DownloadAidlTask");
                    ed edVarTl = tl();
                    parcel2.writeNoException();
                    parcel2.writeStrongBinder(edVarTl != null ? edVarTl.asBinder() : null);
                    return true;
                case 12:
                    parcel.enforceInterface("com.ss.android.socialbase.downloader.model.DownloadAidlTask");
                    i iVarG = g();
                    parcel2.writeNoException();
                    parcel2.writeStrongBinder(iVarG != null ? iVarG.asBinder() : null);
                    return true;
                case 13:
                    parcel.enforceInterface("com.ss.android.socialbase.downloader.model.DownloadAidlTask");
                    qv qvVarOq = oq();
                    parcel2.writeNoException();
                    parcel2.writeStrongBinder(qvVarOq != null ? qvVarOq.asBinder() : null);
                    return true;
                case 14:
                    parcel.enforceInterface("com.ss.android.socialbase.downloader.model.DownloadAidlTask");
                    tl tlVarQv = qv();
                    parcel2.writeNoException();
                    parcel2.writeStrongBinder(tlVarQv != null ? tlVarQv.asBinder() : null);
                    return true;
                case 15:
                    parcel.enforceInterface("com.ss.android.socialbase.downloader.model.DownloadAidlTask");
                    int iVl = vl();
                    parcel2.writeNoException();
                    parcel2.writeInt(iVl);
                    return true;
                case 16:
                    parcel.enforceInterface("com.ss.android.socialbase.downloader.model.DownloadAidlTask");
                    jy jyVarCw = cw(parcel.readInt());
                    parcel2.writeNoException();
                    parcel2.writeStrongBinder(jyVarCw != null ? jyVarCw.asBinder() : null);
                    return true;
                default:
                    return super.onTransact(i, parcel, parcel2, i2);
            }
        }

        /* JADX INFO: renamed from: com.ss.android.socialbase.downloader.ae.j$j$j, reason: collision with other inner class name */
        private static class C0608j implements j {
            public static j j;
            private IBinder xt;

            C0608j(IBinder iBinder) {
                this.xt = iBinder;
            }

            @Override // com.ss.android.socialbase.downloader.ae.j
            public v ae() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ss.android.socialbase.downloader.model.DownloadAidlTask");
                    if (!this.xt.transact(10, parcelObtain, parcelObtain2, 0) && AbstractBinderC0607j.jy() != null) {
                        return AbstractBinderC0607j.jy().ae();
                    }
                    parcelObtain2.readException();
                    return v.j.j(parcelObtain2.readStrongBinder());
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.xt;
            }

            @Override // com.ss.android.socialbase.downloader.ae.j
            public p cw() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ss.android.socialbase.downloader.model.DownloadAidlTask");
                    if (!this.xt.transact(6, parcelObtain, parcelObtain2, 0) && AbstractBinderC0607j.jy() != null) {
                        return AbstractBinderC0607j.jy().cw();
                    }
                    parcelObtain2.readException();
                    return p.j.j(parcelObtain2.readStrongBinder());
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.ss.android.socialbase.downloader.ae.j
            public i g() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ss.android.socialbase.downloader.model.DownloadAidlTask");
                    if (!this.xt.transact(12, parcelObtain, parcelObtain2, 0) && AbstractBinderC0607j.jy() != null) {
                        return AbstractBinderC0607j.jy().g();
                    }
                    parcelObtain2.readException();
                    return i.j.j(parcelObtain2.readStrongBinder());
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.ss.android.socialbase.downloader.ae.j
            public cw j() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ss.android.socialbase.downloader.model.DownloadAidlTask");
                    if (!this.xt.transact(1, parcelObtain, parcelObtain2, 0) && AbstractBinderC0607j.jy() != null) {
                        return AbstractBinderC0607j.jy().j();
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0 ? cw.CREATOR.createFromParcel(parcelObtain2) : null;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.ss.android.socialbase.downloader.ae.j
            public com.ss.android.socialbase.downloader.r.ae m() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ss.android.socialbase.downloader.model.DownloadAidlTask");
                    if (!this.xt.transact(9, parcelObtain, parcelObtain2, 0) && AbstractBinderC0607j.jy() != null) {
                        return AbstractBinderC0607j.jy().m();
                    }
                    parcelObtain2.readException();
                    return ae.j.j(parcelObtain2.readStrongBinder());
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.ss.android.socialbase.downloader.ae.j
            public qv oq() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ss.android.socialbase.downloader.model.DownloadAidlTask");
                    if (!this.xt.transact(13, parcelObtain, parcelObtain2, 0) && AbstractBinderC0607j.jy() != null) {
                        return AbstractBinderC0607j.jy().oq();
                    }
                    parcelObtain2.readException();
                    return qv.j.j(parcelObtain2.readStrongBinder());
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.ss.android.socialbase.downloader.ae.j
            public tl qv() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ss.android.socialbase.downloader.model.DownloadAidlTask");
                    if (!this.xt.transact(14, parcelObtain, parcelObtain2, 0) && AbstractBinderC0607j.jy() != null) {
                        return AbstractBinderC0607j.jy().qv();
                    }
                    parcelObtain2.readException();
                    return tl.j.j(parcelObtain2.readStrongBinder());
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.ss.android.socialbase.downloader.ae.j
            public rn r() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ss.android.socialbase.downloader.model.DownloadAidlTask");
                    if (!this.xt.transact(7, parcelObtain, parcelObtain2, 0) && AbstractBinderC0607j.jy() != null) {
                        return AbstractBinderC0607j.jy().r();
                    }
                    parcelObtain2.readException();
                    return rn.j.j(parcelObtain2.readStrongBinder());
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.ss.android.socialbase.downloader.ae.j
            public ed tl() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ss.android.socialbase.downloader.model.DownloadAidlTask");
                    if (!this.xt.transact(11, parcelObtain, parcelObtain2, 0) && AbstractBinderC0607j.jy() != null) {
                        return AbstractBinderC0607j.jy().tl();
                    }
                    parcelObtain2.readException();
                    return ed.j.j(parcelObtain2.readStrongBinder());
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.ss.android.socialbase.downloader.ae.j
            public g up() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ss.android.socialbase.downloader.model.DownloadAidlTask");
                    if (!this.xt.transact(8, parcelObtain, parcelObtain2, 0) && AbstractBinderC0607j.jy() != null) {
                        return AbstractBinderC0607j.jy().up();
                    }
                    parcelObtain2.readException();
                    return g.j.j(parcelObtain2.readStrongBinder());
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.ss.android.socialbase.downloader.ae.j
            public int vl() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ss.android.socialbase.downloader.model.DownloadAidlTask");
                    if (!this.xt.transact(15, parcelObtain, parcelObtain2, 0) && AbstractBinderC0607j.jy() != null) {
                        return AbstractBinderC0607j.jy().vl();
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.ss.android.socialbase.downloader.ae.j
            public com.ss.android.socialbase.downloader.r.m xt() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ss.android.socialbase.downloader.model.DownloadAidlTask");
                    if (!this.xt.transact(2, parcelObtain, parcelObtain2, 0) && AbstractBinderC0607j.jy() != null) {
                        return AbstractBinderC0607j.jy().xt();
                    }
                    parcelObtain2.readException();
                    return m.j.j(parcelObtain2.readStrongBinder());
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.ss.android.socialbase.downloader.ae.j
            public jy cw(int i) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ss.android.socialbase.downloader.model.DownloadAidlTask");
                    parcelObtain.writeInt(i);
                    if (!this.xt.transact(16, parcelObtain, parcelObtain2, 0) && AbstractBinderC0607j.jy() != null) {
                        return AbstractBinderC0607j.jy().cw(i);
                    }
                    parcelObtain2.readException();
                    return jy.j.j(parcelObtain2.readStrongBinder());
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.ss.android.socialbase.downloader.ae.j
            public oq xt(int i) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ss.android.socialbase.downloader.model.DownloadAidlTask");
                    parcelObtain.writeInt(i);
                    if (!this.xt.transact(5, parcelObtain, parcelObtain2, 0) && AbstractBinderC0607j.jy() != null) {
                        return AbstractBinderC0607j.jy().xt(i);
                    }
                    parcelObtain2.readException();
                    return oq.j.j(parcelObtain2.readStrongBinder());
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.ss.android.socialbase.downloader.ae.j
            public int j(int i) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ss.android.socialbase.downloader.model.DownloadAidlTask");
                    parcelObtain.writeInt(i);
                    if (!this.xt.transact(3, parcelObtain, parcelObtain2, 0) && AbstractBinderC0607j.jy() != null) {
                        return AbstractBinderC0607j.jy().j(i);
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.ss.android.socialbase.downloader.ae.j
            public oq j(int i, int i2) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ss.android.socialbase.downloader.model.DownloadAidlTask");
                    parcelObtain.writeInt(i);
                    parcelObtain.writeInt(i2);
                    if (!this.xt.transact(4, parcelObtain, parcelObtain2, 0) && AbstractBinderC0607j.jy() != null) {
                        return AbstractBinderC0607j.jy().j(i, i2);
                    }
                    parcelObtain2.readException();
                    return oq.j.j(parcelObtain2.readStrongBinder());
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }
    }
}
