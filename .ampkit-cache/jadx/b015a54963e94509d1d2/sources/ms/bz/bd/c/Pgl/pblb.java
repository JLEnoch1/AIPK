package ms.bz.bd.c.Pgl;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.facebook.stetho.dumpapp.Framer;
import com.umeng.analytics.pro.ei;

/* JADX INFO: loaded from: classes5.dex */
public final class pblb implements IInterface {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final IBinder f24347a;

    public pblb(IBinder iBinder) {
        this.f24347a = iBinder;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f24347a;
    }

    public final String j() {
        String string;
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken((String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "6d8a6e", new byte[]{36, 105, 70, 91, 8, 97, 32, 86, 39, 60, 52, 103, 5, 38, 28, 98, 37, 73, 108, 60, 34, 104, Framer.STDIN_REQUEST_FRAME_PREFIX, 20, 27, 107, 17, 108, 77, 127, ei.l, 66, 66, 17, 40, 123, Framer.STDOUT_FRAME_PREFIX, 73, 64, 63, 51, 99, 89, 19, 8, 113, 48}));
        } catch (Throwable unused) {
        }
        try {
            this.f24347a.transact(3, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
            string = parcelObtain2.readString();
        } catch (Throwable unused2) {
            parcelObtain.recycle();
            parcelObtain2.recycle();
            string = null;
        }
        parcelObtain.recycle();
        parcelObtain2.recycle();
        return string;
    }
}
