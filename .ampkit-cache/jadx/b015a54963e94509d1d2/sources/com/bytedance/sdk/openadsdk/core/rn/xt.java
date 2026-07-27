package com.bytedance.sdk.openadsdk.core.rn;

import android.os.SystemClock;
import android.text.TextUtils;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import xyz.adscope.common.v2.persistent.db.IBaseDBOperator;

/* JADX INFO: loaded from: classes3.dex */
public class xt {
    private static volatile xt j;
    private com.bytedance.sdk.component.r.j.xt ae;
    private com.bytedance.sdk.component.r.j.xt g;
    private com.bytedance.sdk.component.r.j.xt oq;
    private com.bytedance.sdk.component.r.j.xt tl;
    private volatile int qv = 0;
    private int vl = 0;
    private int jy = 0;
    private final Map<String, Integer> xt = new HashMap();
    private final ConcurrentHashMap<String, Integer> cw = new ConcurrentHashMap<>();
    private final Map<String, Long> r = new HashMap();
    private final ConcurrentHashMap<String, Long> up = new ConcurrentHashMap<>();
    private final long m = SystemClock.elapsedRealtime();

    private xt() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public com.bytedance.sdk.component.r.j.xt ae() {
        if (this.oq == null) {
            this.oq = h.j("activity_recorder");
        }
        return this.oq;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public com.bytedance.sdk.component.r.j.xt m() {
        if (this.g == null) {
            this.g = h.j("activity_foreground_time");
        }
        return this.g;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public com.bytedance.sdk.component.r.j.xt up() {
        if (this.tl == null) {
            this.tl = h.j("activity_adshow_count");
        }
        return this.tl;
    }

    public void cw(String str) {
        Long lRemove;
        if (TextUtils.isEmpty(str) || (lRemove = this.up.remove(str)) == null) {
            return;
        }
        long jElapsedRealtime = (SystemClock.elapsedRealtime() - lRemove.longValue()) / 1000;
        if (jElapsedRealtime >= 0) {
            Long l = this.r.get(str);
            if (l == null || l.longValue() < 0) {
                l = 0L;
            }
            this.r.put(str, Long.valueOf(l.longValue() + jElapsedRealtime));
            j(str, jElapsedRealtime);
        }
    }

    public void r(final String str) {
        com.bytedance.sdk.component.utils.tl.j().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.rn.xt.3
            @Override // java.lang.Runnable
            public void run() {
                xt.this.up().j(str, xt.this.up().xt(str, 0) + 1);
            }
        });
    }

