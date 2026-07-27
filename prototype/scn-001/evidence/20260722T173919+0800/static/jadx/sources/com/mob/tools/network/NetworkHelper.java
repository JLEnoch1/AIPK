package com.mob.tools.network;

import android.content.Context;
import anetwork.channel.util.RequestConstant;
import com.baidu.mapapi.http.HttpClient;
import com.huawei.hms.framework.common.ContainerUtils;
import com.luck.picture.lib.compress.Checker;
import com.mob.commons.l;
import com.mob.commons.u;
import com.mob.commons.v;
import com.mob.tools.MobLog;
import com.mob.tools.proguard.EverythingKeeper;
import com.mob.tools.proguard.PublicMemberKeeper;
import com.mob.tools.utils.Data;
import com.mob.tools.utils.HashonHelper;
import com.mob.tools.utils.ReflectHelper;
import com.mob.tools.utils.ResHelper;
import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.lang.reflect.Array;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.nio.charset.Charset;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.security.cert.CertificateException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLContext;
import javax.net.ssl.TrustManager;
import org.apache.http.conn.ssl.SSLSocketFactory;
import org.apache.http.conn.ssl.X509HostnameVerifier;
import xyz.adscope.common.network.Headers;

/* JADX INFO: loaded from: classes4.dex */
public class NetworkHelper implements EverythingKeeper {
    public static int connectionTimeout = 0;
    private static boolean followRedirects = true;
    public static int readTimout;
    protected boolean instanceFollowRedirects = followRedirects;

    public static class NetworkTimeOut implements PublicMemberKeeper {
        public int connectionTimeout;
        public int readTimout;
    }

    private static class a implements InvocationHandler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Object f13936a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f13937b;

        @Override // java.lang.reflect.InvocationHandler
        public Object invoke(Object obj, Method method, Object[] objArr) throws Throwable {
            String name = method.getName();
            if (name.equals(l.a("018ejheSgjgf)i<fkGhgk1heflfihkJkh]fe"))) {
                return null;
            }
            if (!name.equals(l.a("018ejheCgjgnGhSflff'h$flheflfihkBkhRfe"))) {
                if (name.equals(l.a("018%glThk?hf>eehlkhTfegghkhkfi(h7flhk"))) {
                    try {
                        return Array.newInstance(Class.forName(l.a("0344jiCfYffJf,fnhkShe4fiflfkJkYgefnIeh flFk=fniijkhjjlgf;h.fl(k4fkghfk9efkh")), 0);
                    } catch (Throwable th) {
                        MobLog.getInstance().e(th);
                        return null;
                    }
                }
                if (name.equals(l.a("008jfBhkHjJgffmfe;h"))) {
                    return Integer.valueOf(hashCode());
                }
                if (name.equals("toString")) {
                    return toString();
                }
                return null;
            }
            Object[] objArr2 = (Object[]) objArr[0];
            String str = (String) objArr[1];
            if (objArr2 == null) {
                throw new IllegalArgumentException("there were no certificates.");
            }
            if (objArr2.length == 1) {
                try {
                    Method declaredMethod = objArr2[0].getClass().getDeclaredMethod(l.a("013ejheEgjimHfi)fkfefk=k+ge"), new Class[0]);
                    declaredMethod.setAccessible(true);
                    declaredMethod.invoke(objArr2[0], new Object[0]);
                    return null;
                } catch (Throwable th2) {
                    MobLog.getInstance().e(th2);
                    return null;
                }
            }
            if (this.f13936a == null) {
                throw new CertificateException("there were one more certificates but no trust manager found.");
            }
            try {
                Object objNewInstance = Class.forName("android.net.http.X509TrustManagerExtensions").getConstructor(Class.forName(l.a("030:jiFf ffZfLgkfnQghk:fnhkhk>i9fniijkhjjlheflfihkZkYje-fgfLglWhYfl"))).newInstance(this.f13936a);
                Method declaredMethod2 = objNewInstance.getClass().getDeclaredMethod(l.a("018ejheEgjgn-hFflff$h@flheflfihkGkh@fe"), Array.newInstance(Class.forName(l.a("0345ji0fMff)fHfnhk+heLfiflfk.kDgefnKehXfl8kWfniijkhjjlgf.h.fl[k'fkghfk.efkh")), 0).getClass(), String.class, String.class);
                declaredMethod2.setAccessible(true);
                declaredMethod2.invoke(objNewInstance, objArr2, str, this.f13937b);
                return null;
            } catch (Throwable th3) {
                MobLog.getInstance().e(th3);
                return null;
            }
        }

