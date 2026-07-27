package defpackage;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: loaded from: classes3.dex */
public class ip5 extends Handler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Looper f22828a;

    public ip5(Looper looper) {
        super(looper);
        this.f22828a = Looper.getMainLooper();
    }

    public ip5(Looper looper, Handler.Callback callback) {
        super(looper, callback);
        this.f22828a = Looper.getMainLooper();
    }
}
