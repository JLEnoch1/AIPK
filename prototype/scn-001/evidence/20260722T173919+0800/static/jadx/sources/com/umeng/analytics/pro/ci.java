package com.umeng.analytics.pro;

import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import com.umeng.analytics.pro.ch;
import com.umeng.commonsdk.UMConfigure;
import com.umeng.commonsdk.debug.UMRTLog;
import com.umeng.commonsdk.service.UMGlobalContext;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import org.android.agoo.common.AgooConstants;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class ci {
    private static ch g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static Object f18347a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static Object f18348b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static ArrayList<ce> f18349c = new ArrayList<>();
    private static ArrayList<cg> d = new ArrayList<>();
    private static volatile int e = 0;
    private static volatile long f = 0;
    private static ArrayList<ch.a> h = new ArrayList<>();

    public static void a(ce ceVar) {
        if (ceVar != null) {
            synchronized (f18347a) {
                f18349c.add(ceVar);
            }
        }
    }

    public static void b(JSONObject jSONObject) {
        synchronized (f18347a) {
            int size = f18349c.size();
            if (size > 0) {
                for (int i = 0; i < size; i++) {
                    f18349c.get(i).a(jSONObject);
                }
            }
        }
    }

    public static void a(cg cgVar) {
        if (cgVar != null) {
            synchronized (f18348b) {
                d.add(cgVar);
            }
        }
    }

    private static void b(Context context) {
        if (g == null) {
            synchronized (ci.class) {
                if (g == null) {
                    ch chVar = new ch();
                    g = chVar;
                    if (context instanceof Application) {
                        ((Application) context).registerActivityLifecycleCallbacks(chVar);
                    } else {
                        Context applicationContext = context.getApplicationContext();
                        if (applicationContext instanceof Application) {
                            ((Application) applicationContext).registerActivityLifecycleCallbacks(g);
                        } else {
                            UMRTLog.e(UMRTLog.RTLOG_TAG, "[ncc]: Failed to register ActivityLifecycleCallbacks, context is not Application");
                        }
                    }
                }
            }
        }
    }

    public static void a(JSONObject jSONObject) {
        synchronized (f18348b) {
            int size = d.size();
            if (size > 0) {
                for (int i = 0; i < size; i++) {
                    d.get(i).a(jSONObject);
                }
            }
        }
    }

    public static void a(cf cfVar) {
        if (cfVar != null) {
            cfVar.a(cl.a().b(UMGlobalContext.getAppContext()));
        }
    }

    public static void a(Context context) {
        b(context);
        cl.a().a(context);
    }

    public static void a(ch.a aVar) {
        if (aVar != null) {
            synchronized (h) {
                if (!h.contains(aVar)) {
                    h.add(aVar);
                }
            }
            ch chVar = g;
            if (chVar != null) {
                chVar.a(aVar);
            }
        }
    }

    public static void b(ch.a aVar) {
        if (aVar != null) {
            synchronized (h) {
                h.remove(aVar);
            }
            ch chVar = g;
            if (chVar != null) {
                chVar.b(aVar);
            }
        }
    }

    public static Map<String, String> a() {
        HashMap map = new HashMap();
        map.put(AgooConstants.MESSAGE_FLAG, String.valueOf(e));
        map.put("ts", String.valueOf(f));
        return map;
    }

    static int b() {
        return e;
    }

    public static void a(String str, String str2, Bundle bundle) {
        UMRTLog.e(UMRTLog.RTLOG_TAG, "[ncc]: umc_cfg: call b a.");
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            String string = "";
            if (bundle != null) {
                try {
                    string = bundle.getString("ss");
                } catch (Throwable unused) {
                    return;
                }
            }
            String str3 = string;
            boolean z = true;
            e = 1;
            f = System.currentTimeMillis();
            long initCompleteTs = UMConfigure.getInitCompleteTs();
            if (initCompleteTs != 0 && System.currentTimeMillis() - initCompleteTs > 6000) {
                z = false;
            }
            JSONObject jSONObjectA = cl.a().a(str, str2, str3, f, z);
            if (jSONObjectA != null) {
                UMRTLog.e(UMRTLog.RTLOG_TAG, "[ncc]: umc_cfg: upload b a. cd_flag is " + z);
                av.a(new aq(aq.f18235b, jSONObjectA), 0L, TimeUnit.SECONDS);
                Thread.sleep(2000L);
                return;
            }
            return;
        }
        UMRTLog.e(UMRTLog.RTLOG_TAG, "[ncc]: onActUpEvent: type or token agument is empty string, pls check!");
    }
}
