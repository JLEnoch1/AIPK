package com.bytedance.sdk.openadsdk.core.rn;

import android.net.Uri;
import android.text.TextUtils;
import android.util.Base64;
import com.icinfo.hxcertcore.hxJSBridge.HXBridgeUtil;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class wq {
    private static String j;

    /* JADX WARN: Removed duplicated region for block: B:47:0x005f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0066 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String j(String str) {
        BufferedReader bufferedReader;
        Exception e;
        FileReader fileReader;
        File file;
        StringBuilder sb = new StringBuilder();
        FileReader fileReader2 = null;
        try {
            file = new File("data/data/com.union_test.toutiao" + HXBridgeUtil.SPLIT_MARK + str);
        } catch (Exception e2) {
            bufferedReader = null;
            e = e2;
            fileReader = null;
        } catch (Throwable th) {
            th = th;
            bufferedReader = null;
        }
        if (!file.exists()) {
            return null;
        }
        fileReader = new FileReader(file);
        try {
            bufferedReader = new BufferedReader(fileReader);
        } catch (Exception e3) {
            bufferedReader = null;
            e = e3;
        } catch (Throwable th2) {
            th = th2;
            bufferedReader = null;
        }
        while (true) {
            try {
                try {
                    String line = bufferedReader.readLine();
                    if (line == null) {
                        break;
                    }
                    sb.append(line);
                } catch (Exception e4) {
                    e = e4;
                    com.bytedance.sdk.component.utils.vl.j(e);
                    if (fileReader != null) {
                    }
                    if (bufferedReader != null) {
                    }
                    return sb.toString();
                }
            } catch (Throwable th3) {
                th = th3;
            }
            th = th3;
            fileReader2 = fileReader;
            if (fileReader2 != null) {
                try {
                    fileReader2.close();
                } catch (Throwable unused) {
                }
            }
            if (bufferedReader == null) {
                throw th;
            }
            try {
                bufferedReader.close();
                throw th;
            } catch (Throwable unused2) {
                throw th;
            }
        }
        String string = sb.toString();
        try {
            fileReader.close();
        } catch (Throwable unused3) {
        }
        try {
            bufferedReader.close();
        } catch (Throwable unused4) {
        }
        return string;
        com.bytedance.sdk.component.utils.vl.j(e);
        if (fileReader != null) {
            try {
                fileReader.close();
            } catch (Throwable unused5) {
            }
        }
        if (bufferedReader != null) {
            try {
                bufferedReader.close();
            } catch (Throwable unused6) {
            }
        }
        return sb.toString();
    }

    public static String xt(String str) {
        try {
            if (!j()) {
                return str;
            }
            String strB = com.bytedance.sdk.openadsdk.core.oq.i().b();
            return TextUtils.isEmpty(strB) ? str : Uri.parse(str).buildUpon().appendQueryParameter(xt(), strB).appendQueryParameter("aid", "5001121").toString();
        } catch (Throwable unused) {
            return str;
        }
    }

    public static String xt() {
        if (TextUtils.isEmpty(j)) {
            j = new String(Base64.decode("ZGV2aWNlX2lk", 0));
        }
        return j;
    }

    public static boolean j() {
        if (com.bytedance.sdk.component.utils.vl.cw()) {
            return com.bytedance.sdk.openadsdk.core.oq.i().z();
        }
        return false;
    }

    public static String j(String str, String str2) {
        return str.contains("https://api-access.pangolin-sdk-toutiao.com") ? str.replace("https://api-access.pangolin-sdk-toutiao.com", str2) : str;
    }

    public static void j(Map<String, String> map) {
        if (j()) {
            map.put("x-app-id", "5001121");
            String strB = com.bytedance.sdk.openadsdk.core.oq.i().b();
            if (TextUtils.isEmpty(strB)) {
                return;
            }
            map.put("x-device-id", strB);
        }
    }
}