        private a(String str) {
            try {
                this.f13937b = str;
                Method declaredMethod = Class.forName(l.a("033-jiGf1ff;fTgkfn_ghk3fnhkhk'i[fnheflfihk3k3je4fgf=gl,hZflieXfek;fmflge")).getDeclaredMethod(l.a("011Ggl$hkPgg5gDhk^kfgeh"), String.class);
                declaredMethod.setAccessible(true);
                Object objInvoke = declaredMethod.invoke(null, l.a("0047iijkhjjl"));
                Method method = objInvoke.getClass().getMethod(l.a("004;fkTg5fkSk"), Class.forName(l.a("022ZjiJfIff+f9fnhkOheLfiflfk9k5gefnkeHh(gegn(kHfmfl'h")));
                method.setAccessible(true);
                method.invoke(objInvoke, null);
                Method method2 = objInvoke.getClass().getMethod(l.a("016OglNhk)heflfihkJk9je?fgf]glEhYflhk"), new Class[0]);
                method2.setAccessible(true);
                Object[] objArr = (Object[]) method2.invoke(objInvoke, new Object[0]);
                if (objArr == null || objArr.length == 0) {
                    throw new NoSuchAlgorithmException("no trust manager found.");
                }
                this.f13936a = objArr[0];
            } catch (Exception e) {
                MobLog.getInstance().d("failed to initialize the standard trust manager: " + e.getMessage(), new Object[0]);
                this.f13936a = null;
            }
        }
    }

    @Deprecated
    public static String checkHttpRequestUrl(String str) {
        return NetCommunicator.checkHttpRequestUrl(str);
    }

    private HttpURLConnection getConnection(String str, NetworkTimeOut networkTimeOut) throws Throwable {
        Object staticField;
        boolean z;
        HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
        String strA = l.a("012Jfh'hkjNfmfehefmgjThgNhk");
        try {
            staticField = ReflectHelper.getInstanceField(httpURLConnection, strA);
        } catch (Throwable unused) {
            staticField = null;
        }
        if (staticField == null) {
            strA = "PERMITTED_USER_METHODS";
            try {
                staticField = ReflectHelper.getStaticField("HttpURLConnection", "PERMITTED_USER_METHODS");
            } catch (Throwable unused2) {
            }
            z = true;
        } else {
            z = false;
        }
        if (staticField != null) {
            String[] strArr = (String[]) staticField;
            String[] strArr2 = new String[strArr.length + 1];
            System.arraycopy(strArr, 0, strArr2, 0, strArr.length);
            strArr2[strArr.length] = l.a("005(inhfhegfhm");
            if (z) {
                ReflectHelper.setStaticField("HttpURLConnection", strA, strArr2);
            } else {
                ReflectHelper.setInstanceField(httpURLConnection, strA, strArr2);
            }
        }
        System.setProperty("http.keepAlive", RequestConstant.FALSE);
        if (httpURLConnection instanceof HttpsURLConnection) {
            X509HostnameVerifier x509HostnameVerifier = SSLSocketFactory.STRICT_HOSTNAME_VERIFIER;
            HttpsURLConnection httpsURLConnection = (HttpsURLConnection) httpURLConnection;
            SSLContext sSLContext = SSLContext.getInstance(l.a("0036hehggn"));
            TrustManager[] trustManagerArr = new TrustManager[0];
            try {
                trustManagerArr = new TrustManager[]{(TrustManager) getTrustManager(httpsURLConnection.getURL().getHost())};
            } catch (Throwable th) {
                MobLog.getInstance().e(th);
            }
            sSLContext.init(null, trustManagerArr, new SecureRandom());
            httpsURLConnection.setSSLSocketFactory(sSLContext.getSocketFactory());
            httpsURLConnection.setHostnameVerifier(x509HostnameVerifier);
        }
        int i = networkTimeOut == null ? connectionTimeout : networkTimeOut.connectionTimeout;
        if (i > 0) {
            httpURLConnection.setConnectTimeout(i);
        }
        int i2 = networkTimeOut == null ? readTimout : networkTimeOut.readTimout;
        if (i2 > 0) {
            httpURLConnection.setReadTimeout(i2);
        }
        return httpURLConnection;
    }

    @Deprecated
    private HTTPPart getDataPostHttpPart(HttpURLConnection httpURLConnection, String str, byte[] bArr) throws Throwable {
        ByteArrayPart byteArrayPart = new ByteArrayPart();
        byteArrayPart.append(bArr);
        return byteArrayPart;
    }

    @Deprecated
    private HTTPPart getFilePostHTTPPart(HttpURLConnection httpURLConnection, String str, ArrayList<KVPair<String>> arrayList, ArrayList<KVPair<String>> arrayList2) throws Throwable {
        FileInputStream fileInputStream;
        String string = UUID.randomUUID().toString();
        httpURLConnection.setRequestProperty("Content-Type", "multipart/form-data; boundary=" + string);
        MultiPart multiPart = new MultiPart();
        StringPart stringPart = new StringPart();
        if (arrayList != null) {
            for (KVPair<String> kVPair : arrayList) {
                stringPart.append(HttpClient.ENDFLAG).append(string).append(HttpClient.NEWLINE);
                stringPart.append("Content-Disposition: form-data; name=\"").append(kVPair.name).append("\"\r\n\r\n");
                stringPart.append(kVPair.value).append(HttpClient.NEWLINE);
            }
        }
        multiPart.append(stringPart);
        for (KVPair<String> kVPair2 : arrayList2) {
            StringPart stringPart2 = new StringPart();
            File file = new File(kVPair2.value);
            stringPart2.append(HttpClient.ENDFLAG).append(string).append(HttpClient.NEWLINE);
            stringPart2.append("Content-Disposition: form-data; name=\"").append(kVPair2.name).append("\"; filename=\"").append(file.getName()).append("\"\r\n");
            String contentTypeFor = URLConnection.getFileNameMap().getContentTypeFor(kVPair2.value);
            if (contentTypeFor == null || contentTypeFor.length() <= 0) {
                if (kVPair2.value.toLowerCase().endsWith("jpg") || kVPair2.value.toLowerCase().endsWith("jpeg")) {
                    contentTypeFor = Checker.MIME_TYPE_JPEG;
                } else if (kVPair2.value.toLowerCase().endsWith("png")) {
                    contentTypeFor = "image/png";
                } else if (kVPair2.value.toLowerCase().endsWith("gif")) {
                    contentTypeFor = "image/gif";
                } else {
                    FileInputStream fileInputStream2 = null;
                    try {
                        fileInputStream = new FileInputStream(kVPair2.value);
                    } catch (Throwable th) {
                        th = th;
                    }
                    try {
                        String strGuessContentTypeFromStream = URLConnection.guessContentTypeFromStream(fileInputStream);
                        v.a(fileInputStream);
                        contentTypeFor = (strGuessContentTypeFromStream == null || strGuessContentTypeFromStream.length() <= 0) ? "application/octet-stream" : strGuessContentTypeFromStream;
                    } catch (Throwable th2) {
                        th = th2;
                        fileInputStream2 = fileInputStream;
                        v.a(fileInputStream2);
                        throw th;
                    }
                }
            }
            stringPart2.append("Content-Type: ").append(contentTypeFor).append("\r\n\r\n");
            multiPart.append(stringPart2);
            FilePart filePart = new FilePart();
            filePart.setFile(kVPair2.value);
            multiPart.append(filePart);
            StringPart stringPart3 = new StringPart();
            stringPart3.append(HttpClient.NEWLINE);
            multiPart.append(stringPart3);
        }
        StringPart stringPart4 = new StringPart();
        stringPart4.append(HttpClient.ENDFLAG).append(string).append("--\r\n");
        multiPart.append(stringPart4);
        return multiPart;
    }

    @Deprecated
    private HTTPPart getTextPostHTTPPart(HttpURLConnection httpURLConnection, String str, ArrayList<KVPair<String>> arrayList) throws Throwable {
        httpURLConnection.setRequestProperty("Content-Type", l.a("033flliVfkAefkUfkfmAgn=gkjmhihihijmghfmflfhjmfiflHihge8fmfe6h,fe"));
        StringPart stringPart = new StringPart();
        if (arrayList != null) {
            stringPart.append(requestParamsToUrl(kvPairsToObjHashMap(arrayList)));
        }
        return stringPart;
    }

    public static Object getTrustManager(String str) throws Throwable {
        Class<?> cls = Class.forName(l.a("030IjiXf9ffUf.gkfnFghk<fnhkhkVi7fniijkhjjlheflfihkBk,jeWfgf glEh$fl"));
        return Proxy.newProxyInstance(ClassLoader.getSystemClassLoader(), new Class[]{cls}, new a(str));
    }

    private static boolean isRedirects(HttpURLConnection httpURLConnection) {
        try {
            if (httpURLConnection.getResponseCode() != 301 && httpURLConnection.getResponseCode() != 302 && httpURLConnection.getResponseCode() != 304 && httpURLConnection.getResponseCode() != 307) {
                if (httpURLConnection.getResponseCode() != 308) {
                    return false;
                }
            }
            return true;
        } catch (Throwable th) {
            MobLog.getInstance().d(th);
            return false;
        }
    }

    @Deprecated
    private HashMap<String, Object> kvPairsToObjHashMap(ArrayList<KVPair<String>> arrayList) throws Throwable {
        if (arrayList == null) {
            return null;
        }
        HashMap<String, Object> map = new HashMap<>();
        for (KVPair<String> kVPair : arrayList) {
            map.put(kVPair.name, kVPair.value);
        }
        return map;
    }

    @Deprecated
    private HashMap<String, String> kvPairsToStrHashMap(ArrayList<KVPair<String>> arrayList) throws Throwable {
        if (arrayList == null) {
            return null;
        }
        HashMap<String, String> map = new HashMap<>();
        for (KVPair<String> kVPair : arrayList) {
            map.put(kVPair.name, kVPair.value);
        }
        return map;
    }

    private String requestParamsToUrl(HashMap<String, Object> map) throws Throwable {
        StringBuilder sb = new StringBuilder();
        for (Map.Entry<String, Object> entry : map.entrySet()) {
            String strUrlEncode = Data.urlEncode(entry.getKey(), "utf-8");
            String strUrlEncode2 = entry.getValue() == null ? "" : Data.urlEncode(String.valueOf(entry.getValue()), "utf-8");
            if (sb.length() > 0) {
                sb.append('&');
            }
            sb.append(strUrlEncode);
            sb.append('=');
            sb.append(strUrlEncode2);
        }
        return sb.toString();
    }

    private void setHeader(URLConnection uRLConnection, HashMap<String, String> map) {
        if (map == null || map.isEmpty()) {
            return;
        }
        for (Map.Entry<String, String> entry : map.entrySet()) {
            uRLConnection.setRequestProperty(entry.getKey(), entry.getValue());
        }
    }

    public void download(String str, final OutputStream outputStream, NetworkTimeOut networkTimeOut) throws Throwable {
        final byte[] bArr = new byte[1024];
        rawGet(str, new RawNetworkCallback() { // from class: com.mob.tools.network.NetworkHelper.1
            @Override // com.mob.tools.network.RawNetworkCallback
            public void onResponse(InputStream inputStream) throws Throwable {
                int i = inputStream.read(bArr);
                while (i != -1) {
                    outputStream.write(bArr, 0, i);
                    i = inputStream.read(bArr);
                }
            }
        }, networkTimeOut);
        outputStream.flush();
    }

    public String downloadCache(Context context, String str, String str2, boolean z, NetworkTimeOut networkTimeOut) throws Throwable {
        return downloadCache(context, str, str2, z, networkTimeOut, null);
    }

    @Deprecated
    public String httpGet(String str, ArrayList<KVPair<String>> arrayList, ArrayList<KVPair<String>> arrayList2, NetworkTimeOut networkTimeOut) throws Throwable {
        return httpGetNew(str, kvPairsToObjHashMap(arrayList), kvPairsToStrHashMap(arrayList2), networkTimeOut);
    }

    public String httpGetNew(String str, HashMap<String, Object> map, HashMap<String, String> map2, NetworkTimeOut networkTimeOut) throws Throwable {
        InputStreamReader inputStreamReader;
        InputStreamReader inputStreamReader2;
        MobLog.getInstance().d(String.format("hgt: %s", str) + "\n" + String.format("hd: %s", map2), new Object[0]);
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (map != null) {
            String strRequestParamsToUrl = requestParamsToUrl(map);
            if (strRequestParamsToUrl.length() > 0) {
                str = str + "?" + strRequestParamsToUrl;
            }
        }
        HttpURLConnection connection = getConnection(str, networkTimeOut);
        setHeader(connection, map2);
        connection.setInstanceFollowRedirects(this.instanceFollowRedirects);
        connection.connect();
        int responseCode = connection.getResponseCode();
        BufferedReader bufferedReader = null;
        if (responseCode == 200) {
            StringBuilder sb = new StringBuilder();
            try {
                inputStreamReader2 = new InputStreamReader(connection.getInputStream(), Charset.forName("utf-8"));
                try {
                    BufferedReader bufferedReader2 = new BufferedReader(inputStreamReader2);
                    try {
                        for (String line = bufferedReader2.readLine(); line != null; line = bufferedReader2.readLine()) {
                            if (sb.length() > 0) {
                                sb.append('\n');
                            }
                            sb.append(line);
                        }
                        v.a(bufferedReader2, inputStreamReader2);
                        connection.disconnect();
                        String string = sb.toString();
                        MobLog.getInstance().d("use time: " + (System.currentTimeMillis() - jCurrentTimeMillis), new Object[0]);
                        return string;
                    } catch (Throwable th) {
                        th = th;
                        bufferedReader = bufferedReader2;
                        v.a(bufferedReader, inputStreamReader2);
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (Throwable th3) {
                th = th3;
                inputStreamReader2 = null;
            }
        } else {
            StringBuilder sb2 = new StringBuilder();
            try {
                inputStreamReader = new InputStreamReader(connection.getErrorStream(), Charset.forName("utf-8"));
                try {
                    BufferedReader bufferedReader3 = new BufferedReader(inputStreamReader);
                    try {
                        for (String line2 = bufferedReader3.readLine(); line2 != null; line2 = bufferedReader3.readLine()) {
                            if (sb2.length() > 0) {
                                sb2.append('\n');
                            }
                            sb2.append(line2);
                        }
                        v.a(bufferedReader3, inputStreamReader);
                        connection.disconnect();
                        HashMap map3 = new HashMap();
                        map3.put(l.a("005h-flflfmfl"), sb2.toString());
                        map3.put(l.a("006ShkCkfkLfihk"), Integer.valueOf(responseCode));
                        throw new Throwable(HashonHelper.fromHashMap(map3));
                    } catch (Throwable th4) {
                        th = th4;
                        bufferedReader = bufferedReader3;
                        v.a(bufferedReader, inputStreamReader);
                        throw th;
                    }
                } catch (Throwable th5) {
                    th = th5;
                }
            } catch (Throwable th6) {
                th = th6;
                inputStreamReader = null;
            }
        }
    }

    @Deprecated
    public String httpPost(String str, ArrayList<KVPair<String>> arrayList, KVPair<String> kVPair, ArrayList<KVPair<String>> arrayList2, NetworkTimeOut networkTimeOut) throws Throwable {
        return httpPostNew(str, kvPairsToObjHashMap(arrayList), kvPairsToStrHashMap(arrayList2), networkTimeOut);
    }

    @Deprecated
    public String httpPostFiles(String str, ArrayList<KVPair<String>> arrayList, ArrayList<KVPair<String>> arrayList2, ArrayList<KVPair<String>> arrayList3, int i, NetworkTimeOut networkTimeOut) throws Throwable {
        final HashMap map = new HashMap();
        httpPost(str, arrayList, arrayList2, arrayList3, i, new HttpResponseCallback() { // from class: com.mob.tools.network.NetworkHelper.3
            @Override // com.mob.tools.network.HttpResponseCallback
            public void onResponse(HttpConnection httpConnection) throws Throwable {
                InputStreamReader inputStreamReader;
                BufferedReader bufferedReader;
                InputStreamReader inputStreamReader2;
                int responseCode = httpConnection.getResponseCode();
                BufferedReader bufferedReader2 = null;
                if (responseCode == 200 || responseCode < 300) {
                    StringBuilder sb = new StringBuilder();
                    try {
                        inputStreamReader = new InputStreamReader(httpConnection.getInputStream(), Charset.forName("utf-8"));
                        try {
                            bufferedReader = new BufferedReader(inputStreamReader);
                        } catch (Throwable th) {
                            th = th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        inputStreamReader = null;
                    }
                    try {
                        for (String line = bufferedReader.readLine(); line != null; line = bufferedReader.readLine()) {
                            if (sb.length() > 0) {
                                sb.append('\n');
                            }
                            sb.append(line);
                        }
                        v.a(bufferedReader, inputStreamReader);
                        map.put("resp", sb.toString());
                        return;
                    } catch (Throwable th3) {
                        th = th3;
                        bufferedReader2 = bufferedReader;
                        v.a(bufferedReader2, inputStreamReader);
                        throw th;
                    }
                }
                StringBuilder sb2 = new StringBuilder();
                try {
                    inputStreamReader2 = new InputStreamReader(httpConnection.getErrorStream(), Charset.forName("utf-8"));
                    try {
                        BufferedReader bufferedReader3 = new BufferedReader(inputStreamReader2);
                        try {
                            for (String line2 = bufferedReader3.readLine(); line2 != null; line2 = bufferedReader3.readLine()) {
                                if (sb2.length() > 0) {
                                    sb2.append('\n');
                                }
                                sb2.append(line2);
                            }
                            v.a(bufferedReader3, inputStreamReader2);
                            HashMap map2 = new HashMap();
                            map2.put(l.a("005hGflflfmfl"), sb2.toString());
                            map2.put(l.a("006Zhk;kfk(fihk"), Integer.valueOf(responseCode));
                            new HashonHelper();
                            throw new Throwable(HashonHelper.fromHashMap(map2));
                        } catch (Throwable th4) {
                            th = th4;
                            bufferedReader2 = bufferedReader3;
                            v.a(bufferedReader2, inputStreamReader2);
                            throw th;
                        }
                    } catch (Throwable th5) {
                        th = th5;
                    }
                } catch (Throwable th6) {
                    th = th6;
                    inputStreamReader2 = null;
                }
            }
        }, networkTimeOut);
        return (String) map.get("resp");
    }

    @Deprecated
    public String httpPostFilesChecked(String str, ArrayList<KVPair<String>> arrayList, byte[] bArr, ArrayList<KVPair<String>> arrayList2, int i, NetworkTimeOut networkTimeOut) throws Throwable {
        final HashMap map = new HashMap();
        httpPost(str, arrayList, bArr, arrayList2, i, new HttpResponseCallback() { // from class: com.mob.tools.network.NetworkHelper.4
            @Override // com.mob.tools.network.HttpResponseCallback
            public void onResponse(HttpConnection httpConnection) throws Throwable {
                InputStreamReader inputStreamReader;
                BufferedReader bufferedReader;
                InputStreamReader inputStreamReader2;
                int responseCode = httpConnection.getResponseCode();
                BufferedReader bufferedReader2 = null;
                if (responseCode == 200 || responseCode < 300) {
                    StringBuilder sb = new StringBuilder();
                    try {
                        inputStreamReader = new InputStreamReader(httpConnection.getInputStream(), Charset.forName("utf-8"));
                        try {
                            bufferedReader = new BufferedReader(inputStreamReader);
                        } catch (Throwable th) {
                            th = th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        inputStreamReader = null;
                    }
                    try {
                        for (String line = bufferedReader.readLine(); line != null; line = bufferedReader.readLine()) {
                            if (sb.length() > 0) {
                                sb.append('\n');
                            }
                            sb.append(line);
                        }
                        v.a(bufferedReader, inputStreamReader);
                        map.put("resp", sb.toString());
                        return;
                    } catch (Throwable th3) {
                        th = th3;
                        bufferedReader2 = bufferedReader;
                        v.a(bufferedReader2, inputStreamReader);
                        throw th;
                    }
                }
                StringBuilder sb2 = new StringBuilder();
                try {
                    inputStreamReader2 = new InputStreamReader(httpConnection.getErrorStream(), Charset.forName("utf-8"));
                    try {
                        BufferedReader bufferedReader3 = new BufferedReader(inputStreamReader2);
                        try {
                            for (String line2 = bufferedReader3.readLine(); line2 != null; line2 = bufferedReader3.readLine()) {
                                if (sb2.length() > 0) {
                                    sb2.append('\n');
                                }
                                sb2.append(line2);
                            }
                            v.a(bufferedReader3, inputStreamReader2);
                            HashMap map2 = new HashMap();
                            map2.put(l.a("005hYflflfmfl"), sb2.toString());
                            map2.put(l.a("006^hk8kfk?fihk"), Integer.valueOf(responseCode));
                            new HashonHelper();
                            throw new Throwable(HashonHelper.fromHashMap(map2));
                        } catch (Throwable th4) {
                            th = th4;
                            bufferedReader2 = bufferedReader3;
                            v.a(bufferedReader2, inputStreamReader2);
                            throw th;
                        }
                    } catch (Throwable th5) {
                        th = th5;
                    }
                } catch (Throwable th6) {
                    th = th6;
                    inputStreamReader2 = null;
                }
            }
        }, networkTimeOut);
        return (String) map.get("resp");
    }

    public String httpPostNew(String str, HashMap<String, Object> map, HashMap<String, String> map2, NetworkTimeOut networkTimeOut) throws Throwable {
        InputStream inputStream;
        OutputStream outputStream;
        Throwable th;
        InputStreamReader inputStreamReader;
        BufferedReader bufferedReader;
        InputStreamReader inputStreamReader2;
        BufferedReader bufferedReader2;
        BufferedReader bufferedReader3;
        InputStreamReader inputStreamReader3;
        long jCurrentTimeMillis = System.currentTimeMillis();
        MobLog.getInstance().d("hpt: " + str + "\nhd: " + map2, new Object[0]);
        HttpURLConnection connection = getConnection(str, networkTimeOut);
        connection.setDoOutput(true);
        setHeader(connection, map2);
        connection.setRequestProperty(l.a("010HgffmKgghek4fkfmBg"), "Keep-Alive");
        connection.setRequestProperty("Content-Type", l.a("033flliGfk3efkPfkfm1gn_gkjmhihihijmghfmflfhjmfifl2ihge]fmfeEhEfe"));
        StringPart stringPart = new StringPart();
        if (map != null) {
            stringPart.append(requestParamsToUrl(map));
        }
        connection.setFixedLengthStreamingMode((int) stringPart.b());
        connection.setInstanceFollowRedirects(this.instanceFollowRedirects);
        connection.connect();
        try {
            outputStream = connection.getOutputStream();
            try {
                InputStream inputStream2 = stringPart.toInputStream();
                try {
                    byte[] bArr = new byte[65536];
                    for (int i = inputStream2.read(bArr); i > 0; i = inputStream2.read(bArr)) {
                        outputStream.write(bArr, 0, i);
                    }
                    outputStream.flush();
                    int responseCode = connection.getResponseCode();
                    if (responseCode == 200 || responseCode < 300) {
                        StringBuilder sb = new StringBuilder();
                        try {
                            inputStreamReader2 = new InputStreamReader(connection.getInputStream(), Charset.forName("utf-8"));
                            try {
                                bufferedReader2 = new BufferedReader(inputStreamReader2);
                            } catch (Throwable th2) {
                                th = th2;
                                inputStreamReader = inputStreamReader2;
                                bufferedReader = null;
                                v.a(bufferedReader, inputStreamReader);
                                throw th;
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            inputStreamReader = null;
                        }
                        try {
                            for (String line = bufferedReader2.readLine(); line != null; line = bufferedReader2.readLine()) {
                                if (sb.length() > 0) {
                                    sb.append('\n');
                                }
                                sb.append(line);
                            }
                            v.a(bufferedReader2, inputStreamReader2);
                            String string = sb.toString();
                            connection.disconnect();
                            v.a(inputStream2, outputStream);
                            MobLog.getInstance().d("use time: " + (System.currentTimeMillis() - jCurrentTimeMillis), new Object[0]);
                            return string;
                        } catch (Throwable th4) {
                            th = th4;
                            inputStreamReader = inputStreamReader2;
                            bufferedReader = bufferedReader2;
                            v.a(bufferedReader, inputStreamReader);
                            throw th;
                        }
                    }
                    StringBuilder sb2 = new StringBuilder();
                    try {
                        inputStreamReader3 = new InputStreamReader(connection.getErrorStream(), Charset.forName("utf-8"));
                        try {
                            bufferedReader3 = new BufferedReader(inputStreamReader3);
                            try {
                                for (String line2 = bufferedReader3.readLine(); line2 != null; line2 = bufferedReader3.readLine()) {
                                    if (sb2.length() > 0) {
                                        sb2.append('\n');
                                    }
                                    sb2.append(line2);
                                }
                                v.a(bufferedReader3, inputStreamReader3);
                                HashMap map3 = new HashMap();
                                map3.put(l.a("005hFflflfmfl"), sb2.toString());
                                map3.put(l.a("006AhkNkfk)fihk"), Integer.valueOf(responseCode));
                                throw new Throwable(HashonHelper.fromHashMap(map3));
                            } catch (Throwable th5) {
                                th = th5;
                                v.a(bufferedReader3, inputStreamReader3);
                                throw th;
                            }
                        } catch (Throwable th6) {
                            th = th6;
                            bufferedReader3 = null;
                        }
                    } catch (Throwable th7) {
                        th = th7;
                        bufferedReader3 = null;
                        inputStreamReader3 = null;
                    }
                } catch (Throwable th8) {
                    th = th8;
                    inputStream = inputStream2;
                    connection.disconnect();
                    v.a(inputStream, outputStream);
                    MobLog.getInstance().d("use time: " + (System.currentTimeMillis() - jCurrentTimeMillis), new Object[0]);
                    throw th;
                }
            } catch (Throwable th9) {
                th = th9;
                inputStream = null;
            }
        } catch (Throwable th10) {
            th = th10;
            inputStream = null;
            outputStream = null;
        }
    }

    /* JADX WARN: Finally extract failed */
    public void httpPostWithBytes(String str, byte[] bArr, HashMap<String, String> map, int i, HttpResponseCallback httpResponseCallback, NetworkTimeOut networkTimeOut) throws Throwable {
        ByteArrayInputStream byteArrayInputStream;
        OutputStream outputStream;
        ByteArrayOutputStream byteArrayOutputStream;
        DataOutputStream dataOutputStream;
        byte[] bytes;
        long jCurrentTimeMillis = System.currentTimeMillis();
        MobLog.getInstance().d("hpt: " + str, new Object[0]);
        HttpURLConnection connection = getConnection(str, networkTimeOut);
        connection.setDoOutput(true);
        if (i >= 0) {
            connection.setChunkedStreamingMode(0);
        }
        setHeader(connection, map);
        connection.setRequestProperty(l.a("010Dgffm!gghekTfkfm_g"), "Keep-Alive");
        connection.setRequestProperty("Content-Type", "application/octet-stream");
        connection.setInstanceFollowRedirects(this.instanceFollowRedirects);
        connection.connect();
        try {
            outputStream = connection.getOutputStream();
            try {
                String strA = u.a();
                if (strA == null) {
                    strA = "";
                }
                bytes = strA.getBytes("utf-8");
                byteArrayOutputStream = new ByteArrayOutputStream();
            } catch (Throwable th) {
                th = th;
                byteArrayInputStream = null;
                byteArrayOutputStream = null;
                dataOutputStream = null;
                connection.disconnect();
                v.a(byteArrayInputStream, outputStream, dataOutputStream, byteArrayOutputStream);
                MobLog.getInstance().d("use time: " + (System.currentTimeMillis() - jCurrentTimeMillis), new Object[0]);
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            byteArrayInputStream = null;
            outputStream = null;
        }
        try {
            dataOutputStream = new DataOutputStream(byteArrayOutputStream);
            try {
                dataOutputStream.writeInt(bytes.length);
                dataOutputStream.write(bytes);
                dataOutputStream.write(bArr);
                dataOutputStream.flush();
                byteArrayInputStream = new ByteArrayInputStream(byteArrayOutputStream.toByteArray());
                try {
                    byte[] bArr2 = new byte[65536];
                    for (int i2 = byteArrayInputStream.read(bArr2); i2 > 0; i2 = byteArrayInputStream.read(bArr2)) {
                        outputStream.write(bArr2, 0, i2);
                    }
                    outputStream.flush();
                    if (httpResponseCallback != null) {
                        try {
                            httpResponseCallback.onResponse(new HttpConnectionImpl23(connection));
                            connection.disconnect();
                        } finally {
                        }
                    } else {
                        connection.disconnect();
                    }
                    connection.disconnect();
                    v.a(byteArrayInputStream, outputStream, dataOutputStream, byteArrayOutputStream);
                    MobLog.getInstance().d("use time: " + (System.currentTimeMillis() - jCurrentTimeMillis), new Object[0]);
                } catch (Throwable th3) {
                    th = th3;
                    connection.disconnect();
                    v.a(byteArrayInputStream, outputStream, dataOutputStream, byteArrayOutputStream);
                    MobLog.getInstance().d("use time: " + (System.currentTimeMillis() - jCurrentTimeMillis), new Object[0]);
                    throw th;
                }
            } catch (Throwable th4) {
                th = th4;
                byteArrayInputStream = null;
            }
        } catch (Throwable th5) {
            th = th5;
            byteArrayInputStream = null;
            dataOutputStream = null;
            connection.disconnect();
            v.a(byteArrayInputStream, outputStream, dataOutputStream, byteArrayOutputStream);
            MobLog.getInstance().d("use time: " + (System.currentTimeMillis() - jCurrentTimeMillis), new Object[0]);
            throw th;
        }
    }

    @Deprecated
    public String httpPut(String str, ArrayList<KVPair<String>> arrayList, KVPair<String> kVPair, ArrayList<KVPair<String>> arrayList2, NetworkTimeOut networkTimeOut) throws Throwable {
        return httpPut(str, kvPairsToObjHashMap(arrayList), kVPair, arrayList2, networkTimeOut, null);
    }

    @Deprecated
    public String jsonPost(String str, ArrayList<KVPair<String>> arrayList, ArrayList<KVPair<String>> arrayList2, NetworkTimeOut networkTimeOut) throws Throwable {
        final HashMap map = new HashMap();
        jsonPost(str, arrayList, arrayList2, networkTimeOut, new HttpResponseCallback() { // from class: com.mob.tools.network.NetworkHelper.2
            @Override // com.mob.tools.network.HttpResponseCallback
            public void onResponse(HttpConnection httpConnection) throws Throwable {
                InputStreamReader inputStreamReader;
                InputStreamReader inputStreamReader2;
                int responseCode = httpConnection.getResponseCode();
                BufferedReader bufferedReader = null;
                if (responseCode == 200 || responseCode == 201) {
                    StringBuilder sb = new StringBuilder();
                    try {
                        inputStreamReader = new InputStreamReader(httpConnection.getInputStream(), Charset.forName("utf-8"));
                        try {
                            BufferedReader bufferedReader2 = new BufferedReader(inputStreamReader);
                            try {
                                for (String line = bufferedReader2.readLine(); line != null; line = bufferedReader2.readLine()) {
                                    if (sb.length() > 0) {
                                        sb.append('\n');
                                    }
                                    sb.append(line);
                                }
                                v.a(bufferedReader2, inputStreamReader);
                                map.put(l.a("003LflVhXhk"), sb.toString());
                            } catch (Throwable th) {
                                th = th;
                                bufferedReader = bufferedReader2;
                                v.a(bufferedReader, inputStreamReader);
                                throw th;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        inputStreamReader = null;
                    }
                } else {
                    StringBuilder sb2 = new StringBuilder();
                    try {
                        inputStreamReader2 = new InputStreamReader(httpConnection.getErrorStream(), Charset.forName("utf-8"));
                        try {
                            BufferedReader bufferedReader3 = new BufferedReader(inputStreamReader2);
                            try {
                                for (String line2 = bufferedReader3.readLine(); line2 != null; line2 = bufferedReader3.readLine()) {
                                    if (sb2.length() > 0) {
                                        sb2.append('\n');
                                    }
                                    sb2.append(line2);
                                }
                                v.a(bufferedReader3, inputStreamReader2);
                                HashMap map2 = new HashMap();
                                map2.put(l.a("005h)flflfmfl"), sb2.toString());
                                map2.put(l.a("006.hk7kfkHfihk"), Integer.valueOf(responseCode));
                                new HashonHelper();
                                throw new Throwable(HashonHelper.fromHashMap(map2));
                            } catch (Throwable th4) {
                                th = th4;
                                bufferedReader = bufferedReader3;
                                v.a(bufferedReader, inputStreamReader2);
                                throw th;
                            }
                        } catch (Throwable th5) {
                            th = th5;
                        }
                    } catch (Throwable th6) {
                        th = th6;
                        inputStreamReader2 = null;
                    }
                }
            }
        });
        if (map.containsKey(l.a("003Lfl*h.hk"))) {
            return (String) map.get(l.a("003]fl5hShk"));
        }
        return null;
    }

    @Deprecated
    public void rawGet(String str, ArrayList<KVPair<String>> arrayList, RawNetworkCallback rawNetworkCallback, NetworkTimeOut networkTimeOut) throws Throwable {
        rawGet(str, kvPairsToStrHashMap(arrayList), rawNetworkCallback, networkTimeOut);
    }

    @Deprecated
    public void rawPost(String str, ArrayList<KVPair<String>> arrayList, HTTPPart hTTPPart, HttpResponseCallback httpResponseCallback, NetworkTimeOut networkTimeOut) throws Throwable {
        rawPost(str, arrayList, hTTPPart, 0, httpResponseCallback, networkTimeOut);
    }

    public String downloadCache(Context context, String str, String str2, boolean z, NetworkTimeOut networkTimeOut, FileDownloadListener fileDownloadListener) throws Throwable {
        InputStreamReader inputStreamReader;
        BufferedReader bufferedReader;
        BufferedReader bufferedReader2;
        String string;
        String strMD5;
        InputStream inputStream;
        FileOutputStream fileOutputStream;
        byte[] bArr;
        int i;
        List<String> list;
        int iLastIndexOf;
        List<String> list2;
        long jCurrentTimeMillis = System.currentTimeMillis();
        MobLog.getInstance().i("downloading: " + str);
        if (z) {
            File file = new File(ResHelper.getCachePath(context, str2), Data.MD5(str));
            if (z && file.exists()) {
                MobLog.getInstance().i("use time: " + (System.currentTimeMillis() - jCurrentTimeMillis));
                if (fileDownloadListener != null) {
                    fileDownloadListener.onProgress(100, file.length(), file.length());
                }
                return file.getAbsolutePath();
            }
        }
        HttpURLConnection connection = getConnection(str, networkTimeOut);
        connection.setInstanceFollowRedirects(this.instanceFollowRedirects);
        connection.connect();
        int responseCode = connection.getResponseCode();
        if (responseCode != 200) {
            if (isRedirects(connection)) {
                return downloadCache(context, connection.getHeaderField(l.a("008PhgfmVefk+fkfm]g")), str2, z, networkTimeOut, fileDownloadListener);
            }
            StringBuilder sb = new StringBuilder();
            try {
                inputStreamReader = new InputStreamReader(connection.getErrorStream(), Charset.forName("utf-8"));
                try {
                    bufferedReader2 = new BufferedReader(inputStreamReader);
                } catch (Throwable th) {
                    th = th;
                    bufferedReader = null;
                }
            } catch (Throwable th2) {
                th = th2;
                inputStreamReader = null;
                bufferedReader = null;
            }
            try {
                for (String line = bufferedReader2.readLine(); line != null; line = bufferedReader2.readLine()) {
                    if (sb.length() > 0) {
                        sb.append('\n');
                    }
                    sb.append(line);
                }
                v.a(bufferedReader2, inputStreamReader);
                connection.disconnect();
                HashMap map = new HashMap();
                map.put(l.a("005h+flflfmfl"), sb.toString());
                map.put(l.a("006_hkDkfk(fihk"), Integer.valueOf(responseCode));
                new HashonHelper();
                throw new Throwable(HashonHelper.fromHashMap(map));
            } catch (Throwable th3) {
                th = th3;
                bufferedReader = bufferedReader2;
                v.a(bufferedReader, inputStreamReader);
                throw th;
            }
        }
        Map<String, List<String>> headerFields = connection.getHeaderFields();
        if (headerFields == null || (list2 = headerFields.get(Headers.KEY_CONTENT_DISPOSITION)) == null || list2.size() <= 0) {
            string = null;
        } else {
            string = null;
            for (String str3 : list2.get(0).split(";")) {
                if (str3.trim().startsWith("filename")) {
                    String str4 = str3.split(ContainerUtils.KEY_VALUE_DELIMITER)[1];
                    string = (str4.startsWith("\"") && str4.endsWith("\"")) ? str4.substring(1, str4.length() - 1) : str4;
                }
            }
        }
        if (string == null) {
            strMD5 = Data.MD5(str);
            if (headerFields != null && (list = headerFields.get("Content-Type")) != null && list.size() > 0) {
                String str5 = list.get(0);
                String strTrim = str5 == null ? "" : str5.trim();
                if (strTrim.startsWith("image/")) {
                    String strSubstring = strTrim.substring(6);
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(strMD5);
                    sb2.append(".");
                    if ("jpeg".equals(strSubstring)) {
                        strSubstring = "jpg";
                    }
                    sb2.append(strSubstring);
                    string = sb2.toString();
                } else {
                    int iLastIndexOf2 = str.lastIndexOf(47);
                    String strSubstring2 = iLastIndexOf2 > 0 ? str.substring(iLastIndexOf2 + 1) : null;
                    if (strSubstring2 != null && strSubstring2.length() > 0 && (iLastIndexOf = strSubstring2.lastIndexOf(46)) > 0 && strSubstring2.length() - iLastIndexOf < 10) {
                        string = strMD5 + strSubstring2.substring(iLastIndexOf);
                    }
                }
                strMD5 = string;
            }
        } else {
            strMD5 = string;
        }
        File file2 = new File(ResHelper.getCachePath(context, str2), strMD5);
        if (z && file2.exists()) {
            connection.disconnect();
            MobLog.getInstance().i("use time: " + (System.currentTimeMillis() - jCurrentTimeMillis));
            if (fileDownloadListener != null) {
                fileDownloadListener.onProgress(100, file2.length(), file2.length());
            }
            return file2.getAbsolutePath();
        }
        if (!file2.getParentFile().exists()) {
            file2.getParentFile().mkdirs();
        }
        if (file2.exists()) {
            file2.delete();
        }
        if (fileDownloadListener != null) {
            try {
                if (fileDownloadListener.isCanceled()) {
                    if (!file2.exists()) {
                        return null;
                    }
                    file2.delete();
                    return null;
                }
            } finally {
                if (file2.exists()) {
                    file2.delete();
                }
            }
        }
        try {
            InputStream inputStream2 = connection.getInputStream();
            try {
                int contentLength = connection.getContentLength();
                FileOutputStream fileOutputStream2 = new FileOutputStream(file2);
                try {
                    byte[] bArr2 = new byte[1024];
                    int i2 = inputStream2.read(bArr2);
                    int i3 = 0;
                    while (true) {
                        if (i2 <= 0) {
                            fileOutputStream = fileOutputStream2;
                            break;
                        }
                        fileOutputStream2.write(bArr2, 0, i2);
                        int i4 = i3 + i2;
                        if (fileDownloadListener != null) {
                            fileOutputStream = fileOutputStream2;
                            bArr = bArr2;
                            i = i4;
                            try {
                                fileDownloadListener.onProgress(contentLength <= 0 ? 100 : (i4 * 100) / contentLength, i4, contentLength);
                                if (fileDownloadListener.isCanceled()) {
                                    break;
                                }
                            } catch (Throwable th4) {
                                th = th4;
                                inputStream = inputStream2;
                                v.a(inputStream, fileOutputStream);
                                throw th;
                            }
                        } else {
                            bArr = bArr2;
                            i = i4;
                            fileOutputStream = fileOutputStream2;
                        }
                        i2 = inputStream2.read(bArr);
                        bArr2 = bArr;
                        fileOutputStream2 = fileOutputStream;
                        i3 = i;
                    }
                    if (fileDownloadListener != null) {
                        if (fileDownloadListener.isCanceled()) {
                            fileOutputStream.flush();
                            v.a(inputStream2, fileOutputStream);
                            return null;
                        }
                        fileDownloadListener.onProgress(100, file2.length(), file2.length());
                    }
                    fileOutputStream.flush();
                    v.a(inputStream2, fileOutputStream);
                    connection.disconnect();
                    MobLog.getInstance().i("use time: " + (System.currentTimeMillis() - jCurrentTimeMillis));
                    return file2.getAbsolutePath();
                } catch (Throwable th5) {
                    th = th5;
                    fileOutputStream = fileOutputStream2;
                }
            } catch (Throwable th6) {
                th = th6;
                fileOutputStream = null;
            }
        } catch (Throwable th7) {
            th = th7;
            inputStream = null;
            fileOutputStream = null;
        }
    }

    public String httpGet(String str, HashMap<String, Object> map, HashMap<String, String> map2) throws Throwable {
        NetworkTimeOut networkTimeOut = new NetworkTimeOut();
        networkTimeOut.readTimout = 30000;
        networkTimeOut.connectionTimeout = 10000;
        return httpGetNew(str, map, map2, networkTimeOut);
    }

    @Deprecated
    public void httpPost(String str, ArrayList<KVPair<String>> arrayList, ArrayList<KVPair<String>> arrayList2, ArrayList<KVPair<String>> arrayList3, int i, HttpResponseCallback httpResponseCallback, NetworkTimeOut networkTimeOut) throws Throwable {
        HTTPPart textPostHTTPPart;
        OutputStream outputStream;
        long jCurrentTimeMillis = System.currentTimeMillis();
        MobLog.getInstance().i("httpPost: " + str);
        HttpURLConnection connection = getConnection(str, networkTimeOut);
        connection.setDoOutput(true);
        connection.setRequestProperty(l.a("010Rgffm+gghekJfkfm_g"), "Keep-Alive");
        if (arrayList2 == null || arrayList2.size() <= 0) {
            textPostHTTPPart = getTextPostHTTPPart(connection, str, arrayList);
            connection.setFixedLengthStreamingMode((int) textPostHTTPPart.b());
        } else {
            textPostHTTPPart = getFilePostHTTPPart(connection, str, arrayList, arrayList2);
            if (i >= 0) {
                connection.setChunkedStreamingMode(i);
            }
        }
        if (arrayList3 != null) {
            for (KVPair<String> kVPair : arrayList3) {
                connection.setRequestProperty(kVPair.name, kVPair.value);
            }
        }
        connection.setInstanceFollowRedirects(this.instanceFollowRedirects);
        connection.connect();
        InputStream inputStream = null;
        try {
            outputStream = connection.getOutputStream();
            try {
                inputStream = textPostHTTPPart.toInputStream();
                byte[] bArr = new byte[65536];
                for (int i2 = inputStream.read(bArr); i2 > 0; i2 = inputStream.read(bArr)) {
                    outputStream.write(bArr, 0, i2);
                }
                outputStream.flush();
                v.a(inputStream, outputStream);
                if (httpResponseCallback != null) {
                    try {
                        httpResponseCallback.onResponse(new HttpConnectionImpl23(connection));
                        connection.disconnect();
                    } finally {
                    }
                }
                MobLog.getInstance().i("use time: " + (System.currentTimeMillis() - jCurrentTimeMillis));
            } catch (Throwable th) {
                th = th;
                v.a(inputStream, outputStream);
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            outputStream = null;
        }
    }

    @Deprecated
    public String httpPut(String str, HashMap<String, Object> map, KVPair<String> kVPair, ArrayList<KVPair<String>> arrayList, NetworkTimeOut networkTimeOut, OnReadListener onReadListener) throws Throwable {
        OutputStream outputStream;
        InputStreamReader inputStreamReader;
        InputStreamReader inputStreamReader2;
        long jCurrentTimeMillis = System.currentTimeMillis();
        MobLog.getInstance().i("httpPut: " + str);
        if (map != null) {
            String strRequestParamsToUrl = requestParamsToUrl(map);
            if (strRequestParamsToUrl.length() > 0) {
                str = str + "?" + strRequestParamsToUrl;
            }
        }
        HttpURLConnection connection = getConnection(str, networkTimeOut);
        connection.setDoOutput(true);
        connection.setChunkedStreamingMode(0);
        connection.setRequestMethod("PUT");
        connection.setRequestProperty("Content-Type", "application/octet-stream");
        setHeader(connection, kvPairsToStrHashMap(arrayList));
        connection.setInstanceFollowRedirects(this.instanceFollowRedirects);
        connection.connect();
        Closeable closeable = null;
        try {
            outputStream = connection.getOutputStream();
            try {
                FilePart filePart = new FilePart();
                if (onReadListener != null) {
                    filePart.setOnReadListener(onReadListener);
                }
                filePart.setFile(kVPair.value);
                InputStream inputStream = filePart.toInputStream();
                try {
                    byte[] bArr = new byte[65536];
                    for (int i = inputStream.read(bArr); i > 0; i = inputStream.read(bArr)) {
                        outputStream.write(bArr, 0, i);
                    }
                    outputStream.flush();
                    v.a(inputStream, outputStream);
                    int responseCode = connection.getResponseCode();
                    if (responseCode == 200 || responseCode == 201) {
                        StringBuilder sb = new StringBuilder();
                        try {
                            inputStreamReader = new InputStreamReader(connection.getInputStream(), Charset.forName("utf-8"));
                            try {
                                BufferedReader bufferedReader = new BufferedReader(inputStreamReader);
                                try {
                                    for (String line = bufferedReader.readLine(); line != null; line = bufferedReader.readLine()) {
                                        if (sb.length() > 0) {
                                            sb.append('\n');
                                        }
                                        sb.append(line);
                                    }
                                    v.a(bufferedReader, inputStreamReader);
                                    connection.disconnect();
                                    String string = sb.toString();
                                    MobLog.getInstance().i("use time: " + (System.currentTimeMillis() - jCurrentTimeMillis));
                                    return string;
                                } catch (Throwable th) {
                                    th = th;
                                    closeable = bufferedReader;
                                    v.a(closeable, inputStreamReader);
                                    throw th;
                                }
                            } catch (Throwable th2) {
                                th = th2;
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            inputStreamReader = null;
                        }
                    } else {
                        StringBuilder sb2 = new StringBuilder();
                        try {
                            inputStreamReader2 = new InputStreamReader(connection.getErrorStream(), Charset.forName("utf-8"));
                            try {
                                BufferedReader bufferedReader2 = new BufferedReader(inputStreamReader2);
                                try {
                                    for (String line2 = bufferedReader2.readLine(); line2 != null; line2 = bufferedReader2.readLine()) {
                                        if (sb2.length() > 0) {
                                            sb2.append('\n');
                                        }
                                        sb2.append(line2);
                                    }
                                    v.a(bufferedReader2, inputStreamReader2);
                                    HashMap map2 = new HashMap();
                                    map2.put(l.a("005h*flflfmfl"), sb2.toString());
                                    map2.put(l.a("0069hk%kfk5fihk"), Integer.valueOf(responseCode));
                                    new HashonHelper();
                                    throw new Throwable(HashonHelper.fromHashMap(map2));
                                } catch (Throwable th4) {
                                    th = th4;
                                    closeable = bufferedReader2;
                                    v.a(closeable, inputStreamReader2);
                                    throw th;
                                }
                            } catch (Throwable th5) {
                                th = th5;
                            }
                        } catch (Throwable th6) {
                            th = th6;
                            inputStreamReader2 = null;
                        }
                    }
                } catch (Throwable th7) {
                    th = th7;
                    closeable = inputStream;
                    v.a(closeable, outputStream);
                    throw th;
                }
            } catch (Throwable th8) {
                th = th8;
            }
        } catch (Throwable th9) {
            th = th9;
            outputStream = null;
        }
    }

    @Deprecated
    public void rawGet(String str, ArrayList<KVPair<String>> arrayList, HttpResponseCallback httpResponseCallback, NetworkTimeOut networkTimeOut) throws Throwable {
        rawGet(str, kvPairsToStrHashMap(arrayList), httpResponseCallback, networkTimeOut);
    }

    @Deprecated
    public void rawPost(String str, ArrayList<KVPair<String>> arrayList, HTTPPart hTTPPart, int i, HttpResponseCallback httpResponseCallback, NetworkTimeOut networkTimeOut) throws Throwable {
        rawPost(str, kvPairsToStrHashMap(arrayList), hTTPPart, 0, httpResponseCallback, networkTimeOut);
    }

    public void rawGet(String str, RawNetworkCallback rawNetworkCallback, NetworkTimeOut networkTimeOut) throws Throwable {
        rawGet(str, new HashMap<>(), rawNetworkCallback, networkTimeOut);
    }

    public void rawPost(String str, HashMap<String, String> map, HTTPPart hTTPPart, int i, HttpResponseCallback httpResponseCallback, NetworkTimeOut networkTimeOut) throws Throwable {
        OutputStream outputStream;
        long jCurrentTimeMillis = System.currentTimeMillis();
        MobLog.getInstance().d("hptr: " + str, new Object[0]);
        HttpURLConnection connection = getConnection(str, networkTimeOut);
        connection.setDoOutput(true);
        if (i >= 0) {
            connection.setChunkedStreamingMode(0);
        }
        setHeader(connection, map);
        connection.setInstanceFollowRedirects(this.instanceFollowRedirects);
        connection.connect();
        InputStream inputStream = null;
        try {
            outputStream = connection.getOutputStream();
            try {
                inputStream = hTTPPart.toInputStream();
                byte[] bArr = new byte[65536];
                for (int i2 = inputStream.read(bArr); i2 > 0; i2 = inputStream.read(bArr)) {
                    outputStream.write(bArr, 0, i2);
                }
                outputStream.flush();
                v.a(inputStream, outputStream);
                if (httpResponseCallback != null) {
                    try {
                        httpResponseCallback.onResponse(new HttpConnectionImpl23(connection));
                        connection.disconnect();
                    } finally {
                    }
                }
                MobLog.getInstance().d("use time: " + (System.currentTimeMillis() - jCurrentTimeMillis), new Object[0]);
            } catch (Throwable th) {
                th = th;
                v.a(inputStream, outputStream);
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            outputStream = null;
        }
    }

    public void rawGet(String str, HashMap<String, String> map, RawNetworkCallback rawNetworkCallback, NetworkTimeOut networkTimeOut) throws Throwable {
        InputStreamReader inputStreamReader;
        BufferedReader bufferedReader;
        long jCurrentTimeMillis = System.currentTimeMillis();
        MobLog.getInstance().d("rawGet: " + str, new Object[0]);
        HttpURLConnection connection = getConnection(str, networkTimeOut);
        setHeader(connection, map);
        connection.setInstanceFollowRedirects(this.instanceFollowRedirects);
        connection.connect();
        int responseCode = connection.getResponseCode();
        if (responseCode == 200) {
            if (rawNetworkCallback != null) {
                InputStream inputStream = connection.getInputStream();
                try {
                    rawNetworkCallback.onResponse(inputStream);
                    v.a(inputStream);
                    connection.disconnect();
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        v.a(inputStream);
                        connection.disconnect();
                        throw th2;
                    }
                }
            } else {
                connection.disconnect();
            }
            MobLog.getInstance().d("use time: " + (System.currentTimeMillis() - jCurrentTimeMillis), new Object[0]);
            return;
        }
        if (isRedirects(connection)) {
            rawGet(connection.getHeaderField(l.a("008:hgfm+efk3fkfm.g")), new HashMap<>(), rawNetworkCallback, networkTimeOut);
            return;
        }
        StringBuilder sb = new StringBuilder();
        BufferedReader bufferedReader2 = null;
        try {
            inputStreamReader = new InputStreamReader(connection.getErrorStream(), Charset.forName("utf-8"));
            try {
                bufferedReader = new BufferedReader(inputStreamReader);
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (Throwable th4) {
            th = th4;
            inputStreamReader = null;
        }
        try {
            for (String line = bufferedReader.readLine(); line != null; line = bufferedReader.readLine()) {
                if (sb.length() > 0) {
                    sb.append('\n');
                }
                sb.append(line);
            }
            v.a(bufferedReader, inputStreamReader);
            connection.disconnect();
            HashMap map2 = new HashMap();
            map2.put(l.a("005hKflflfmfl"), sb.toString());
            map2.put(l.a("006'hk7kfk1fihk"), Integer.valueOf(responseCode));
            throw new Throwable(HashonHelper.fromHashMap(map2));
        } catch (Throwable th5) {
            th = th5;
            bufferedReader2 = bufferedReader;
            v.a(bufferedReader2, inputStreamReader);
            throw th;
        }
    }

    @Deprecated
    private void jsonPost(String str, ArrayList<KVPair<String>> arrayList, ArrayList<KVPair<String>> arrayList2, NetworkTimeOut networkTimeOut, HttpResponseCallback httpResponseCallback) throws Throwable {
        HashMap<String, Object> map = new HashMap<>();
        for (KVPair<String> kVPair : arrayList) {
            map.put(kVPair.name, kVPair.value);
        }
        jsonPost(str, map, arrayList2, networkTimeOut, httpResponseCallback);
    }

    @Deprecated
    public void jsonPost(String str, HashMap<String, Object> map, ArrayList<KVPair<String>> arrayList, NetworkTimeOut networkTimeOut, HttpResponseCallback httpResponseCallback) throws Throwable {
        OutputStream outputStream;
        long jCurrentTimeMillis = System.currentTimeMillis();
        MobLog.getInstance().i("jsonPost: " + str);
        HttpURLConnection connection = getConnection(str, networkTimeOut);
        connection.setDoOutput(true);
        connection.setChunkedStreamingMode(0);
        connection.setRequestProperty("content-type", "application/json");
        if (arrayList != null) {
            for (KVPair<String> kVPair : arrayList) {
                connection.setRequestProperty(kVPair.name, kVPair.value);
            }
        }
        StringPart stringPart = new StringPart();
        if (map != null) {
            new HashonHelper();
            stringPart.append(HashonHelper.fromHashMap(map));
        }
        connection.setInstanceFollowRedirects(this.instanceFollowRedirects);
        connection.connect();
        InputStream inputStream = null;
        try {
            outputStream = connection.getOutputStream();
            try {
                inputStream = stringPart.toInputStream();
                byte[] bArr = new byte[65536];
                for (int i = inputStream.read(bArr); i > 0; i = inputStream.read(bArr)) {
                    outputStream.write(bArr, 0, i);
                }
                outputStream.flush();
                v.a(inputStream, outputStream);
                if (httpResponseCallback != null) {
                    try {
                        httpResponseCallback.onResponse(new HttpConnectionImpl23(connection));
                        connection.disconnect();
                    } finally {
                    }
                }
                MobLog.getInstance().i("use time: " + (System.currentTimeMillis() - jCurrentTimeMillis));
            } catch (Throwable th) {
                th = th;
                v.a(inputStream, outputStream);
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            outputStream = null;
        }
    }

    @Deprecated
    public void rawPost(String str, ArrayList<KVPair<String>> arrayList, HTTPPart hTTPPart, RawNetworkCallback rawNetworkCallback, NetworkTimeOut networkTimeOut) throws Throwable {
        OutputStream outputStream;
        InputStreamReader inputStreamReader;
        long jCurrentTimeMillis = System.currentTimeMillis();
        MobLog.getInstance().i("rawpost: " + str);
        HttpURLConnection connection = getConnection(str, networkTimeOut);
        connection.setDoOutput(true);
        connection.setChunkedStreamingMode(0);
        if (arrayList != null) {
            for (KVPair<String> kVPair : arrayList) {
                connection.setRequestProperty(kVPair.name, kVPair.value);
            }
        }
        connection.setInstanceFollowRedirects(this.instanceFollowRedirects);
        connection.connect();
        Closeable closeable = null;
        try {
            outputStream = connection.getOutputStream();
            try {
                InputStream inputStream = hTTPPart.toInputStream();
                try {
                    byte[] bArr = new byte[65536];
                    for (int i = inputStream.read(bArr); i > 0; i = inputStream.read(bArr)) {
                        outputStream.write(bArr, 0, i);
                    }
                    outputStream.flush();
                    v.a(inputStream, outputStream);
                    int responseCode = connection.getResponseCode();
                    if (responseCode == 200) {
                        if (rawNetworkCallback != null) {
                            InputStream inputStream2 = connection.getInputStream();
                            try {
                                rawNetworkCallback.onResponse(inputStream2);
                                v.a(inputStream2);
                                connection.disconnect();
                            } finally {
                            }
                        } else {
                            connection.disconnect();
                        }
                        MobLog.getInstance().i("use time: " + (System.currentTimeMillis() - jCurrentTimeMillis));
                        return;
                    }
                    StringBuilder sb = new StringBuilder();
                    try {
                        inputStreamReader = new InputStreamReader(connection.getErrorStream(), Charset.forName("utf-8"));
                        try {
                            BufferedReader bufferedReader = new BufferedReader(inputStreamReader);
                            try {
                                for (String line = bufferedReader.readLine(); line != null; line = bufferedReader.readLine()) {
                                    if (sb.length() > 0) {
                                        sb.append('\n');
                                    }
                                    sb.append(line);
                                }
                                v.a(bufferedReader, inputStreamReader);
                                connection.disconnect();
                                HashMap map = new HashMap();
                                map.put(l.a("005h$flflfmfl"), sb.toString());
                                map.put(l.a("006^hk>kfkFfihk"), Integer.valueOf(responseCode));
                                new HashonHelper();
                                throw new Throwable(HashonHelper.fromHashMap(map));
                            } catch (Throwable th) {
                                th = th;
                                closeable = bufferedReader;
                                v.a(closeable, inputStreamReader);
                                throw th;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        inputStreamReader = null;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    closeable = inputStream;
                    v.a(closeable, outputStream);
                    throw th;
                }
            } catch (Throwable th5) {
                th = th5;
            }
        } catch (Throwable th6) {
            th = th6;
            outputStream = null;
        }
    }

    @Deprecated
    public void httpPost(String str, ArrayList<KVPair<String>> arrayList, byte[] bArr, ArrayList<KVPair<String>> arrayList2, int i, HttpResponseCallback httpResponseCallback, NetworkTimeOut networkTimeOut) throws Throwable {
        HTTPPart textPostHTTPPart;
        OutputStream outputStream;
        long jCurrentTimeMillis = System.currentTimeMillis();
        MobLog.getInstance().i("httpPost: " + str);
        HttpURLConnection connection = getConnection(str, networkTimeOut);
        connection.setDoOutput(true);
        connection.setRequestProperty(l.a("010ZgffmNgghek_fkfmXg"), "Keep-Alive");
        if (bArr != null && bArr.length > 0) {
            textPostHTTPPart = getDataPostHttpPart(connection, str, bArr);
            if (i >= 0) {
                connection.setChunkedStreamingMode(i);
            }
        } else {
            textPostHTTPPart = getTextPostHTTPPart(connection, str, arrayList);
            connection.setFixedLengthStreamingMode((int) textPostHTTPPart.b());
        }
        if (arrayList2 != null) {
            for (KVPair<String> kVPair : arrayList2) {
                connection.setRequestProperty(kVPair.name, kVPair.value);
            }
        }
        connection.setInstanceFollowRedirects(this.instanceFollowRedirects);
        connection.connect();
        InputStream inputStream = null;
        try {
            outputStream = connection.getOutputStream();
            try {
                inputStream = textPostHTTPPart.toInputStream();
                byte[] bArr2 = new byte[65536];
                for (int i2 = inputStream.read(bArr2); i2 > 0; i2 = inputStream.read(bArr2)) {
                    outputStream.write(bArr2, 0, i2);
                }
                outputStream.flush();
                v.a(inputStream, outputStream);
                if (httpResponseCallback != null) {
                    try {
                        httpResponseCallback.onResponse(new HttpConnectionImpl23(connection));
                        connection.disconnect();
                    } finally {
                    }
                }
                MobLog.getInstance().i("use time: " + (System.currentTimeMillis() - jCurrentTimeMillis));
            } catch (Throwable th) {
                th = th;
                v.a(inputStream, outputStream);
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            outputStream = null;
        }
    }

    public void rawGet(String str, HttpResponseCallback httpResponseCallback, NetworkTimeOut networkTimeOut) throws Throwable {
        rawGet(str, new HashMap<>(), httpResponseCallback, networkTimeOut);
    }

    public void rawGet(String str, HashMap<String, String> map, HttpResponseCallback httpResponseCallback, NetworkTimeOut networkTimeOut) throws Throwable {
        long jCurrentTimeMillis = System.currentTimeMillis();
        MobLog.getInstance().d("rawGet: " + str, new Object[0]);
        HttpURLConnection connection = getConnection(str, networkTimeOut);
        setHeader(connection, map);
        connection.setInstanceFollowRedirects(this.instanceFollowRedirects);
        connection.connect();
        if (isRedirects(connection)) {
            rawGet(connection.getHeaderField(l.a("008Lhgfm(efkLfkfm-g")), new HashMap<>(), httpResponseCallback, networkTimeOut);
        } else if (httpResponseCallback != null) {
            try {
                httpResponseCallback.onResponse(new HttpConnectionImpl23(connection));
                connection.disconnect();
            } finally {
            }
        }
        MobLog.getInstance().d("use time: " + (System.currentTimeMillis() - jCurrentTimeMillis), new Object[0]);
    }

    @Deprecated
    public String httpPost(String str, ArrayList<KVPair<String>> arrayList, int i, NetworkTimeOut networkTimeOut) throws Throwable {
        final HashMap map = new HashMap();
        httpPost(str, arrayList, i, new HttpResponseCallback() { // from class: com.mob.tools.network.NetworkHelper.5
            @Override // com.mob.tools.network.HttpResponseCallback
            public void onResponse(HttpConnection httpConnection) throws Throwable {
                InputStreamReader inputStreamReader;
                BufferedReader bufferedReader;
                InputStreamReader inputStreamReader2;
                int responseCode = httpConnection.getResponseCode();
                BufferedReader bufferedReader2 = null;
                if (responseCode == 200 || responseCode < 300) {
                    StringBuilder sb = new StringBuilder();
                    try {
                        inputStreamReader = new InputStreamReader(httpConnection.getInputStream(), Charset.forName("utf-8"));
                        try {
                            bufferedReader = new BufferedReader(inputStreamReader);
                        } catch (Throwable th) {
                            th = th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        inputStreamReader = null;
                    }
                    try {
                        for (String line = bufferedReader.readLine(); line != null; line = bufferedReader.readLine()) {
                            if (sb.length() > 0) {
                                sb.append('\n');
                            }
                            sb.append(line);
                        }
                        v.a(bufferedReader, inputStreamReader);
                        map.put("resp", sb.toString());
                        return;
                    } catch (Throwable th3) {
                        th = th3;
                        bufferedReader2 = bufferedReader;
                        v.a(bufferedReader2, inputStreamReader);
                        throw th;
                    }
                }
                StringBuilder sb2 = new StringBuilder();
                try {
                    inputStreamReader2 = new InputStreamReader(httpConnection.getErrorStream(), Charset.forName("utf-8"));
                    try {
                        BufferedReader bufferedReader3 = new BufferedReader(inputStreamReader2);
                        try {
                            for (String line2 = bufferedReader3.readLine(); line2 != null; line2 = bufferedReader3.readLine()) {
                                if (sb2.length() > 0) {
                                    sb2.append('\n');
                                }
                                sb2.append(line2);
                            }
                            v.a(bufferedReader3, inputStreamReader2);
                            HashMap map2 = new HashMap();
                            map2.put(l.a("005hLflflfmfl"), sb2.toString());
                            map2.put(l.a("006.hk,kfk,fihk"), Integer.valueOf(responseCode));
                            new HashonHelper();
                            throw new Throwable(HashonHelper.fromHashMap(map2));
                        } catch (Throwable th4) {
                            th = th4;
                            bufferedReader2 = bufferedReader3;
                            v.a(bufferedReader2, inputStreamReader2);
                            throw th;
                        }
                    } catch (Throwable th5) {
                        th = th5;
                    }
                } catch (Throwable th6) {
                    th = th6;
                    inputStreamReader2 = null;
                }
            }
        }, networkTimeOut);
        return (String) map.get("resp");
    }

    @Deprecated
    public void httpPost(String str, ArrayList<KVPair<String>> arrayList, int i, HttpResponseCallback httpResponseCallback, NetworkTimeOut networkTimeOut) throws Throwable {
        OutputStream outputStream;
        long jCurrentTimeMillis = System.currentTimeMillis();
        MobLog.getInstance().i("httpPost: " + str);
        HttpURLConnection connection = getConnection(str, networkTimeOut);
        connection.setDoOutput(true);
        connection.setRequestProperty(l.a("010NgffmYgghekZfkfmCg"), "Keep-Alive");
        if (arrayList != null) {
            for (KVPair<String> kVPair : arrayList) {
                connection.setRequestProperty(kVPair.name, kVPair.value);
            }
        }
        StringPart stringPart = new StringPart();
        InputStream inputStream = null;
        stringPart.append(null);
        connection.setInstanceFollowRedirects(this.instanceFollowRedirects);
        connection.connect();
        try {
            outputStream = connection.getOutputStream();
            try {
                inputStream = stringPart.toInputStream();
                byte[] bArr = new byte[65536];
                for (int i2 = inputStream.read(bArr); i2 > 0; i2 = inputStream.read(bArr)) {
                    outputStream.write(bArr, 0, i2);
                }
                outputStream.flush();
                v.a(inputStream, outputStream);
                if (httpResponseCallback != null) {
                    try {
                        httpResponseCallback.onResponse(new HttpConnectionImpl23(connection));
                        connection.disconnect();
                    } finally {
                    }
                }
                MobLog.getInstance().i("use time: " + (System.currentTimeMillis() - jCurrentTimeMillis));
            } catch (Throwable th) {
                th = th;
                v.a(inputStream, outputStream);
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            outputStream = null;
        }
    }
}
