package com.mob.tools.network;

import android.os.Handler;
import android.os.Message;
import android.util.Base64;
import com.mob.MobSDK;
import com.mob.commons.C0759r;
import com.mob.commons.MobProduct;
import com.mob.commons.aa;
import com.mob.commons.e;
import com.mob.commons.u;
import com.mob.commons.v;
import com.mob.mcl.b.a;
import com.mob.tools.MobLog;
import com.mob.tools.b.c;
import com.mob.tools.network.NetworkHelper;
import com.mob.tools.proguard.PublicMemberKeeper;
import com.mob.tools.utils.Data;
import com.mob.tools.utils.HashonHelper;
import com.mob.tools.utils.MobRSA;
import com.mob.tools.utils.UIHandler;
import com.mob.tools.utils.i;
import java.io.BufferedOutputStream;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.DataOutputStream;
import java.io.InputStream;
import java.math.BigInteger;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.zip.GZIPOutputStream;

/* JADX INFO: loaded from: classes4.dex */
public final class NetCommunicator implements PublicMemberKeeper {
    public static final String KEY_DUID_PREVIOUS = "duidPrevious";
    public static final String KEY_IS_MODIFIED = "isModified";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private BigInteger f13913b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private BigInteger f13914c;
    private MobRSA d;
    private NetworkHelper e;
    private NetworkHelper.NetworkTimeOut f;
    private ThreadPoolExecutor g;
    public static final String KEY_DUID = C0759r.b("004Zcbcfchcb");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final ThreadPoolExecutor f13912a = new ThreadPoolExecutor(3, 20, 60, TimeUnit.SECONDS, new LinkedBlockingDeque());

    public static class Callback<T> implements PublicMemberKeeper {
        public void onResultError(Throwable th) {
        }

        public void onResultOk(T t) {
        }
    }

    public static class NetworkError extends Exception implements PublicMemberKeeper {
        private static final long serialVersionUID = -8447657431687664787L;

        public NetworkError(String str) {
            super(str);
        }
    }

    public NetCommunicator(int i, String str, String str2) {
        this(i, str, str2, null);
    }

    public static String checkHttpRequestUrl(String str) {
        return v.b(str);
    }

    public static String dynamicModifyUrl(String str) {
        return v.a(str);
    }

    public static HashMap<String, String> getCommonDefaultHeaders() throws Throwable {
        HashMap<String, String> map = new HashMap<>();
        map.put(C0759r.b("003Idg%eCdb"), u.a());
        map.put(C0759r.b("013?djehJeZcigjddcbYedhFch3hGdb"), aa.c());
        map.put(C0759r.b("0047cecjchcb"), c.a(MobSDK.getContext()).d().ai());
        return map;
    }

    public static synchronized String getDUID(MobProduct mobProduct) {
        return e.a(mobProduct);
    }

    public static synchronized HashMap<String, Object> getDUIDWithModifyInfo(MobProduct mobProduct) {
        return e.b(mobProduct);
    }

    public void addTcpIntercept(String str) {
        try {
            a.a(str);
        } catch (Throwable unused) {
        }
    }

    public void removeTcpIntercept(String str) {
        try {
            a.b(str);
        } catch (Throwable unused) {
        }
    }

    public <T> void request(HashMap<String, Object> map, String str, boolean z, Callback<T> callback) {
        request(true, null, map, str, z, callback);
    }

    public <T> T requestSynchronized(HashMap<String, Object> map, String str, boolean z) throws Throwable {
        return (T) requestSynchronized((HashMap<String, String>) null, map, str, z);
    }

    public String requestSynchronizedGet(String str, HashMap<String, Object> map, HashMap<String, String> map2) throws Throwable {
        try {
            a.a((String) null);
            String strA = a.a(false, str, map, map2, this.f);
            MobLog.getInstance().d(">>> gt res:  " + strA, new Object[0]);
            return strA;
        } catch (Throwable unused) {
            return this.e.httpGetNew(str, map, map2, this.f);
        }
    }

    public <T> T requestWithoutEncode(boolean z, HashMap<String, String> map, HashMap<String, Object> map2, String str, boolean z2) throws Throwable {
        return (T) a(z, map, a(map2), str, true, false, z2);
    }

