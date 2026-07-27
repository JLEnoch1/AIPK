package anet.channel.strategy.dispatch;

import android.text.TextUtils;
import android.util.Base64InputStream;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import anet.channel.GlobalAppRuntimeInfo;
import anet.channel.appmonitor.AppMonitor;
import anet.channel.entity.ENV;
import anet.channel.flow.FlowStat;
import anet.channel.flow.NetworkAnalysis;
import anet.channel.statist.AmdcStatistic;
import anet.channel.status.NetworkStatusHelper;
import anet.channel.strategy.ConnEvent;
import anet.channel.strategy.IConnStrategy;
import anet.channel.strategy.StrategyCenter;
import anet.channel.util.ALog;
import anet.channel.util.HttpConstant;
import com.taobao.accs.common.Constants;
import java.io.BufferedInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Random;
import java.util.TreeMap;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.zip.GZIPInputStream;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.HttpsURLConnection;
import org.json.JSONException;
import org.json.JSONObject;
import org.json.JSONTokener;

/* JADX INFO: loaded from: classes.dex */
class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static AtomicInteger f1701a = new AtomicInteger(0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static HostnameVerifier f1702b = new c();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static Random f1703c = new Random();

    b() {
    }

    static List<IConnStrategy> a(String str) {
        List<IConnStrategy> connStrategyListByHost = Collections.EMPTY_LIST;
        if (!NetworkStatusHelper.isProxy()) {
            connStrategyListByHost = StrategyCenter.getInstance().getConnStrategyListByHost(DispatchConstants.getAmdcServerDomain());
            ListIterator<IConnStrategy> listIterator = connStrategyListByHost.listIterator();
            while (listIterator.hasNext()) {
                if (!listIterator.next().getProtocol().protocol.equalsIgnoreCase(str)) {
                    listIterator.remove();
                }
            }
        }
        return connStrategyListByHost;
    }

    public static void a(Map map) {
        String strA;
        IConnStrategy iConnStrategyRemove;
        String strA2;
        if (map == null) {
            return;
        }
        String schemeByHost = AmdcRuntimeInfo.isForceHttps() ? "https" : StrategyCenter.getInstance().getSchemeByHost(DispatchConstants.getAmdcServerDomain(), "http");
        List<IConnStrategy> listA = a(schemeByHost);
        for (int i = 0; i < 3; i++) {
            HashMap map2 = new HashMap(map);
            if (i != 2) {
                iConnStrategyRemove = !listA.isEmpty() ? listA.remove(0) : null;
                if (iConnStrategyRemove != null) {
                    strA2 = a(schemeByHost, iConnStrategyRemove.getIp(), iConnStrategyRemove.getPort(), map2, i);
                } else {
                    strA2 = a(schemeByHost, (String) null, 0, map2, i);
                }
            } else {
                String[] amdcServerFixIp = DispatchConstants.getAmdcServerFixIp();
                if (amdcServerFixIp != null && amdcServerFixIp.length > 0) {
                    strA = a(schemeByHost, amdcServerFixIp[f1703c.nextInt(amdcServerFixIp.length)], 0, map2, i);
                } else {
                    strA = a(schemeByHost, (String) null, 0, map2, i);
                }
                String str = strA;
                iConnStrategyRemove = null;
                strA2 = str;
            }
            int iA = a(strA2, map2, i);
            if (iConnStrategyRemove != null) {
                ConnEvent connEvent = new ConnEvent();
                connEvent.isSuccess = iA == 0;
                StrategyCenter.getInstance().notifyConnEvent(DispatchConstants.getAmdcServerDomain(), iConnStrategyRemove, connEvent);
            }
            if (iA == 0 || iA == 2) {
                return;
            }
        }
    }

    private static String a(String str, String str2, int i, Map<String, String> map, int i2) {
        StringBuilder sb = new StringBuilder(64);
        if (!AmdcRuntimeInfo.isForceHttps() && i2 == 2 && "https".equalsIgnoreCase(str) && f1703c.nextBoolean()) {
            str = "http";
        }
        sb.append(str);
        sb.append(HttpConstant.SCHEME_SPLIT);
        if (str2 != null) {
            if (anet.channel.util.c.a() && anet.channel.strategy.utils.c.a(str2)) {
                try {
                    str2 = anet.channel.util.c.a(str2);
                } catch (Exception unused) {
                }
            }
            if (anet.channel.strategy.utils.c.b(str2)) {
                sb.append('[');
                sb.append(str2);
                sb.append(']');
            } else {
                sb.append(str2);
            }
            if (i == 0) {
                i = "https".equalsIgnoreCase(str) ? Constants.PORT : 80;
            }
            sb.append(com.xiaomi.mipush.sdk.Constants.COLON_SEPARATOR);
            sb.append(i);
        } else {
            sb.append(DispatchConstants.getAmdcServerDomain());
        }
        sb.append(DispatchConstants.serverPath);
        TreeMap treeMap = new TreeMap();
        treeMap.put("appkey", map.remove("appkey"));
        treeMap.put("v", map.remove("v"));
        treeMap.put(DispatchConstants.PLATFORM, map.remove(DispatchConstants.PLATFORM));
        sb.append('?');
        sb.append(anet.channel.strategy.utils.c.a(treeMap, "utf-8"));
        return sb.toString();
    }

    public static int a(String str, Map map, int i) {
        String str2;
        URL url;
        HttpURLConnection httpURLConnection;
        int responseCode;
        String str3;
        String strSign;
        String str4 = "AMDC" + String.valueOf(f1701a.incrementAndGet());
        int i2 = 2;
        ALog.i("awcn.DispatchCore", "send amdc request", str4, "url", str, "\nhost", map.get(DispatchConstants.DOMAIN).toString());
        ENV env = (ENV) map.remove("Env");
        try {
            url = new URL(str);
            try {
                httpURLConnection = (HttpURLConnection) url.openConnection();
                try {
                    httpURLConnection.setConnectTimeout(AccessibilityNodeInfoCompat.EXTRA_DATA_TEXT_CHARACTER_LOCATION_ARG_MAX_LENGTH);
                    httpURLConnection.setReadTimeout(AccessibilityNodeInfoCompat.EXTRA_DATA_TEXT_CHARACTER_LOCATION_ARG_MAX_LENGTH);
                    httpURLConnection.setRequestMethod("POST");
                    httpURLConnection.setDoOutput(true);
                    httpURLConnection.setDoInput(true);
                    httpURLConnection.addRequestProperty("Connection", "close");
                    httpURLConnection.addRequestProperty("Accept-Encoding", "gzip");
                    httpURLConnection.addRequestProperty("Host", DispatchConstants.getAmdcServerDomain());
                    httpURLConnection.setInstanceFollowRedirects(false);
                    if (url.getProtocol().equals("https")) {
                        ((HttpsURLConnection) httpURLConnection).setHostnameVerifier(f1702b);
                    }
                    if (ALog.isPrintLog(1)) {
                        ALog.d("awcn.DispatchCore", "amdc request.", str4, "headers", httpURLConnection.getRequestProperties().toString());
                    }
                    httpURLConnection.getOutputStream().write(anet.channel.strategy.utils.c.a(map, "utf-8").getBytes());
                    responseCode = httpURLConnection.getResponseCode();
                    if (ALog.isPrintLog(1)) {
                        ALog.d("awcn.DispatchCore", "amdc response. code: " + responseCode, str4, "\nheaders", httpURLConnection.getHeaderFields());
                    }
                } catch (Throwable th) {
                    th = th;
                    str2 = "awcn.DispatchCore";
                }
            } catch (Throwable th2) {
                th = th2;
                str2 = "awcn.DispatchCore";
                httpURLConnection = null;
            }
        } catch (Throwable th3) {
            th = th3;
            str2 = "awcn.DispatchCore";
            url = null;
        }
        if (responseCode != 200) {
            if (responseCode != 302 && responseCode != 307) {
                i2 = 1;
            }
            a(String.valueOf(responseCode), "response code not 200", url, i, i2);
            try {
                httpURLConnection.disconnect();
            } catch (Exception e) {
                ALog.e("awcn.DispatchCore", "http disconnect failed", null, e, new Object[0]);
            }
            return i2;
        }
        String headerField = httpURLConnection.getHeaderField("x-am-code");
        if (!"1000".equals(headerField)) {
            if (!"1007".equals(headerField) && !"1008".equals(headerField)) {
                i2 = 1;
            }
            a(headerField, "return code: " + headerField, url, i, i2);
            try {
                httpURLConnection.disconnect();
            } catch (Exception e2) {
                ALog.e("awcn.DispatchCore", "http disconnect failed", null, e2, new Object[0]);
            }
            return i2;
        }
        String headerField2 = httpURLConnection.getHeaderField("x-am-sign");
        if (TextUtils.isEmpty(headerField2)) {
            a("-1001", "response sign is empty", url, i, 1);
            try {
                httpURLConnection.disconnect();
            } catch (Exception e3) {
                ALog.e("awcn.DispatchCore", "http disconnect failed", null, e3, new Object[0]);
            }
            return 1;
        }
        String strA = a(httpURLConnection.getInputStream(), "gzip".equalsIgnoreCase(httpURLConnection.getContentEncoding()));
        if (ALog.isPrintLog(1)) {
            ALog.d("awcn.DispatchCore", "amdc response body", str4, "\nbody", strA);
        }
        try {
            a(str, r1.length, httpURLConnection.getContentLength());
            if (TextUtils.isEmpty(strA)) {
                a("-1002", "read answer error", url, i, 1);
                try {
                    httpURLConnection.disconnect();
                } catch (Exception e4) {
                    ALog.e("awcn.DispatchCore", "http disconnect failed", null, e4, new Object[0]);
                }
                return 1;
            }
            str2 = "awcn.DispatchCore";
            try {
                IAmdcSign sign2 = AmdcRuntimeInfo.getSign();
                if (sign2 != null) {
                    strSign = sign2.sign(strA);
                    str3 = headerField2;
                } else {
                    str3 = headerField2;
                    strSign = null;
                }
                if (!strSign.equalsIgnoreCase(str3)) {
                    ALog.e(str2, "check ret sign failed", str4, "retSign", str3, "checkSign", strSign);
                    a("-1003", "check sign failed", url, i, 1);
                    try {
                        httpURLConnection.disconnect();
                    } catch (Exception e5) {
                        ALog.e(str2, "http disconnect failed", null, e5, new Object[0]);
                    }
                    return 1;
                }
                try {
                    JSONObject jSONObject = (JSONObject) new JSONTokener(strA).nextValue();
                    if (GlobalAppRuntimeInfo.getEnv() != env) {
                        ALog.w(str2, "env change, do not notify result", str4, new Object[0]);
                        try {
                            httpURLConnection.disconnect();
                            return 0;
                        } catch (Exception e6) {
                            ALog.e(str2, "http disconnect failed", null, e6, new Object[0]);
                            return 0;
                        }
                    }
                    HttpDispatcher.getInstance().a(new DispatchEvent(1, jSONObject));
                    a(headerField, "request success", url, i, 0);
                    try {
                        httpURLConnection.disconnect();
                    } catch (Exception e7) {
                        ALog.e(str2, "http disconnect failed", null, e7, new Object[0]);
                    }
                    return 0;
                } catch (JSONException unused) {
                    HttpDispatcher.getInstance().a(new DispatchEvent(0, null));
                    ALog.e(str2, "resolve amdc anser failed", str4, new Object[0]);
                    a("-1004", "resolve answer failed", url, i, 1);
                    try {
                        httpURLConnection.disconnect();
                    } catch (Exception e8) {
                        ALog.e(str2, "http disconnect failed", null, e8, new Object[0]);
                    }
                    return 1;
                }
            } catch (Throwable th4) {
                th = th4;
            }
        } catch (Throwable th5) {
            th = th5;
            str2 = "awcn.DispatchCore";
        }
        try {
            String message = th.getMessage();
            if (TextUtils.isEmpty(message)) {
                message = th.toString();
            }
            a("-1000", message, url, i, 1);
            ALog.e(str2, "amdc request fail", str4, th, new Object[0]);
            if (httpURLConnection != null) {
                try {
                    httpURLConnection.disconnect();
                } catch (Exception e9) {
                    ALog.e(str2, "http disconnect failed", null, e9, new Object[0]);
                }
            }
            return 1;
        } finally {
        }
    }

    static String a(InputStream inputStream, boolean z) throws Throwable {
        Throwable th;
        IOException e;
        InputStream bufferedInputStream = new BufferedInputStream(inputStream);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(1024);
        if (z) {
            try {
                try {
                    bufferedInputStream = new GZIPInputStream(bufferedInputStream);
                } catch (IOException e2) {
                    e = e2;
                    ALog.e("awcn.DispatchCore", "", null, e, new Object[0]);
                    try {
                        bufferedInputStream.close();
                    } catch (IOException unused) {
                    }
                    return null;
                }
            } catch (Throwable th2) {
                th = th2;
                try {
                    bufferedInputStream.close();
                } catch (IOException unused2) {
                }
                throw th;
            }
        }
        Base64InputStream base64InputStream = new Base64InputStream(bufferedInputStream, 0);
        try {
            byte[] bArr = new byte[1024];
            while (true) {
                int i = base64InputStream.read(bArr);
                if (i == -1) {
                    break;
                }
                byteArrayOutputStream.write(bArr, 0, i);
            }
            String str = new String(byteArrayOutputStream.toByteArray(), "utf-8");
            try {
                base64InputStream.close();
            } catch (IOException unused3) {
            }
            return str;
        } catch (IOException e3) {
            e = e3;
            bufferedInputStream = base64InputStream;
            ALog.e("awcn.DispatchCore", "", null, e, new Object[0]);
            bufferedInputStream.close();
            return null;
        } catch (Throwable th3) {
            th = th3;
            bufferedInputStream = base64InputStream;
            bufferedInputStream.close();
            throw th;
        }
    }

    static void a(String str, String str2, URL url, int i, int i2) {
        if ((i2 != 1 || i == 2) && GlobalAppRuntimeInfo.isTargetProcess()) {
            try {
                AmdcStatistic amdcStatistic = new AmdcStatistic();
                amdcStatistic.errorCode = str;
                amdcStatistic.errorMsg = str2;
                if (url != null) {
                    amdcStatistic.host = url.getHost();
                    amdcStatistic.url = url.toString();
                }
                amdcStatistic.retryTimes = i;
                AppMonitor.getInstance().commitStat(amdcStatistic);
            } catch (Exception unused) {
            }
        }
    }

    static void a(String str, long j, long j2) {
        try {
            FlowStat flowStat = new FlowStat();
            flowStat.refer = "amdc";
            flowStat.protocoltype = "http";
            flowStat.req_identifier = str;
            flowStat.upstream = j;
            flowStat.downstream = j2;
            NetworkAnalysis.getInstance().commitFlow(flowStat);
        } catch (Exception e) {
            ALog.e("awcn.DispatchCore", "commit flow info failed!", null, e, new Object[0]);
        }
    }
}
