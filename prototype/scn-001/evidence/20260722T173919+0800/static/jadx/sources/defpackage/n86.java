package defpackage;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: loaded from: classes3.dex */
public class n86 extends Handler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Looper f24522a;

    public n86(Looper looper) {
        super(looper);
        this.f24522a = Looper.getMainLooper();
    }

    public n86(Looper looper, Handler.Callback callback) {
        super(looper, callback);
        this.f24522a = Looper.getMainLooper();
    }
}
