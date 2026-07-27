package com.bytedance.sdk.openadsdk.core.la;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkInfo;
import android.net.NetworkRequest;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import com.bytedance.sdk.component.utils.vl;
import com.taobao.agoo.a.a.b;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.URL;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import javax.net.ssl.HttpsURLConnection;
import org.json.JSONException;
import org.json.JSONObject;
import xyz.adscope.common.network.Headers;
import xyz.adscope.common.v2.persistent.db.IBaseDBOperator;

/* JADX INFO: loaded from: classes3.dex */
public class tl {
    private final Context j;
    private final com.bytedance.sdk.openadsdk.core.la.xt xt;
    private boolean cw = false;
    private int r = 0;

    public static final class j {
        public static String j(int i) {
            switch (i) {
                case 200:
                    return "200_但取号失败";
                case 102101:
                    return "无网络状态";
                case 102102:
                    return "网络异常";
                case 102103:
                    return "预取号只开WiFi";
                case 102203:
                    return "输入参数错误";
                case 102204:
                    return "崩溃错误";
                case 102508:
                    return "数据网络切换失败";
                case 200010:
                    return "imsi获取失败或者没有sim卡，预取号失败";
                case 200050:
                    return "EOF异常";
                default:
                    return "wifi取号失败....";
            }
        }
    }

    private static class xt {
        private static volatile xt up;
        private final Runnable ae = new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.la.tl.xt.2
            @Override // java.lang.Runnable
            public void run() {
                xt.this.j();
            }
        };
        private ConnectivityManager.NetworkCallback cw;
        private ConnectivityManager j;
        private Handler m;
        private boolean r;
        private Network xt;

        private xt(Context context) {
            try {
                this.j = (ConnectivityManager) context.getSystemService("connectivity");
                this.m = new Handler(Looper.getMainLooper());
            } catch (Exception e) {
                vl.j(e);
            }
        }

        public static xt j(Context context) {
            if (up == null) {
                synchronized (xt.class) {
                    if (up == null) {
                        up = new xt(context);
                    }
                }
            }
            return up;
        }

        @TargetApi(21)
        public void j(final ConnectivityManager.NetworkCallback networkCallback) {
            NetworkInfo networkInfo;
            this.m.removeCallbacks(this.ae);
            ConnectivityManager connectivityManager = this.j;
            if (connectivityManager == null) {
                vl.j("transmit_business", "forceNet mConnectivityManager is null");
                return;
            }
            Network network = this.xt;
            if (network != null && !this.r && (networkInfo = connectivityManager.getNetworkInfo(network)) != null && networkInfo.isAvailable()) {
                vl.j("transmit_business", "forceNet reuse network");
                networkCallback.onAvailable(this.xt);
                return;
            }
            ConnectivityManager.NetworkCallback networkCallback2 = this.cw;
            if (networkCallback2 != null) {
                try {
                    this.j.unregisterNetworkCallback(networkCallback2);
                } catch (Exception e) {
                    vl.j(e);
                    this.cw = null;
                }
                vl.j("transmit_business", "forceNet clear");
            }
            NetworkRequest networkRequestBuild = new NetworkRequest.Builder().addCapability(12).addTransportType(0).build();
            ConnectivityManager.NetworkCallback networkCallback3 = new ConnectivityManager.NetworkCallback() { // from class: com.bytedance.sdk.openadsdk.core.la.tl.xt.1
                @Override // android.net.ConnectivityManager.NetworkCallback
                public void onAvailable(Network network2) {
                    try {
                        if (xt.this.j.getNetworkCapabilities(network2).hasTransport(0)) {
                            xt.this.xt = network2;
                            networkCallback.onAvailable(network2);
                            xt.this.r = false;
                        } else {
                            vl.j("transmit_business", "forceNet check fail...");
                            xt.this.xt = null;
                            networkCallback.onAvailable(null);
                            xt.this.r = true;
                        }
                    } catch (Exception e2) {
                        vl.j(e2);
                        networkCallback.onAvailable(null);
                    }
                }

                @Override // android.net.ConnectivityManager.NetworkCallback
                public void onLost(Network network2) {
                    xt.this.r = true;
                }

                @Override // android.net.ConnectivityManager.NetworkCallback
                public void onUnavailable() {
                    super.onUnavailable();
                    if (Build.VERSION.SDK_INT >= 26) {
                        networkCallback.onUnavailable();
                    }
                }
            };
            this.cw = networkCallback3;
            if (Build.VERSION.SDK_INT >= 26) {
                this.j.requestNetwork(networkRequestBuild, networkCallback3, 5000);
            } else {
                this.j.requestNetwork(networkRequestBuild, networkCallback3);
            }
        }

