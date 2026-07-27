package ms.bz.bd.c.Pgl;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.bytedance.sdk.component.utils.vl;
import com.facebook.stetho.dumpapp.Framer;

/* JADX INFO: loaded from: classes5.dex */
public final class pblt implements IInterface {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final IBinder f24373a;

    public pblt(IBinder iBinder) {
        this.f24373a = iBinder;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return null;
    }

    public final String j() throws Throwable {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken((String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "d68e76", new byte[]{118, 59, 70, Framer.STDIN_REQUEST_FRAME_PREFIX, 18, 52, 110, 89, 109, 48, 99, 61, 72, 20, 1, 37, 116, 18, 123, 35, 124, 55, 78, Framer.STDIN_REQUEST_FRAME_PREFIX, Framer.ENTER_FRAME_PREFIX, 5, 98, 1, 96, 54, 112, 61, 79, 56, 6, 53, 98, 5, 111, 52, 118, Framer.STDOUT_FRAME_PREFIX}));
            try {
                try {
                    this.f24373a.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    String string = parcelObtain2.readString();
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    return string;
                } catch (Exception e) {
                    e = e;
                    vl.j(e);
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    return null;
                }
            } catch (Throwable th) {
                th = th;
                parcelObtain2.recycle();
                parcelObtain.recycle();
                throw th;
            }
        } catch (Exception e2) {
            e = e2;
        } catch (Throwable th2) {
            th = th2;
            parcelObtain2.recycle();
            parcelObtain.recycle();
            throw th;
        }
    }
}
