package defpackage;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.hihonor.push.sdk.b;
import defpackage.v25;

/* JADX INFO: loaded from: classes4.dex */
public interface w35 extends IInterface {

    public static abstract class a extends Binder implements w35 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int f27287a = 0;

        /* JADX INFO: renamed from: w35$a$a, reason: collision with other inner class name */
        public static class C0723a implements w35 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public IBinder f27288a;

            public C0723a(IBinder iBinder) {
                this.f27288a = iBinder;
            }

            @Override // defpackage.w35
            public void A(b bVar, v25 v25Var) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.hihonor.push.framework.aidl.IPushInvoke");
                    parcelObtain.writeInt(1);
                    parcelObtain.writeString(bVar.f11966a);
                    parcelObtain.writeBundle(bVar.f11967b);
                    parcelObtain.writeBundle(bVar.f11968c);
                    parcelObtain.writeStrongBinder(v25Var != null ? (v25.a) v25Var : null);
                    if (!this.f27288a.transact(1, parcelObtain, parcelObtain2, 0)) {
                        int i = a.f27287a;
                    }
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f27288a;
            }
        }
    }

    void A(b bVar, v25 v25Var);
}
