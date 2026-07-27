package defpackage;

import android.os.Binder;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.util.Log;
import com.hihonor.push.sdk.b;
import com.hihonor.push.sdk.h;
import defpackage.ft4;

/* JADX INFO: loaded from: classes4.dex */
public interface v25 extends IInterface {

    public static abstract class a extends Binder implements v25 {
        public a() {
            attachInterface(this, "com.hihonor.push.framework.aidl.IPushCallback");
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            if (i != 1) {
                if (i != 1598968902) {
                    return super.onTransact(i, parcel, parcel2, i2);
                }
                parcel2.writeString("com.hihonor.push.framework.aidl.IPushCallback");
                return true;
            }
            parcel.enforceInterface("com.hihonor.push.framework.aidl.IPushCallback");
            b bVarCreateFromParcel = parcel.readInt() != 0 ? b.CREATOR.createFromParcel(parcel) : null;
            d75 d75Var = (d75) this;
            Log.i("IPCCallback", "onResult parse start.");
            Bundle bundle = bVarCreateFromParcel.f11967b;
            Bundle bundle2 = bVarCreateFromParcel.f11968c;
            b83 b83Var = new b83();
            i55.d(bundle, b83Var);
            Object obj = d75Var.f20042a;
            if (obj instanceof ey4) {
                i55.d(bundle2, (ey4) obj);
            }
            s75 s75Var = d75Var.f20043b;
            h hVar = new h(b83Var.getStatusCode(), b83Var.getStatusMessage());
            Object obj2 = d75Var.f20042a;
            ft4.b bVar = (ft4.b) s75Var;
            bVar.getClass();
            ft4 ft4Var = ft4.f21351c;
            cm5<?> cm5Var = bVar.f21359a;
            ft4Var.getClass();
            Log.i("HonorApiManager", "sendResolveResult start");
            Handler handler = ft4Var.f21352a;
            handler.sendMessage(handler.obtainMessage(2, cm5Var));
            bVar.f21359a.b(hVar, obj2);
            Log.i("IPCCallback", "onResult parse end.");
            parcel2.writeNoException();
            return true;
        }
    }
}
