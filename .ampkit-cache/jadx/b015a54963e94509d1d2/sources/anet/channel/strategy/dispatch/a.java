package anet.channel.strategy.dispatch;

import anet.channel.GlobalAppRuntimeInfo;
import anet.channel.status.NetworkStatusHelper;
import anet.channel.util.ALog;
import java.util.Map;
import java.util.Random;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
class a {
    public static final String TAG = "awcn.AmdcThreadPoolExecutor";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static Random f1697b = new Random();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Map<String, Object> f1698a;

    a() {
    }

    /* JADX INFO: renamed from: anet.channel.strategy.dispatch.a$a, reason: collision with other inner class name */
    private class RunnableC0017a implements Runnable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Map<String, Object> f1700b;

        RunnableC0017a(Map<String, Object> map) {
            this.f1700b = map;
        }

        @Override // java.lang.Runnable
        public void run() {
            Map<String, Object> map;
            try {
                Map<String, Object> map2 = this.f1700b;
                if (map2 == null) {
                    synchronized (a.class) {
                        map = a.this.f1698a;
                        a.this.f1698a = null;
                    }
                    map2 = map;
                }
                if (NetworkStatusHelper.isConnected()) {
                    if (GlobalAppRuntimeInfo.getEnv() != map2.get("Env")) {
                        ALog.w(a.TAG, "task's env changed", null, new Object[0]);
                    } else {
                        b.a(d.a(map2));
                    }
                }
            } catch (Exception e) {
                ALog.e(a.TAG, "exec amdc task failed.", null, e, new Object[0]);
            }
        }

        RunnableC0017a() {
        }
    }

    public void a(Map<String, Object> map) {
        try {
            map.put("Env", GlobalAppRuntimeInfo.getEnv());
            synchronized (this) {
                Map<String, Object> map2 = this.f1698a;
                if (map2 == null) {
                    this.f1698a = map;
                    int iNextInt = f1697b.nextInt(3000) + 2000;
                    ALog.i(TAG, "merge amdc request", null, "delay", Integer.valueOf(iNextInt));
                    anet.channel.strategy.utils.a.a(new RunnableC0017a(), iNextInt);
                } else {
                    Set set = (Set) map2.get(DispatchConstants.HOSTS);
                    Set set2 = (Set) map.get(DispatchConstants.HOSTS);
                    if (map.get("Env") != this.f1698a.get("Env")) {
                        this.f1698a = map;
                    } else if (set.size() + set2.size() <= 40) {
                        set2.addAll(set);
                        this.f1698a = map;
                    } else {
                        anet.channel.strategy.utils.a.a(new RunnableC0017a(map));
                    }
                }
            }
        } catch (Exception unused) {
        }
    }
}
