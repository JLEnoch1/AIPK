package ms.bz.bd.c.Pgl;

import android.os.IBinder;
import android.os.IInterface;

/* JADX INFO: loaded from: classes5.dex */
public final class c1 implements IInterface {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public IBinder f24320a;

    public c1(IBinder iBinder) {
        this.f24320a = iBinder;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f24320a;
    }
}
