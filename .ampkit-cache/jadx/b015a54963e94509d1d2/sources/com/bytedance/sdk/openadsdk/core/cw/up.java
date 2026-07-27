package com.bytedance.sdk.openadsdk.core.cw;

import android.content.SharedPreferences;
import androidx.media2.session.SessionCommand;
import com.bykv.vk.component.ttvideo.ILivePlayer;
import com.bytedance.sdk.component.utils.vl;
import com.bytedance.sdk.openadsdk.core.v;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class up {
    private volatile String ae;
    public String j;
    private volatile String m;
    private volatile int cw = -1;
    private volatile long r = -1;
    private volatile float up = -1.0f;
    private volatile int tl = -1;
    private volatile int g = -1;
    private volatile int oq = -1;
    private volatile int qv = -1;
    private volatile int vl = 0;
    private volatile int jy = -1;
    private volatile int ws = -1;
    private volatile int az = -1;
    private volatile SharedPreferences xt = com.bytedance.sdk.openadsdk.api.plugin.xt.xt(v.getContext(), w(), 0);

    private static class j {
        private static up j = new up();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String w() {
        return "sp_exec_getad_config_bst";
    }

    public void av() {
        try {
            SharedPreferences.Editor editorEdit = this.xt.edit();
            editorEdit.clear();
            editorEdit.apply();
        } catch (Throwable unused) {
        }
    }

    public int az() {
        if (this.az == -1) {
            this.az = j("splash_policy", 0);
        }
        return this.az;
    }

    public int jy() {
        if (this.qv == -1) {
            this.qv = j("spl_common_conf", 0);
        }
        return this.qv;
    }

    public boolean oq() {
        return j("is_spl_cache_remove_change", false);
    }

    public int qv() {
        if (this.tl == -1) {
            this.tl = j("spl_cache_conf", 14);
        }
        return this.tl;
    }

    public int vl() {
        if (this.oq == -1) {
            this.oq = j("spl_thread_conf", 1);
        }
        return this.oq;
    }

    public int ws() {
        if (this.vl <= 0) {
            this.vl = j("splash_render_timeout_backup", 100);
        }
        return this.vl;
    }

    public static class xt {
        private Map<String, Object> j = new HashMap();

        public xt ae(int i) {
            if (up.j().vl == i) {
                return this;
            }
            up.j().vl = i;
            this.j.put("splash_render_timeout_backup", Integer.valueOf(i));
            return this;
        }

        public xt cw(int i) {
            if (up.j().tl == i) {
                return this;
            }
            up.j().tl = i;
            this.j.put("spl_cache_conf", Integer.valueOf(i));
            return this;
        }

        public xt j(long j) {
            if (up.j().r == j) {
                return this;
            }
            up.j().r = j;
            this.j.put("duration", Long.valueOf(j));
            return this;
        }

        public xt m(int i) {
            if (up.j().g == i) {
                return this;
            }
            up.j().g = i;
            this.j.put("spl_cache_expired", Integer.valueOf(i));
            return this;
        }

        public xt r(int i) {
            if (up.j().oq == i) {
                return this;
            }
            up.j().oq = i;
            this.j.put("spl_thread_conf", Integer.valueOf(i));
            return this;
        }

        public xt tl(int i) {
            if (up.j().jy == i) {
                return this;
            }
            up.j().jy = i;
            this.j.put("dl_storage_internal", Integer.valueOf(i));
            return this;
        }

        public xt up(int i) {
            if (up.j().qv == i) {
                return this;
            }
            up.j().qv = i;
            this.j.put("spl_common_conf", Integer.valueOf(i));
            return this;
        }

        public xt xt(String str) {
            if (str != null && str.equals(up.j().ae)) {
                return this;
            }
            up.j().ae = str;
            Map<String, Object> map = this.j;
            if (str == null) {
                str = "";
            }
            map.put("ab_test_param", str);
            return this;
        }

        public xt cw(String str) {
            if (str != null && str.equals(up.j().j)) {
                return this;
            }
            up.j().j = str;
            Map<String, Object> map = this.j;
            if (str == null) {
                str = "";
            }
            map.put("drop_cache_black_conf", str);
            return this;
        }

        public xt j(int i) {
            if (up.j().cw == i) {
                return this;
            }
            up.j().cw = i;
            this.j.put("max", Integer.valueOf(i));
            return this;
        }

        public xt xt(int i) {
            if (up.j().ws == i) {
                return this;
            }
            up.j().ws = i;
            this.j.put("cypher_version", Integer.valueOf(i));
            return this;
        }

        public xt j(float f) {
            if (up.j().up == f) {
                return this;
            }
            up.j().up = f;
            this.j.put("aggMultiple", Float.valueOf(f));
            return this;
        }

        public xt j(String str) {
            if (str != null && str.equals(up.j().m)) {
                return this;
            }
            up.j().m = str;
            Map<String, Object> map = this.j;
            if (str == null) {
                str = "";
            }
            map.put("ab_test_version", str);
            return this;
        }

        public xt j(boolean z) {
            this.j.put("is_spl_cache_remove_change", Boolean.valueOf(z));
            return this;
        }

        public xt j(JSONObject jSONObject) {
            int iOptInt;
            if (jSONObject == null || up.j().az == (iOptInt = jSONObject.optInt("splash_policy", 0))) {
                return this;
            }
            up.j().az = iOptInt;
            this.j.put("splash_policy", Integer.valueOf(iOptInt));
            return this;
        }

        public void j() {
            try {
                if (!cw.j().xt()) {
                    SharedPreferences.Editor editorEdit = up.j().xt.edit();
                    for (Map.Entry<String, Object> entry : this.j.entrySet()) {
                        String key = entry.getKey();
                        Object value = entry.getValue();
                        if (value instanceof Boolean) {
                            editorEdit.putBoolean(key, ((Boolean) value).booleanValue());
                        } else if (value instanceof Long) {
                            editorEdit.putLong(key, ((Long) value).longValue());
                        } else if (value instanceof Float) {
                            editorEdit.putFloat(key, ((Float) value).floatValue());
                        } else if (value instanceof Integer) {
                            editorEdit.putInt(key, ((Integer) value).intValue());
                        } else if (value instanceof String) {
                            editorEdit.putString(key, (String) value);
                        }
                    }
                    editorEdit.commit();
                    return;
                }
                String strW = up.w();
                for (Map.Entry<String, Object> entry2 : this.j.entrySet()) {
                    String key2 = entry2.getKey();
                    Object value2 = entry2.getValue();
                    if (value2 instanceof Boolean) {
                        com.bytedance.sdk.component.ae.cw.j.xt.j(strW, key2, (Boolean) value2);
                    } else if (value2 instanceof Long) {
                        com.bytedance.sdk.component.ae.cw.j.xt.j(strW, key2, (Long) value2);
                    } else if (value2 instanceof Float) {
                        com.bytedance.sdk.component.ae.cw.j.xt.j(strW, key2, (Float) value2);
                    } else if (value2 instanceof Integer) {
                        com.bytedance.sdk.component.ae.cw.j.xt.j(strW, key2, (Integer) value2);
                    } else if (value2 instanceof String) {
                        com.bytedance.sdk.component.ae.cw.j.xt.j(strW, key2, (String) value2);
                    }
                }
            } catch (Exception e) {
                vl.j(e);
            }
        }
    }

    public void ae() {
        this.ae = "";
        this.m = "";
        j("ab_test_version", "");
        j("ab_test_param", "");
    }

    public int cw() {
        if (this.cw == -1) {
            this.cw = j("max", 50);
        }
        return this.cw;
    }

    public int g() {
        if (this.ws == -1) {
            this.ws = j("cypher_version", SessionCommand.COMMAND_CODE_SESSION_REWIND);
        }
        return this.ws;
    }

    public String m() {
        if (this.ae == null) {
            this.ae = xt("ab_test_param", "");
        }
        return this.ae;
    }

    public float r() {
        if (this.up == -1.0f) {
            this.up = j("aggMultiple", -1.0f);
        }
        return this.up;
    }

    public boolean tl() {
        if (this.jy == -1) {
            this.jy = j("dl_storage_internal", 1);
        }
        return this.jy == 1;
    }

    public String up() {
        if (this.m == null) {
            this.m = xt("ab_test_version", "");
        }
        return this.m;
    }

    public long xt() {
        if (this.r == -1) {
            this.r = j("duration", ILivePlayer.RETRY_TIME_INTERVAL_DEFAULT);
        }
        return this.r;
    }

    public static up j() {
        return j.j;
    }

    public boolean j(String str, boolean z) {
        try {
            if (cw.j().xt()) {
                return com.bytedance.sdk.component.ae.cw.j.xt.j(w(), str, z);
            }
            return this.xt.getBoolean(str, z);
        } catch (Throwable unused) {
            return z;
        }
    }

    public String xt(String str, String str2) {
        try {
            if (cw.j().xt()) {
                return com.bytedance.sdk.component.ae.cw.j.xt.xt(w(), str, str2);
            }
            return this.xt.getString(str, str2);
        } catch (Throwable unused) {
            return str2;
        }
    }

    public long j(String str, long j2) {
        try {
            if (cw.j().xt()) {
                return com.bytedance.sdk.component.ae.cw.j.xt.j(w(), str, j2);
            }
            return this.xt.getLong(str, j2);
        } catch (Throwable unused) {
            return j2;
        }
    }

    public float j(String str, float f) {
        try {
            if (cw.j().xt()) {
                return com.bytedance.sdk.component.ae.cw.j.xt.j(w(), str, f);
            }
            return this.xt.getFloat(str, f);
        } catch (Throwable unused) {
            return f;
        }
    }

    public int j(String str, int i) {
        try {
            if (cw.j().xt()) {
                return com.bytedance.sdk.component.ae.cw.j.xt.j(w(), str, i);
            }
            return this.xt.getInt(str, i);
        } catch (Throwable unused) {
            return i;
        }
    }

    public void j(String str, String str2) {
        try {
            if (cw.j().xt()) {
                com.bytedance.sdk.component.ae.cw.j.xt.j(w(), str, str2);
                return;
            }
            SharedPreferences.Editor editorEdit = this.xt.edit();
            editorEdit.putString(str, str2);
            editorEdit.apply();
        } catch (Throwable unused) {
        }
    }
}
