package com.netease.nimlib.chatroom.a;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Base64;
import com.baidu.idl.face.platform.common.ConstantHelper;
import com.netease.nimlib.c;
import com.netease.nimlib.chatroom.e;
import com.netease.nimlib.chatroom.model.ChatRoomMessageImpl;
import com.netease.nimlib.n.b.g;
import com.netease.nimlib.net.a.d.a;
import com.netease.nimlib.o.y;
import com.netease.nimlib.sdk.chatroom.model.ChatRoomCdnInfo;
import com.netease.nimlib.session.IMMessageImpl;
import com.umeng.analytics.pro.bt;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f14882a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f14883b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ChatRoomCdnInfo f14884c;
    private long d;
    private ScheduledExecutorService e;
    private HandlerThread i;
    private Handler j;
    private Runnable k;
    private long f = 0;
    private int g = 0;
    private final Object l = new Object();
    private final List<IMMessageImpl> h = new ArrayList(1024);

    a(String str, ChatRoomCdnInfo chatRoomCdnInfo) {
        this.f14882a = str;
        HandlerThread handlerThread = new HandlerThread("CdnHandler" + str);
        this.i = handlerThread;
        handlerThread.start();
        this.j = new Handler(this.i.getLooper());
        a(chatRoomCdnInfo);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(int i, long j) {
        if (i > 0) {
            this.f14884c.setTimeOut(i);
        }
        if (j <= 0 || j == this.f14884c.getPollingInterval()) {
            return;
        }
        ChatRoomCdnInfo chatRoomCdnInfoDeepClone = this.f14884c.deepClone();
        chatRoomCdnInfoDeepClone.setPollingInterval(j);
        a(chatRoomCdnInfoDeepClone);
    }

    private boolean f() {
        return a((Long) null);
    }

    private void g() {
        ScheduledExecutorService scheduledExecutorServiceNewScheduledThreadPool = Executors.newScheduledThreadPool(1);
        this.e = scheduledExecutorServiceNewScheduledThreadPool;
        scheduledExecutorServiceNewScheduledThreadPool.scheduleAtFixedRate(new Runnable() { // from class: em4
            @Override // java.lang.Runnable
            public final void run() {
                this.f20520a.j();
            }
        }, 0L, this.f14884c.getPollingInterval(), TimeUnit.MILLISECONDS);
        a(true);
    }

    private long h() {
        if (this.f14884c == null) {
            com.netease.nimlib.log.c.b.a.e("CdnHandler", "info is null when calculateNextUrlTime");
            return 0L;
        }
        long jI = i();
        long pollingInterval = this.f14884c.getPollingInterval();
        return (jI / pollingInterval) * pollingInterval;
    }

    private long i() {
        return SystemClock.elapsedRealtime() - this.d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void j() {
        boolean zF = f();
        String[] cdnUrlArray = this.f14884c.getCdnUrlArray();
        int i = 0;
        int iMin = Math.min(2, cdnUrlArray == null ? 0 : cdnUrlArray.length);
        while (!zF && i < iMin) {
            long jH = h();
            long j = this.f;
            if (jH > j) {
                break;
            }
            i++;
            zF = a(Long.valueOf(j));
        }
        if (zF) {
            return;
        }
        e();
    }

    void a(ChatRoomCdnInfo chatRoomCdnInfo) {
        ChatRoomCdnInfo chatRoomCdnInfo2 = this.f14884c;
        this.f14884c = chatRoomCdnInfo == null ? chatRoomCdnInfo2 : chatRoomCdnInfo;
        com.netease.nimlib.log.c.b.a.d("CdnHandler", "update cdn info, interval=" + this.f14884c.getPollingInterval());
        b();
        if (this.f14884c.isEnable()) {
            if (chatRoomCdnInfo == null || chatRoomCdnInfo.getTimestamp() <= 0) {
                this.f14884c.setTimestamp(chatRoomCdnInfo2.getTimestamp());
            } else {
                a(this.f14884c.getTimestamp());
            }
            int timeOut = this.f14884c.getTimeOut();
            if (timeOut <= 0) {
                timeOut = (int) (((this.f14884c.getPollingInterval() + 1000) / 2000) * 1000);
            }
            this.f14884c.setTimeOut(timeOut);
            g();
        }
    }

    abstract void a(String str, boolean z, int i);

    abstract void a(boolean z);

    public void c() {
        b();
        a();
    }

    ChatRoomCdnInfo d() {
        return this.f14884c.deepClone();
    }

    abstract void e();

    private void b(List<IMMessageImpl> list) {
        if (list == null || list.isEmpty()) {
            return;
        }
        this.j.removeCallbacks(this.k);
        synchronized (this.h) {
            this.h.clear();
            this.h.addAll(list);
        }
        int size = (int) ((((long) (this.h.size() - 1)) / this.f14883b) + 1);
        com.netease.nimlib.log.c.b.a.d("CdnHandler", "doShardCallback, step=" + size);
        a(0, size, 0L);
    }

    public void a(long j) {
        this.d = SystemClock.elapsedRealtime() - j;
    }

    private boolean a(Long l) {
        JSONObject jSONObject;
        long pollingInterval;
        String strB = b(l);
        com.netease.nimlib.log.c.b.a.d("CdnHandler", "pullMsg, url=" + strB + ", urlTime=" + l);
        if (TextUtils.isEmpty(strB)) {
            return true;
        }
        a.C0564a<String> c0564aA = a(strB);
        if (c0564aA == null) {
            return false;
        }
        if (c0564aA.f15751a != 200) {
            com.netease.nimlib.log.c.b.a.d("CdnHandler", "failed to pull msg, obj=" + c0564aA.f15753c + ", code=" + c0564aA.f15751a + ", e=" + c0564aA.f15752b);
            if (a(c0564aA)) {
                this.f = i();
            }
            return false;
        }
        JSONArray jSONArrayA = null;
        try {
            jSONObject = new JSONObject(c0564aA.f15753c);
            try {
                long jOptInt = ((long) jSONObject.optInt(bt.aD)) * 1000;
                if (jOptInt > 0) {
                    pollingInterval = jOptInt / 300;
                } else {
                    pollingInterval = this.f14883b;
                    if (pollingInterval <= 0) {
                        pollingInterval = ((long) ((int) (this.f14884c.getPollingInterval() * 1.2d))) / 300;
                    }
                }
                this.f14883b = pollingInterval;
                jSONArrayA = a(jSONObject);
            } catch (Throwable unused) {
            }
        } catch (Throwable unused2) {
            jSONObject = null;
        }
        if (jSONArrayA == null) {
            return true;
        }
        b(a(jSONArrayA));
        if (jSONObject != null && jSONObject.has("pis")) {
            a(jSONObject.optInt(ConstantHelper.LOG_PTM), jSONObject.optLong("pis") * 1000);
        }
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
        String[] cdnUrlArray = this.f14884c.getCdnUrlArray();
        if (cdnUrlArray != null && cdnUrlArray.length != 0) {
            this.g %= cdnUrlArray.length;
            long jH = l == null ? h() : l.longValue();
            if (l == null && jH <= this.f) {
                return "";
            }
            this.f = jH;
            int i = this.g;
            this.g = i + 1;
            return cdnUrlArray[i].replace("#time", String.valueOf(jH));
        }
        com.netease.nimlib.log.c.b.a.e("CdnHandler", "info is null when calculateNextUrlTime");
        return "";
    }

    private void a(final int i, final long j) {
        com.netease.nimlib.log.c.b.a.d("CdnHandler", String.format("checkAndUpdatePollingProcess, newPtm: %s, newPis: %s", Integer.valueOf(i), Long.valueOf(j)));
        com.netease.nimlib.c.b.a.b(c.b()).post(new Runnable() { // from class: vl4
            @Override // java.lang.Runnable
            public final void run() {
                this.f27153a.b(i, j);
            }
        });
    }

    private a.C0564a<String> a(String str) {
        String host;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        a.C0564a<String> c0564aA = com.netease.nimlib.net.a.d.a.a(str, (Map<String, String>) null, Integer.valueOf(this.f14884c.getTimeOut()), (Object) g.CDN);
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
        return new JSONArray(new String(e.a(Base64.decode(jSONObject.getString("data"), 0), Base64.decode(this.f14884c.getDecryptKey(), 0))));
    }

    private void a(List<IMMessageImpl> list) {
        if (list == null || list.isEmpty()) {
            return;
        }
        com.netease.nimlib.chatroom.g.a((ArrayList<IMMessageImpl>) new ArrayList(list));
        com.netease.nimlib.chatroom.c.a().u(this.f14882a).b(list);
    }

    private void a(final int i, final int i2, long j) {
        this.k = new Runnable() { // from class: qm4
            @Override // java.lang.Runnable
            public final void run() {
                this.f25633a.a(i, i2);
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
                a(this.h.subList(i, iMin));
                a(iMin, i2, 300L);
            }
        }
    }

    public void a() {
        HandlerThread handlerThread = this.i;
        if (handlerThread == null) {
            return;
        }
        handlerThread.quit();
        this.i = null;
        if (this.j == null) {
            return;
        }
        synchronized (this.l) {
            this.j.removeCallbacks(this.k);
            this.j = null;
        }
    }

    private List<IMMessageImpl> a(JSONArray jSONArray) {
        if (jSONArray != null && jSONArray.length() != 0) {
            int length = jSONArray.length();
            ArrayList arrayList = new ArrayList(length);
            for (int i = 0; i < length; i++) {
                try {
                    JSONObject jSONObject = jSONArray.getJSONObject(i);
                    if (jSONObject == null) {
                        com.netease.nimlib.log.c.b.a.d("CdnHandler", "empty msg from json array, roomId=" + this.f14882a);
                    } else {
                        ChatRoomMessageImpl chatRoomMessageImplA = com.netease.nimlib.chatroom.g.a(jSONObject, com.netease.nimlib.e.b(), true);
                        if (chatRoomMessageImplA != null) {
                            com.netease.nimlib.chatroom.c.a().u(this.f14882a).a(chatRoomMessageImplA.getUuid());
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
