package com.bytedance.sdk.component.ae.cw;

import android.text.TextUtils;
import android.util.Pair;
import com.bytedance.sdk.openadsdk.ats.AutoService;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Properties;
import java.util.Set;
import org.json.JSONArray;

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
        To view partially-correct add '--show-bad-code' argument
    */
    public java.util.Map<java.lang.String, java.lang.Object> j(java.io.File r17) {
        /*
            Method dump skipped, instruction units count: 439
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.component.ae.cw.xt.j(java.io.File):java.util.Map");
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
