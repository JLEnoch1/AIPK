package com.netease.nimlib.apm.event;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import com.icinfo.hxcertcore.hxJSBridge.HXBridgeUtil;
import com.netease.nimlib.apm.event.a;
import com.netease.nimlib.net.a.d.a;
import com.netease.nimlib.o.f;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Handler f14228a = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Handler f14229b = com.netease.nimlib.c.b.a.c().a("EventReporter");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private com.netease.nimlib.apm.event.d.b f14230c = null;
    private final com.netease.nimlib.apm.a.a d = new com.netease.nimlib.apm.a.a();
    private final com.netease.nimlib.apm.event.d.a e = new com.netease.nimlib.apm.event.d.a();
    private ScheduledExecutorService f = null;

    /* JADX INFO: renamed from: com.netease.nimlib.apm.event.a$a, reason: collision with other inner class name */
    public static class C0537a extends com.netease.nimlib.apm.event.d.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private com.netease.nimlib.apm.event.a.a f14235a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private List<com.netease.nimlib.apm.event.c.a> f14236b;

        public C0537a(List<com.netease.nimlib.apm.event.c.a> list) {
            this.f14235a = null;
            this.f14236b = list;
        }

        public Map<String, String> b() {
            return a.c().b();
        }

        public String c() {
            List<com.netease.nimlib.apm.event.c.a> list = this.f14236b;
            if (list == null || list.size() == 0) {
                return "";
            }
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("common", new JSONObject(a.c().c()));
                HashMap map = new HashMap();
                for (int i = 0; i < this.f14236b.size(); i++) {
                    com.netease.nimlib.apm.event.c.a aVar = this.f14236b.get(i);
                    String strA = aVar.a();
                    JSONArray jSONArray = (JSONArray) map.get(strA);
                    if (jSONArray == null) {
                        jSONArray = new JSONArray();
                        map.put(strA, jSONArray);
                    }
                    jSONArray.put(new JSONObject(aVar.b()));
                }
                jSONObject.put(NotificationCompat.CATEGORY_EVENT, new JSONObject(map));
            } catch (Throwable th) {
                th.printStackTrace();
            }
            return jSONObject.toString().replace("\\/", HXBridgeUtil.SPLIT_MARK);
        }

        @Override // com.netease.nimlib.apm.event.d.b, java.lang.Runnable
        public void run() {
            super.run();
            String strA = a();
            Map<String, String> mapB = b();
            String strC = c();
            com.netease.nimlib.log.b.G("report event url= " + strA);
            com.netease.nimlib.log.b.G("report event header= " + mapB);
            com.netease.nimlib.log.b.G("report event body= " + strC);
            final a.C0564a<String> c0564aB = com.netease.nimlib.net.a.d.a.b(strA, mapB, strC);
            a.b().a().post(new Runnable() { // from class: com.netease.nimlib.apm.event.a.a.1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.lang.Runnable
                public void run() {
                    if (c0564aB.f15751a != 200) {
                        C0537a.this.a(false);
                    } else {
                        C0537a.this.a(true);
                    }
                    if (C0537a.this.f14235a != null) {
                        com.netease.nimlib.apm.event.a.a aVar = C0537a.this.f14235a;
                        a.C0564a c0564a = c0564aB;
                        aVar.a(c0564a.f15751a, (String) c0564a.f15753c, c0564a.f15752b);
                    }
                }
            });
        }

        public String a() {
            String strA = a.c().a();
            if (strA == null) {
                return null;
            }
            if (!strA.endsWith(HXBridgeUtil.SPLIT_MARK)) {
                strA = strA + HXBridgeUtil.SPLIT_MARK;
            }
            return strA + "statics/report/common/form";
        }

        public C0537a(List<com.netease.nimlib.apm.event.c.a> list, com.netease.nimlib.apm.event.a.a aVar) {
            this(list);
            this.f14235a = aVar;
        }
    }

    private static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final a f14239a = new a();
    }

    public static com.netease.nimlib.apm.a.a c() {
        return b().d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public void i() {
        h();
    }

    private void h() {
        ScheduledExecutorService scheduledExecutorService = this.f;
        if (scheduledExecutorService == null) {
            return;
        }
        scheduledExecutorService.shutdown();
        this.f = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void j() {
        try {
            a(false);
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void k() {
        try {
            com.netease.nimlib.apm.event.b.a.a();
        } catch (Throwable unused) {
        }
    }

    public void d() {
        this.f14229b.post(new Runnable() { // from class: gn4
            @Override // java.lang.Runnable
            public final void run() {
                com.netease.nimlib.apm.event.a.k();
            }
        });
    }

    public void e() {
        this.f14229b.post(new Runnable() { // from class: pm4
            @Override // java.lang.Runnable
            public final void run() {
                this.f25283a.j();
            }
        });
    }

    public void f() {
        this.f14229b.post(new Runnable() { // from class: an4
            @Override // java.lang.Runnable
            public final void run() {
                this.f1323a.i();
            }
        });
    }

    /* JADX INFO: renamed from: com.netease.nimlib.apm.event.a$2, reason: invalid class name */
    class AnonymousClass2 implements com.netease.nimlib.apm.event.a.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ List f14232a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f14233b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f14234c;

        AnonymousClass2(List list, int i, int i2) {
            this.f14232a = list;
            this.f14233b = i;
            this.f14234c = i2;
        }

        @Override // com.netease.nimlib.apm.event.a.a
        public void a(int i, String str, Throwable th) {
            com.netease.nimlib.log.b.G("report event result = " + i + ",Response = " + str);
            if (i != 200) {
                a.this.f14229b.post(new Runnable() { // from class: com.netease.nimlib.apm.event.c
                    @Override // java.lang.Runnable
                    public final void run() {
                        a.AnonymousClass2.a();
                    }
                });
                return;
            }
            Handler handler = a.this.f14229b;
            final List list = this.f14232a;
            final int i2 = this.f14233b;
            final int i3 = this.f14234c;
            handler.post(new Runnable() { // from class: com.netease.nimlib.apm.event.b
                @Override // java.lang.Runnable
                public final void run() {
                    this.f14240a.a(list, i2, i3);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void a(List list, int i, int i2) {
            try {
                com.netease.nimlib.apm.event.b.a.a((List<com.netease.nimlib.apm.event.c.a>) list);
                int iC = com.netease.nimlib.apm.event.b.a.c();
                com.netease.nimlib.log.b.G("after report event success, currentEventCount = " + iC);
                if (iC >= 10000) {
                    com.netease.nimlib.log.b.u("clear event db");
                    com.netease.nimlib.apm.event.b.a.a();
                    a.this.i();
                } else if (iC >= i) {
                    a.this.a(true);
                } else if (i2 <= 0) {
                    a.this.i();
                } else {
                    a.this.a(false);
                }
            } catch (Throwable th) {
                com.netease.nimlib.log.b.a("EventReporter report success, onResult error", th);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ void a() {
            try {
                int iC = com.netease.nimlib.apm.event.b.a.c();
                com.netease.nimlib.log.b.G("after report event failed, currentEventCount = " + iC);
                if (iC >= 10000) {
                    com.netease.nimlib.log.b.u("clear event db");
                    com.netease.nimlib.apm.event.b.a.a();
                }
            } catch (Throwable th) {
                com.netease.nimlib.log.b.a("EventReporter report failed, onResult error", th);
            }
        }
    }

    public static a b() {
        return b.f14239a;
    }

    public Handler a() {
        return this.f14228a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public void c(Context context) throws Exception {
        com.netease.nimlib.apm.event.b.a.a(context);
        int iC = com.netease.nimlib.apm.event.b.a.c();
        com.netease.nimlib.log.b.v("event db currentEventCount = " + iC);
        if (iC >= 10000) {
            com.netease.nimlib.log.b.u("clear event db");
            com.netease.nimlib.apm.event.b.a.a();
        }
    }

    public void a(final Context context) {
        this.f14229b.post(new Runnable() { // from class: en4
            @Override // java.lang.Runnable
            public final void run() {
                this.f20526a.c(context);
            }
        });
    }

    public void a(final String str, final Map<String, Object> map, final long j) {
        if (com.netease.nimlib.c.f().disableReport) {
            return;
        }
        this.f14229b.post(new Runnable() { // from class: bm4
            @Override // java.lang.Runnable
            public final void run() {
                this.f2185a.c(str, map, j);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean a(boolean z) {
        com.netease.nimlib.log.b.G("start report event，isReportMinInterval = " + z);
        h();
        com.netease.nimlib.apm.event.c.b bVarD = this.d.d();
        if (bVarD == null || !bVarD.f()) {
            return false;
        }
        long jD = z ? bVarD.d() : bVarD.c();
        ScheduledExecutorService scheduledExecutorServiceNewScheduledThreadPool = Executors.newScheduledThreadPool(1, new ThreadFactory() { // from class: vm4
            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(Runnable runnable) {
                return com.netease.nimlib.apm.event.a.a(runnable);
            }
        });
        this.f = scheduledExecutorServiceNewScheduledThreadPool;
        scheduledExecutorServiceNewScheduledThreadPool.scheduleWithFixedDelay(new Runnable() { // from class: com.netease.nimlib.apm.event.a.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    a.this.b(false);
                } catch (Throwable unused) {
                }
            }
        }, jD, jD, TimeUnit.MILLISECONDS);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public void c(String str, Map<String, Object> map, long j) {
        if (TextUtils.isEmpty(str)) {
            com.netease.nimlib.log.b.G("recordEvent eventId is isEmpty");
            return;
        }
        if (map == null) {
            com.netease.nimlib.log.b.G("recordEvent event data is null");
            return;
        }
        String string = new JSONObject(map).toString();
        if (string.length() >= 2048) {
            com.netease.nimlib.log.b.H("event " + str + " data length = " + string.length());
        }
        if (this.f == null) {
            e();
        }
        com.netease.nimlib.apm.event.b.a.a(new com.netease.nimlib.apm.event.c.a(str, string, j));
        b(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Thread a(Runnable runnable) {
        Thread thread = new Thread(runnable);
        thread.setName("EventReporter_SingleThreadPool");
        return thread;
    }

    private void a(com.netease.nimlib.apm.event.c.b bVar, List<com.netease.nimlib.apm.event.c.a> list, int i) {
        if (bVar == null) {
            com.netease.nimlib.log.b.G("reportEventList reportStrategy == null");
            return;
        }
        if (f.c((Collection) list)) {
            com.netease.nimlib.log.b.G("reportEventList is null");
            return;
        }
        int iB = bVar.b();
        com.netease.nimlib.log.b.G("report event size = " + list.size());
        C0537a c0537a = new C0537a(list, new AnonymousClass2(list, iB, i));
        this.e.a();
        com.netease.nimlib.apm.event.d.b bVar2 = this.f14230c;
        if (bVar2 == null) {
            com.netease.nimlib.log.b.G("last report task is null,do current task");
            this.f14230c = c0537a;
            this.e.a(c0537a);
        } else if (bVar2.d() <= 0) {
            com.netease.nimlib.log.b.G("last report task not execute,do current task");
            this.f14230c = c0537a;
            this.e.a(c0537a);
        } else {
            if (System.currentTimeMillis() - this.f14230c.d() > bVar.d()) {
                com.netease.nimlib.log.b.G("last report task execute before minInterval time,do current task");
                this.f14230c = c0537a;
                this.e.a(c0537a);
                return;
            }
            com.netease.nimlib.log.b.G("last report task execute in minInterval time,wait");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void b(boolean z) {
        com.netease.nimlib.log.b.G("check report condition");
        if (!com.netease.nimlib.network.f.a(com.netease.nimlib.c.b())) {
            com.netease.nimlib.log.b.G("unable to report event, as network is unavailable!");
            this.e.a();
            int iC = com.netease.nimlib.apm.event.b.a.c();
            com.netease.nimlib.log.b.G("unable to report event, currentEventCount = " + iC);
            if (iC >= 10000) {
                com.netease.nimlib.log.b.u("clear event db");
                com.netease.nimlib.apm.event.b.a.a();
            }
            return;
        }
        com.netease.nimlib.apm.event.c.b bVarD = this.d.d();
        if (bVarD == null) {
            com.netease.nimlib.log.b.G("EventReportStrategy is null!");
            h();
            return;
        }
        if (!bVarD.f()) {
            com.netease.nimlib.log.b.G("EventReportStrategy is invalid!");
            h();
            com.netease.nimlib.apm.b.a().b();
            return;
        }
        com.netease.nimlib.apm.event.b.a.a(System.currentTimeMillis() - bVarD.e());
        int iC2 = com.netease.nimlib.apm.event.b.a.c();
        com.netease.nimlib.log.b.G("current totalEventCount = " + iC2);
        if (iC2 >= bVarD.b()) {
            List<com.netease.nimlib.apm.event.c.a> listA = com.netease.nimlib.apm.event.b.a.a(bVarD.b());
            com.netease.nimlib.log.b.G("event >= maxsize");
            a(bVarD, listA, iC2);
        } else if (!z) {
            List<com.netease.nimlib.apm.event.c.a> listB = com.netease.nimlib.apm.event.b.a.b();
            if (listB.size() > 0) {
                a(bVarD, listB, iC2);
            } else {
                h();
            }
        }
    }
}