        public void j(long j) {
            this.m.postDelayed(this.ae, j);
        }

        public void j() {
            if (this.j == null) {
                return;
            }
            try {
                if (this.cw == null) {
                    return;
                }
                vl.j("transmit_business", "unregisterNetwork");
                this.j.unregisterNetworkCallback(this.cw);
                this.cw = null;
                this.xt = null;
            } catch (Exception e) {
                vl.j(e);
            }
        }
    }

    public tl(Context context, com.bytedance.sdk.openadsdk.core.la.xt xtVar) {
        this.j = context;
        this.xt = xtVar;
    }

    public void j(String str, r rVar) {
        if (rVar == null) {
            return;
        }
        boolean zJ = m.j(this.j);
        this.r = m.j(this.j, zJ);
        try {
            JSONObject jSONObject = new JSONObject(str);
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("headers");
            JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("params");
            Map<String, List<String>> mapJ = j(jSONObjectOptJSONObject);
            String upperCase = jSONObject.optString("method").toUpperCase();
            String strOptString = jSONObject.optString("url");
            this.xt.j("method", upperCase);
            this.xt.j("url", strOptString);
            try {
                if (j(zJ, this.xt, rVar)) {
                    if (this.cw) {
                        j(mapJ, jSONObjectOptJSONObject2, rVar);
                    } else {
                        j(null, mapJ, jSONObjectOptJSONObject2, rVar);
                    }
                }
            } catch (Throwable th) {
                vl.j(th);
                rVar.j(false, this.r, 102204, j.j(102204), null, null);
            }
        } catch (JSONException e) {
            vl.j(e);
            rVar.j(false, this.r, 102203, j.j(102203), null, null);
        }
    }

    private Map<String, List<String>> j(JSONObject jSONObject) {
        HashMap map = new HashMap();
        try {
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                String strOptString = jSONObject.optString(next);
                List list = (List) map.get(next);
                if (list == null) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(strOptString);
                    map.put(next, arrayList);
                } else {
                    list.add(strOptString);
                }
            }
        } catch (Exception e) {
            vl.j(e);
        }
        return map;
    }

    private boolean j(boolean z, com.bytedance.sdk.openadsdk.core.la.xt xtVar, r rVar) {
        xtVar.j("networktype", this.r);
        vl.j("transmit_business", "preCheck networkType:" + this.r);
        String packageName = this.j.getPackageName();
        String strJ = cw.j(up.j(this.j, packageName));
        xtVar.j("apppackage", packageName);
        xtVar.j("appsign", strJ);
        int i = this.r;
        if (i == 3) {
            this.cw = true;
        }
        if (!z) {
            rVar.j(false, i, 200010, j.j(200010), null, null);
            return false;
        }
        if (i == 0) {
            rVar.j(false, i, 102101, j.j(102101), null, null);
            return false;
        }
        if (i != 2) {
            return true;
        }
        rVar.j(false, i, 102103, j.j(102103), null, null);
        return false;
    }

    @TargetApi(21)
    private void j(final Map<String, List<String>> map, final JSONObject jSONObject, final r rVar) {
        vl.j("transmit_business", "wifiSwitchAndDoRequest");
        final xt xtVarJ = xt.j(this.j);
        xt.j(this.j).j(new ConnectivityManager.NetworkCallback() { // from class: com.bytedance.sdk.openadsdk.core.la.tl.1
            private final AtomicBoolean m = new AtomicBoolean(false);

            @Override // android.net.ConnectivityManager.NetworkCallback
            public void onAvailable(Network network) throws Throwable {
                vl.j("transmit_business", "wifiSwitchAndDoRequest onAvailable:".concat(String.valueOf(network)));
                if (this.m.getAndSet(true) || network == null) {
                    return;
                }
                tl.this.j(network, map, jSONObject, rVar);
                xtVarJ.j(1000L);
            }

            @Override // android.net.ConnectivityManager.NetworkCallback
            public void onUnavailable() {
                vl.j("transmit_business", "wifiSwitchAndDoRequest onUnavailable");
                rVar.j(false, tl.this.r, 102508, j.j(102508), null, null);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j(Network network, Map<String, List<String>> map, JSONObject jSONObject, r rVar) throws Throwable {
        String strJ = this.xt.j("url");
        String strJ2 = this.xt.j("method");
        g gVar = new g(strJ, strJ2, map, jSONObject);
        gVar.j(this.xt.j("apppackage"));
        gVar.xt(this.xt.j("appsign"));
        if ("get".equalsIgnoreCase(strJ2)) {
            gVar.j("Content-Type", Headers.VALUE_APPLICATION_URLENCODED);
        }
        try {
            com.bytedance.sdk.openadsdk.core.la.j.j.j(gVar, this.xt.xt("networktype"), this.xt.j("apppackage"));
            j(network, gVar, rVar);
        } catch (Throwable th) {
            throw new RuntimeException(th);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:101:0x01dc  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x01f5  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0200  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x020c  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x01ae  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x01b5  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x01c3  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x01ce  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x01d4  */
    /* JADX WARN: Type inference failed for: r10v13 */
    /* JADX WARN: Type inference failed for: r10v2, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r10v7 */
    /* JADX WARN: Type inference failed for: r10v8 */
    /* JADX WARN: Type inference failed for: r11v12 */
    /* JADX WARN: Type inference failed for: r11v13 */
    /* JADX WARN: Type inference failed for: r11v24 */
    /* JADX WARN: Type inference failed for: r11v25 */
    /* JADX WARN: Type inference failed for: r11v26 */
    /* JADX WARN: Type inference failed for: r11v3 */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r11v8, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r11v9 */
    /* JADX WARN: Type inference failed for: r12v10 */
    /* JADX WARN: Type inference failed for: r12v2 */
    /* JADX WARN: Type inference failed for: r12v20 */
    /* JADX WARN: Type inference failed for: r12v21 */
    /* JADX WARN: Type inference failed for: r12v22 */
    /* JADX WARN: Type inference failed for: r12v23 */
    /* JADX WARN: Type inference failed for: r12v24 */
    /* JADX WARN: Type inference failed for: r12v25 */
    /* JADX WARN: Type inference failed for: r12v3 */
    /* JADX WARN: Type inference failed for: r12v4, types: [java.lang.CharSequence, java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r12v5, types: [java.lang.CharSequence, java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r12v7 */
    /* JADX WARN: Type inference failed for: r12v9 */
    /* JADX WARN: Type inference failed for: r18v0, types: [com.bytedance.sdk.openadsdk.core.la.tl] */
    /* JADX WARN: Type inference failed for: r21v0, types: [com.bytedance.sdk.openadsdk.core.la.r] */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 5 */
    @SuppressLint({"NewApi"})
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void j(Network network, g gVar, r rVar) throws Throwable {
        Throwable th;
        OutputStream outputStream;
        InputStream inputStream;
        HttpsURLConnection httpsURLConnection;
        Object obj;
        OutputStream outputStream2;
        Object obj2;
        OutputStream outputStream3;
        Object obj3;
        boolean z;
        int i;
        ?? r12;
        int responseCode;
        ?? r122;
        ?? r11;
        ?? r10;
        ?? r123;
        ?? r112;
        ?? r124;
        ?? r113;
        HttpsURLConnection httpsURLConnection2;
        StringBuilder sb;
        StringBuilder sb2;
        vl.j("transmit_business", "doRealTransmitRequest: " + gVar.xt());
        SystemClock.elapsedRealtime();
        boolean z2 = false;
        try {
            URL url = new URL(gVar.xt());
            if (network != null) {
                httpsURLConnection2 = (HttpsURLConnection) network.openConnection(url);
            } else {
                httpsURLConnection2 = (HttpsURLConnection) url.openConnection();
            }
            httpsURLConnection = httpsURLConnection2;
        } catch (IOException e) {
            e = e;
            inputStream = null;
            httpsURLConnection = null;
            outputStream2 = null;
        } catch (Throwable th2) {
            th = th2;
            outputStream = null;
            inputStream = null;
            httpsURLConnection = null;
            obj = null;
        }
        try {
            Map<String, List<String>> mapJ = gVar.j();
            if (mapJ != null) {
                for (String str : mapJ.keySet()) {
                    List<String> list = mapJ.get(str);
                    if (list != null) {
                        Iterator<String> it = list.iterator();
                        while (it.hasNext()) {
                            httpsURLConnection.addRequestProperty(str, it.next());
                        }
                    }
                }
            }
            httpsURLConnection.setDoInput(true);
            httpsURLConnection.setInstanceFollowRedirects(false);
            httpsURLConnection.setConnectTimeout(5000);
            httpsURLConnection.setReadTimeout(5000);
            httpsURLConnection.setDefaultUseCaches(false);
            httpsURLConnection.setRequestMethod(gVar.r());
            if (gVar.r().equalsIgnoreCase("post")) {
                vl.j("transmit_business", "doRealTransmitRequest params:" + gVar.cw());
                httpsURLConnection.setDoOutput(true);
                outputStream2 = httpsURLConnection.getOutputStream();
                try {
                    outputStream2.write(gVar.cw().getBytes("utf-8"));
                    outputStream2.flush();
                } catch (IOException e2) {
                    e = e2;
                    inputStream = null;
                    outputStream3 = null;
                    r12 = outputStream3;
                    responseCode = -1;
                    r10 = outputStream3;
                    try {
                        vl.r("transmit_business", "doRealTransmitRequest e: " + e.toString());
                        vl.j(e);
                        if (e instanceof EOFException) {
                        }
                        j(outputStream2);
                        j(inputStream);
                        if (httpsURLConnection != null) {
                        }
                        rVar.j(false, this.r, i, TextUtils.isEmpty(null) ? j.j(i) : null, r10, TextUtils.isEmpty(r12) ? "" : r12.toString());
                    } catch (Throwable th3) {
                        th = th3;
                        outputStream = outputStream2;
                        r11 = r10;
                        r122 = r12;
                        i = responseCode;
                        r113 = r11;
                        r124 = r122;
                        z = false;
                        r112 = r113;
                        r123 = r124;
                        j(outputStream);
                        j(inputStream);
                        if (httpsURLConnection != null) {
                        }
                        rVar.j(z, this.r, i, TextUtils.isEmpty(null) ? j.j(i) : null, r112, TextUtils.isEmpty(r123) ? "" : r123.toString());
                        throw th;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    inputStream = null;
                    obj3 = null;
                    obj2 = null;
                    outputStream = outputStream2;
                    z = false;
                    i = -1;
                    r112 = obj3;
                    r123 = obj2;
                    j(outputStream);
                    j(inputStream);
                    if (httpsURLConnection != null) {
                    }
                    rVar.j(z, this.r, i, TextUtils.isEmpty(null) ? j.j(i) : null, r112, TextUtils.isEmpty(r123) ? "" : r123.toString());
                    throw th;
                }
            } else {
                outputStream2 = null;
            }
            responseCode = httpsURLConnection.getResponseCode();
            try {
                Map<String, List<String>> headerFields = httpsURLConnection.getHeaderFields();
                try {
                    inputStream = httpsURLConnection.getInputStream();
                    try {
                        byte[] bArr = new byte[2048];
                        sb2 = new StringBuilder();
                        while (true) {
                            try {
                                try {
                                    int i2 = inputStream.read(bArr);
                                    if (i2 > 0) {
                                        sb2.append(new String(bArr, 0, i2, "utf-8"));
                                    } else {
                                        try {
                                            break;
                                        } catch (Exception unused) {
                                        }
                                    }
                                } catch (Throwable th5) {
                                    th = th5;
                                    sb = sb2;
                                    outputStream = outputStream2;
                                    i = responseCode;
                                    r113 = headerFields;
                                    r124 = sb;
                                    z = false;
                                    r112 = r113;
                                    r123 = r124;
                                    j(outputStream);
                                    j(inputStream);
                                    if (httpsURLConnection != null) {
                                        httpsURLConnection.disconnect();
                                    }
                                    rVar.j(z, this.r, i, TextUtils.isEmpty(null) ? j.j(i) : null, r112, TextUtils.isEmpty(r123) ? "" : r123.toString());
                                    throw th;
                                }
                            } catch (IOException e3) {
                                e = e3;
                                r10 = headerFields;
                                r12 = sb2;
                                vl.r("transmit_business", "doRealTransmitRequest e: " + e.toString());
                                vl.j(e);
                                int i3 = e instanceof EOFException ? 200050 : 102102;
                                j(outputStream2);
                                j(inputStream);
                                if (httpsURLConnection != null) {
                                    httpsURLConnection.disconnect();
                                }
                                rVar.j(false, this.r, i3, TextUtils.isEmpty(null) ? j.j(i3) : null, r10, TextUtils.isEmpty(r12) ? "" : r12.toString());
                            }
                        }
                        JSONObject jSONObject = new JSONObject(sb2.toString());
                        String string = jSONObject.getString(b.JSON_ERRORCODE);
                        if (string == null || !string.equals("103000")) {
                            string = jSONObject.getString(IBaseDBOperator.ORDER_BY_DESC);
                        } else {
                            string = "取号成功";
                            z2 = true;
                        }
                        j(outputStream2);
                        j(inputStream);
                        httpsURLConnection.disconnect();
                        rVar.j(z2, this.r, responseCode, TextUtils.isEmpty(string) ? j.j(responseCode) : string, headerFields, TextUtils.isEmpty(sb2) ? "" : sb2.toString());
                    } catch (IOException e4) {
                        e = e4;
                        sb2 = null;
                    } catch (Throwable th6) {
                        th = th6;
                        sb = null;
                    }
                } catch (IOException e5) {
                    e = e5;
                    inputStream = null;
                    sb2 = null;
                } catch (Throwable th7) {
                    th = th7;
                    inputStream = null;
                    sb = null;
                }
            } catch (IOException e6) {
                e = e6;
                inputStream = null;
                r10 = 0;
                r12 = 0;
            } catch (Throwable th8) {
                th = th8;
                inputStream = null;
                r11 = 0;
                r122 = 0;
                outputStream = outputStream2;
                i = responseCode;
                r113 = r11;
                r124 = r122;
                z = false;
                r112 = r113;
                r123 = r124;
                j(outputStream);
                j(inputStream);
                if (httpsURLConnection != null) {
                }
                rVar.j(z, this.r, i, TextUtils.isEmpty(null) ? j.j(i) : null, r112, TextUtils.isEmpty(r123) ? "" : r123.toString());
                throw th;
            }
        } catch (IOException e7) {
            e = e7;
            inputStream = null;
            outputStream2 = null;
            outputStream3 = outputStream2;
            r12 = outputStream3;
            responseCode = -1;
            r10 = outputStream3;
            vl.r("transmit_business", "doRealTransmitRequest e: " + e.toString());
            vl.j(e);
            if (e instanceof EOFException) {
            }
            j(outputStream2);
            j(inputStream);
            if (httpsURLConnection != null) {
            }
            rVar.j(false, this.r, i3, TextUtils.isEmpty(null) ? j.j(i3) : null, r10, TextUtils.isEmpty(r12) ? "" : r12.toString());
        } catch (Throwable th9) {
            th = th9;
            outputStream = null;
            inputStream = null;
            obj = null;
            obj2 = obj;
            obj3 = obj;
            z = false;
            i = -1;
            r112 = obj3;
            r123 = obj2;
            j(outputStream);
            j(inputStream);
            if (httpsURLConnection != null) {
            }
            rVar.j(z, this.r, i, TextUtils.isEmpty(null) ? j.j(i) : null, r112, TextUtils.isEmpty(r123) ? "" : r123.toString());
            throw th;
        }
    }

    private void j(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException e) {
                vl.j(e);
            }
        }
    }
}
