package com.bytedance.msdk.core.tl;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class ae extends r {
    private String ae;
    private final String g;
    private List<up> m;
    private j oq;
    private final String tl;

    private static class j {
        public String cw;
        public String j;
        public String xt;

        public j(String str, String str2, String str3) {
            this.j = str;
            this.xt = str2;
            this.cw = str3;
        }
    }

    public ae(String str, String str2, String str3, String str4, int i, String str5) {
        super(str, str2, str3, str4, i);
        this.tl = "count";
        this.g = "effective_time";
        this.ae = str5;
        if (TextUtils.isEmpty(str2)) {
            this.oq = new j("waterfall_show_freq", "waterfall_show_span", "waterfall_show_rule_id");
        } else {
            this.oq = new j("freq", "span", "rule_id");
        }
    }

    public String g() {
        try {
            JSONArray jSONArray = new JSONArray(this.ae);
            for (int i = 0; i < jSONArray.length(); i++) {
                JSONObject jSONObject = jSONArray.getJSONObject(i);
                jSONObject.put("count", 0);
                jSONObject.put("effective_time", m.j(jSONObject.getLong(this.oq.xt)));
            }
            this.ae = jSONArray.toString();
        } catch (JSONException e) {
            com.bytedance.sdk.component.utils.vl.j(e);
        }
        return this.ae;
    }

    public void j(String str, int i) {
        for (up upVar : qv()) {
            if (TextUtils.equals(upVar.cw(), str)) {
                upVar.xt(i);
                return;
            }
        }
    }

    public String oq() {
        try {
            JSONArray jSONArray = new JSONArray();
            for (up upVar : qv()) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put(this.oq.j, upVar.j());
                jSONObject.put(this.oq.xt, upVar.xt());
                jSONObject.put(this.oq.cw, upVar.cw());
                jSONObject.put("count", upVar.up());
                jSONObject.put("effective_time", upVar.r());
                jSONArray.put(jSONObject);
            }
            this.ae = jSONArray.toString();
        } catch (JSONException e) {
            com.bytedance.sdk.component.utils.vl.j(e);
        }
        return this.ae;
    }

    public synchronized List<up> qv() {
        ae aeVarOq;
        List<up> list = this.m;
        if (list != null && list.size() != 0) {
            return this.m;
        }
        this.m = new ArrayList();
        if (this.ae == null && (aeVarOq = jy.j().oq(this.j)) != null) {
            this.ae = aeVarOq.ae;
        }
        if (TextUtils.isEmpty(this.ae)) {
            return this.m;
        }
        try {
            JSONArray jSONArray = new JSONArray(this.ae);
            for (int i = 0; i < jSONArray.length(); i++) {
                JSONObject jSONObject = jSONArray.getJSONObject(i);
                up upVar = new up();
                String string = jSONObject.getString(this.oq.cw);
                if (!TextUtils.isEmpty(string)) {
                    upVar.j(jSONObject.optInt(this.oq.j));
                    upVar.j(jSONObject.optLong(this.oq.xt));
                    upVar.j(string);
                    if (jSONObject.has("count")) {
                        upVar.xt(jSONObject.optInt("count"));
                    }
                    if (jSONObject.has("effective_time")) {
                        upVar.xt(jSONObject.optLong("effective_time"));
                    }
                    this.m.add(upVar);
                }
            }
        } catch (JSONException e) {
            com.bytedance.sdk.component.utils.vl.j(e);
        }
        if (this.m.size() > 0) {
            Collections.sort(this.m, new Comparator<up>() { // from class: com.bytedance.msdk.core.tl.ae.1
                @Override // java.util.Comparator
                /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
                public int compare(up upVar2, up upVar3) {
                    long jXt = upVar2.xt() - upVar3.xt();
                    if (jXt == 0) {
                        return 0;
                    }
                    return jXt > 0 ? 1 : -1;
                }
            });
        }
        return this.m;
    }

    @Override // com.bytedance.msdk.core.tl.r
    public String toString() {
        return "BaseIntervalBean{waterfallId='" + this.j + "', showRulesVersion='" + this.cw + "', timingMode=" + this.up + "}IntervalFreqctlBean{freqctlRules=" + this.m + ", freqctlRulesJson='" + this.ae + "'}";
    }

    public void j(String str, long j2) {
        for (up upVar : qv()) {
            if (TextUtils.equals(upVar.cw(), str)) {
                upVar.xt(j2);
                return;
            }
        }
    }
}
