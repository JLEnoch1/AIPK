package defpackage;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: loaded from: classes4.dex */
public interface qp4 extends IInterface {

    public static abstract class a extends Binder implements qp4 {

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: qp4$a$a, reason: collision with other inner class name */
        static class C0718a implements qp4 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public IBinder f25668a;

            public C0718a(IBinder iBinder) {
                this.f25668a = iBinder;
            }

            public String a(String str, String str2, String str3) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.heytap.openid.IOpenID");
                    parcelObtain.writeString(str);
                    parcelObtain.writeString(str2);
                    parcelObtain.writeString(str3);
                    this.f25668a.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f25668a;
            }
        }

        public static qp4 b(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.heytap.openid.IOpenID");
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof qp4)) ? new C0718a(iBinder) : (qp4) iInterfaceQueryLocalInterface;
        }
    }
}
