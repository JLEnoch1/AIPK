package com.ss.android.socialbase.downloader.jy;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.bytedance.sdk.component.utils.vl;
import com.ss.android.socialbase.downloader.az.tl;
import com.ss.android.socialbase.downloader.downloader.ae;
import com.ss.android.socialbase.downloader.downloader.cw;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class j {
    private static j ae;
    private static JSONObject cw;
    private static boolean m;
    private static JSONObject r;
    private static Boolean up;
    private final JSONObject g;
    private final Boolean oq;
    private int qv;
    private final JSONObject tl;
    private static final tl<Integer, j> j = new tl<>(16, 16);
    private static final j xt = new j(null);

    static {
        j();
    }

    private j(JSONObject jSONObject) {
        Boolean bool;
        this.tl = jSONObject;
        JSONObject jSONObject2 = null;
        boolValueOf = null;
        boolValueOf = null;
        Boolean boolValueOf = null;
        if (jSONObject == null || m("bugfix")) {
            bool = null;
        } else {
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("bugfix");
            if (jSONObjectOptJSONObject != null && jSONObjectOptJSONObject.has("default") && !m("default")) {
                boolValueOf = Boolean.valueOf(jSONObjectOptJSONObject.optInt("default", 0) == 1);
            }
            Boolean bool2 = boolValueOf;
            jSONObject2 = jSONObjectOptJSONObject;
            bool = bool2;
        }
        this.g = jSONObject2;
        this.oq = bool;
    }

    @NonNull
    public static j cw() {
        return xt;
    }

    public static void j() {
        Boolean boolValueOf;
        JSONObject jSONObjectLa = cw.la();
        m = jSONObjectLa.optInt("disable_task_setting", 0) == 1;
        cw = jSONObjectLa.optJSONObject("disabled_task_keys");
        JSONObject jSONObjectOptJSONObject = jSONObjectLa.optJSONObject("bugfix");
        if (jSONObjectOptJSONObject == null || !jSONObjectOptJSONObject.has("default")) {
            boolValueOf = null;
        } else {
            boolValueOf = Boolean.valueOf(jSONObjectOptJSONObject.optInt("default", 0) == 1);
        }
        r = jSONObjectOptJSONObject;
        up = boolValueOf;
    }

    public static boolean m(String str) {
        JSONObject jSONObject = cw;
        return jSONObject != null && jSONObject.optInt(str, 0) == 1;
    }

    @NonNull
    public static JSONObject xt() {
        return cw.la();
    }

    public JSONObject r(String str) {
        JSONObject jSONObject = this.tl;
        return (jSONObject == null || !jSONObject.has(str) || m(str)) ? xt().optJSONObject(str) : this.tl.optJSONObject(str);
    }

    public JSONArray up(String str) {
        JSONObject jSONObject = this.tl;
        return (jSONObject == null || !jSONObject.has(str) || m(str)) ? xt().optJSONArray(str) : this.tl.optJSONArray(str);
    }

    public String cw(String str) {
        return j(str, "");
    }

    public boolean xt(String str, boolean z) {
        if (this.g != null && !m(str)) {
            if (this.g.has(str)) {
                return this.g.optInt(str, z ? 1 : 0) == 1;
            }
            Boolean bool = this.oq;
            if (bool != null) {
                return bool.booleanValue();
            }
        }
        JSONObject jSONObject = r;
        if (jSONObject != null) {
            if (jSONObject.has(str)) {
                return r.optInt(str, z ? 1 : 0) == 1;
            }
            Boolean bool2 = up;
            if (bool2 != null) {
                return bool2.booleanValue();
            }
        }
        return z;
    }

    private static j cw(int i) {
        com.ss.android.socialbase.downloader.ae.cw cwVarTl;
        if (m) {
            return xt;
        }
        Context contextNd = cw.nd();
        if (contextNd != null && (cwVarTl = ae.xt(contextNd).tl(i)) != null) {
            return xt(cwVarTl);
        }
        return xt;
    }

    public static void j(String str, boolean z) {
        try {
            if (r == null) {
                r = new JSONObject();
            }
            r.put(str, z ? 1 : 0);
        } catch (JSONException unused) {
        }
    }

    @NonNull
    public static j j(int i) {
        return j(i, (com.ss.android.socialbase.downloader.ae.cw) null);
    }

    public int xt(String str) {
        return j(str, 0);
    }

    @NonNull
    public static j j(com.ss.android.socialbase.downloader.ae.cw cwVar) {
        if (cwVar == null) {
            return xt;
        }
        return j(cwVar.ae(), cwVar);
    }

    public static void xt(int i) {
        j jVar = ae;
        if (jVar != null && jVar.qv == i) {
            ae = null;
        }
        tl<Integer, j> tlVar = j;
        synchronized (tlVar) {
            tlVar.remove(Integer.valueOf(i));
        }
    }

    private static j j(int i, com.ss.android.socialbase.downloader.ae.cw cwVar) {
        j jVarCw;
        j jVar = ae;
        if (jVar != null && jVar.qv == i) {
            return jVar;
        }
        tl<Integer, j> tlVar = j;
        synchronized (tlVar) {
            jVarCw = tlVar.get(Integer.valueOf(i));
        }
        if (jVarCw == null) {
            jVarCw = cwVar == null ? cw(i) : xt(cwVar);
            synchronized (tlVar) {
                tlVar.put(Integer.valueOf(i), jVarCw);
            }
        }
        jVarCw.qv = i;
        ae = jVarCw;
        return jVarCw;
    }

    private static j xt(com.ss.android.socialbase.downloader.ae.cw cwVar) {
        if (m) {
            return xt;
        }
        try {
            String strHl = cwVar.hl();
            if (!TextUtils.isEmpty(strHl)) {
                return new j(new JSONObject(strHl));
            }
        } catch (Throwable th) {
            vl.j(th);
        }
        return xt;
    }

    public boolean j(String str) {
        return xt(str, false);
    }

    public int j(String str, int i) {
        JSONObject jSONObject = this.tl;
        if (jSONObject != null && jSONObject.has(str) && !m(str)) {
            return this.tl.optInt(str, i);
        }
        return xt().optInt(str, i);
    }

    public long j(String str, long j2) {
        JSONObject jSONObject = this.tl;
        if (jSONObject != null && jSONObject.has(str) && !m(str)) {
            return this.tl.optLong(str, j2);
        }
        return xt().optLong(str, j2);
    }

    public double j(String str, double d) {
        JSONObject jSONObject = this.tl;
        if (jSONObject != null && jSONObject.has(str) && !m(str)) {
            return this.tl.optDouble(str, d);
        }
        return xt().optDouble(str, d);
    }

    public String j(String str, String str2) {
        JSONObject jSONObject = this.tl;
        if (jSONObject != null && jSONObject.has(str) && !m(str)) {
            return this.tl.optString(str, str2);
        }
        return xt().optString(str, str2);
    }

    @NonNull
    public static j j(JSONObject jSONObject) {
        if (jSONObject != null && jSONObject != xt() && !m) {
            j jVar = ae;
            if (jVar != null && jVar.tl == jSONObject) {
                return jVar;
            }
            tl<Integer, j> tlVar = j;
            synchronized (tlVar) {
                for (j jVar2 : tlVar.values()) {
                    if (jVar2.tl == jSONObject) {
                        ae = jVar2;
                        return jVar2;
                    }
                }
                j jVar3 = new j(jSONObject);
                ae = jVar3;
                return jVar3;
            }
        }
        return xt;
    }

    public static void j(int i, JSONObject jSONObject) {
        j next;
        if (jSONObject == null || jSONObject == xt() || m) {
            return;
        }
        tl<Integer, j> tlVar = j;
        synchronized (tlVar) {
            j jVar = ae;
            if (jVar != null && jVar.tl == jSONObject) {
                jVar.qv = i;
            } else {
                Iterator<j> it = tlVar.values().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    if (next.tl == jSONObject) {
                        next.qv = i;
                        break;
                    }
                }
                if (next == null) {
                    jVar = new j(jSONObject);
                    jVar.qv = i;
                } else {
                    jVar = next;
                }
                ae = jVar;
            }
            j.put(Integer.valueOf(i), jVar);
        }
    }
}
