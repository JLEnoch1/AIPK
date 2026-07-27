package com.bytedance.sdk.openadsdk.l;

import com.huawei.hms.framework.common.ContainerUtils;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class tl {

    public static class j {
        public String j;
        public Map<String, String> xt;
    }

    public static j j(String str) {
        j jVar = new j();
        if (str == null) {
            return jVar;
        }
        String strTrim = str.trim();
        if (strTrim.equals("")) {
            return jVar;
        }
        String[] strArrSplit = strTrim.split("\\?");
        jVar.j = strArrSplit[0];
        if (strArrSplit.length == 1) {
            return jVar;
        }
        String[] strArrSplit2 = strArrSplit[1].split("&");
        jVar.xt = new HashMap();
        for (String str2 : strArrSplit2) {
            String[] strArrSplit3 = str2.split(ContainerUtils.KEY_VALUE_DELIMITER);
            if (strArrSplit3.length >= 2) {
                jVar.xt.put(strArrSplit3[0], strArrSplit3[1]);
            }
        }
        return jVar;
    }

    public static String xt(String str) {
        j jVarJ = j(str);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Map<String, String> map = jVarJ.xt;
        if (map != null) {
            if (map.containsKey("v")) {
                linkedHashMap.put("v", jVarJ.xt.get("v"));
                jVarJ.xt.remove("v");
            }
            for (Map.Entry<String, String> entry : jVarJ.xt.entrySet()) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        return j(jVarJ.j, linkedHashMap);
    }

    private static String j(String str, LinkedHashMap<String, String> linkedHashMap) {
        StringBuilder sb = new StringBuilder();
        if (str == null) {
            return sb.toString();
        }
        sb.append(str);
        boolean z = str.contains("?") || str.contains("&");
        if (linkedHashMap != null && linkedHashMap.size() > 0) {
            for (String str2 : linkedHashMap.keySet()) {
                if (!z) {
                    sb.append("?");
                    z = true;
                } else {
                    sb.append("&");
                }
                sb.append(str2);
                sb.append(ContainerUtils.KEY_VALUE_DELIMITER);
                sb.append(linkedHashMap.get(str2));
            }
        }
        return sb.toString();
    }
}
