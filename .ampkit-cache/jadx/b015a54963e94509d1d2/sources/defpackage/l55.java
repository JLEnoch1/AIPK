package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import defpackage.cx4;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes5.dex */
public abstract class l55<T> extends Handler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public WeakReference<T> f23822a;

    public l55(Looper looper, T t) {
        super(looper);
        this.f23822a = new WeakReference<>(t);
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        super.handleMessage(message);
        if (this.f23822a.get() == null) {
            return;
        }
        cx4.a aVar = (cx4.a) this;
        cx4 cx4Var = (cx4) this.f23822a.get();
        synchronized (aVar) {
            int i = message.what;
            if (i == 100) {
                cx4.d(cx4Var, ((Integer) message.obj).intValue());
            } else if (i == 101) {
                cx4Var.a();
            }
        }
    }
}
