package com.baidu.idl.face.platform.ui.utils;

import android.content.Context;
import com.baidu.idl.face.platform.FaceSDKManager;
import com.umeng.analytics.pro.bt;
import com.umeng.commonsdk.statistics.AnalyticsConstants;
import java.net.URLDecoder;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class SecRequest {
    private static final String REQUEST_URL = "http://10.145.80.201:8316/api/v3/person/verify_sec?appid=9504621";
    private static final String TAG = "SecRequest";

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:104:0x01bb A[Catch: Exception -> 0x00f0, TRY_ENTER, TryCatch #0 {Exception -> 0x00f0, blocks: (B:39:0x00de, B:41:0x00e3, B:43:0x00e8, B:44:0x00eb, B:78:0x014c, B:80:0x0151, B:82:0x0156, B:84:0x015b, B:91:0x0184, B:93:0x0189, B:95:0x018e, B:97:0x0193, B:104:0x01bb, B:106:0x01c0, B:108:0x01c5, B:110:0x01ca), top: B:126:0x0003 }] */
    /* JADX WARN: Removed duplicated region for block: B:106:0x01c0 A[Catch: Exception -> 0x00f0, TryCatch #0 {Exception -> 0x00f0, blocks: (B:39:0x00de, B:41:0x00e3, B:43:0x00e8, B:44:0x00eb, B:78:0x014c, B:80:0x0151, B:82:0x0156, B:84:0x015b, B:91:0x0184, B:93:0x0189, B:95:0x018e, B:97:0x0193, B:104:0x01bb, B:106:0x01c0, B:108:0x01c5, B:110:0x01ca), top: B:126:0x0003 }] */
    /* JADX WARN: Removed duplicated region for block: B:108:0x01c5 A[Catch: Exception -> 0x00f0, TryCatch #0 {Exception -> 0x00f0, blocks: (B:39:0x00de, B:41:0x00e3, B:43:0x00e8, B:44:0x00eb, B:78:0x014c, B:80:0x0151, B:82:0x0156, B:84:0x015b, B:91:0x0184, B:93:0x0189, B:95:0x018e, B:97:0x0193, B:104:0x01bb, B:106:0x01c0, B:108:0x01c5, B:110:0x01ca), top: B:126:0x0003 }] */
    /* JADX WARN: Removed duplicated region for block: B:110:0x01ca A[Catch: Exception -> 0x00f0, TRY_LEAVE, TryCatch #0 {Exception -> 0x00f0, blocks: (B:39:0x00de, B:41:0x00e3, B:43:0x00e8, B:44:0x00eb, B:78:0x014c, B:80:0x0151, B:82:0x0156, B:84:0x015b, B:91:0x0184, B:93:0x0189, B:95:0x018e, B:97:0x0193, B:104:0x01bb, B:106:0x01c0, B:108:0x01c5, B:110:0x01ca), top: B:126:0x0003 }] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x014c A[Catch: Exception -> 0x00f0, TRY_ENTER, TryCatch #0 {Exception -> 0x00f0, blocks: (B:39:0x00de, B:41:0x00e3, B:43:0x00e8, B:44:0x00eb, B:78:0x014c, B:80:0x0151, B:82:0x0156, B:84:0x015b, B:91:0x0184, B:93:0x0189, B:95:0x018e, B:97:0x0193, B:104:0x01bb, B:106:0x01c0, B:108:0x01c5, B:110:0x01ca), top: B:126:0x0003 }] */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0151 A[Catch: Exception -> 0x00f0, TryCatch #0 {Exception -> 0x00f0, blocks: (B:39:0x00de, B:41:0x00e3, B:43:0x00e8, B:44:0x00eb, B:78:0x014c, B:80:0x0151, B:82:0x0156, B:84:0x015b, B:91:0x0184, B:93:0x0189, B:95:0x018e, B:97:0x0193, B:104:0x01bb, B:106:0x01c0, B:108:0x01c5, B:110:0x01ca), top: B:126:0x0003 }] */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0156 A[Catch: Exception -> 0x00f0, TryCatch #0 {Exception -> 0x00f0, blocks: (B:39:0x00de, B:41:0x00e3, B:43:0x00e8, B:44:0x00eb, B:78:0x014c, B:80:0x0151, B:82:0x0156, B:84:0x015b, B:91:0x0184, B:93:0x0189, B:95:0x018e, B:97:0x0193, B:104:0x01bb, B:106:0x01c0, B:108:0x01c5, B:110:0x01ca), top: B:126:0x0003 }] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x015b A[Catch: Exception -> 0x00f0, TRY_LEAVE, TryCatch #0 {Exception -> 0x00f0, blocks: (B:39:0x00de, B:41:0x00e3, B:43:0x00e8, B:44:0x00eb, B:78:0x014c, B:80:0x0151, B:82:0x0156, B:84:0x015b, B:91:0x0184, B:93:0x0189, B:95:0x018e, B:97:0x0193, B:104:0x01bb, B:106:0x01c0, B:108:0x01c5, B:110:0x01ca), top: B:126:0x0003 }] */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0184 A[Catch: Exception -> 0x00f0, TRY_ENTER, TryCatch #0 {Exception -> 0x00f0, blocks: (B:39:0x00de, B:41:0x00e3, B:43:0x00e8, B:44:0x00eb, B:78:0x014c, B:80:0x0151, B:82:0x0156, B:84:0x015b, B:91:0x0184, B:93:0x0189, B:95:0x018e, B:97:0x0193, B:104:0x01bb, B:106:0x01c0, B:108:0x01c5, B:110:0x01ca), top: B:126:0x0003 }] */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0189 A[Catch: Exception -> 0x00f0, TryCatch #0 {Exception -> 0x00f0, blocks: (B:39:0x00de, B:41:0x00e3, B:43:0x00e8, B:44:0x00eb, B:78:0x014c, B:80:0x0151, B:82:0x0156, B:84:0x015b, B:91:0x0184, B:93:0x0189, B:95:0x018e, B:97:0x0193, B:104:0x01bb, B:106:0x01c0, B:108:0x01c5, B:110:0x01ca), top: B:126:0x0003 }] */
    /* JADX WARN: Removed duplicated region for block: B:95:0x018e A[Catch: Exception -> 0x00f0, TryCatch #0 {Exception -> 0x00f0, blocks: (B:39:0x00de, B:41:0x00e3, B:43:0x00e8, B:44:0x00eb, B:78:0x014c, B:80:0x0151, B:82:0x0156, B:84:0x015b, B:91:0x0184, B:93:0x0189, B:95:0x018e, B:97:0x0193, B:104:0x01bb, B:106:0x01c0, B:108:0x01c5, B:110:0x01ca), top: B:126:0x0003 }] */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0193 A[Catch: Exception -> 0x00f0, TRY_LEAVE, TryCatch #0 {Exception -> 0x00f0, blocks: (B:39:0x00de, B:41:0x00e3, B:43:0x00e8, B:44:0x00eb, B:78:0x014c, B:80:0x0151, B:82:0x0156, B:84:0x015b, B:91:0x0184, B:93:0x0189, B:95:0x018e, B:97:0x0193, B:104:0x01bb, B:106:0x01c0, B:108:0x01c5, B:110:0x01ca), top: B:126:0x0003 }] */
    /* JADX WARN: Type inference failed for: r1v11, types: [java.io.ByteArrayOutputStream] */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v20 */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.io.ByteArrayOutputStream] */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v14 */
    /* JADX WARN: Type inference failed for: r4v15 */
    /* JADX WARN: Type inference failed for: r4v16 */
    /* JADX WARN: Type inference failed for: r4v17 */
    /* JADX WARN: Type inference failed for: r4v18 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v21 */
    /* JADX WARN: Type inference failed for: r4v22, types: [java.io.ByteArrayOutputStream, java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r4v23 */
    /* JADX WARN: Type inference failed for: r4v24 */
    /* JADX WARN: Type inference failed for: r4v25 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6, types: [java.io.ByteArrayOutputStream] */
    /* JADX WARN: Type inference failed for: r4v7, types: [java.io.ByteArrayOutputStream] */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9, types: [java.io.ByteArrayOutputStream] */
    /* JADX WARN: Type inference failed for: r7v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v12, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r7v13, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r7v14 */
    /* JADX WARN: Type inference failed for: r7v15, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r7v16 */
    /* JADX WARN: Type inference failed for: r7v2, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r7v20 */
    /* JADX WARN: Type inference failed for: r7v21 */
    /* JADX WARN: Type inference failed for: r7v22 */
    /* JADX WARN: Type inference failed for: r7v23 */
    /* JADX WARN: Type inference failed for: r7v24 */
    /* JADX WARN: Type inference failed for: r7v25 */
    /* JADX WARN: Type inference failed for: r7v26 */
    /* JADX WARN: Type inference failed for: r7v27 */
    /* JADX WARN: Type inference failed for: r7v28 */
    /* JADX WARN: Type inference failed for: r7v29 */
    /* JADX WARN: Type inference failed for: r7v30 */
    /* JADX WARN: Type inference failed for: r7v33 */
    /* JADX WARN: Type inference failed for: r7v34, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r7v35, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r7v36 */
    /* JADX WARN: Type inference failed for: r7v37 */
    /* JADX WARN: Type inference failed for: r7v38 */
    /* JADX WARN: Type inference failed for: r7v39 */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v40 */
    /* JADX WARN: Type inference failed for: r7v41 */
    /* JADX WARN: Type inference failed for: r7v42 */
    /* JADX WARN: Type inference failed for: r7v43 */
    /* JADX WARN: Type inference failed for: r7v44 */
    /* JADX WARN: Type inference failed for: r7v45 */
    /* JADX WARN: Type inference failed for: r8v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v10, types: [java.net.HttpURLConnection] */
    /* JADX WARN: Type inference failed for: r8v11, types: [java.net.HttpURLConnection] */
    /* JADX WARN: Type inference failed for: r8v12 */
    /* JADX WARN: Type inference failed for: r8v13, types: [java.net.HttpURLConnection] */
    /* JADX WARN: Type inference failed for: r8v15, types: [java.net.HttpURLConnection, java.net.URLConnection] */
    /* JADX WARN: Type inference failed for: r8v16 */
    /* JADX WARN: Type inference failed for: r8v17 */
    /* JADX WARN: Type inference failed for: r8v18 */
    /* JADX WARN: Type inference failed for: r8v19 */
    /* JADX WARN: Type inference failed for: r8v2, types: [java.net.HttpURLConnection] */
    /* JADX WARN: Type inference failed for: r8v20 */
    /* JADX WARN: Type inference failed for: r8v21 */
    /* JADX WARN: Type inference failed for: r8v22 */
    /* JADX WARN: Type inference failed for: r8v23 */
    /* JADX WARN: Type inference failed for: r8v24 */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Type inference failed for: r8v7 */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String requestPost(java.lang.String r7, java.lang.String r8) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 491
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.baidu.idl.face.platform.ui.utils.SecRequest.requestPost(java.lang.String, java.lang.String):java.lang.String");
    }

    public static void sendMessage(final Context context, final String str, final int i) {
        new Thread(new Runnable() { // from class: com.baidu.idl.face.platform.ui.utils.SecRequest.1
            @Override // java.lang.Runnable
            public void run() throws Throwable {
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("image_type", "BASE64");
                    jSONObject.put("image", str);
                    jSONObject.put("id_card_number", "101111111111111111");
                    jSONObject.put("name", URLDecoder.decode("张三", "UTF-8"));
                    jSONObject.put("quality_control", "NONE");
                    jSONObject.put("liveness_control", "NONE");
                    jSONObject.put("risk_identify", false);
                    jSONObject.put(bt.af, FaceSDKManager.getInstance().getZid(context, 5001));
                    jSONObject.put("ip", "172.30.154.173");
                    jSONObject.put("phone", "13000000000");
                    int i2 = i;
                    if (i2 == 0) {
                        jSONObject.put("image_sec", false);
                    } else if (i2 == 1) {
                        jSONObject.put("image_sec", true);
                    }
                    jSONObject.put("app", AnalyticsConstants.SDK_TYPE);
                    jSONObject.put("ev", "smrz");
                    SecRequest.requestPost(jSONObject.toString(), SecRequest.REQUEST_URL);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }).start();
    }
}
