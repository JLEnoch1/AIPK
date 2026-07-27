package ms.bz.bd.c.Pgl;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.bytedance.sdk.component.utils.vl;
import com.facebook.stetho.dumpapp.Framer;
import com.umeng.analytics.pro.ei;

/* JADX INFO: loaded from: classes5.dex */
public final class pblp implements IInterface {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final IBinder f24367a;

    public pblp(IBinder iBinder) {
        this.f24367a = iBinder;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f24367a;
    }

    public final String j() {
        String string;
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken((String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "f0e422", new byte[]{116, 61, 27, ei.l, 24, 42, 97, 24, 39, 42, Framer.EXIT_FRAME_PREFIX, 34, 19, 78, 9, 32, 115, 24, 55, 97, 57, 51, 31, 68, 1, 107, 74, 1, Framer.STDOUT_FRAME_PREFIX, 106, 83, 55, 0, 73, ei.l, 32, 76, 21, Framer.STDOUT_FRAME_PREFIX, 106, 99, 59, 16, 73, 8, 55, 86, 20, 38, 114, 126, Framer.STDOUT_FRAME_PREFIX, 19}));
            try {
                this.f24367a.transact(1, parcelObtain, parcelObtain2, 0);
                parcelObtain2.readException();
                string = parcelObtain2.readString();
            } catch (Throwable th) {
                th = th;
                parcelObtain.recycle();
                parcelObtain2.recycle();
                vl.j(th);
                string = null;
            }
        } catch (Throwable th2) {
            th = th2;
        }
        parcelObtain.recycle();
        parcelObtain2.recycle();
        return string;
    }
}