    public void setThreadPool(ThreadPoolExecutor threadPoolExecutor) {
        this.g = threadPoolExecutor;
    }

    public NetCommunicator(int i, String str, String str2, NetworkHelper.NetworkTimeOut networkTimeOut) {
        this.d = new MobRSA(i);
        this.f13913b = new BigInteger(str, 16);
        this.f13914c = new BigInteger(str2, 16);
        this.e = new NetworkHelper();
        if (networkTimeOut != null) {
            this.f = networkTimeOut;
        } else {
            NetworkHelper.NetworkTimeOut networkTimeOut2 = new NetworkHelper.NetworkTimeOut();
            this.f = networkTimeOut2;
            networkTimeOut2.readTimout = 30000;
            networkTimeOut2.connectionTimeout = 5000;
        }
        this.g = f13912a;
    }

    public <T> void request(HashMap<String, String> map, HashMap<String, Object> map2, String str, boolean z, Callback<T> callback) {
        request(true, map, map2, str, z, callback);
    }

    public <T> T requestSynchronized(HashMap<String, String> map, HashMap<String, Object> map2, String str, boolean z) throws Throwable {
        return (T) requestSynchronized(true, map, map2, str, z);
    }

    private String a(HashMap<String, Object> map) {
        if (map == null) {
            return "{}";
        }
        String strFromHashMap = HashonHelper.fromHashMap(map);
        return strFromHashMap.length() == 0 ? "{}" : strFromHashMap;
    }

    public <T> void request(final boolean z, final HashMap<String, String> map, final HashMap<String, Object> map2, final String str, final boolean z2, final Callback<T> callback) {
        this.g.execute(new i() { // from class: com.mob.tools.network.NetCommunicator.1
            @Override // com.mob.tools.utils.i
            public void a() {
                try {
                    final Object objRequestSynchronized = NetCommunicator.this.requestSynchronized(z, map, map2, str, z2);
                    if (callback != null) {
                        UIHandler.sendEmptyMessage(0, new Handler.Callback() { // from class: com.mob.tools.network.NetCommunicator.1.1
                            @Override // android.os.Handler.Callback
                            public boolean handleMessage(Message message) {
                                callback.onResultOk(objRequestSynchronized);
                                return false;
                            }
                        });
                    }
                } catch (Throwable th) {
                    MobLog.getInstance().d(th);
                    if (callback != null) {
                        UIHandler.sendEmptyMessage(0, new Handler.Callback() { // from class: com.mob.tools.network.NetCommunicator.1.2
                            @Override // android.os.Handler.Callback
                            public boolean handleMessage(Message message) {
                                callback.onResultError(th);
                                return false;
                            }
                        });
                    }
                }
            }
        });
    }

    public <T> T requestSynchronized(String str, String str2, boolean z) throws Throwable {
        return (T) requestSynchronized((HashMap<String, String>) null, str, str2, z);
    }

