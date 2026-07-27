package com.bytedance.embedapplog;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class wq {
    private static final String[] m = {"channel", "package", "app_version"};
    private final SharedPreferences ae;
    private final rn cw;
    private boolean j;
    private final Context xt;
    private final ArrayList<l> up = new ArrayList<>(32);
    private int tl = 0;

    @NonNull
    private JSONObject r = new JSONObject();

    public wq(Context context, rn rnVar) {
        this.xt = context;
        this.cw = rnVar;
        this.ae = rnVar.r();
        if (j.xt) {
            wo.j(context);
        }
    }

    @NonNull
    private JSONObject ws() {
        return this.r;
    }

    public String ae() {
        return ws().optString("device_id", "");
    }

    public String cw() {
        String strOptString = this.j ? ws().optString("app_version", null) : null;
        for (int i = 0; i < 3 && strOptString == null; i++) {
            m();
            strOptString = this.j ? ws().optString("app_version", null) : null;
        }
        return strOptString;
    }

    public String g() {
        return ws().optString("ssid", "");
    }

    @Nullable
    public JSONObject j() {
        if (this.j) {
            return ws();
        }
        return null;
    }

    public String jy() {
        return ws().optString("ab_sdk_version", "");
    }

    public boolean m() {
        synchronized (this.up) {
            if (this.up.size() == 0) {
                this.up.add(new p(this.xt, this.cw));
                this.up.add(new la(this.xt));
                this.up.add(new gq(this.xt, this.cw));
                this.up.add(new uf(this.xt));
                this.up.add(new c(this.xt));
                this.up.add(new gx(this.xt, this.cw));
                this.up.add(new n(this.xt));
                this.up.add(new rh(this.xt, this.cw));
                this.up.add(new ol(this.xt, this.cw));
                this.up.add(new hh());
                this.up.add(new z(this.cw));
                this.up.add(new hl(this.xt));
                this.up.add(new b(this.xt));
                this.up.add(new e(this.xt, this.cw));
                this.up.add(new s(this.xt, this.cw));
                this.up.add(new nd(this.xt, this.cw));
                this.up.add(new h(this.xt, this.cw));
            }
        }
        JSONObject jSONObjectWs = ws();
        JSONObject jSONObject = new JSONObject();
        ri.xt(jSONObject, jSONObjectWs);
        boolean z = true;
        int i = 0;
        int i2 = 0;
        for (l lVar : this.up) {
            if (!lVar.j || lVar.cw || j(lVar)) {
                try {
                    lVar.j = lVar.j(jSONObject);
                } catch (SecurityException e) {
                    if (!lVar.xt) {
                        i++;
                        uc.xt("loadHeader, " + this.tl, e);
                        if (!lVar.j && this.tl > 10) {
                            lVar.j = true;
                        }
                    }
                } catch (JSONException e2) {
                    uc.xt(e2);
                }
                if (!lVar.j && !lVar.xt) {
                    i2++;
                }
            }
            z &= lVar.j || lVar.xt;
        }
        if (z) {
            int length = m.length;
            for (int i3 = 0; i3 < length; i3++) {
                z &= !TextUtils.isEmpty(jSONObject.optString(r7[i3]));
            }
            String strOptString = jSONObject.optString("user_unique_id", null);
            if (!TextUtils.isEmpty(strOptString)) {
                try {
                    jSONObject.put("user_unique_id", strOptString);
                } catch (JSONException unused) {
                }
            }
        }
        this.r = jSONObject;
        this.j = z;
        if (uc.xt) {
            uc.j("loadHeader, " + this.j + ", " + this.tl + ", " + this.r.toString(), null);
        } else {
            uc.r("loadHeader, " + this.j + ", " + this.tl, null);
        }
        if (i > 0 && i == i2) {
            this.tl++;
            if (qv() != 0) {
                this.tl += 10;
            }
        }
        if (this.j) {
            j.qv().j(ae(), tl(), g());
        }
        return this.j;
    }

    public String oq() {
        return ws().optString("user_unique_id", "");
    }

    public int qv() {
        String strOptString = ws().optString("device_id", "");
        ws().optString("install_id", "");
        if (xt(strOptString)) {
            return this.ae.getInt("version_code", 0) == ws().optInt("version_code", -1) ? 1 : 2;
        }
        return 0;
    }

    public void r() {
        f.m().g();
    }

    public String tl() {
        return ws().optString("install_id", "");
    }

    public void up() {
        try {
            new nd(this.xt, this.cw).j(this.r);
        } catch (Exception e) {
            com.bytedance.sdk.component.utils.vl.cw("od", "e:" + e.getMessage(), e);
        }
    }

    public long vl() {
        return ws().optLong("register_time", 0L);
    }

    public int xt() {
        int iOptInt = this.j ? ws().optInt("version_code", -1) : -1;
        for (int i = 0; i < 3 && iOptInt == -1; i++) {
            m();
            iOptInt = this.j ? ws().optInt("version_code", -1) : -1;
        }
        return iOptInt;
    }

    @Nullable
    public <T> T j(String str, T t) {
        Object objOpt;
        JSONObject jSONObjectWs = ws();
        if (jSONObjectWs == null || (objOpt = jSONObjectWs.opt(str)) == null) {
            objOpt = null;
        }
        return objOpt == null ? t : (T) objOpt;
    }

    private boolean j(l lVar) {
        boolean z = !this.cw.i() && lVar.r;
        if (uc.xt) {
            uc.j("needSyncFromSub " + lVar + " " + z, null);
        }
        return z;
    }

    private synchronized void xt(JSONObject jSONObject) {
        if (jSONObject == null) {
            uc.xt("null abconfig", null);
            return;
        }
        String strOptString = ws().optString("ab_version");
        if (!TextUtils.isEmpty(strOptString)) {
            String[] strArrSplit = strOptString.split(Constants.ACCEPT_TIME_SEPARATOR_SP);
            Set<String> hashSet = new HashSet<>();
            for (String str : strArrSplit) {
                if (!TextUtils.isEmpty(str)) {
                    hashSet.add(str);
                }
            }
            Iterator<String> itKeys = jSONObject.keys();
            HashSet hashSet2 = new HashSet();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                if (next instanceof String) {
                    String str2 = next;
                    if (!TextUtils.isEmpty(str2)) {
                        try {
                            hashSet2.add(jSONObject.getJSONObject(str2).optString("vid"));
                        } catch (JSONException e) {
                            uc.xt(e);
                        }
                    }
                }
            }
            hashSet.retainAll(hashSet2);
            xt("ab_version", j(hashSet));
        }
    }

    public void j(JSONObject jSONObject) {
        this.cw.cw(jSONObject);
        xt(jSONObject);
    }

    private String j(Set<String> set) {
        StringBuilder sb = new StringBuilder();
        Iterator<String> it = set.iterator();
        while (it.hasNext()) {
            sb.append(it.next());
            if (it.hasNext()) {
                sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            }
        }
        return sb.toString();
    }

    public void j(HashMap<String, Object> map) {
        JSONObject jSONObjectOptJSONObject = null;
        if (map != null && !map.isEmpty()) {
            try {
                jSONObjectOptJSONObject = ws().optJSONObject("custom");
                if (jSONObjectOptJSONObject == null) {
                    jSONObjectOptJSONObject = new JSONObject();
                }
                for (Map.Entry<String, Object> entry : map.entrySet()) {
                    if (!TextUtils.isEmpty(entry.getKey())) {
                        jSONObjectOptJSONObject.put(entry.getKey(), entry.getValue());
                    }
                }
            } catch (JSONException e) {
                uc.xt(e);
            }
        }
        if (xt("custom", jSONObjectOptJSONObject)) {
            this.cw.xt(jSONObjectOptJSONObject);
        }
    }

    static void j(JSONObject jSONObject, String str, String str2) throws JSONException {
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        jSONObject.put(str, str2);
    }

    static boolean j(String str) {
        int length = str != null ? str.length() : 0;
        if (length < 13 || length > 128) {
            return false;
        }
        for (int i = 0; i < length; i++) {
            char cCharAt = str.charAt(i);
            if ((cCharAt < '0' || cCharAt > '9') && ((cCharAt < 'a' || cCharAt > 'f') && ((cCharAt < 'A' || cCharAt > 'F') && cCharAt != '-'))) {
                return false;
            }
        }
        return true;
    }

    private boolean xt(String str, Object obj) {
        boolean z;
        Object objOpt = ws().opt(str);
        if ((obj == null || obj.equals(objOpt)) && (obj != null || objOpt == null)) {
            z = false;
        } else {
            synchronized (this) {
                try {
                    JSONObject jSONObject = this.r;
                    JSONObject jSONObject2 = new JSONObject();
                    ri.xt(jSONObject2, jSONObject);
                    jSONObject2.put(str, obj);
                    this.r = jSONObject2;
                } catch (JSONException e) {
                    uc.xt(e);
                }
            }
            z = true;
        }
        uc.j("updateHeader, " + str + ", " + objOpt + ", " + obj, null);
        return z;
    }

    public boolean j(JSONObject jSONObject, String str, String str2, String str3) {
        boolean z;
        boolean z2;
        if (uc.xt) {
            uc.j("saveRegisterInfo, " + str + ", " + str2 + ", " + str3 + ", " + jSONObject, null);
        }
        boolean zXt = xt(str);
        boolean zXt2 = xt(str2);
        try {
            boolean zXt3 = xt(str3);
            int i = this.ae.getInt("version_code", 0);
            int iOptInt = ws().optInt("version_code", 0);
            SharedPreferences.Editor editorEdit = this.ae.edit();
            if (i != iOptInt) {
                editorEdit.putInt("version_code", iOptInt);
            }
            if (zXt) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                editorEdit.putLong("register_time", jCurrentTimeMillis);
                xt("register_time", Long.valueOf(jCurrentTimeMillis));
            } else if (!zXt) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("response", jSONObject);
                j.j("tt_fetch_did_error", jSONObject2);
            }
            String strOptString = ws().optString("device_id", "");
            if (zXt && xt("device_id", str)) {
                editorEdit.putString("device_id", str);
                z = true;
            } else {
                z = false;
            }
            String strOptString2 = ws().optString("install_id", "");
            if (zXt2 && xt("install_id", str2)) {
                editorEdit.putString("install_id", str2);
                z = true;
            }
            String strOptString3 = ws().optString("ssid", "");
            if (zXt3 && xt("ssid", str3)) {
                editorEdit.putString("ssid", str3);
                z2 = true;
            } else {
                z2 = z;
            }
            j.qv().j(z2, strOptString, str, strOptString2, str2, strOptString3, str3);
            editorEdit.apply();
        } catch (JSONException e) {
            uc.xt(e);
        }
        return zXt && zXt2;
    }

    public static boolean xt(String str) {
        boolean z;
        if (!TextUtils.isEmpty(str) && !"unknown".equalsIgnoreCase(str) && !"Null".equalsIgnoreCase(str)) {
            int i = 0;
            while (true) {
                if (i >= str.length()) {
                    z = true;
                    break;
                }
                if (str.charAt(i) != '0') {
                    z = false;
                    break;
                }
                i++;
            }
            if (!z) {
                return true;
            }
        }
        return false;
    }
}
