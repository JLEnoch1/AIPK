package anet.channel.monitor;

import anet.channel.util.ALog;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static volatile a f1607a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Map<INetworkQualityChangeListener, f> f1608b = new ConcurrentHashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private f f1609c = new f();

    private a() {
    }

    public static a a() {
        if (f1607a == null) {
            synchronized (a.class) {
                if (f1607a == null) {
                    f1607a = new a();
                }
            }
        }
        return f1607a;
    }

    public void a(INetworkQualityChangeListener iNetworkQualityChangeListener, f fVar) {
        if (iNetworkQualityChangeListener == null) {
            ALog.e("BandWidthListenerHelp", "listener is null", null, new Object[0]);
            return;
        }
        if (fVar == null) {
            this.f1609c.f1622b = System.currentTimeMillis();
            this.f1608b.put(iNetworkQualityChangeListener, this.f1609c);
        } else {
            fVar.f1622b = System.currentTimeMillis();
            this.f1608b.put(iNetworkQualityChangeListener, fVar);
        }
    }

    public void a(INetworkQualityChangeListener iNetworkQualityChangeListener) {
        this.f1608b.remove(iNetworkQualityChangeListener);
    }

    public void a(double d) {
        boolean zA;
        for (Map.Entry<INetworkQualityChangeListener, f> entry : this.f1608b.entrySet()) {
            INetworkQualityChangeListener key = entry.getKey();
            f value = entry.getValue();
            if (key != null && value != null && !value.b() && value.f1621a != (zA = value.a(d))) {
                value.f1621a = zA;
                key.onNetworkQualityChanged(zA ? NetworkSpeed.Slow : NetworkSpeed.Fast);
            }
        }
    }
}