    public <T> T requestSynchronized(HashMap<String, String> map, String str, String str2, boolean z) throws Throwable {
        return (T) requestSynchronized(true, map, str, str2, z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private <T> T a(boolean z, HashMap<String, String> map, String str, String str2, boolean z2, boolean z3, boolean z4) throws Throwable {
        byte[] bArrC = v.c();
        byte[] bArrA = a(bArrC, str, z2);
        boolean z5 = true;
        String[] strArr = new String[1];
        HttpResponseCallback httpResponseCallbackA = a(bArrC, strArr, z4);
        if (z3) {
            String strEncodeToString = Base64.encodeToString(bArrA, 2);
            HashMap<String, String> mapA = a(z, map, str, strEncodeToString.getBytes("utf-8").length);
            StringPart stringPart = new StringPart();
            stringPart.append(strEncodeToString);
            MobLog.getInstance().d(">>>  request(" + str2 + "): " + str + "\nheader = " + mapA.toString(), new Object[0]);
            try {
                a.a((String) null);
            } catch (Throwable unused) {
                z5 = false;
            }
            if (z5) {
                a.a(false, str2, mapA, stringPart, -1, httpResponseCallbackA, this.f);
            } else {
                this.e.rawPost(str2, mapA, stringPart, -1, httpResponseCallbackA, this.f);
            }
        } else {
            HashMap<String, String> mapA2 = a(z, map, str, -1);
            MobLog.getInstance().d(">>>  request(" + str2 + "): " + str + "\nheader = " + mapA2.toString(), new Object[0]);
            try {
                a.a((String) null);
            } catch (Throwable unused2) {
                z5 = false;
            }
            if (z5) {
                a.a(false, str2, mapA2, bArrA, -1, httpResponseCallbackA, this.f);
            } else {
                this.e.httpPostWithBytes(str2, bArrA, mapA2, -1, httpResponseCallbackA, this.f);
            }
        }
        if (strArr[0] == 0) {
            return null;
        }
        MobLog.getInstance().d(">>> response(" + str2 + "): " + strArr[0], new Object[0]);
        return z4 ? (T) a(strArr[0]) : (T) strArr[0];
    }

    public <T> T requestSynchronized(boolean z, HashMap<String, String> map, HashMap<String, Object> map2, String str, boolean z2) throws Throwable {
        return (T) a(z, map, a(map2), str, z2, true, true);
    }

    public <T> T requestSynchronized(boolean z, HashMap<String, String> map, String str, String str2, boolean z2) throws Throwable {
        return (T) a(z, map, str, str2, z2, true, true);
    }

    private byte[] a(byte[] bArr, String str, boolean z) throws Throwable {
        byte[] bytes;
        ByteArrayOutputStream byteArrayOutputStream;
        ByteArrayOutputStream byteArrayOutputStream2;
        GZIPOutputStream gZIPOutputStream;
        Closeable closeable = null;
        if (z) {
            try {
                byteArrayOutputStream2 = new ByteArrayOutputStream();
                try {
                    gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream2);
                    try {
                        BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(gZIPOutputStream);
                        try {
                            bufferedOutputStream.write(str.getBytes("utf-8"));
                            bufferedOutputStream.flush();
                            v.a(bufferedOutputStream, gZIPOutputStream, byteArrayOutputStream2);
                            bytes = byteArrayOutputStream2.toByteArray();
                        } catch (Throwable th) {
                            th = th;
                            closeable = bufferedOutputStream;
                            v.a(closeable, gZIPOutputStream, byteArrayOutputStream2);
                            throw th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    gZIPOutputStream = null;
                }
            } catch (Throwable th4) {
                th = th4;
                byteArrayOutputStream2 = null;
                gZIPOutputStream = null;
            }
        } else {
            bytes = str.getBytes("utf-8");
        }
        try {
            byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
                try {
                    byte[] bArrEncode = this.d.encode(bArr, this.f13913b, this.f13914c);
                    dataOutputStream.writeInt(bArrEncode.length);
                    dataOutputStream.write(bArrEncode);
                    byte[] bArrAES128Encode = Data.AES128Encode(bArr, bytes);
                    dataOutputStream.writeInt(bArrAES128Encode.length);
                    dataOutputStream.write(bArrAES128Encode);
                    dataOutputStream.flush();
                    v.a(dataOutputStream, byteArrayOutputStream);
                    return byteArrayOutputStream.toByteArray();
                } catch (Throwable th5) {
                    th = th5;
                    closeable = dataOutputStream;
                    v.a(closeable, byteArrayOutputStream);
                    throw th;
                }
            } catch (Throwable th6) {
                th = th6;
            }
        } catch (Throwable th7) {
            th = th7;
            byteArrayOutputStream = null;
        }
    }

    private HashMap<String, String> a(boolean z, HashMap<String, String> map, String str, int i) throws Throwable {
        HashMap<String, String> map2;
        if (!z) {
            map2 = null;
        } else if (i > 0) {
            map2 = a(str, i);
        } else {
            map2 = getCommonDefaultHeaders();
        }
        if (map2 == null) {
            map2 = new HashMap<>();
        }
        if (map != null) {
            map2.putAll(map);
        }
        return map2;
    }

    private HashMap<String, String> a(String str, int i) throws Throwable {
        HashMap<String, String> commonDefaultHeaders = getCommonDefaultHeaders();
        commonDefaultHeaders.put(C0759r.b("004Yehchdi:d"), Data.MD5(str + MobSDK.getAppSecret()));
        commonDefaultHeaders.put(C0759r.b("014.dccj)dhedh)gjedLedIdiGhg"), String.valueOf(i));
        return commonDefaultHeaders;
    }

    private HttpResponseCallback a(final byte[] bArr, final String[] strArr, final boolean z) {
        return new HttpResponseCallback() { // from class: com.mob.tools.network.NetCommunicator.2
            @Override // com.mob.tools.network.HttpResponseCallback
            public void onResponse(HttpConnection httpConnection) throws Throwable {
                InputStream inputStream;
                int responseCode = httpConnection.getResponseCode();
                ByteArrayOutputStream byteArrayOutputStream = null;
                try {
                    inputStream = responseCode == 200 ? httpConnection.getInputStream() : httpConnection.getErrorStream();
                    try {
                        ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
                        try {
                            byte[] bArr2 = new byte[1024];
                            for (int i = inputStream.read(bArr2); i != -1; i = inputStream.read(bArr2)) {
                                byteArrayOutputStream2.write(bArr2, 0, i);
                            }
                            byte[] byteArray = byteArrayOutputStream2.toByteArray();
                            if (responseCode != 200) {
                                HashMap mapFromJson = HashonHelper.fromJson(new String(byteArray, "utf-8"));
                                mapFromJson.put(C0759r.b("010ghhi@dkChchJcfeh"), Integer.valueOf(responseCode));
                                throw new NetworkError(HashonHelper.fromHashMap(mapFromJson));
                            }
                            if (z) {
                                long jA = NetCommunicator.this.a(httpConnection);
                                if (jA == -1 || jA != byteArray.length) {
                                    HashMap map = new HashMap();
                                    map.put(C0759r.b("010ghhi5dk*hchBcfeh"), Integer.valueOf(responseCode));
                                    map.put(C0759r.b("006%ehKhchMcfeh"), -2);
                                    map.put(C0759r.b("005eOcicicjci"), "Illegal content length");
                                    throw new NetworkError(HashonHelper.fromHashMap(map));
                                }
                                strArr[0] = NetCommunicator.this.a(bArr, byteArray);
                            } else {
                                strArr[0] = new String(byteArray, "utf-8");
                            }
                            v.a(byteArrayOutputStream2, inputStream);
                        } catch (Throwable th) {
                            th = th;
                            byteArrayOutputStream = byteArrayOutputStream2;
                            v.a(byteArrayOutputStream, inputStream);
                            throw th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    inputStream = null;
                }
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public long a(HttpConnection httpConnection) throws Throwable {
        List<String> listA = a(httpConnection, C0759r.b("014Mdccj8dhedh'gjed8edZdiFhg"));
        if (listA == null || listA.size() <= 0) {
            return -1L;
        }
        return Long.parseLong(listA.get(0));
    }

    private List<String> a(HttpConnection httpConnection, String str) throws Throwable {
        Map<String, List<String>> headerFields = httpConnection.getHeaderFields();
        if (headerFields == null || headerFields.isEmpty()) {
            return null;
        }
        for (String str2 : headerFields.keySet()) {
            if (str2 != null && str2.equals(str)) {
                return headerFields.get(str2);
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String a(byte[] bArr, byte[] bArr2) throws Throwable {
        return new String(Data.AES128Decode(bArr, Base64.decode(bArr2, 2)), "utf-8");
    }

    private Object a(String str) throws Throwable {
        if (str != null) {
            HashMap mapFromJson = HashonHelper.fromJson(str.trim());
            if (!mapFromJson.isEmpty()) {
                Object obj = mapFromJson.get(C0759r.b("003]ci3e]eh"));
                return obj == null ? mapFromJson.get(C0759r.b("004Mcb8chc")) : obj;
            }
            HashMap map = new HashMap();
            map.put(C0759r.b("0064eh hch8cfeh"), -1);
            map.put(C0759r.b("005e;cicicjci"), "RS is empty");
            throw new NetworkError(HashonHelper.fromHashMap(map));
        }
        HashMap map2 = new HashMap();
        map2.put(C0759r.b("006.ehVhch>cfeh"), -1);
        map2.put(C0759r.b("005e1cicicjci"), "RS is empty");
        throw new NetworkError(HashonHelper.fromHashMap(map2));
    }
}
