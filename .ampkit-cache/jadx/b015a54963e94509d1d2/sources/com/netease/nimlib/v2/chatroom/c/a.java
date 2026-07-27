package com.netease.nimlib.v2.chatroom.c;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Base64;
import com.baidu.idl.face.platform.common.ConstantHelper;
import com.netease.nimlib.chatroom.e;
import com.netease.nimlib.chatroom.model.ChatRoomMessageImpl;
import com.netease.nimlib.n.b.g;
import com.netease.nimlib.net.a.d.a;
import com.netease.nimlib.o.y;
import com.netease.nimlib.sdk.v2.chatroom.V2NIMChatroomClient;
import com.netease.nimlib.v2.chatroom.c.a;
import com.umeng.analytics.pro.bt;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private com.netease.nimlib.v2.chatroom.a f16980a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f16981b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private com.netease.nimlib.v2.chatroom.i.a f16982c;
    private long d;
    private ScheduledExecutorService e;
    private HandlerThread i;
    private Handler j;
    private Runnable k;
    private long f = 0;
    private int g = 0;
    private final Object l = new Object();
    private final List<ChatRoomMessageImpl> h = new ArrayList(1024);

    a(com.netease.nimlib.v2.chatroom.a aVar, com.netease.nimlib.v2.chatroom.i.a aVar2) {
        this.f16980a = aVar;
        HandlerThread handlerThread = new HandlerThread("V2CdnHandler" + aVar.a());
        this.i = handlerThread;
        handlerThread.start();
        this.j = new Handler(this.i.getLooper());
        a(aVar2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(int i, long j) {
        if (i > 0) {
            this.f16982c.b(i);
        }
        if (j <= 0 || j == this.f16982c.d()) {
            return;
        }
        com.netease.nimlib.v2.chatroom.i.a aVarG = this.f16982c.g();
        aVarG.b(j);
        a(aVarG);
    }

    private boolean e() {
        return a((Long) null);
    }

    private void f() {
        ScheduledExecutorService scheduledExecutorServiceNewScheduledThreadPool = Executors.newScheduledThreadPool(1, new ThreadFactory() { // from class: im4
            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(Runnable runnable) {
                return a.a(runnable);
            }
        });
        this.e = scheduledExecutorServiceNewScheduledThreadPool;
        scheduledExecutorServiceNewScheduledThreadPool.scheduleAtFixedRate(new Runnable() { // from class: sm4
            @Override // java.lang.Runnable
            public final void run() {
                this.f26273a.i();
            }
        }, 0L, this.f16982c.d(), TimeUnit.MILLISECONDS);
        a(true);
    }

    private long g() {
        if (this.f16982c == null) {
            com.netease.nimlib.log.c.b.a.e("V2CdnHandler", "info is null when calculateNextUrlTime");
            return 0L;
        }
        long jH = h();
        long jD = this.f16982c.d();
        return (jH / jD) * jD;
    }

    private long h() {
        return SystemClock.elapsedRealtime() - this.d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void i() {
        boolean zE = e();
        List<String> listB = this.f16982c.b();
        int i = 0;
        int iMin = Math.min(2, listB == null ? 0 : listB.size());
        while (!zE && i < iMin && g() <= this.f) {
            i++;
            com.netease.nimlib.log.c.b.a.d("V2CdnHandler", "pull msg failed, retryCount=" + i);
            zE = a(Long.valueOf(this.f));
        }
        if (zE) {
            return;
        }
        d();
    }

    void a(com.netease.nimlib.v2.chatroom.i.a aVar) {
        com.netease.nimlib.v2.chatroom.i.a aVar2 = this.f16982c;
        this.f16982c = aVar == null ? aVar2 : aVar;
        com.netease.nimlib.log.c.b.a.d("V2CdnHandler", "update cdn info, interval=" + this.f16982c.d());
        b();
        if (!this.f16982c.a()) {
            com.netease.nimlib.log.c.b.a.d("V2CdnHandler", "cdn is disabled, return");
            return;
        }
        if (aVar == null || aVar.c() <= 0) {
            this.f16982c.a(aVar2.c());
        } else {
            a(this.f16982c.c());
        }
        int iF = this.f16982c.f();
        if (iF <= 0) {
            iF = (int) (((this.f16982c.d() + 1000) / 2000) * 1000);
        }
        this.f16982c.b(iF);
        f();
    }

    abstract void a(String str, boolean z, int i);

    abstract void a(boolean z);

    public void c() {
        b();
        a();
    }

    abstract void d();

    private void b(List<ChatRoomMessageImpl> list) {
        if (list == null || list.isEmpty()) {
            return;
        }
        this.j.removeCallbacks(this.k);
        synchronized (this.h) {
            this.h.clear();
            this.h.addAll(list);
        }
        int size = this.h.size();
        int i = (int) ((((long) (size - 1)) / this.f16981b) + 1);
        com.netease.nimlib.log.c.b.a.d("V2CdnHandler", "start notify msg, step=" + i + ", msgSize=" + size + ", shardAmount=" + this.f16981b);
        a(0, i, 0L);
    }

    public void a(long j) {
        this.d = SystemClock.elapsedRealtime() - j;
    }

    private boolean a(Long l) {
        JSONObject jSONObject;
        String strB = b(l);
        com.netease.nimlib.log.c.b.a.d("V2CdnHandler", "pullMsg, url=" + strB + ", urlTime=" + l);
        if (TextUtils.isEmpty(strB)) {
            return true;
        }
        a.C0564a<String> c0564aA = a(strB);
        if (c0564aA == null) {
            return false;
        }
        if (c0564aA.f15751a != 200) {
            com.netease.nimlib.log.c.b.a.d("V2CdnHandler", "failed to pull msg, obj=" + c0564aA.f15753c + ", code=" + c0564aA.f15751a + ", e=" + c0564aA.f15752b);
            if (a(c0564aA)) {
                this.f = h();
            }
            return false;
        }
        String str = c0564aA.f15753c;
        com.netease.nimlib.log.c.b.a.c("V2CdnHandler", "pullMsg, resultStr=" + str);
        JSONArray jSONArrayA = null;
        try {
            jSONObject = new JSONObject(str);
            try {
                long jOptInt = ((long) jSONObject.optInt(bt.aD)) * 1000;
                long jD = this.f16981b;
                if (jD <= 0) {
                    jD = ((long) ((int) (this.f16982c.d() * 1.2d))) / 300;
                }
                if (jOptInt > 0) {
                    jD = jOptInt / 300;
                }
                this.f16981b = jD;
                jSONArrayA = a(jSONObject);
            } catch (Throwable unused) {
            }
        } catch (Throwable unused2) {
            jSONObject = null;
        }
        if (jSONArrayA == null) {
            return true;
        }
        com.netease.nimlib.log.c.b.a.c("V2CdnHandler", "pullMsg, data=" + jSONArrayA);
        b(a(jSONArrayA));
        if (!jSONObject.has("pis")) {
            return true;
        }
        a(jSONObject.optInt(ConstantHelper.LOG_PTM), jSONObject.optLong("pis") * 1000);
        return true;
    }

    public void b() {
        ScheduledExecutorService scheduledExecutorService = this.e;
        if (scheduledExecutorService == null) {
            return;
        }
        if (!scheduledExecutorService.isShutdown()) {
            try {
                this.e.shutdown();
            } catch (Throwable unused) {
            }
        }
        this.e = null;
        a(false);
    }

    private String b(Long l) {
        List<String> listB = this.f16982c.b();
        if (listB != null && !listB.isEmpty()) {
            this.g %= listB.size();
            long jG = l == null ? g() : l.longValue();
            if (l == null && jG <= this.f) {
                return "";
            }
            this.f = jG;
            int i = this.g;
            this.g = i + 1;
            return listB.get(i).replace("#time", String.valueOf(this.f));
        }
        com.netease.nimlib.log.c.b.a.e("V2CdnHandler", "info is null when calculateNextUrlTime");
        return "";
    }

    private void a(final int i, final long j) {
        com.netease.nimlib.log.c.b.a.d("V2CdnHandler", String.format("checkAndUpdatePollingProcess, newPtm: %s, newPis: %s", Integer.valueOf(i), Long.valueOf(j)));
        com.netease.nimlib.c.b.a.b(V2NIMChatroomClient.getContext()).post(new Runnable() { // from class: nl4
            @Override // java.lang.Runnable
            public final void run() {
                this.f24600a.b(i, j);
            }
        });
    }

    private a.C0564a<String> a(String str) {
        String host;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        a.C0564a<String> c0564aA = com.netease.nimlib.net.a.d.a.a(str, (Map<String, String>) null, Integer.valueOf(this.f16982c.f()), (Object) g.CDN);
        long jElapsedRealtime2 = SystemClock.elapsedRealtime() - jElapsedRealtime;
        try {
            host = new URL(str).getHost();
        } catch (MalformedURLException unused) {
        }
        if (TextUtils.isEmpty(host)) {
            return c0564aA;
        }
        a(host, c0564aA.f15751a == 200, (int) jElapsedRealtime2);
        return c0564aA;
    }

    private boolean a(a.C0564a<String> c0564a) {
        if (c0564a == null || c0564a.f15751a != 404) {
            return false;
        }
        String str = c0564a.f15753c;
        if (!TextUtils.isEmpty(str)) {
            try {
                long jOptLong = new JSONObject(str).optLong("timestamp");
                if (jOptLong > 0) {
                    a(jOptLong);
                    return true;
                }
            } catch (JSONException unused) {
            }
        }
        long jA = y.a(c0564a.d, 0L);
        if (jA <= 0) {
            return false;
        }
        a(jA);
        return true;
    }

    private JSONArray a(JSONObject jSONObject) throws JSONException {
        if (!jSONObject.optBoolean("e")) {
            return new JSONArray(jSONObject.getString("data"));
        }
        return new JSONArray(new String(e.a(Base64.decode(jSONObject.getString("data"), 0), Base64.decode(this.f16982c.e(), 0))));
    }

    private void a(List<ChatRoomMessageImpl> list) {
        if (list == null || list.isEmpty()) {
            return;
        }
        String strN = this.f16980a.n();
        ArrayList arrayList = new ArrayList();
        for (ChatRoomMessageImpl chatRoomMessageImpl : list) {
            if (chatRoomMessageImpl != null) {
                arrayList.add(com.netease.nimlib.v2.chatroom.d.a.a(strN, chatRoomMessageImpl));
            }
        }
        com.netease.nimlib.v2.chatroom.h.a aVarH = this.f16980a.h();
        if (aVarH != null) {
            aVarH.b(arrayList);
        }
    }

    private void a(final int i, final int i2, long j) {
        this.k = new Runnable() { // from class: xm4
            @Override // java.lang.Runnable
            public final void run() {
                this.f27813a.a(i, i2);
            }
        };
        if (this.j != null) {
            synchronized (this.l) {
                Handler handler = this.j;
                if (handler != null) {
                    handler.postDelayed(this.k, j);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(int i, int i2) {
        synchronized (this.h) {
            if (i < this.h.size() && i >= 0) {
                int iMin = Math.min(this.h.size(), i + i2);
                com.netease.nimlib.log.c.b.a.d("V2CdnHandler", "notify received msg, start = " + i + ", end = " + iMin);
                a(this.h.subList(i, iMin));
                a(iMin, i2, 300L);
            }
        }
    }

    public void a() {
        try {
            synchronized (this.l) {
                Handler handler = this.j;
                if (handler != null) {
                    handler.removeCallbacksAndMessages(null);
                    this.j = null;
                }
            }
            HandlerThread handlerThread = this.i;
            if (handlerThread == null) {
                return;
            }
            handlerThread.quit();
            this.i = null;
        } catch (Throwable th) {
            com.netease.nimlib.log.c.b.a.f("V2CdnHandler", "stopShardCallback error: " + th.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Thread a(Runnable runnable) {
        Thread thread = new Thread(runnable);
        thread.setName("V2CdnHandler_ScheduledThreadPool");
        return thread;
    }

    private List<ChatRoomMessageImpl> a(JSONArray jSONArray) {
        if (jSONArray != null && jSONArray.length() != 0) {
            int length = jSONArray.length();
            ArrayList arrayList = new ArrayList(length);
            for (int i = 0; i < length; i++) {
                try {
                    JSONObject jSONObject = jSONArray.getJSONObject(i);
                    if (jSONObject == null) {
                        com.netease.nimlib.log.c.b.a.d("V2CdnHandler", "empty msg from json array, loginInfo =" + this.f16980a.d());
                    } else {
                        ChatRoomMessageImpl chatRoomMessageImplA = com.netease.nimlib.chatroom.g.a(jSONObject, this.f16980a, true);
                        if (chatRoomMessageImplA != null) {
                            com.netease.nimlib.v2.chatroom.h.a aVarH = this.f16980a.h();
                            if (aVarH != null) {
                                aVarH.a(chatRoomMessageImplA.getUuid());
                            }
                            arrayList.add(chatRoomMessageImplA);
                        }
                    }
                } catch (JSONException e) {
                    e.printStackTrace();
                }
            }
            return arrayList;
        }
        return new ArrayList(0);
    }
}
