package com.bytedance.sdk.openadsdk.core.up.xt;

import android.text.TextUtils;
import com.bytedance.sdk.component.utils.tl;
import com.bytedance.sdk.component.utils.vl;
import com.bytedance.sdk.openadsdk.core.rn.uf;
import com.bytedance.sdk.openadsdk.core.tj.n;
import com.bytedance.sdk.openadsdk.core.v;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class j {
    private n ae;
    private m m;
    private int qv;
    private String up;
    private final AtomicBoolean j = new AtomicBoolean(false);
    private final AtomicBoolean xt = new AtomicBoolean(false);
    private int cw = -1;
    private long r = -1;
    private long tl = -1;
    private long g = -1;
    private long oq = -1;
    private Runnable vl = new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.up.xt.j.1
        @Override // java.lang.Runnable
        public void run() {
            if (j.this.xt.get()) {
                return;
            }
            j.this.j.set(true);
            j.this.r(100003L);
        }
    };

    public j(int i) {
        this.qv = i;
    }

    private void cw(long j) {
        this.oq = j;
    }

    private void r(n nVar, m mVar) {
        j(2, nVar, mVar);
    }

    private void up(n nVar, m mVar) {
        j(3, nVar, mVar);
    }

    private void cw(n nVar, m mVar) {
        j(1, nVar, mVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void r(long j) {
        this.r = j;
        cw();
        n nVar = this.ae;
        m mVar = this.m;
        if (mVar != null) {
            mVar.xt();
        }
        j(nVar);
        j();
    }

    public void xt(long j) {
        this.g = j;
    }

    private void cw() {
        n nVar = this.ae;
        if (nVar != null) {
            nVar.ae(this.cw);
            nVar.tl(this.r);
        }
    }

    private void xt(n nVar, m mVar) {
        JSONObject jSONObjectQf = nVar.qf();
        if (jSONObjectQf == null) {
            j(-1);
            xt();
            return;
        }
        boolean z = false;
        int iOptInt = jSONObjectQf.optInt("cache_correct_type", 0);
        int iOptInt2 = jSONObjectQf.optInt("is_need_cache_correct", 0);
        boolean z2 = jSONObjectQf.optInt("is_need_cache_check", 0) == 1;
        if (iOptInt == 0) {
            j(0);
            xt();
            return;
        }
        if (!TextUtils.isEmpty(nVar.kg())) {
            j(1);
            xt();
            return;
        }
        if (iOptInt2 == 0) {
            if (z2) {
                j(3);
                cw(nVar, mVar);
                return;
            } else {
                j(2);
                r(100002L);
                return;
            }
        }
        long jOptLong = jSONObjectQf.optLong("creative_check_duration", 0L);
        if (jOptLong > 0) {
            if (Math.abs((System.currentTimeMillis() / 1000) - uf.vl(nVar)) <= jOptLong) {
                z = true;
            }
        }
        if (z) {
            if (!z2) {
                j(4);
                r(100002L);
                return;
            } else {
                j(6);
                cw(nVar, mVar);
                return;
            }
        }
        if (!z2) {
            j(5);
            r(nVar, mVar);
        } else {
            j(7);
            up(nVar, mVar);
        }
    }

    public void j() {
        this.m = null;
        tl.cw().removeCallbacks(this.vl);
    }

    public void j(long j) {
        this.tl = j;
    }

    public long j(n nVar, m mVar) {
        this.m = mVar;
        this.ae = nVar;
        xt(nVar, mVar);
        return this.cw;
    }

    private void j(final int i, final n nVar, m mVar) {
        JSONObject jSONObjectQf = nVar.qf();
        long jOptLong = jSONObjectQf == null ? 0L : jSONObjectQf.optLong("correct_interface_timeout", 0L);
        if (jOptLong > 0) {
            tl.cw().postDelayed(this.vl, jOptLong);
        }
        v.j().j(j(i, nVar), new xt<up>() { // from class: com.bytedance.sdk.openadsdk.core.up.xt.j.2
            @Override // com.bytedance.sdk.openadsdk.core.up.xt.xt
            public void j(up upVar, long j, long j2) {
                try {
                    j.this.j(i, nVar, upVar, j);
                } catch (Exception e) {
                    vl.j(e);
                    e.getMessage();
                }
            }
        });
    }

    private JSONObject j(int i, n nVar) {
        JSONObject jSONObject = new JSONObject();
        JSONArray jSONArray = new JSONArray();
        try {
            jSONArray.put(j(nVar, i));
            jSONObject.put("ads", jSONArray);
            jSONObject.put("check_type", i);
        } catch (JSONException e) {
            e.getMessage();
        }
        return jSONObject;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j(int i, n nVar, up upVar, long j) throws JSONException {
        if (this.j.get()) {
            return;
        }
        this.xt.set(true);
        if (upVar == null || upVar.j()) {
            j(false, j);
            return;
        }
        if (j != 20000) {
            r(100001L);
            return;
        }
        String strJ = up.j(nVar.fs(), nVar.ej());
        JSONObject jSONObject = TextUtils.isEmpty(strJ) ? null : upVar.xt.get(strJ);
        if (jSONObject == null) {
            r(100004L);
            return;
        }
        if (jSONObject.has("is_valid")) {
            if (jSONObject.optBoolean("is_valid")) {
                if (i == 2 || i == 3) {
                    String strOptString = jSONObject.optString("ext");
                    String strOptString2 = jSONObject.optString("media_ext");
                    if (!TextUtils.isEmpty(strOptString) && !TextUtils.isEmpty(strOptString2)) {
                        nVar.tj(strOptString);
                        nVar.j(j(new JSONObject(strOptString2), nVar.lg()));
                    } else {
                        r(100006L);
                        return;
                    }
                }
                j(true, 100000L);
                return;
            }
            this.up = jSONObject.optString(MediationConstant.KEY_REASON);
            j(false, 100007L);
            return;
        }
        r(100005L);
    }

    private void xt() {
        cw();
        n nVar = this.ae;
        m mVar = this.m;
        if (mVar != null) {
            mVar.j();
        }
        j(nVar);
        j();
    }

    public static Map<String, Object> j(JSONObject jSONObject, Map<String, Object> map) {
        if (jSONObject == null) {
            return map;
        }
        if (map == null) {
            map = new HashMap<>();
        }
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            if (!TextUtils.isEmpty(next)) {
                map.put(next, jSONObject.opt(next));
            }
        }
        return map;
    }

    private JSONObject j(n nVar, int i) {
        JSONObject jSONObject = new JSONObject();
        try {
            String strFs = nVar.fs();
            String strOs = nVar.os();
            Map<String, Object> mapLg = nVar.lg();
            String string = "";
            if (mapLg != null) {
                JSONObject jSONObject2 = new JSONObject();
                Set<Map.Entry<String, Object>> setEntrySet = mapLg.entrySet();
                if (!setEntrySet.isEmpty()) {
                    for (Map.Entry<String, Object> entry : setEntrySet) {
                        jSONObject2.put(entry.getKey(), entry.getValue());
                    }
                }
                if (jSONObject2.length() > 0) {
                    string = jSONObject2.toString();
                }
            }
            j(strFs, strOs, string, nVar.ej(), i, jSONObject);
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    private void j(String str, String str2, String str3, String str4, int i, JSONObject jSONObject) throws JSONException {
        int iCurrentTimeMillis = (int) (System.currentTimeMillis() / 1000);
        String upperCase = com.bytedance.sdk.component.utils.up.xt("id=" + str + "&timestamp=" + iCurrentTimeMillis + "&ext=" + str2 + "&media_ext=" + str3 + "&req_id=" + str4).toUpperCase();
        jSONObject.put("id", str);
        jSONObject.put("timestamp", iCurrentTimeMillis);
        jSONObject.put("ext", str2);
        jSONObject.put("media_ext", str3);
        jSONObject.put("req_id", str4);
        jSONObject.put("sign", upperCase);
    }

    private void j(boolean z, long j) {
        this.r = j;
        cw();
        n nVar = this.ae;
        m mVar = this.m;
        if (mVar != null) {
            mVar.j(z, j);
        }
        j(nVar);
        j();
    }

    private void j(int i) {
        this.cw = i;
    }

    private void j(n nVar) {
        cw(System.currentTimeMillis());
        if (this.cw == 0) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            String strXt = uf.xt(this.qv);
            long j = this.g;
            long j2 = this.tl;
            jSONObject.put("cache_get_duration", j - j2 < 0 ? -1L : j - j2);
            long j3 = this.oq;
            long j4 = this.g;
            jSONObject.put("network_check_duration", j3 - j4 < 0 ? -1L : j3 - j4);
            long j5 = this.oq;
            long j6 = this.tl;
            jSONObject.put("cache_total_duration", j5 - j6 < 0 ? -1L : j5 - j6);
            jSONObject.put("correct_action_code", this.cw);
            jSONObject.put("correct_result_code", this.r);
            jSONObject.put("cache_loss_reason", this.up);
            if (nVar != null) {
                jSONObject.put("creative_check_duration", nVar.qf() != null ? nVar.qf().optLong("creative_check_duration", 0L) : -1L);
            }
            com.bytedance.sdk.openadsdk.core.jy.cw.xt(nVar, strXt, jSONObject);
        } catch (Exception unused) {
        }
    }
}
