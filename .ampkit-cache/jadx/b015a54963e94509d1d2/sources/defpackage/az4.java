package defpackage;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.text.TextUtils;
import com.ss.android.downloadlib.j.j.xt;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public interface az4 extends IInterface {

    public static abstract class a extends Binder implements az4 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static String f1949a = "";

        /* JADX INFO: renamed from: az4$a$a, reason: collision with other inner class name */
        private static class C0019a implements az4 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private IBinder f1950a;

            C0019a(IBinder iBinder) {
                if (TextUtils.isEmpty(a.f1949a)) {
                    JSONObject jSONObjectF = ij5.f();
                    String unused = a.f1949a = iz4.b(jSONObjectF.optString("r"), jSONObjectF.optString("s"));
                }
                this.f1950a = iBinder;
            }

            @Override // defpackage.az4
            public void U(xt xtVar, cg5 cg5Var) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(a.f1949a);
                    if (xtVar != null) {
                        parcelObtain.writeInt(1);
                        xtVar.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    parcelObtain.writeStrongBinder(cg5Var != null ? cg5Var.asBinder() : null);
                    this.f1950a.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f1950a;
            }
        }

        public static az4 b(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(f1949a);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof az4)) ? new C0019a(iBinder) : (az4) iInterfaceQueryLocalInterface;
        }
    }

    void U(xt xtVar, cg5 cg5Var) throws RemoteException;
}
