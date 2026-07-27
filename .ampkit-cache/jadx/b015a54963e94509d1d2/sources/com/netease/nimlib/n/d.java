package com.netease.nimlib.n;

import android.os.SystemClock;
import java.util.Locale;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f15579a = false;

    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final d f15580a = new d();
    }

    public static d a() {
        return a.f15580a;
    }

    private static String[] b() {
        Throwable th = new Throwable("getCallerApi");
        StackTraceElement[] stackTrace = th.getStackTrace();
        try {
            StackTraceElement stackTraceElement = stackTrace[3];
            com.netease.nimlib.log.c.b.a.d("DatabaseTraceEventManager", "trace database getCallerApi from stackTrace[2]:" + stackTraceElement);
            JSONArray jSONArray = new JSONArray();
            if (stackTrace.length > 4) {
                jSONArray.put(stackTrace[4].toString());
            }
            if (stackTrace.length > 5) {
                jSONArray.put(stackTrace[5].toString());
            }
            return new String[]{stackTraceElement.getClassName(), stackTraceElement.getMethodName(), jSONArray.toString()};
        } catch (Throwable th2) {
            com.netease.nimlib.log.c.b.a.d("DatabaseTraceEventManager", "trace database getCallerApi catch", th2);
            com.netease.nimlib.log.c.b.a.d("DatabaseTraceEventManager", "trace database getCallerApi error", th);
            return new String[]{"", "", ""};
        }
    }

    public void a(boolean z) {
        this.f15579a = z;
    }

    public com.netease.nimlib.n.e.c a(String str) {
        if (!this.f15579a || str.startsWith("event.db")) {
            return null;
        }
        try {
            String[] strArrB = b();
            com.netease.nimlib.n.e.c cVar = new com.netease.nimlib.n.e.c();
            cVar.b(false);
            cVar.a(SystemClock.uptimeMillis());
            cVar.a(com.netease.nimlib.e.b());
            cVar.a(com.netease.nimlib.n.b.a.K_SYNC);
            cVar.b(com.netease.nimlib.biz.i.a().d());
            cVar.g(com.netease.nimlib.e.o());
            cVar.d(strArrB[0]);
            cVar.e(strArrB[1]);
            cVar.i(strArrB[2]);
            cVar.h(str);
            cVar.c(SystemClock.currentThreadTimeMillis());
            com.netease.nimlib.log.b.G(String.format(Locale.ENGLISH, "startTrackEvent DatabaseTraceEvent,model = %s", cVar.n()));
            return cVar;
        } catch (Throwable th) {
            com.netease.nimlib.log.c.b.a.d("DatabaseTraceEventManager", " startTrackEvent ApiTraceEvent Exception", th);
            return null;
        }
    }

    public void a(com.netease.nimlib.n.e.c cVar, boolean z) {
        if (cVar == null) {
            return;
        }
        try {
            cVar.b(SystemClock.uptimeMillis());
            cVar.b(200);
            cVar.a(com.netease.nimlib.n.b.h.kSucceed);
            long jCurrentThreadTimeMillis = SystemClock.currentThreadTimeMillis() - cVar.z();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("durationThreadTime", jCurrentThreadTimeMillis);
            jSONObject.put("isEncryptedDatabase", z);
            jSONObject.put("stackTrace", cVar.A());
            cVar.f(jSONObject.toString());
            com.netease.nimlib.log.b.G(String.format(Locale.ENGLISH, "stopTrackEvent ApiTraceEvent,model = %s, durationThreadTime = %s", cVar.n(), Long.valueOf(jCurrentThreadTimeMillis)));
            com.netease.nimlib.apm.a.a(cVar.p(), (com.netease.nimlib.apm.b.b<? extends com.netease.nimlib.apm.b.a>) cVar);
        } catch (Throwable th) {
            com.netease.nimlib.log.c.b.a.d("DatabaseTraceEventManager", " stopTrackEvent ApiTraceEvent Exception", th);
        }
    }
}
