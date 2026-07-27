package com.netease.nimlib.net.trace;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.netease.nimlib.d.g;
import com.netease.nimlib.net.trace.TraceRoute;
import com.netease.nimlib.net.trace.a;
import com.netease.nimlib.o.y;
import com.netease.nimlib.push.net.lbs.c;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ExecutorService f15820a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final TraceRoute f15821b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private com.netease.nimlib.net.trace.a.a<b> f15822c;
    private Map<String, b> d;

    /* JADX INFO: renamed from: com.netease.nimlib.net.trace.a$a, reason: collision with other inner class name */
    private static class C0567a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final a f15823a = new a();
    }

    private class b implements Runnable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final long f15825b = y.a();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final String f15826c;
        private final String d;

        @NonNull
        private final JSONObject e;
        private boolean f;

        public b(String str, JSONObject jSONObject) {
            try {
                jSONObject.put("server", str);
            } catch (JSONException e) {
                e.printStackTrace();
            }
            StringBuilder sb = new StringBuilder();
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                Object objOpt = jSONObject.opt(itKeys.next());
                sb.append("#");
                sb.append(objOpt);
            }
            this.f15826c = sb.toString();
            this.d = str;
            this.e = jSONObject;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void a() {
            this.f = true;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                if (this.f) {
                    return;
                }
                this.e.put("current", a(this.d));
                this.e.put("default", a(new com.netease.nimlib.push.net.lbs.b(g.e()).f16022b));
                com.netease.nimlib.log.b.t(this.e.toString());
                a.this.a(this, true);
            } catch (Exception e) {
                e.printStackTrace();
                a.this.a(this, false);
            }
        }

        public String toString() {
            return "TraceTask{time=" + this.f15825b + ", key='" + this.f15826c + "'}";
        }

        private JSONObject a(String str) {
            JSONObject jSONObject = new JSONObject();
            try {
                com.netease.nimlib.log.b.t("TraceRouteResult server:" + str);
                if (!TextUtils.isEmpty(str)) {
                    TraceRoute.b bVarA = a.this.f15821b.a(str, false);
                    com.netease.nimlib.log.b.t("TraceRouteResult code:" + bVarA.a());
                    jSONObject.put("code", bVarA.a());
                    jSONObject.put("message", bVarA.b());
                }
            } catch (Exception e) {
                e.printStackTrace();
                try {
                    jSONObject.put("exception", e.toString());
                } catch (JSONException e2) {
                    e2.printStackTrace();
                    com.netease.nimlib.log.b.t("TraceRouteResult JSONException:" + e2.toString());
                }
            }
            return jSONObject;
        }

        public boolean a(b bVar) {
            if (bVar == null) {
                return false;
            }
            return !TextUtils.equals(this.f15826c, bVar.f15826c) || bVar.f15825b - this.f15825b > 30000;
        }
    }

    public static a c() {
        return C0567a.f15823a;
    }

    public synchronized void b() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("type", "disconnect");
            jSONObject.put(com.umeng.ccg.a.j, "IM");
            a(new b(c.a().c().getIp(), jSONObject));
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    private a() {
        this.f15821b = new TraceRoute();
        this.f15822c = com.netease.nimlib.net.trace.a.a.a(3);
        this.d = new HashMap();
        this.f15820a = Executors.newSingleThreadExecutor(new ThreadFactory() { // from class: yl4
            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(Runnable runnable) {
                return a.a(runnable);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Thread a(Runnable runnable) {
        Thread thread = new Thread(runnable);
        thread.setName("NetworkTraceManager");
        return thread;
    }

    public synchronized void a() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("type", "timeout");
            jSONObject.put(com.umeng.ccg.a.j, "IM");
            a(new b(c.a().c().getIp(), jSONObject));
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public synchronized void b(String str, String str2) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("type", "disconnect");
            jSONObject.put(com.umeng.ccg.a.j, "ChatRoom");
            jSONObject.put("roomId", str2);
            a(new b(str, jSONObject));
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public synchronized void a(String str, String str2) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("type", "timeout");
            jSONObject.put(com.umeng.ccg.a.j, "ChatRoom");
            jSONObject.put("roomId", str2);
            a(new b(str, jSONObject));
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    private synchronized void a(b bVar) {
        b bVarD;
        Iterator<b> itE = this.f15822c.e();
        while (itE.hasNext()) {
            b next = itE.next();
            if (!next.a(bVar)) {
                com.netease.nimlib.log.b.t(String.format("disallow submit traceTask %s %s", next, bVar));
                return;
            }
        }
        for (b bVar2 : this.d.values()) {
            if (!bVar2.a(bVar)) {
                com.netease.nimlib.log.b.t(String.format("disallow submit finishedTask %s %s", bVar2, bVar));
                return;
            }
        }
        if (this.f15822c.a() == 0 && (bVarD = this.f15822c.d()) != null) {
            bVarD.a();
            com.netease.nimlib.log.b.t(String.format("cancel task %s", bVar));
        }
        this.f15822c.a(bVar);
        this.f15820a.submit(bVar);
    }

    public synchronized void a(b bVar, boolean z) {
        this.f15822c.b(bVar);
        if (z) {
            this.d.put(bVar.f15826c, bVar);
        }
    }
}
