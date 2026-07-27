package anet.channel.strategy;

import anet.channel.appmonitor.AppMonitor;
import anet.channel.statist.PolicyVersionStat;
import anet.channel.strategy.dispatch.DispatchConstants;
import anet.channel.strategy.l;
import anet.channel.util.ALog;
import com.taobao.accs.common.Constants;
import java.io.Serializable;
import java.util.Collections;
import java.util.List;
import xyz.adscope.common.v2.tool.str.StringUtil;

/* JADX INFO: loaded from: classes.dex */
class StrategyCollection implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    String f1667a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    volatile long f1668b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    volatile String f1669c;
    boolean d;
    int e;
    private StrategyList f;
    private transient long g;
    private transient boolean h;

    public StrategyCollection() {
        this.f = null;
        this.f1668b = 0L;
        this.f1669c = null;
        this.d = false;
        this.e = 0;
        this.g = 0L;
        this.h = true;
    }

    public synchronized void checkInit() {
        if (System.currentTimeMillis() - this.f1668b > 172800000) {
            this.f = null;
            return;
        }
        StrategyList strategyList = this.f;
        if (strategyList != null) {
            strategyList.checkInit();
        }
    }

    public boolean isExpired() {
        return System.currentTimeMillis() > this.f1668b;
    }

    public synchronized void notifyConnEvent(IConnStrategy iConnStrategy, ConnEvent connEvent) {
        StrategyList strategyList = this.f;
        if (strategyList != null) {
            strategyList.notifyConnEvent(iConnStrategy, connEvent);
            if (!connEvent.isSuccess && this.f.shouldRefresh()) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (jCurrentTimeMillis - this.g > 60000) {
                    StrategyCenter.getInstance().forceRefreshStrategy(this.f1667a);
                    this.g = jCurrentTimeMillis;
                }
            }
        }
    }

    public synchronized List<IConnStrategy> queryStrategyList() {
        if (this.f == null) {
            return Collections.EMPTY_LIST;
        }
        if (this.h) {
            this.h = false;
            PolicyVersionStat policyVersionStat = new PolicyVersionStat(this.f1667a, this.e);
            policyVersionStat.reportType = 0;
            AppMonitor.getInstance().commitStat(policyVersionStat);
        }
        return this.f.getStrategyList();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(32);
        sb.append("\nStrategyList = ");
        sb.append(this.f1668b);
        StrategyList strategyList = this.f;
        if (strategyList != null) {
            sb.append(strategyList.toString());
        } else if (this.f1669c != null) {
            sb.append('[');
            sb.append(this.f1667a);
            sb.append("=>");
            sb.append(this.f1669c);
            sb.append(']');
        } else {
            sb.append(StringUtil.EMPTY_LIST_STRING);
        }
        return sb.toString();
    }

    public synchronized void update(l.b bVar) {
        l.e[] eVarArr;
        l.a[] aVarArr;
        this.f1668b = System.currentTimeMillis() + (((long) bVar.f1721b) * 1000);
        if (!bVar.f1720a.equalsIgnoreCase(this.f1667a)) {
            ALog.e("StrategyCollection", "update error!", null, Constants.KEY_HOST, this.f1667a, "dnsInfo.host", bVar.f1720a);
            return;
        }
        int i = this.e;
        int i2 = bVar.l;
        if (i != i2) {
            this.e = i2;
            PolicyVersionStat policyVersionStat = new PolicyVersionStat(this.f1667a, i2);
            policyVersionStat.reportType = 1;
            AppMonitor.getInstance().commitStat(policyVersionStat);
        }
        this.f1669c = bVar.d;
        String[] strArr = bVar.f;
        if ((strArr != null && strArr.length != 0 && (aVarArr = bVar.h) != null && aVarArr.length != 0) || ((eVarArr = bVar.i) != null && eVarArr.length != 0)) {
            if (this.f == null) {
                this.f = new StrategyList();
            }
            this.f.update(bVar);
            return;
        }
        this.f = null;
    }

    protected StrategyCollection(String str) {
        this.f = null;
        this.f1668b = 0L;
        this.f1669c = null;
        this.d = false;
        this.e = 0;
        this.g = 0L;
        this.h = true;
        this.f1667a = str;
        this.d = DispatchConstants.isAmdcServerDomain(str);
    }
}
