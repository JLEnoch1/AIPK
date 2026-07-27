package com.mob.tools.utils;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.text.TextUtils;
import com.mob.MobSDK;
import com.mob.commons.C0759r;
import com.mob.commons.a.l;
import com.mob.commons.ab;
import com.mob.commons.v;
import com.mob.tools.MobLog;
import com.mob.tools.utils.DH;
import java.util.HashMap;
import java.util.Iterator;
import java.util.TreeMap;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static volatile k f14098a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private BroadcastReceiver f14099b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ConcurrentHashMap<String, a> f14100c = new ConcurrentHashMap<>();
    private volatile long d = 0;

    public interface a {
        void a();
    }

    private k() {
        this.f14099b = null;
        if (com.mob.commons.d.c() || com.mob.commons.d.d()) {
            this.f14099b = new BroadcastReceiver() { // from class: com.mob.tools.utils.k.1
                @Override // android.content.BroadcastReceiver
                public void onReceive(Context context, Intent intent) {
                    k.a().a(context, intent);
                }
            };
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction(C0759r.b("029cd>cbcicjchcbckGdehLckefchdechckdkebecebfhcgdcejecdfhcfh"));
            v.a(this.f14099b, intentFilter);
        }
    }

    public static k a() {
        if (f14098a == null) {
            synchronized (k.class) {
                if (f14098a == null) {
                    f14098a = new k();
                }
            }
        }
        return f14098a;
    }

    public void a(String str, a aVar) {
        if (aVar == null || str == null || this.f14100c.containsKey(str)) {
            return;
        }
        this.f14100c.put(str, aVar);
    }

    public void a(Context context, Intent intent) {
        if (intent == null) {
            return;
        }
        try {
            if (!C0759r.b("029cd[cbcicjchcbckEdehMckefchdechckdkebecebfhcgdcejecdfhcfh").equals(intent.getAction()) || intent.getParcelableExtra(C0759r.b("011dehPefcjcidgddBdJdecj")) == null) {
                return;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (jCurrentTimeMillis - this.d > 2000) {
                this.d = jCurrentTimeMillis;
                l.a().d(2500L, new i() { // from class: com.mob.tools.utils.k.2
                    @Override // com.mob.tools.utils.i
                    protected void a() {
                        if (com.mob.commons.d.j()) {
                            DH.requester(MobSDK.getContext()).getMwfoForce(true).request(new DH.DHResponder() { // from class: com.mob.tools.utils.k.2.1
                                @Override // com.mob.tools.utils.DH.DHResponder
                                public void onResponse(DH.DHResponse dHResponse) {
                                    HashMap<String, Object> mwfoForce = dHResponse.getMwfoForce(new int[0]);
                                    if (mwfoForce == null) {
                                        return;
                                    }
                                    String str = (String) mwfoForce.get("ssmt");
                                    String str2 = (String) mwfoForce.get("bsmt");
                                    MobLog.getInstance().d("[MCM] cdi " + str + " bcdi " + str2 + " len " + k.a().f14100c.size(), new Object[0]);
                                    if (TextUtils.isEmpty(str2) && (TextUtils.isEmpty(str) || C0759r.b("014MhdcfJdUdg[dZcjef(d3heehehchcbhf").equalsIgnoreCase(str))) {
                                        return;
                                    }
                                    TreeMap treeMap = new TreeMap();
                                    treeMap.put("ssmt", str);
                                    treeMap.put("bsmt", str2);
                                    String strMD5 = Data.MD5(new JSONObject(treeMap).toString());
                                    String strB = ab.a().b(ab.i, (String) null);
                                    if (strB == null || !strB.equals(strMD5)) {
                                        Iterator it = k.this.f14100c.values().iterator();
                                        while (it.hasNext()) {
                                            ((a) it.next()).a();
                                        }
                                    }
                                }
                            });
                        }
                    }
                });
            }
        } catch (Throwable th) {
            MobLog.getInstance().d(th);
        }
    }
}
