package com.bytedance.sdk.openadsdk.core.rn;

import android.text.TextUtils;
import anet.channel.util.HttpConstant;
import com.huawei.hms.framework.common.ContainerUtils;
import java.net.URL;
import java.net.URLDecoder;
import java.net.URLEncoder;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class c {
    private static URL cw(String str) {
        if (str != null && str.length() != 0 && str.contains(HttpConstant.SCHEME_SPLIT)) {
            try {
                return new URL("http" + str.substring(str.indexOf(HttpConstant.SCHEME_SPLIT)));
            } catch (Exception e) {
                com.bytedance.sdk.component.utils.vl.j(e);
            }
        }
        return null;
    }

    public static Map<String, String> j(String str) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        URL urlCw = cw(str);
        if (urlCw == null) {
            return linkedHashMap;
        }
        try {
            String query = urlCw.getQuery();
            if (query == null) {
                return linkedHashMap;
            }
            if (query.contains("url=")) {
                int iIndexOf = query.indexOf("url=");
                linkedHashMap.put("url", URLDecoder.decode(query.substring(iIndexOf + 4), "UTF-8"));
                query = query.substring(0, iIndexOf);
            }
            if (query.length() > 0) {
                for (String str2 : query.split("&")) {
                    int iIndexOf2 = str2.indexOf(ContainerUtils.KEY_VALUE_DELIMITER);
                    if (iIndexOf2 > 0 && iIndexOf2 < str2.length() - 1) {
                        String strSubstring = str2.substring(0, iIndexOf2);
                        int i = iIndexOf2 + 1;
                        String strSubstring2 = str2.substring(i);
                        if ("live_short_touch_params".equals(strSubstring) || "extra_pangle_scheme_params".equals(strSubstring)) {
                            linkedHashMap.put(URLDecoder.decode(str2.substring(0, iIndexOf2), "UTF-8"), URLDecoder.decode(str2.substring(i), "UTF-8"));
                        } else {
                            linkedHashMap.put(strSubstring, strSubstring2);
                        }
                    }
                }
            }
        } catch (Exception e) {
            com.bytedance.sdk.component.utils.vl.j(e);
        }
        return linkedHashMap;
    }

    public static String xt(String str) {
        return str.contains("?") ? str.substring(0, str.indexOf("?")) : str;
    }

    public static String j(String str, Map<String, String> map) {
        if (TextUtils.isEmpty(str) || map == null || map.size() <= 0) {
            return "";
        }
        StringBuilder sb = new StringBuilder(xt(str));
        sb.append("?");
        try {
            Iterator<Map.Entry<String, String>> it = map.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry<String, String> next = it.next();
                String key = next.getKey();
                String value = next.getValue();
                if (it.hasNext()) {
                    if (!"live_short_touch_params".equals(key) && !"extra_pangle_scheme_params".equals(key)) {
                        sb.append(key + ContainerUtils.KEY_VALUE_DELIMITER + value + "&");
                    } else {
                        sb.append(URLEncoder.encode(next.getKey(), "UTF-8") + ContainerUtils.KEY_VALUE_DELIMITER + URLEncoder.encode(next.getValue(), "UTF-8") + "&");
                    }
                } else if (!"live_short_touch_params".equals(key) && !"extra_pangle_scheme_params".equals(key)) {
                    sb.append(key + ContainerUtils.KEY_VALUE_DELIMITER + value);
                } else {
                    sb.append(URLEncoder.encode(next.getKey(), "UTF-8") + ContainerUtils.KEY_VALUE_DELIMITER + URLEncoder.encode(next.getValue(), "UTF-8"));
                }
            }
        } catch (Exception unused) {
        }
        return sb.toString();
    }
}
