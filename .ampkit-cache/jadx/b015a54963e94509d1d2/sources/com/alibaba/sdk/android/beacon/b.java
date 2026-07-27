package com.alibaba.sdk.android.beacon;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import com.alibaba.sdk.android.beacon.Beacon;
import com.huawei.hms.framework.common.ContainerUtils;
import com.icinfo.hxcertcore.hxJSBridge.HXBridgeUtil;
import com.ta.utdid2.device.UTDevice;
import com.taobao.accs.common.Constants;
import com.umeng.commonsdk.statistics.AnalyticsConstants;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.UnsupportedEncodingException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f3313a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f3314b;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private final Beacon f78a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List<Beacon.Config> f3315c = new ArrayList();

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private final a f79a = new a();

    private final class a {
        private a() {
        }

        /* JADX WARN: Removed duplicated region for block: B:46:0x00bb A[Catch: IOException -> 0x00be, TRY_LEAVE, TryCatch #7 {IOException -> 0x00be, blocks: (B:44:0x00b6, B:46:0x00bb), top: B:57:0x00b6 }] */
        /* JADX WARN: Removed duplicated region for block: B:57:0x00b6 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        String a(String str, byte[] bArr) throws Throwable {
            BufferedReader bufferedReader;
            OutputStream outputStream = null;
            try {
                HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
                httpURLConnection.setReadTimeout(10000);
                httpURLConnection.setConnectTimeout(10000);
                httpURLConnection.setRequestMethod("POST");
                httpURLConnection.setDoOutput(true);
                httpURLConnection.setDoInput(true);
                httpURLConnection.setUseCaches(false);
                if (com.alibaba.sdk.android.beacon.a.f3312a) {
                    httpURLConnection.setRequestProperty("Host", "beacon-api.aliyuncs.com");
                }
                OutputStream outputStream2 = httpURLConnection.getOutputStream();
                try {
                    outputStream2.write(bArr);
                    outputStream2.flush();
                    int responseCode = httpURLConnection.getResponseCode();
                    boolean zA = a(responseCode);
                    bufferedReader = new BufferedReader(new InputStreamReader(zA ? httpURLConnection.getInputStream() : httpURLConnection.getErrorStream(), "UTF-8"));
                    try {
                        StringBuilder sb = new StringBuilder();
                        while (true) {
                            String line = bufferedReader.readLine();
                            if (line == null) {
                                break;
                            }
                            sb.append(line);
                        }
                        if (!zA) {
                            b.this.a(String.valueOf(responseCode), sb.toString());
                        }
                        String string = sb.toString();
                        try {
                            outputStream2.close();
                            bufferedReader.close();
                        } catch (IOException unused) {
                        }
                        return string;
                    } catch (Exception e) {
                        e = e;
                        outputStream = outputStream2;
                        try {
                            Log.i("beacon", e.getMessage(), e);
                            b.this.a("-100", e.getMessage());
                            if (outputStream != null) {
                                try {
                                    outputStream.close();
                                } catch (IOException unused2) {
                                    return "";
                                }
                            }
                            if (bufferedReader == null) {
                                return "";
                            }
                            bufferedReader.close();
                            return "";
                        } catch (Throwable th) {
                            th = th;
                            if (outputStream != null) {
                                try {
                                    outputStream.close();
                                } catch (IOException unused3) {
                                    throw th;
                                }
                            }
                            if (bufferedReader != null) {
                                bufferedReader.close();
                            }
                            throw th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        outputStream = outputStream2;
                        if (outputStream != null) {
                        }
                        if (bufferedReader != null) {
                        }
                        throw th;
                    }
                } catch (Exception e2) {
                    e = e2;
                    bufferedReader = null;
                } catch (Throwable th3) {
                    th = th3;
                    bufferedReader = null;
                }
            } catch (Exception e3) {
                e = e3;
                bufferedReader = null;
            } catch (Throwable th4) {
                th = th4;
                bufferedReader = null;
            }
        }

        boolean a(int i) {
            return i >= 200 && i < 300;
        }
    }

    /* JADX INFO: renamed from: com.alibaba.sdk.android.beacon.b$b, reason: collision with other inner class name */
    private static final class C0039b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Map<String, String> f3317a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final String f3318c;
        final String d;
        final String e;
        final String f;
        final String g;
        final String h;
        final String i;
        final String mAppKey;
        final Map<String, String> mExtras;

        /* JADX INFO: renamed from: com.alibaba.sdk.android.beacon.b$b$a */
        static final class a {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            Map<String, String> f3319b = new HashMap();
            String j;
            String k;
            String l;
            String m;
            String n;
            String o;
            String p;

            a() {
            }

            a a(String str) {
                this.j = str;
                return this;
            }

            a a(Map<String, String> map) {
                this.f3319b.putAll(map);
                return this;
            }

            public C0039b a() {
                return new C0039b(this);
            }

            a b(String str) {
                this.k = str;
                return this;
            }

            a c(String str) {
                this.l = str;
                return this;
            }

            a d(String str) {
                this.m = str;
                return this;
            }

            a e(String str) {
                this.n = str;
                return this;
            }

            a f(String str) {
                this.o = str;
                return this;
            }

            a g(String str) {
                this.p = str;
                return this;
            }
        }

        private C0039b(a aVar) {
            this.f3317a = new TreeMap();
            this.mAppKey = aVar.j;
            this.f3318c = aVar.k;
            this.d = aVar.l;
            this.e = aVar.m;
            this.f = aVar.n;
            this.g = aVar.o;
            this.h = aVar.p;
            this.mExtras = aVar.f3319b;
            this.i = a();
        }

        private String a() {
            this.f3317a.put(Constants.KEY_APP_KEY, this.mAppKey);
            this.f3317a.put("appVer", this.d);
            this.f3317a.put(Constants.KEY_OS_TYPE, this.e);
            this.f3317a.put("osVer", this.f);
            this.f3317a.put("deviceId", this.g);
            this.f3317a.put("beaconVer", this.h);
            for (String str : this.mExtras.keySet()) {
                this.f3317a.put(str, this.mExtras.get(str));
            }
            StringBuilder sb = new StringBuilder();
            for (String str2 : this.f3317a.keySet()) {
                sb.append(str2);
                sb.append(this.f3317a.get(str2));
            }
            String strA = c.a(this.f3318c, sb.toString());
            this.f3317a.put("sign", strA);
            return strA;
        }
    }

    static {
        String str = com.alibaba.sdk.android.beacon.a.f3312a ? "100.67.64.54" : "beacon-api.aliyuncs.com";
        f3313a = str;
        f3314b = "https://" + str + "/beacon/fetch/config";
    }

    b(Beacon beacon) {
        this.f78a = beacon;
    }

    private C0039b a(Context context, String str, String str2, Map<String, String> map) {
        return new C0039b.a().a(str).b(str2).c(c.a(context)).d(AnalyticsConstants.SDK_TYPE).e(String.valueOf(Build.VERSION.SDK_INT)).f(UTDevice.getUtdid(context)).g("1.0.3").a(map).a();
    }

    private String a(C0039b c0039b) {
        Map<String, String> map = c0039b.f3317a;
        StringBuilder sb = new StringBuilder();
        for (String str : map.keySet()) {
            sb.append(encode(str));
            sb.append(ContainerUtils.KEY_VALUE_DELIMITER);
            sb.append(encode(map.get(str)));
            sb.append("&");
        }
        if (sb.length() > 0) {
            sb.deleteCharAt(sb.length() - 1);
        }
        return sb.toString();
    }

    private void a(String str) {
        b(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str, String str2) {
        this.f78a.a(new Beacon.Error(str, str2));
    }

    private void b(String str) {
        JSONArray jSONArrayOptJSONArray;
        try {
            if (TextUtils.isEmpty(str) || (jSONArrayOptJSONArray = new JSONObject(str).optJSONArray("result")) == null || jSONArrayOptJSONArray.length() <= 0) {
                return;
            }
            this.f3315c.clear();
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                JSONObject jSONObject = (JSONObject) jSONArrayOptJSONArray.get(i);
                this.f3315c.add(new Beacon.Config(jSONObject.optString("key"), jSONObject.optString("value")));
            }
        } catch (Exception unused) {
        }
    }

    private String encode(String str) {
        try {
            return URLEncoder.encode(str, "UTF-8");
        } catch (UnsupportedEncodingException e) {
            e.printStackTrace();
            return "";
        }
    }

    List<Beacon.Config> a() {
        return Collections.unmodifiableList(this.f3315c);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    void m44a(Context context, String str, String str2, Map<String, String> map) {
        C0039b c0039bA = a(context, str, str2, map);
        String str3 = f3314b + HXBridgeUtil.SPLIT_MARK + "byappkey";
        Log.i("beacon", "url=" + str3);
        String strA = this.f79a.a(str3, a(c0039bA).getBytes());
        Log.i("beacon", "[fetchByAppKey] result: " + strA);
        a(strA);
    }
}
