package anet.channel.strategy;

import anet.channel.strategy.l;
import anet.channel.strategy.utils.SerialLruCache;
import anet.channel.util.ALog;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
class StrategyList implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private List<IPConnStrategy> f1676a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Map<Integer, ConnHistoryItem> f1677b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f1678c;
    private transient Comparator<IPConnStrategy> d;

    /* JADX INFO: Access modifiers changed from: private */
    interface Predicate<T> {
        boolean apply(T t);
    }

    public StrategyList() {
        this.f1676a = new ArrayList();
        this.f1677b = new SerialLruCache(40);
        this.f1678c = false;
        this.d = null;
    }

    public void checkInit() {
        if (this.f1676a == null) {
            this.f1676a = new ArrayList();
        }
        if (this.f1677b == null) {
            this.f1677b = new SerialLruCache(40);
        }
        Iterator<Map.Entry<Integer, ConnHistoryItem>> it = this.f1677b.entrySet().iterator();
        while (it.hasNext()) {
            if (it.next().getValue().d()) {
                it.remove();
            }
        }
        for (IPConnStrategy iPConnStrategy : this.f1676a) {
            if (!this.f1677b.containsKey(Integer.valueOf(iPConnStrategy.getUniqueId()))) {
                this.f1677b.put(Integer.valueOf(iPConnStrategy.getUniqueId()), new ConnHistoryItem());
            }
        }
        Collections.sort(this.f1676a, a());
    }

    public List<IConnStrategy> getStrategyList() {
        if (this.f1676a.isEmpty()) {
            return Collections.EMPTY_LIST;
        }
        LinkedList linkedList = null;
        for (IPConnStrategy iPConnStrategy : this.f1676a) {
            ConnHistoryItem connHistoryItem = this.f1677b.get(Integer.valueOf(iPConnStrategy.getUniqueId()));
            if (connHistoryItem == null || !connHistoryItem.c()) {
                if (linkedList == null) {
                    linkedList = new LinkedList();
                }
                linkedList.add(iPConnStrategy);
            } else {
                ALog.i("awcn.StrategyList", "strategy ban!", null, "strategy", iPConnStrategy);
            }
        }
        return linkedList == null ? Collections.EMPTY_LIST : linkedList;
    }

    public void notifyConnEvent(IConnStrategy iConnStrategy, ConnEvent connEvent) {
        if (!(iConnStrategy instanceof IPConnStrategy) || this.f1676a.indexOf(iConnStrategy) == -1) {
            return;
        }
        this.f1677b.get(Integer.valueOf(((IPConnStrategy) iConnStrategy).getUniqueId())).a(connEvent.isSuccess);
        Collections.sort(this.f1676a, this.d);
    }

    public boolean shouldRefresh() {
        boolean z = true;
        boolean z2 = true;
        for (IPConnStrategy iPConnStrategy : this.f1676a) {
            if (!this.f1677b.get(Integer.valueOf(iPConnStrategy.getUniqueId())).b()) {
                if (iPConnStrategy.f1664a == 0) {
                    z = false;
                }
                z2 = false;
            }
        }
        return (this.f1678c && z) || z2;
    }

    public String toString() {
        return new ArrayList(this.f1676a).toString();
    }

    public void update(l.b bVar) {
        Iterator<IPConnStrategy> it = this.f1676a.iterator();
        while (it.hasNext()) {
            it.next().f1666c = true;
        }
        int i = 0;
        for (int i2 = 0; i2 < bVar.h.length; i2++) {
            int i3 = 0;
            while (true) {
                String[] strArr = bVar.f;
                if (i3 >= strArr.length) {
                    break;
                }
                a(strArr[i3], 1, bVar.h[i2]);
                i3++;
            }
            if (bVar.g != null) {
                this.f1678c = true;
                int i4 = 0;
                while (true) {
                    String[] strArr2 = bVar.g;
                    if (i4 < strArr2.length) {
                        a(strArr2[i4], 0, bVar.h[i2]);
                        i4++;
                    }
                }
            } else {
                this.f1678c = false;
            }
        }
        if (bVar.i != null) {
            while (true) {
                l.e[] eVarArr = bVar.i;
                if (i >= eVarArr.length) {
                    break;
                }
                l.e eVar = eVarArr[i];
                String str = eVar.f1728a;
                a(str, anet.channel.strategy.utils.c.c(str) ? -1 : 1, eVar.f1729b);
                i++;
            }
        }
        ListIterator<IPConnStrategy> listIterator = this.f1676a.listIterator();
        while (listIterator.hasNext()) {
            if (listIterator.next().f1666c) {
                listIterator.remove();
            }
        }
        Collections.sort(this.f1676a, a());
    }

    private void a(String str, int i, l.a aVar) {
        int iA = a(this.f1676a, new j(this, aVar, str, ConnProtocol.valueOf(aVar)));
        if (iA != -1) {
            IPConnStrategy iPConnStrategy = this.f1676a.get(iA);
            iPConnStrategy.cto = aVar.f1719c;
            iPConnStrategy.rto = aVar.d;
            iPConnStrategy.heartbeat = aVar.f;
            iPConnStrategy.f1664a = i;
            iPConnStrategy.f1665b = 0;
            iPConnStrategy.f1666c = false;
            return;
        }
        IPConnStrategy iPConnStrategyA = IPConnStrategy.a(str, aVar);
        if (iPConnStrategyA != null) {
            iPConnStrategyA.f1664a = i;
            iPConnStrategyA.f1665b = 0;
            if (!this.f1677b.containsKey(Integer.valueOf(iPConnStrategyA.getUniqueId()))) {
                this.f1677b.put(Integer.valueOf(iPConnStrategyA.getUniqueId()), new ConnHistoryItem());
            }
            this.f1676a.add(iPConnStrategyA);
        }
    }

    StrategyList(List<IPConnStrategy> list) {
        this.f1676a = new ArrayList();
        this.f1677b = new SerialLruCache(40);
        this.f1678c = false;
        this.d = null;
        this.f1676a = list;
    }

    private Comparator a() {
        if (this.d == null) {
            this.d = new k(this);
        }
        return this.d;
    }

    private static <T> int a(Collection<T> collection, Predicate<T> predicate) {
        if (collection == null) {
            return -1;
        }
        Iterator<T> it = collection.iterator();
        int i = 0;
        while (it.hasNext() && !predicate.apply(it.next())) {
            i++;
        }
        if (i == collection.size()) {
            return -1;
        }
        return i;
    }
}
