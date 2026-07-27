package com.baidu.idl.face.platform.ui.utils;

import android.content.Context;
import android.util.Log;
import com.baidu.idl.face.platform.FaceSDKManager;
import com.umeng.analytics.pro.bt;
import com.umeng.commonsdk.statistics.AnalyticsConstants;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLDecoder;
import org.json.JSONObject;
import xyz.adscope.common.network.Headers;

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
    */
    public static String requestPost(String str, String str2) throws Throwable {
        ?? byteArrayOutputStream;
        Object obj;
        ?? r8;
        String str3;
        Object obj2;
        ?? r82;
        Object obj3;
        ?? r83;
        ?? r7;
        OutputStream outputStream = null;
        ?? r1 = 0;
        outputStream = null;
        outputStream = null;
        outputStream = null;
        outputStream = null;
        outputStream = null;
        try {
            try {
                try {
                    str2 = (HttpURLConnection) new URL(str2).openConnection();
                } catch (Exception e) {
                    e.printStackTrace();
                }
            } catch (MalformedURLException e2) {
                e = e2;
                obj3 = null;
                r83 = 0;
                str3 = null;
            } catch (IOException e3) {
                e = e3;
                obj2 = null;
                r82 = 0;
                str3 = null;
            } catch (Exception e4) {
                e = e4;
                obj = null;
                r8 = 0;
                str3 = null;
            } catch (Throwable th) {
                th = th;
                str = 0;
                str2 = 0;
                byteArrayOutputStream = 0;
            }
            try {
                System.setProperty("sun.net.client.defaultConnectTimeout", "8000");
                System.setProperty("sun.net.client.defaultReadTimeout", "8000");
                str2.setDoOutput(true);
                str2.setDoInput(true);
                str2.setRequestMethod("POST");
                str2.setUseCaches(false);
                str2.setRequestProperty("User-Agent", "Mozilla/5.0 (compatible; MSIE 9.0; Windows NT 6.1; Trident/5.0;");
                str2.setRequestProperty(Headers.KEY_ACCEPT_LANGUAGE, "zh-CN");
                str2.setRequestProperty("Connection", "Keep-Alive");
                str2.setRequestProperty("Charset", "UTF-8");
                str2.setRequestProperty("Content-Type", "application/json");
                str2.connect();
                OutputStream outputStream2 = str2.getOutputStream();
                try {
                    outputStream2.write(str.getBytes());
                    outputStream2.flush();
                    outputStream2.close();
                    int responseCode = str2.getResponseCode();
                    Log.e(TAG, "request code " + responseCode);
                    if (200 == responseCode) {
                        str = str2.getInputStream();
                        try {
                            byte[] bArr = new byte[1024];
                            byteArrayOutputStream = new ByteArrayOutputStream();
                            while (true) {
                                try {
                                    try {
                                        int i = str.read(bArr);
                                        if (i == -1) {
                                            break;
                                        }
                                        byteArrayOutputStream.write(bArr, 0, i);
                                    } catch (Throwable th2) {
                                        th = th2;
                                        outputStream = outputStream2;
                                        if (outputStream != null) {
                                            try {
                                                outputStream.close();
                                            } catch (Exception e5) {
                                                e5.printStackTrace();
                                                throw th;
                                            }
                                        }
                                        if (byteArrayOutputStream != 0) {
                                            byteArrayOutputStream.close();
                                        }
                                        if (str != 0) {
                                            str.close();
                                        }
                                        if (str2 != 0) {
                                            str2.disconnect();
                                        }
                                        throw th;
                                    }
                                } catch (MalformedURLException e6) {
                                    e = e6;
                                    str3 = null;
                                } catch (IOException e7) {
                                    e = e7;
                                    str3 = null;
                                } catch (Exception e8) {
                                    e = e8;
                                    str3 = null;
                                }
                            }
                            str3 = new String(byteArrayOutputStream.toByteArray(), "utf-8");
                            try {
                                byteArrayOutputStream.flush();
                                Log.e(TAG, "request data " + str3);
                                r1 = byteArrayOutputStream;
                                r7 = str;
                            } catch (MalformedURLException e9) {
                                e = e9;
                                outputStream = outputStream2;
                                byteArrayOutputStream = byteArrayOutputStream;
                                str = str;
                                str2 = str2;
                                Log.e(TAG, "MalformedURLException " + e.getMessage());
                                e.printStackTrace();
                                if (outputStream != null) {
                                    outputStream.close();
                                }
                                if (byteArrayOutputStream != 0) {
                                    byteArrayOutputStream.close();
                                }
                                if (str != 0) {
                                    str.close();
                                }
                                if (str2 != 0) {
                                    str2.disconnect();
                                }
                            } catch (IOException e10) {
                                e = e10;
                                outputStream = outputStream2;
                                byteArrayOutputStream = byteArrayOutputStream;
                                str = str;
                                str2 = str2;
                                Log.e(TAG, "IOException " + e.getMessage());
                                e.printStackTrace();
                                if (outputStream != null) {
                                    outputStream.close();
                                }
                                if (byteArrayOutputStream != 0) {
                                    byteArrayOutputStream.close();
                                }
                                if (str != 0) {
                                    str.close();
                                }
                                if (str2 != 0) {
                                    str2.disconnect();
                                }
                            } catch (Exception e11) {
                                e = e11;
                                outputStream = outputStream2;
                                byteArrayOutputStream = byteArrayOutputStream;
                                str = str;
                                str2 = str2;
                                Log.e(TAG, "Exception " + e.getMessage());
                                e.printStackTrace();
                                if (outputStream != null) {
                                    outputStream.close();
                                }
                                if (byteArrayOutputStream != 0) {
                                    byteArrayOutputStream.close();
                                }
                                if (str != 0) {
                                    str.close();
                                }
                                if (str2 != 0) {
                                    str2.disconnect();
                                }
                            }
                        } catch (MalformedURLException e12) {
                            e = e12;
                            str3 = null;
                            str = str;
                            byteArrayOutputStream = str3;
                            outputStream = outputStream2;
                            byteArrayOutputStream = byteArrayOutputStream;
                            str = str;
                            str2 = str2;
                            Log.e(TAG, "MalformedURLException " + e.getMessage());
                            e.printStackTrace();
                            if (outputStream != null) {
                            }
                            if (byteArrayOutputStream != 0) {
                            }
                            if (str != 0) {
                            }
                            if (str2 != 0) {
                            }
                            return str3;
                        } catch (IOException e13) {
                            e = e13;
                            str3 = null;
                            str = str;
                            byteArrayOutputStream = str3;
                            outputStream = outputStream2;
                            byteArrayOutputStream = byteArrayOutputStream;
                            str = str;
                            str2 = str2;
                            Log.e(TAG, "IOException " + e.getMessage());
                            e.printStackTrace();
                            if (outputStream != null) {
                            }
                            if (byteArrayOutputStream != 0) {
                            }
                            if (str != 0) {
                            }
                            if (str2 != 0) {
                            }
                            return str3;
                        } catch (Exception e14) {
                            e = e14;
                            str3 = null;
                            str = str;
                            byteArrayOutputStream = str3;
                            outputStream = outputStream2;
                            byteArrayOutputStream = byteArrayOutputStream;
                            str = str;
                            str2 = str2;
                            Log.e(TAG, "Exception " + e.getMessage());
                            e.printStackTrace();
                            if (outputStream != null) {
                            }
                            if (byteArrayOutputStream != 0) {
                            }
                            if (str != 0) {
                            }
                            if (str2 != 0) {
                            }
                            return str3;
                        } catch (Throwable th3) {
                            th = th3;
                            byteArrayOutputStream = 0;
                        }
                    } else {
                        r7 = 0;
                        str3 = null;
                    }
                    outputStream2.close();
                    if (r1 != 0) {
                        r1.close();
                    }
                    if (r7 != 0) {
                        r7.close();
                    }
                    str2.disconnect();
                } catch (MalformedURLException e15) {
                    e = e15;
                    str = 0;
                    str3 = null;
                } catch (IOException e16) {
                    e = e16;
                    str = 0;
                    str3 = null;
                } catch (Exception e17) {
                    e = e17;
                    str = 0;
                    str3 = null;
                } catch (Throwable th4) {
                    th = th4;
                    str = 0;
                    byteArrayOutputStream = 0;
                }
            } catch (MalformedURLException e18) {
                e = e18;
                obj3 = null;
                str3 = null;
                r83 = str2;
                byteArrayOutputStream = str3;
                str = obj3;
                str2 = r83;
                Log.e(TAG, "MalformedURLException " + e.getMessage());
                e.printStackTrace();
                if (outputStream != null) {
                }
                if (byteArrayOutputStream != 0) {
                }
                if (str != 0) {
                }
                if (str2 != 0) {
                }
                return str3;
            } catch (IOException e19) {
                e = e19;
                obj2 = null;
                str3 = null;
                r82 = str2;
                byteArrayOutputStream = str3;
                str = obj2;
                str2 = r82;
                Log.e(TAG, "IOException " + e.getMessage());
                e.printStackTrace();
                if (outputStream != null) {
                }
                if (byteArrayOutputStream != 0) {
                }
                if (str != 0) {
                }
                if (str2 != 0) {
                }
                return str3;
            } catch (Exception e20) {
                e = e20;
                obj = null;
                str3 = null;
                r8 = str2;
                byteArrayOutputStream = str3;
                str = obj;
                str2 = r8;
                Log.e(TAG, "Exception " + e.getMessage());
                e.printStackTrace();
                if (outputStream != null) {
                }
                if (byteArrayOutputStream != 0) {
                }
                if (str != 0) {
                }
                if (str2 != 0) {
                }
                return str3;
            } catch (Throwable th5) {
                th = th5;
                str = 0;
                byteArrayOutputStream = 0;
            }
            return str3;
        } catch (Throwable th6) {
            th = th6;
        }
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
