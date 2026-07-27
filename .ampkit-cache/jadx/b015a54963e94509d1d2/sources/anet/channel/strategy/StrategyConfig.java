package anet.channel.strategy;

import android.text.TextUtils;
import anet.channel.strategy.l;
import anet.channel.strategy.utils.SerialLruCache;
import anet.channel.util.ALog;
import java.io.Serializable;
import java.util.Map;
import java.util.TreeMap;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes.dex */
class StrategyConfig implements Serializable {
    public static final String NO_RESULT = "No_Result";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private SerialLruCache<String, String> f1670a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Map<String, String> f1671b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private transient StrategyInfoHolder f1672c = null;

    StrategyConfig() {
    }

    StrategyConfig a() {
        StrategyConfig strategyConfig = new StrategyConfig();
        synchronized (this) {
            strategyConfig.f1670a = new SerialLruCache<>(this.f1670a, 256);
            strategyConfig.f1671b = new ConcurrentHashMap(this.f1671b);
            strategyConfig.f1672c = this.f1672c;
        }
        return strategyConfig;
    }

    void b() {
        if (this.f1670a == null) {
            this.f1670a = new SerialLruCache<>(256);
        }
        if (this.f1671b == null) {
            this.f1671b = new ConcurrentHashMap();
        }
    }

    String b(String str) {
        String str2;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        synchronized (this) {
            str2 = this.f1671b.get(str);
        }
        return str2;
    }

    void a(StrategyInfoHolder strategyInfoHolder) {
        this.f1672c = strategyInfoHolder;
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    void a(l.d dVar) {
        if (dVar.f1726b == null) {
            return;
        }
        synchronized (this) {
            TreeMap treeMap = null;
            int i = 0;
            while (true) {
                l.b[] bVarArr = dVar.f1726b;
                if (i >= bVarArr.length) {
                    break;
                }
                l.b bVar = bVarArr[i];
                if (bVar.j) {
                    this.f1670a.remove(bVar.f1720a);
                } else if (bVar.d != null) {
                    if (treeMap == null) {
                        treeMap = new TreeMap();
                    }
                    treeMap.put(bVar.f1720a, bVar.d);
                } else {
                    if (!"http".equalsIgnoreCase(bVar.f1722c) && !"https".equalsIgnoreCase(bVar.f1722c)) {
                        this.f1670a.put(bVar.f1720a, NO_RESULT);
                    } else {
                        this.f1670a.put(bVar.f1720a, bVar.f1722c);
                    }
                    if (!TextUtils.isEmpty(bVar.e)) {
                        this.f1671b.put(bVar.f1720a, bVar.e);
                    } else {
                        this.f1671b.remove(bVar.f1720a);
                    }
                }
                i++;
            }
            if (treeMap != null) {
                for (Map.Entry entry : treeMap.entrySet()) {
                    String str = (String) entry.getValue();
                    if (this.f1670a.containsKey(str)) {
                        this.f1670a.put((String) entry.getKey(), this.f1670a.get(str));
                    } else {
                        this.f1670a.put((String) entry.getKey(), NO_RESULT);
                    }
                }
            }
        }
        if (ALog.isPrintLog(1)) {
            ALog.d("awcn.StrategyConfig", "", null, "SchemeMap", this.f1670a.toString());
            ALog.d("awcn.StrategyConfig", "", null, "UnitMap", this.f1671b.toString());
        }
    }

    String a(String str) {
        String str2;
        if (TextUtils.isEmpty(str) || !anet.channel.strategy.utils.c.c(str)) {
            return null;
        }
        synchronized (this) {
            str2 = this.f1670a.get(str);
            if (str2 == null) {
                this.f1670a.put(str, NO_RESULT);
            }
        }
        if (str2 == null) {
            this.f1672c.d().a(str, false);
        } else if (NO_RESULT.equals(str2)) {
            return null;
        }
        return str2;
    }
}
