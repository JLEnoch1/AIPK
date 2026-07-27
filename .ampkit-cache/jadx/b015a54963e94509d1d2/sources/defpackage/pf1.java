package defpackage;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: loaded from: classes4.dex */
public interface pf1 extends IInterface {

    public static abstract class a extends Binder implements pf1 {

        /* JADX INFO: renamed from: pf1$a$a, reason: collision with other inner class name */
        private static class C0714a implements pf1 {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public static pf1 f25232b;

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private IBinder f25233a;

            C0714a(IBinder iBinder) {
                this.f25233a = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f25233a;
            }

            @Override // defpackage.pf1
            public void l0(Bundle bundle) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.mcs.aidl.IMcsSdkService");
                    if (bundle != null) {
                        parcelObtain.writeInt(1);
                        bundle.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    if (this.f25233a.transact(1, parcelObtain, parcelObtain2, 0) || a.f() == null) {
                        parcelObtain2.readException();
                    } else {
                        a.f().l0(bundle);
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }

        public static pf1 b(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.mcs.aidl.IMcsSdkService");
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof pf1)) ? new C0714a(iBinder) : (pf1) iInterfaceQueryLocalInterface;
        }

        public static pf1 f() {
            return C0714a.f25232b;
        }
    }

    void l0(Bundle bundle);
}
