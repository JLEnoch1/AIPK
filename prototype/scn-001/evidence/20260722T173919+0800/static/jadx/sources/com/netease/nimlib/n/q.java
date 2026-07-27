package com.netease.nimlib.n;

import android.content.Context;
import androidx.core.app.NotificationCompat;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import java.util.HashMap;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class q {

    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final q f15642a = new q();
    }

    public static q a() {
        return a.f15642a;
    }

    public void b(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        try {
            String strB = com.netease.nimlib.e.b();
            HashMap map = new HashMap();
            if (strB != null) {
                map.put("user_id", strB);
            }
            map.put(com.umeng.analytics.pro.f.p, Long.valueOf(jSONObject.optLong(com.umeng.analytics.pro.f.p)));
            map.put("duration", Long.valueOf(jSONObject.optLong("duration")));
            map.put("succeed", Boolean.valueOf(jSONObject.optBoolean("succeed")));
            Context contextB = com.netease.nimlib.c.b();
            com.netease.nimlib.apm.b.d dVarB = com.netease.nimlib.apm.b.d.b(com.netease.nimlib.o.p.j(contextB));
            boolean zC = com.netease.nimlib.o.p.c(contextB);
            if (dVarB != null) {
                map.put(HiAnalyticsConstant.BI_KEY_NET_TYPE, Integer.valueOf(dVarB.a()));
            }
            map.put("net_connect", Boolean.valueOf(zC));
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("history");
            if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
                map.put("history", jSONArrayOptJSONArray);
            }
            if (com.netease.nimlib.n.d.a.a().a("nim_sdk_lbs_records", map)) {
                com.netease.nimlib.log.b.G("filter recordEvent eventKey = nim_sdk_lbs_records, map = " + map);
                return;
            }
            com.netease.nimlib.log.b.G("receiveLbsRecordsEventString map = " + map);
            com.netease.nimlib.apm.event.a.b().a("nim_sdk_lbs_records", map, 0L);
        } catch (Throwable th) {
            com.netease.nimlib.log.c.b.a.d("UIEventReceiver", "receiveLbsRecordsEventString Exception", th);
        }
    }

    public void a(com.netease.nimlib.apm.b.a aVar) {
        if (aVar instanceof com.netease.nimlib.n.c.i) {
            s.a().a((com.netease.nimlib.n.c.i) aVar);
        }
    }

    public void a(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        String strOptString = jSONObject.optString("eventKey");
        if ("exceptions".equals(strOptString)) {
            r.a().a(jSONObject.optJSONObject(NotificationCompat.CATEGORY_EVENT));
        } else if ("nim_sdk_sync".equals(strOptString)) {
            t.a().a(jSONObject.optJSONObject(NotificationCompat.CATEGORY_EVENT));
        } else if ("nim_sdk_lbs_records".equals(strOptString)) {
            b(jSONObject.optJSONObject(NotificationCompat.CATEGORY_EVENT));
        }
    }
}
