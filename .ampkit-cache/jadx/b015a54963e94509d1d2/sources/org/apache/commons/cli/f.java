package org.apache.commons.cli;

import com.baidu.mapapi.http.HttpClient;
import com.xiaomi.mipush.sdk.Constants;

/* JADX INFO: loaded from: classes5.dex */
class f {
    static String a(String str) {
        if (str.startsWith("\"")) {
            str = str.substring(1, str.length());
        }
        return str.endsWith("\"") ? str.substring(0, str.length() - 1) : str;
    }

    static String b(String str) {
        if (str == null) {
            return null;
        }
        return str.startsWith(HttpClient.ENDFLAG) ? str.substring(2, str.length()) : str.startsWith(Constants.ACCEPT_TIME_SEPARATOR_SERVER) ? str.substring(1, str.length()) : str;
    }
}
