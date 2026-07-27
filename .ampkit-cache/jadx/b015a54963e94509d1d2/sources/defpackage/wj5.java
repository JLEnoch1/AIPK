package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes5.dex */
public class wj5 extends Handler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    WeakReference<a> f27444a;

    public interface a {
        void j(Message message);
    }

    public wj5(Looper looper, a aVar) {
        super(looper);
        this.f27444a = new WeakReference<>(aVar);
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        a aVar = this.f27444a.get();
        if (aVar == null || message == null) {
            return;
        }
        aVar.j(message);
    }
}
