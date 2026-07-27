package anet.channel.request;

import anet.channel.util.ALog;
import java.util.concurrent.Future;

/* JADX INFO: loaded from: classes.dex */
public class b implements Cancelable {
    public static final b NULL = new b(null, null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Future<?> f1630a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f1631b;

    public b(Future<?> future, String str) {
        this.f1630a = future;
        this.f1631b = str;
    }

    @Override // anet.channel.request.Cancelable
    public void cancel() {
        if (this.f1630a != null) {
            ALog.i("awcn.FutureCancelable", "cancel request", this.f1631b, new Object[0]);
            this.f1630a.cancel(true);
        }
    }
}
