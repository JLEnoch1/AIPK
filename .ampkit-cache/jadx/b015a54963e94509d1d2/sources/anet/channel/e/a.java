package anet.channel.e;

import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import android.text.TextUtils;
import anet.channel.AwcnConfig;
import anet.channel.GlobalAppRuntimeInfo;
import anet.channel.status.NetworkStatusHelper;
import anet.channel.strategy.IConnStrategy;
import anet.channel.strategy.IStrategyFilter;
import anet.channel.strategy.IStrategyListener;
import anet.channel.strategy.StrategyCenter;
import anet.channel.thread.ThreadPoolExecutorFactory;
import anet.channel.util.ALog;
import com.umeng.analytics.pro.cj;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import org.android.spdy.SpdyAgent;
import org.android.spdy.SpdySessionKind;
import org.android.spdy.SpdyVersion;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static b f1560a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static String f1561b;
    private static SharedPreferences f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static AtomicBoolean f1562c = new AtomicBoolean(false);
    private static AtomicBoolean d = new AtomicBoolean(false);
    private static long e = 21600000;
    private static IStrategyFilter g = new anet.channel.e.b();
    private static AtomicInteger h = new AtomicInteger(1);
    private static IStrategyListener i = new c();
    private static NetworkStatusHelper.INetworkStatusChangeListener j = new d();

    /* JADX INFO: renamed from: anet.channel.e.a$a, reason: collision with other inner class name */
    private static class C0015a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        long f1563a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        boolean f1564b;

        private C0015a() {
        }

        /* synthetic */ C0015a(anet.channel.e.b bVar) {
            this();
        }
    }

    public static boolean b() {
        b bVar = f1560a;
        if (bVar != null) {
            return bVar.b(NetworkStatusHelper.getUniqueId(NetworkStatusHelper.getStatus()));
        }
        return false;
    }

    public static void a(NetworkStatusHelper.NetworkStatus networkStatus) {
        if (!AwcnConfig.isHttp3Enable()) {
            ALog.i("awcn.Http3ConnDetector", "startDetect", null, "http3 global config close.");
            return;
        }
        if (d.get()) {
            ALog.e("awcn.Http3ConnDetector", "tnet exception.", null, new Object[0]);
            return;
        }
        if (NetworkStatusHelper.isConnected()) {
            if (TextUtils.isEmpty(f1561b)) {
                ALog.e("awcn.Http3ConnDetector", "startDetect", null, "host is null");
                return;
            }
            List<IConnStrategy> connStrategyListByHost = StrategyCenter.getInstance().getConnStrategyListByHost(f1561b, g);
            if (connStrategyListByHost.isEmpty()) {
                ALog.e("awcn.Http3ConnDetector", "startDetect", null, "http3 strategy is null.");
                return;
            }
            if (f1562c.compareAndSet(false, true)) {
                try {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    SpdyAgent.getInstance(GlobalAppRuntimeInfo.getContext(), SpdyVersion.SPDY3, SpdySessionKind.NONE_SESSION).InitializeSecurityStuff();
                    ALog.e("awcn.Http3ConnDetector", "tnet init http3.", null, "cost", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
                } catch (Throwable th) {
                    ALog.e("awcn.Http3ConnDetector", "tnet init http3 error.", null, th, new Object[0]);
                    d.set(true);
                    return;
                }
            }
            if (f1560a == null) {
                f1560a = new b();
            }
            if (f1560a.a(NetworkStatusHelper.getUniqueId(networkStatus))) {
                ThreadPoolExecutorFactory.submitDetectTask(new e(connStrategyListByHost, networkStatus));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static IConnStrategy b(IConnStrategy iConnStrategy) {
        return new g(iConnStrategy);
    }

    /* JADX INFO: Access modifiers changed from: private */
    static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Map<String, C0015a> f1565a = new ConcurrentHashMap();

        b() {
            a();
        }

        private void a() {
            anet.channel.e.b bVar = null;
            String string = a.f.getString("networksdk_http3_history_records", null);
            if (TextUtils.isEmpty(string)) {
                return;
            }
            try {
                JSONArray jSONArray = new JSONArray(string);
                for (int i = 0; i < jSONArray.length(); i++) {
                    JSONObject jSONObject = (JSONObject) jSONArray.get(i);
                    C0015a c0015a = new C0015a(bVar);
                    String string2 = jSONObject.getString("networkUniqueId");
                    c0015a.f1563a = jSONObject.getLong("time");
                    c0015a.f1564b = jSONObject.getBoolean(cj.q);
                    if (a(c0015a.f1563a)) {
                        synchronized (this.f1565a) {
                            this.f1565a.put(string2, c0015a);
                        }
                    }
                }
            } catch (JSONException unused) {
            }
        }

        boolean b(String str) {
            synchronized (this.f1565a) {
                C0015a c0015a = this.f1565a.get(str);
                if (c0015a == null) {
                    return false;
                }
                return c0015a.f1564b;
            }
        }

        boolean a(String str) {
            synchronized (this.f1565a) {
                C0015a c0015a = this.f1565a.get(str);
                boolean z = true;
                if (c0015a == null) {
                    return true;
                }
                if (a(c0015a.f1563a)) {
                    z = false;
                }
                return z;
            }
        }

        private boolean a(long j) {
            return System.currentTimeMillis() - j < a.e;
        }

        void a(String str, boolean z) {
            C0015a c0015a = new C0015a(null);
            c0015a.f1564b = z;
            c0015a.f1563a = System.currentTimeMillis();
            JSONArray jSONArray = new JSONArray();
            synchronized (this.f1565a) {
                this.f1565a.put(str, c0015a);
                for (Map.Entry<String, C0015a> entry : this.f1565a.entrySet()) {
                    String key = entry.getKey();
                    C0015a value = entry.getValue();
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("networkUniqueId", key);
                        jSONObject.put("time", value.f1563a);
                        jSONObject.put(cj.q, value.f1564b);
                        jSONArray.put(jSONObject);
                    } catch (JSONException e) {
                        e.printStackTrace();
                    }
                }
            }
            a.f.edit().putString("networksdk_http3_history_records", jSONArray.toString()).apply();
        }
    }

    public static void a() {
        try {
            ALog.e("awcn.Http3ConnDetector", "registerListener", null, "http3Enable", Boolean.valueOf(AwcnConfig.isHttp3Enable()));
            SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(GlobalAppRuntimeInfo.getContext());
            f = defaultSharedPreferences;
            f1561b = defaultSharedPreferences.getString("http3_detector_host", "");
            a(NetworkStatusHelper.getStatus());
            NetworkStatusHelper.addStatusChangeListener(j);
            StrategyCenter.getInstance().registerListener(i);
        } catch (Exception e2) {
            ALog.e("awcn.Http3ConnDetector", "[registerListener]error", null, e2, new Object[0]);
        }
    }

    public static void a(long j2) {
        if (j2 < 0) {
            return;
        }
        e = j2;
    }

    public static void a(boolean z) {
        b bVar = f1560a;
        if (bVar != null) {
            bVar.a(NetworkStatusHelper.getUniqueId(NetworkStatusHelper.getStatus()), z);
        }
    }
}
