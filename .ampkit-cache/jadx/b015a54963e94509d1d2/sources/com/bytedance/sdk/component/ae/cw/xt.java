package com.bytedance.sdk.component.ae.cw;

import android.text.TextUtils;
import android.util.Pair;
import com.bytedance.sdk.component.utils.vl;
import com.bytedance.sdk.openadsdk.ats.AutoService;
import com.litepal_n.parser.LitePalParser;
import com.umeng.analytics.pro.bt;
import com.xiaomi.mipush.sdk.Constants;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Properties;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class xt implements com.bytedance.sdk.component.ae.j, com.bytedance.sdk.component.ae.xt {
    private final boolean cw;
    private com.bytedance.sdk.component.r.j.j j;
    private final com.bytedance.sdk.component.r.j.j xt;

    public xt(com.bytedance.sdk.component.r.j.j jVar, boolean z) {
        this.j = jVar;
        this.xt = jVar;
        this.cw = z;
    }

    private Pair<String, String> getType(String str) {
        if (str.contains(".")) {
            String[] strArrSplit = str.split("\\.");
            if (strArrSplit.length >= 2) {
                return new Pair<>(strArrSplit[0], strArrSplit[1]);
            }
        }
        return new Pair<>("s", str);
    }

    private void j(String str) {
        int i;
        com.bytedance.sdk.component.r.r rVar;
        com.bytedance.sdk.component.r.j.j jVarJ;
        if (TextUtils.isEmpty(str)) {
            i = 0;
        } else {
            try {
                i = Integer.parseInt(str);
            } catch (Throwable unused) {
                i = 0;
            }
        }
        if (i == 0) {
            this.j = null;
            return;
        }
        com.bytedance.sdk.component.r.j.j jVar = this.j;
        if ((jVar != null && jVar.j() == i) || (rVar = (com.bytedance.sdk.component.r.r) AutoService.j(com.bytedance.sdk.component.r.r.class)) == null || (jVarJ = rVar.j(i)) == null) {
            return;
        }
        this.j = jVarJ;
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0142 A[Catch: all -> 0x0152, TRY_LEAVE, TryCatch #2 {all -> 0x0152, blocks: (B:13:0x0031, B:15:0x003a, B:16:0x0041, B:17:0x004e, B:19:0x0054, B:21:0x0060, B:23:0x0066, B:25:0x006a, B:26:0x0072, B:28:0x0076, B:29:0x007c, B:67:0x00f0, B:69:0x00f6, B:70:0x010a, B:72:0x0110, B:73:0x011a, B:74:0x011e, B:75:0x012a, B:76:0x0136, B:77:0x0142, B:42:0x00a8, B:45:0x00b2, B:48:0x00bc, B:51:0x00c6, B:54:0x00d0, B:57:0x00da), top: B:109:0x0031 }] */
    @Override // com.bytedance.sdk.component.ae.j
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Map<String, Object> j(File file) {
        FileReader fileReader;
        byte b2;
        if (file == null || !file.exists()) {
            return null;
        }
        if (!file.canRead()) {
            vl.xt("PropReaderWriter", "can't read file ".concat(String.valueOf(file)));
            return null;
        }
        Properties properties = new Properties();
        try {
            fileReader = new FileReader(file);
            try {
                properties.load(fileReader);
                Object obj = properties.get(".i.tt_ect");
                if (obj != null) {
                    j(String.valueOf(obj));
                }
                Enumeration<?> enumerationPropertyNames = properties.propertyNames();
                ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap(properties.size());
                while (enumerationPropertyNames.hasMoreElements()) {
                    String str = (String) enumerationPropertyNames.nextElement();
                    String property = properties.getProperty(str);
                    if (str != null && !str.startsWith(".i.tt_ect")) {
                        if (this.cw) {
                            str = (String) this.j.xt(str);
                        }
                        com.bytedance.sdk.component.r.j.j jVar = this.j;
                        if (jVar != null) {
                            property = (String) jVar.xt(property);
                        }
                        Pair<String, String> type = getType(str);
                        String str2 = (String) type.second;
                        String str3 = (String) type.first;
                        int iHashCode = str3.hashCode();
                        if (iHashCode == 98) {
                            if (str3.equals("b")) {
                                b2 = 3;
                            }
                            if (b2 != 0) {
                            }
                        } else if (iHashCode == 102) {
                            if (str3.equals("f")) {
                                b2 = 2;
                            }
                            if (b2 != 0) {
                            }
                        } else if (iHashCode == 105) {
                            if (str3.equals(bt.aA)) {
                                b2 = 0;
                            }
                            if (b2 != 0) {
                            }
                        } else if (iHashCode == 108) {
                            if (str3.equals("l")) {
                                b2 = 1;
                            }
                            if (b2 != 0) {
                            }
                        } else if (iHashCode != 115) {
                            b2 = (iHashCode == 3680 && str3.equals("ss")) ? (byte) 4 : (byte) -1;
                            if (b2 != 0) {
                                concurrentHashMap.put(str2, Integer.valueOf(Integer.parseInt(property)));
                            } else if (b2 == 1) {
                                concurrentHashMap.put(str2, Long.valueOf(Long.parseLong(property)));
                            } else if (b2 == 2) {
                                concurrentHashMap.put(str2, Float.valueOf(Float.parseFloat(property)));
                            } else if (b2 == 3) {
                                concurrentHashMap.put(str2, Boolean.valueOf(Boolean.parseBoolean(property)));
                            } else if (b2 != 4) {
                                concurrentHashMap.put(str2, property);
                            } else {
                                JSONArray jSONArray = new JSONArray(property);
                                HashSet hashSet = new HashSet((int) (((double) jSONArray.length()) / 0.75d));
                                for (int i = 0; i < jSONArray.length(); i++) {
                                    hashSet.add(jSONArray.optString(i));
                                }
                                concurrentHashMap.put(str2, hashSet);
                            }
                        } else {
                            if (str3.equals("s")) {
                                b2 = 6;
                            }
                            if (b2 != 0) {
                            }
                        }
                    }
                }
                try {
                    fileReader.close();
                } catch (Throwable unused) {
                }
                return concurrentHashMap;
            } catch (Throwable th) {
                th = th;
                try {
                    boolean zDelete = file.delete();
                    com.bytedance.sdk.component.r.cw cwVar = (com.bytedance.sdk.component.r.cw) AutoService.j(com.bytedance.sdk.component.r.cw.class);
                    if (cwVar != null) {
                        JSONObject jSONObject = new JSONObject();
                        try {
                            jSONObject.put("file", file.getAbsolutePath());
                            jSONObject.put("delete", zDelete);
                            jSONObject.put("msg", "read failed");
                            jSONObject.put(LitePalParser.ATTR_CLASS, "PropReaderWriter");
                        } catch (JSONException unused2) {
                        }
                        cwVar.j("kv", jSONObject, th);
                    }
                    vl.xt("PropReader", "read failed， try delete = " + zDelete + Constants.ACCEPT_TIME_SEPARATOR_SP + file.getAbsolutePath(), th);
                    if (fileReader == null) {
                        return null;
                    }
                    try {
                        fileReader.close();
                        return null;
                    } catch (Throwable unused3) {
                        return null;
                    }
                } catch (Throwable th2) {
                    if (fileReader != null) {
                        try {
                            fileReader.close();
                        } catch (Throwable unused4) {
                        }
                    }
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            th = th3;
            fileReader = null;
        }
    }

    @Override // com.bytedance.sdk.component.ae.xt
    public void j(Map<String, Object> map, File file) throws Throwable {
        FileWriter fileWriter;
        Throwable th;
        String strConcat;
        if (file == null) {
            return;
        }
        if (map == null) {
            map = new HashMap<>();
        }
        file.getParentFile().mkdirs();
        try {
            file.createNewFile();
        } catch (IOException unused) {
        }
        Properties properties = new Properties();
        for (Map.Entry<String, Object> entry : map.entrySet()) {
            String key = entry.getKey();
            Object value = entry.getValue();
            if (key != null) {
                if (entry.getValue() instanceof Set) {
                    Set set = (Set) entry.getValue();
                    JSONArray jSONArray = new JSONArray();
                    Iterator it = set.iterator();
                    while (it.hasNext()) {
                        jSONArray.put((String) it.next());
                    }
                    strConcat = "ss.".concat(key);
                    value = jSONArray.toString();
                } else if (entry.getValue() instanceof Boolean) {
                    strConcat = "b.".concat(key);
                } else if (entry.getValue() instanceof Integer) {
                    strConcat = "i.".concat(key);
                } else if (entry.getValue() instanceof Long) {
                    strConcat = "l.".concat(key);
                } else if ((entry.getValue() instanceof Float) || (entry.getValue() instanceof Double)) {
                    strConcat = "f.".concat(key);
                } else {
                    strConcat = "s.".concat(key);
                }
                String strValueOf = String.valueOf(value);
                if (this.cw) {
                    strConcat = this.xt.j(strConcat);
                }
                com.bytedance.sdk.component.r.j.j jVar = this.xt;
                if (jVar != null) {
                    strValueOf = jVar.j(strValueOf);
                }
                properties.put(strConcat, strValueOf);
            }
        }
        try {
            fileWriter = new FileWriter(file);
            try {
                com.bytedance.sdk.component.r.j.j jVar2 = this.xt;
                properties.put(".i.tt_ect", jVar2 != null ? String.valueOf(jVar2.j()) : "0");
                properties.store(fileWriter, (String) null);
                fileWriter.flush();
                try {
                    fileWriter.close();
                } catch (Exception unused2) {
                }
            } catch (Throwable th2) {
                th = th2;
                if (fileWriter != null) {
                    try {
                        fileWriter.close();
                    } catch (Exception unused3) {
                    }
                }
                throw th;
            }
        } catch (Throwable th3) {
            fileWriter = null;
            th = th3;
        }
    }
}