    public void xt(final String str) {
        com.bytedance.sdk.component.utils.tl.j().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.rn.xt.1
            @Override // java.lang.Runnable
            public void run() {
                xt.this.r().j(str, xt.this.r().xt(str, 0) + 1);
                if (xt.this.qv == 0) {
                    xt xtVar = xt.this;
                    xtVar.qv = xtVar.ae().xt("histRunningCount", 0) + 1;
                    xt.this.ae().j("histRunningCount", xt.this.qv);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public com.bytedance.sdk.component.r.j.xt r() {
        if (this.ae == null) {
            this.ae = h.j("activity_resume_count");
        }
        return this.ae;
    }

    public void xt() {
        if (this.up.size() == 1) {
            for (String str : this.up.keySet()) {
                Integer num = this.cw.get(str);
                this.cw.put(str, Integer.valueOf(num != null ? num.intValue() + 1 : 1));
                r(str);
            }
        }
    }

    public static xt j() {
        if (j == null) {
            synchronized (xt.class) {
                if (j == null) {
                    j = new xt();
                }
            }
        }
        return j;
    }

    public void j(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        Integer num = this.xt.get(str);
        this.xt.put(str, Integer.valueOf(num != null ? num.intValue() + 1 : 1));
        this.up.put(str, Long.valueOf(SystemClock.elapsedRealtime()));
        if (this.up.size() > 1) {
            this.vl++;
        }
        xt(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void cw() {
        try {
            Map<String, ?> all = r().getAll();
            if (all == null) {
                return;
            }
            Iterator<?> it = all.values().iterator();
            int iIntValue = 0;
            while (it.hasNext()) {
                iIntValue += ((Integer) it.next()).intValue();
            }
            if (iIntValue != 0 && iIntValue % 75 == 0) {
                final JSONArray jSONArray = new JSONArray();
                for (String str : this.xt.keySet()) {
                    Integer num = this.xt.get(str);
                    Long l = this.r.get(str);
                    Integer num2 = this.cw.get(str);
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("name", str);
                        jSONObject.put("rc", num != null ? num.intValue() : 0);
                        jSONObject.put("ft", l != null ? l.longValue() : 0L);
                        jSONObject.put(IBaseDBOperator.ORDER_BY_ASC, num2 != null ? num2.intValue() : 0);
                        jSONArray.put(jSONObject);
                    } catch (JSONException e) {
                        com.bytedance.sdk.component.utils.vl.j(e);
                    }
                }
                final JSONArray jSONArray2 = new JSONArray();
                Map<String, ?> all2 = m().getAll();
                Map<String, ?> all3 = up().getAll();
                if (all2 != null && all3 != null) {
                    for (String str2 : all.keySet()) {
                        Integer num3 = (Integer) all.get(str2);
                        Long l2 = (Long) all2.get(str2);
                        Integer num4 = (Integer) all3.get(str2);
                        try {
                            JSONObject jSONObject2 = new JSONObject();
                            jSONObject2.put("name", str2);
                            jSONObject2.put("rc", num3 != null ? num3.intValue() : 0);
                            jSONObject2.put("ft", l2 != null ? l2.longValue() : 0L);
                            jSONObject2.put(IBaseDBOperator.ORDER_BY_ASC, num4 != null ? num4.intValue() : 0);
                            jSONArray2.put(jSONObject2);
                        } catch (JSONException e2) {
                            com.bytedance.sdk.component.utils.vl.j(e2);
                        }
                    }
                }
                final long jElapsedRealtime = (SystemClock.elapsedRealtime() - this.m) / 1000;
                com.bytedance.sdk.openadsdk.core.kt.ws.j().xt(new com.bytedance.sdk.openadsdk.vl.j.j() { // from class: com.bytedance.sdk.openadsdk.core.rn.xt.4
                    @Override // com.bytedance.sdk.openadsdk.vl.j.j
                    public com.bytedance.sdk.openadsdk.core.kt.j.j j() throws Exception {
                        JSONObject jSONObject3 = new JSONObject();
                        jSONObject3.put("ara", jSONArray);
                        jSONObject3.put("hara", jSONArray2);
                        jSONObject3.put("rt", jElapsedRealtime);
                        jSONObject3.put("hrc", xt.this.qv);
                        jSONObject3.put("drc", xt.this.vl);
                        return com.bytedance.sdk.openadsdk.core.kt.j.xt.xt().j("ad_activity_record").xt(jSONObject3.toString());
                    }
                }, "ad_activity_record");
            }
        } catch (Throwable unused) {
        }
    }

    public void j(final String str, final long j2) {
        com.bytedance.sdk.component.utils.tl.j().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.rn.xt.2
            @Override // java.lang.Runnable
            public void run() {
                long jXt = xt.this.m().xt(str, 0L);
                xt.this.m().j(str, (jXt >= 0 ? jXt : 0L) + j2);
                xt.this.cw();
                xt.this.j(j2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j(long j2) {
        int i = this.jy;
        if (i == 0) {
            try {
                Map<String, ?> all = m().getAll();
                if (all != null) {
                    Iterator<?> it = all.values().iterator();
                    while (it.hasNext()) {
                        this.jy = (int) (((long) this.jy) + ((Long) it.next()).longValue());
                    }
                }
            } catch (Throwable unused) {
                this.jy = -1;
            }
        } else {
            this.jy = (int) (((long) i) + j2);
        }
        v.j(this.jy, this.qv);
    }
}
