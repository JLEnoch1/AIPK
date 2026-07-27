package com.netease.nimlib.n.d.a;

import android.text.TextUtils;
import com.netease.nimlib.n.b.f;
import com.netease.nimlib.o.l;
import com.netease.nimlib.o.w;
import com.taobao.accs.common.Constants;
import java.net.URL;
import java.security.SecureRandom;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Queue;
import java.util.Random;
import java.util.concurrent.atomic.AtomicLong;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class b implements com.netease.nimlib.n.d.a.a.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f15585a = 60;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f15586b = 100;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f15587c = 60;
    private int d = 0;
    private String e = null;
    private boolean f = false;
    private final Queue<Long> g = new LinkedList();
    private final AtomicLong h = new AtomicLong(0);
    private final Random i = new SecureRandom(SecureRandom.getSeed(32));

    public b() {
        a();
    }

    private boolean b() {
        synchronized (this.g) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            this.g.offer(Long.valueOf(jCurrentTimeMillis));
            if (this.g.size() >= this.f15586b) {
                Long lPeek = this.g.peek();
                if (lPeek != null && jCurrentTimeMillis - lPeek.longValue() < ((long) this.f15585a) * 1000) {
                    this.g.clear();
                    com.netease.nimlib.log.c.b.a.c("ExceptionEventRuleHttpTriggerArtemis", "should do probe");
                    return true;
                }
                while (this.g.size() >= this.f15586b) {
                    this.g.poll();
                }
            }
            com.netease.nimlib.log.c.b.a.c("ExceptionEventRuleHttpTriggerArtemis", "should not do probe");
            return false;
        }
    }

    private boolean c() {
        synchronized (this.h) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            long j = jCurrentTimeMillis - this.h.get();
            if (j >= ((long) this.f15587c) * 1000) {
                this.h.set(jCurrentTimeMillis);
                com.netease.nimlib.log.c.b.a.c("ExceptionEventRuleHttpTriggerArtemis", "probe is not cooling down");
                return false;
            }
            com.netease.nimlib.log.c.b.a.c("ExceptionEventRuleHttpTriggerArtemis", "probe is cooling down, left: " + ((((long) this.f15587c) * 1000) - j) + "ms");
            return true;
        }
    }

    private URL d() {
        if (TextUtils.isEmpty(this.e) || this.e.equals("empty")) {
            com.netease.nimlib.log.c.b.a.c("ExceptionEventRuleHttpTriggerArtemis", "artemis default host is empty");
            return null;
        }
        try {
            return new URL(this.e);
        } catch (Throwable unused) {
            com.netease.nimlib.log.c.b.a.c("ExceptionEventRuleHttpTriggerArtemis", "artemis default host is illegal: " + this.e);
            return null;
        }
    }

    private boolean e() {
        return this.i.nextInt(100) < this.d;
    }

    @Override // com.netease.nimlib.n.d.a.a.c
    public boolean a(com.netease.nimlib.n.e.d dVar) {
        if (this.f && Objects.equals(dVar.g(), String.valueOf(f.kHTTP.a()))) {
            List<com.netease.nimlib.n.c.d> listM = dVar.m();
            if (listM == null || listM.isEmpty() || listM.get(0) == null) {
                return true;
            }
            com.netease.nimlib.n.c.d dVar2 = listM.get(0);
            if (!Boolean.TRUE.equals(Boolean.valueOf(dVar2.c() != null && dVar2.c().booleanValue()))) {
                return false;
            }
            String strF = dVar2.f();
            int iIntValue = dVar2.g() == null ? 0 : dVar2.g().intValue();
            com.netease.nimlib.log.c.b.a.c("ExceptionEventRuleHttpTriggerArtemis", "comes an ANDROID http exception event");
            if (!b() || c()) {
                return false;
            }
            String strA = a(strF, iIntValue);
            if (!TextUtils.isEmpty(strA)) {
                dVar2.a(strA);
            }
        }
        return false;
    }

    @Override // com.netease.nimlib.n.d.a.a.c
    public boolean a(Map<String, Object> map) {
        JSONObject jSONObjectD;
        try {
            if (this.f && Objects.equals(map.get(com.umeng.ccg.a.z), String.valueOf(f.kHTTP.a()))) {
                Object obj = map.get("extension");
                if (!(obj instanceof JSONArray) || (jSONObjectD = l.d((JSONArray) obj, 0)) == null) {
                    return true;
                }
                if (!Boolean.TRUE.equals(jSONObjectD.opt("net_connect"))) {
                    return false;
                }
                String strOptString = jSONObjectD.optString("target");
                int iOptInt = jSONObjectD.optInt("code");
                com.netease.nimlib.log.c.b.a.c("ExceptionEventRuleHttpTriggerArtemis", "comes an HAV http exception event");
                if (!b() || c()) {
                    return false;
                }
                String strA = a(strOptString, iOptInt);
                if (!TextUtils.isEmpty(strA)) {
                    jSONObjectD.put("detect_task_id", strA);
                }
            }
        } catch (Throwable th) {
            com.netease.nimlib.log.c.b.a.d("ExceptionEventRuleHttpTriggerArtemis", "filterFromMap error: " + th.getMessage(), th);
        }
        return false;
    }

    private void a() {
        int i;
        String strD = com.netease.nimlib.abtest.c.a().d();
        if (strD != null) {
            this.f = com.netease.nimlib.abtest.c.a().b("http_exception_trigger_artemis", strD, "open");
            this.f15585a = com.netease.nimlib.abtest.c.a().c("http_exception_trigger_artemis", strD, "time_threshold");
            this.f15586b = com.netease.nimlib.abtest.c.a().c("http_exception_trigger_artemis", strD, "count_threshold");
            this.f15587c = com.netease.nimlib.abtest.c.a().c("http_exception_trigger_artemis", strD, "intervel");
            this.d = com.netease.nimlib.abtest.c.a().c("http_exception_trigger_artemis", strD, "traceroute_probability");
            this.e = com.netease.nimlib.abtest.c.a().d("http_exception_trigger_artemis", strD, Constants.KEY_HOST);
            if (this.f && (this.f15585a <= 0 || this.f15586b <= 0 || this.f15587c <= 0 || (i = this.d) < 0 || i > 100)) {
                com.netease.nimlib.log.c.b.a.d("ExceptionEventRuleHttpTriggerArtemis", "artemis open, but config is invalid, use default config");
                this.f15585a = 60;
                this.f15586b = 100;
                this.f15587c = 60;
                this.d = 0;
                this.e = null;
            }
        }
        com.netease.nimlib.log.b.M("setRuleConfig open: " + this.f + ", timeThreshold: " + this.f15585a + ", countThreshold: " + this.f15586b + ", interval: " + this.f15587c + ", tracerouteProbability: " + this.d + ", defaultHost: " + this.e);
    }

    private String a(String str, int i) {
        String strB = w.b();
        try {
            URL urlD = d();
            if (urlD == null) {
                urlD = new URL(str);
            }
            String host = urlD.getHost();
            int port = urlD.getPort();
            if (port <= 0) {
                port = Objects.equals(urlD.getProtocol(), "https") ? Constants.PORT : 80;
            }
            if (e()) {
                HashMap map = new HashMap();
                map.put("task_id", strB);
                map.put("task_type", Integer.valueOf(com.netease.nimlib.n.b.d.TRACEROUTE.a()));
                map.put("hostname", host);
                com.netease.nimlib.biz.b.a(map);
                com.netease.nimlib.log.c.b.a.c("ExceptionEventRuleHttpTriggerArtemis", "doTriggerArtemis<TRACEROUTE> failedCode: " + i + " task_id: " + strB);
            } else {
                HashMap map2 = new HashMap();
                map2.put("task_id", strB);
                map2.put("task_type", Integer.valueOf(com.netease.nimlib.n.b.d.TELNET.a()));
                map2.put("hostname", host);
                map2.put("port", Integer.toString(port));
                com.netease.nimlib.biz.b.a(map2);
                com.netease.nimlib.log.c.b.a.c("ExceptionEventRuleHttpTriggerArtemis", "doTriggerArtemis<TELNET> failedCode: " + i + " task_id: " + strB + ", hostname: " + host + ", port: " + port);
            }
            return strB;
        } catch (Throwable th) {
            com.netease.nimlib.log.c.b.a.d("ExceptionEventRuleHttpTriggerArtemis", "filter error: " + th.getMessage(), th);
            return null;
        }
    }
}
