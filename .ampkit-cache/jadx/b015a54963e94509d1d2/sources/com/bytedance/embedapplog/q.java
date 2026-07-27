package com.bytedance.embedapplog;

import android.net.Uri;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Pair;
import java.io.BufferedReader;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.zip.GZIPInputStream;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class q {
    public static JSONObject j;
    private static final String[] r = {"GET", "POST"};
    private static final String[] up = {"aid", "app_version", "tt_data"};
    static final String[] xt = {"aid", "version_code", "ab_client", "ab_version", "ab_feature", "ab_group", "iid", "device_platform"};
    public static final String[] cw = {"tt_data", "device_platform"};

    public static JSONObject cw(String str, JSONObject jSONObject) {
        JSONObject jSONObject2;
        String strJ = j(1, str, null, pz.j(jSONObject.toString()));
        if (strJ != null) {
            try {
                jSONObject2 = new JSONObject(strJ);
            } catch (JSONException e) {
                com.bytedance.sdk.component.utils.vl.j(e);
                jSONObject2 = null;
            }
        } else {
            jSONObject2 = null;
        }
        if (jSONObject2 != null && com.taobao.agoo.a.a.b.JSON_SUCCESS.equals(jSONObject2.optString("message", ""))) {
            return jSONObject2.optJSONObject("data");
        }
        return null;
    }

    private static String j(String str) {
        if (TextUtils.isEmpty(str) || !j.ae()) {
            return str;
        }
        Uri uri = Uri.parse(str);
        String query = uri.getQuery();
        ArrayList<Pair> arrayList = new ArrayList();
        for (String str2 : up) {
            String queryParameter = uri.getQueryParameter(str2);
            if (!TextUtils.isEmpty(queryParameter)) {
                arrayList.add(new Pair(str2, queryParameter));
            }
        }
        Uri.Builder builderBuildUpon = uri.buildUpon();
        builderBuildUpon.clearQuery();
        for (Pair pair : arrayList) {
            builderBuildUpon.appendQueryParameter((String) pair.first, (String) pair.second);
        }
        builderBuildUpon.appendQueryParameter("tt_info", new String(Base64.encode(pz.j(query), 8)));
        return builderBuildUpon.build().toString();
    }

    public static boolean j(int i) {
        return i >= 500 && i < 600;
    }

    public static JSONObject xt(String str, JSONObject jSONObject) {
        JSONObject jSONObject2;
        HashMap map = new HashMap(2);
        if (j.ae()) {
            map.put("Content-Type", "application/octet-stream;tt-data=a");
        } else {
            map.put("Content-Type", "application/json; charset=utf-8");
        }
        String strJ = j(1, str, map, pz.j(jSONObject.toString()));
        if (strJ != null) {
            try {
                jSONObject2 = new JSONObject(strJ);
            } catch (JSONException e) {
                com.bytedance.sdk.component.utils.vl.j(e);
                jSONObject2 = null;
            }
        } else {
            jSONObject2 = null;
        }
        if (jSONObject2 != null && "ss_app_log".equals(jSONObject2.optString("magic_tag", ""))) {
            return jSONObject2.optJSONObject("config");
        }
        return null;
    }

    public static String j(String str, String[] strArr) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        Uri uri = Uri.parse(str);
        HashMap map = new HashMap(strArr.length);
        for (String str2 : strArr) {
            String queryParameter = uri.getQueryParameter(str2);
            if (!TextUtils.isEmpty(queryParameter)) {
                map.put(str2, queryParameter);
            }
        }
        Uri.Builder builderBuildUpon = uri.buildUpon();
        builderBuildUpon.clearQuery();
        for (String str3 : map.keySet()) {
            builderBuildUpon.appendQueryParameter(str3, (String) map.get(str3));
        }
        return builderBuildUpon.build().toString();
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x01a5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:112:0x01c1 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:118:0x019e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:126:0x01c8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String j(int i, String str, HashMap<String, String> map, byte[] bArr) {
        DataOutputStream dataOutputStream;
        BufferedReader bufferedReader;
        String str2;
        String string;
        HttpURLConnection httpURLConnection;
        DataOutputStream dataOutputStream2;
        int responseCode;
        BufferedReader bufferedReader2;
        BufferedReader bufferedReader3;
        StringBuilder sb;
        if (uc.xt) {
            uc.j("http: ".concat(String.valueOf(str)), null);
            if (map != null) {
                for (Map.Entry<String, String> entry : map.entrySet()) {
                    if (!TextUtils.isEmpty(entry.getKey()) && !TextUtils.isEmpty(entry.getValue())) {
                        uc.j("http headers key:" + entry.getKey() + " value:" + entry.getValue(), null);
                    }
                }
            }
            if (bArr != null) {
                uc.j("http data length:" + bArr.length, null);
            }
        }
        try {
            httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
            if (i == 0) {
                httpURLConnection.setDoOutput(false);
            } else if (i == 1) {
                httpURLConnection.setDoOutput(true);
            } else {
                uc.xt((Throwable) null);
            }
            httpURLConnection.setRequestMethod(r[i]);
            if (map != null && !map.isEmpty()) {
                for (Map.Entry<String, String> entry2 : map.entrySet()) {
                    if (!TextUtils.isEmpty(entry2.getKey()) && !TextUtils.isEmpty(entry2.getValue())) {
                        httpURLConnection.addRequestProperty(entry2.getKey(), entry2.getValue());
                    } else {
                        uc.xt((Throwable) null);
                    }
                }
            }
            httpURLConnection.setRequestProperty("Accept-Encoding", "gzip");
            if (bArr == null || bArr.length <= 0) {
                dataOutputStream2 = null;
            } else {
                dataOutputStream2 = new DataOutputStream(httpURLConnection.getOutputStream());
                try {
                    dataOutputStream2.write(bArr);
                    dataOutputStream2.flush();
                    dataOutputStream2.close();
                } catch (Throwable th) {
                    bufferedReader = null;
                    str2 = null;
                    dataOutputStream = dataOutputStream2;
                    th = th;
                }
            }
            responseCode = httpURLConnection.getResponseCode();
        } catch (Throwable th2) {
            th = th2;
            dataOutputStream = null;
            bufferedReader = null;
            str2 = null;
        }
        if (responseCode == 200) {
            if (httpURLConnection.getContentLength() < 10240) {
                InputStream inputStream = httpURLConnection.getInputStream();
                if ("gzip".equalsIgnoreCase(httpURLConnection.getContentEncoding())) {
                    bufferedReader2 = new BufferedReader(new InputStreamReader(new GZIPInputStream(inputStream)));
                } else {
                    bufferedReader2 = new BufferedReader(new InputStreamReader(inputStream));
                }
                try {
                    sb = new StringBuilder(inputStream.available());
                } catch (Throwable th3) {
                    str2 = null;
                    bufferedReader3 = bufferedReader2;
                    dataOutputStream = dataOutputStream2;
                    th = th3;
                }
                while (true) {
                    String line = bufferedReader2.readLine();
                    if (line == null) {
                        break;
                    }
                    sb.append(line);
                    sb.append("\n");
                    bufferedReader = bufferedReader3;
                    try {
                        uc.xt(th);
                        if (dataOutputStream != null) {
                            try {
                                dataOutputStream.close();
                            } catch (IOException unused) {
                            }
                        }
                        if (bufferedReader != null) {
                            try {
                                bufferedReader.close();
                            } catch (IOException unused2) {
                            }
                        }
                        string = str2;
                    } finally {
                    }
                }
                String string2 = sb.toString();
                try {
                    JSONObject jSONObject = new JSONObject(string2);
                    jSONObject.put("http_code", 200);
                    string = jSONObject.toString();
                } catch (Throwable th4) {
                    bufferedReader3 = bufferedReader2;
                    dataOutputStream = dataOutputStream2;
                    th = th4;
                    str2 = string2;
                    bufferedReader = bufferedReader3;
                    uc.xt(th);
                    if (dataOutputStream != null) {
                    }
                    if (bufferedReader != null) {
                    }
                    string = str2;
                }
            } else {
                uc.xt((Throwable) null);
                bufferedReader2 = null;
                string = null;
            }
            if (dataOutputStream2 != null) {
                try {
                    dataOutputStream2.close();
                } catch (IOException unused3) {
                }
            }
            if (bufferedReader2 != null) {
                try {
                    bufferedReader2.close();
                } catch (IOException unused4) {
                }
            }
        } else {
            String string3 = new JSONObject().put("http_code", responseCode).toString();
            try {
                com.bytedance.sdk.component.utils.vl.j(new RuntimeException("HttpCode:".concat(String.valueOf(responseCode))));
                string = string3;
                bufferedReader2 = null;
                if (dataOutputStream2 != null) {
                }
                if (bufferedReader2 != null) {
                }
            } catch (Throwable th5) {
                str2 = string3;
                dataOutputStream = dataOutputStream2;
                th = th5;
                bufferedReader = null;
                uc.xt(th);
                if (dataOutputStream != null) {
                }
                if (bufferedReader != null) {
                }
                string = str2;
            }
        }
        if (uc.xt) {
            uc.j("http response: ".concat(String.valueOf(string)), null);
        }
        return string;
    }

    public static JSONObject j(String str, JSONObject jSONObject) {
        HashMap map = new HashMap(2);
        if (j.ae()) {
            map.put("Content-Type", "application/octet-stream;tt-data=a");
        } else {
            map.put("Content-Type", "application/json; charset=utf-8");
        }
        String strJ = j(1, j(str), map, pz.j(jSONObject.toString()));
        if (strJ != null) {
            try {
                return new JSONObject(strJ);
            } catch (JSONException e) {
                com.bytedance.sdk.component.utils.vl.j(e);
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:62:0x0088 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int j(String[] strArr, byte[] bArr, rn rnVar) {
        JSONObject jSONObject;
        int iOptInt;
        HashMap map = new HashMap(2);
        if (j.ae()) {
            map.put("Content-Type", "application/octet-stream;tt-data=a");
        } else {
            map.put("Content-Type", "application/json; charset=utf-8");
        }
        String strJ = null;
        for (String str : strArr) {
            strJ = j(1, str, map, bArr);
            if (!TextUtils.isEmpty(strJ)) {
                break;
            }
        }
        try {
        } catch (JSONException e) {
            e = e;
            jSONObject = null;
        }
        if (TextUtils.isEmpty(strJ)) {
            jSONObject = null;
            iOptInt = 0;
            if (iOptInt == 200) {
            }
            return iOptInt;
        }
        jSONObject = new JSONObject(strJ);
        try {
            iOptInt = jSONObject.optInt("http_code");
            if (iOptInt == 200) {
                if ("ss_app_log".equals(jSONObject.optString("magic_tag"))) {
                    iOptInt = com.taobao.agoo.a.a.b.JSON_SUCCESS.equals(jSONObject.optString("message")) ? 200 : Integer.valueOf("101").intValue();
                } else {
                    iOptInt = Integer.valueOf("102").intValue();
                }
            }
        } catch (JSONException e2) {
            e = e2;
            uc.xt(e);
            iOptInt = 0;
        }
        if (iOptInt == 200) {
            try {
                long jOptLong = jSONObject.optLong("server_time");
                if (jOptLong > 0) {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("server_time", jOptLong);
                    jSONObject2.put("local_time", System.currentTimeMillis() / 1000);
                    j = jSONObject2;
                }
            } catch (Exception e3) {
                uc.xt(e3);
            }
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("blacklist");
            if (jSONObjectOptJSONObject != null) {
                JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("v1");
                int length = jSONArrayOptJSONArray != null ? jSONArrayOptJSONArray.length() : 0;
                HashSet hashSet = new HashSet(length);
                for (int i = 0; i < length; i++) {
                    String strOptString = jSONArrayOptJSONArray.optString(i, null);
                    if (!TextUtils.isEmpty(strOptString)) {
                        hashSet.add(strOptString);
                    }
                }
                JSONArray jSONArrayOptJSONArray2 = jSONObjectOptJSONObject.optJSONArray("v3");
                int length2 = jSONArrayOptJSONArray2 != null ? jSONArrayOptJSONArray2.length() : 0;
                HashSet hashSet2 = new HashSet(length2);
                for (int i2 = 0; i2 < length2; i2++) {
                    String strOptString2 = jSONArrayOptJSONArray2.optString(i2, null);
                    if (!TextUtils.isEmpty(strOptString2)) {
                        hashSet2.add(strOptString2);
                    }
                }
            }
        }
        return iOptInt;
        uc.xt(e);
        iOptInt = 0;
        if (iOptInt == 200) {
        }
        return iOptInt;
    }
}
