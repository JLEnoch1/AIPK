package anet.channel.detect;

import anet.channel.statist.RequestStatistic;
import anet.channel.util.ALog;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static d f1554a = new d();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static ExceptionDetector f1555b = new ExceptionDetector();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static k f1556c = new k();
    private static AtomicBoolean d = new AtomicBoolean(false);

    public static void a() {
        try {
            if (d.compareAndSet(false, true)) {
                ALog.i("awcn.NetworkDetector", "registerListener", null, new Object[0]);
                f1554a.b();
                f1555b.a();
                f1556c.a();
            }
        } catch (Exception e) {
            ALog.e("awcn.NetworkDetector", "[registerListener]error", null, e, new Object[0]);
        }
    }

    public static void a(RequestStatistic requestStatistic) {
        if (d.get()) {
            f1555b.a(requestStatistic);
        }
    }
}
