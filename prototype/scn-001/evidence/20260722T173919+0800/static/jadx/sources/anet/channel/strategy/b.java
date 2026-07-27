package anet.channel.strategy;

import anet.channel.util.ALog;
import com.litepal_n.parser.LitePalParser;
import com.taobao.accs.common.Constants;
import java.net.InetAddress;
import java.util.Collections;
import java.util.LinkedList;

/* JADX INFO: loaded from: classes.dex */
class b implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ String f1685a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ Object f1686b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ a f1687c;

    b(a aVar, String str, Object obj) {
        this.f1687c = aVar;
        this.f1685a = str;
        this.f1686b = obj;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            try {
                String hostAddress = InetAddress.getByName(this.f1685a).getHostAddress();
                LinkedList linkedList = new LinkedList();
                ConnProtocol connProtocol = StrategyTemplate.getInstance().getConnProtocol(this.f1685a);
                if (connProtocol != null) {
                    linkedList.add(IPConnStrategy.a(hostAddress, !this.f1687c.a(connProtocol) ? 80 : Constants.PORT, connProtocol, 0, 0, 1, 45000));
                }
                linkedList.add(IPConnStrategy.a(hostAddress, 80, ConnProtocol.HTTP, 0, 0, 0, 0));
                linkedList.add(IPConnStrategy.a(hostAddress, Constants.PORT, ConnProtocol.HTTPS, 0, 0, 0, 0));
                this.f1687c.f1683a.put(this.f1685a, linkedList);
                if (ALog.isPrintLog(1)) {
                    ALog.d("awcn.LocalDnsStrategyTable", "resolve ip by local dns", null, Constants.KEY_HOST, this.f1685a, "ip", hostAddress, LitePalParser.NODE_LIST, linkedList);
                }
                synchronized (this.f1687c.f1684b) {
                    this.f1687c.f1684b.remove(this.f1685a);
                }
                synchronized (this.f1686b) {
                    this.f1686b.notifyAll();
                }
            } catch (Exception unused) {
                if (ALog.isPrintLog(1)) {
                    ALog.d("awcn.LocalDnsStrategyTable", "resolve ip by local dns failed", null, Constants.KEY_HOST, this.f1685a);
                }
                this.f1687c.f1683a.put(this.f1685a, Collections.EMPTY_LIST);
                synchronized (this.f1687c.f1684b) {
                    this.f1687c.f1684b.remove(this.f1685a);
                    synchronized (this.f1686b) {
                        this.f1686b.notifyAll();
                    }
                }
            }
        } catch (Throwable th) {
            synchronized (this.f1687c.f1684b) {
                this.f1687c.f1684b.remove(this.f1685a);
                synchronized (this.f1686b) {
                    this.f1686b.notifyAll();
                    throw th;
                }
            }
        }
    }
}
