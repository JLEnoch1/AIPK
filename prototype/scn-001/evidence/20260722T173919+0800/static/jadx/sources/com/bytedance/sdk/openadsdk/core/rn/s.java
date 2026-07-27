package com.bytedance.sdk.openadsdk.core.rn;

import android.net.Uri;
import android.text.TextUtils;
import anet.channel.util.HttpConstant;
import com.bytedance.sdk.component.r.j.xt;
import com.xiaomi.mipush.sdk.Constants;
import java.io.File;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class s {
    private static AtomicBoolean xt = new AtomicBoolean(true);
    public static volatile Map<String, Boolean> j = new ConcurrentHashMap();

    private static final class j {
        private static final com.bytedance.sdk.component.r.j.xt j;

        static {
            com.bytedance.sdk.component.r.j.xt xtVarXt = com.bytedance.sdk.openadsdk.ats.cw.xt("tt_scheme_check_list_cache");
            j = xtVarXt;
            File fileCw = com.bytedance.sdk.openadsdk.ats.cw.cw("tt_scheme_check_list_cache");
            if (!fileCw.exists() || fileCw.length() <= 0) {
                return;
            }
            xtVarXt.j(new xt.j<Map<String, ?>>() { // from class: com.bytedance.sdk.openadsdk.core.rn.s.j.1
                @Override // com.bytedance.sdk.component.r.j.xt.j
                public void j(Map<String, ?> map) {
                    Object obj;
                    boolean zContains = j.j.contains(".i.tt_ect");
                    com.bytedance.sdk.component.utils.vl.xt("SchemeCacheUtils", "clear old cache! ");
                    if (zContains) {
                        return;
                    }
                    j.j.j();
                    com.bytedance.sdk.component.ae.j.j jVar = new com.bytedance.sdk.component.ae.j.j();
                    for (String str : map.keySet()) {
                        if (!str.contains("//") && (obj = map.get(str)) != null) {
                            String strValueOf = String.valueOf(jVar.xt(obj));
                            String str2 = (String) jVar.xt(str);
                            if (str2 != null && str2.contains("//")) {
                                try {
                                    j.j.j(s.j(Uri.parse(str2)), String.valueOf(new JSONObject(strValueOf).opt(str2)));
                                } catch (Exception unused) {
                                }
                            }
                        }
                    }
                }
            });
        }
    }

    private s() {
    }

    public static void j(String str, Boolean bool) {
        String string;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (bool == null) {
            string = "";
        } else {
            try {
                string = bool.toString();
            } catch (Throwable unused) {
                return;
            }
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("value", string);
        jSONObject.put("time", System.currentTimeMillis());
        j.j.j(str, jSONObject.toString());
        xt.set(true);
    }

    public static Map<String, Boolean> xt(long j2) {
        HashMap map = new HashMap();
        try {
            Map<String, ?> all = j.j.getAll();
            if (all != null && !all.isEmpty()) {
                for (Map.Entry<String, ?> entry : all.entrySet()) {
                    JSONObject jSONObject = new JSONObject(entry.getValue().toString());
                    long jCurrentTimeMillis = System.currentTimeMillis() - jSONObject.getLong("time");
                    String key = entry.getKey();
                    if (jCurrentTimeMillis > 259200000) {
                        j(key);
                    } else if (jCurrentTimeMillis <= j2) {
                        map.put(key, Boolean.valueOf(Boolean.parseBoolean(jSONObject.get("value").toString())));
                    }
                }
                if (j == null) {
                    j = new ConcurrentHashMap();
                } else {
                    j.clear();
                }
                j.putAll(map);
            }
        } catch (Throwable unused) {
        }
        return map;
    }

    public static Map<String, Boolean> j(long j2) {
        try {
            if (xt.get()) {
                synchronized (s.class) {
                    if (xt.get()) {
                        Map<String, Boolean> mapXt = xt(j2);
                        xt.set(false);
                        return mapXt;
                    }
                }
            }
            return new HashMap(j);
        } catch (Throwable unused) {
            return new HashMap();
        }
    }

    private static JSONObject xt(String str) {
        String strXt = j.j.xt(str, "");
        if (TextUtils.isEmpty(strXt)) {
            return null;
        }
        try {
            return new JSONObject(strXt);
        } catch (Throwable unused) {
            return null;
        }
    }

    public static Boolean j(String str, long j2) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            JSONObject jSONObjectXt = xt(str);
            if (jSONObjectXt == null) {
                return null;
            }
            if (System.currentTimeMillis() - jSONObjectXt.getLong("time") <= j2) {
                return Boolean.valueOf(Boolean.parseBoolean(jSONObjectXt.getString("value")));
            }
        } catch (Throwable unused) {
        }
        return null;
    }

    private static void j(String str) {
        j.j.j(str);
    }

    public static String j(Uri uri) {
        if (uri == null) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        sb.append(uri.getScheme());
        sb.append(HttpConstant.SCHEME_SPLIT);
        sb.append(uri.getHost());
        int port = uri.getPort();
        if (port > 0) {
            sb.append(Constants.COLON_SEPARATOR);
            sb.append(port);
        }
        String path = uri.getPath();
        if (!TextUtils.isEmpty(path)) {
            sb.append(path);
        }
        return sb.toString();
    }
}
