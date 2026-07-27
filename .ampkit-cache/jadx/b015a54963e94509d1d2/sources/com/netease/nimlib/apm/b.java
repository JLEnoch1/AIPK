package com.netease.nimlib.apm;

import android.content.Context;
import anet.channel.strategy.dispatch.DispatchConstants;
import com.netease.nimlib.net.a.d.b;
import com.netease.nimlib.push.c;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f14216a = true;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile boolean f14217b = false;

    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final b f14218a = new b();
    }

    public static b a() {
        return a.f14218a;
    }

    private Map<String, String> c() {
        String strC = c.c();
        HashMap map = new HashMap(5);
        map.put("deviceId", strC);
        map.put("sdktype", "IM");
        map.put("sdkVer", "10.2.6-beta");
        map.put(DispatchConstants.PLATFORM, "AOS");
        map.put("appkey", com.netease.nimlib.c.d());
        return map;
    }

    public void b() {
        if (com.netease.nimlib.c.f().disableReport || this.f14217b) {
            return;
        }
        if (!this.f14216a) {
            com.netease.nimlib.log.b.G("don't need request strategy");
            return;
        }
        this.f14217b = true;
        com.netease.nimlib.log.b.G("request strategy");
        Context contextB = com.netease.nimlib.c.b();
        if (contextB == null) {
            return;
        }
        com.netease.nimlib.net.a.d.b.a().a(contextB);
        com.netease.nimlib.net.a.d.b.a().a("https://statistic.live.126.net/dispatcher/req", c(), new b.a() { // from class: ns4
            @Override // com.netease.nimlib.net.a.d.b.a
            public final void onResponse(String str, int i, Throwable th) {
                this.f24641a.a(str, i, th);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(String str, int i, Throwable th) {
        this.f14217b = false;
        if (i == 200 && str != null) {
            com.netease.nimlib.log.b.G("request strategy success!,response = " + str);
            a(str);
            return;
        }
        this.f14216a = true;
        StringBuilder sb = new StringBuilder();
        sb.append("request strategy failed, code=");
        sb.append(i);
        sb.append(", e=");
        sb.append(th == null ? null : th.getMessage());
        com.netease.nimlib.log.b.H(sb.toString());
    }

    private void a(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            int i = jSONObject.getInt("code");
            this.f14216a = false;
            if (i == 200) {
                JSONObject jSONObject2 = jSONObject.getJSONObject("data");
                com.netease.nimlib.apm.event.c.b bVar = new com.netease.nimlib.apm.event.c.b();
                bVar.a(jSONObject2.getString("endpoint"));
                bVar.c(((long) jSONObject2.getInt("maxDelay")) * 1000);
                bVar.a(((long) jSONObject2.getInt("maxInterval")) * 1000);
                bVar.b(((long) jSONObject2.getInt("minInterval")) * 1000);
                bVar.a(jSONObject2.getInt("maxSize"));
                com.netease.nimlib.apm.a.a(bVar);
                com.netease.nimlib.apm.a.b();
            } else {
                com.netease.nimlib.log.b.G("do not need report");
                com.netease.nimlib.apm.a.a((com.netease.nimlib.apm.event.c.b) null);
                com.netease.nimlib.apm.a.a();
                com.netease.nimlib.apm.a.c();
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }
}
