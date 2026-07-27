package com.xiaomi.push;

import android.text.TextUtils;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.icinfo.hxcertcore.hxJSBridge.HXBridgeUtil;
import com.taobao.accs.common.Constants;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class co {

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private long f334a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public String f335a;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public String f337b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f19350c;
    public String d;
    public String e;
    public String f;
    public String g;
    protected String h;
    private String i;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private ArrayList<cx> f336a = new ArrayList<>();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private double f19348a = 0.1d;
    private String j = "s.mi1.cc";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f19349b = 86400000;

    public co(String str) {
        this.f335a = "";
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("the host is empty");
        }
        this.f334a = System.currentTimeMillis();
        this.f336a.add(new cx(str, -1));
        this.f335a = cs.m307a();
        this.f337b = str;
    }

    private synchronized void c(String str) {
        Iterator<cx> it = this.f336a.iterator();
        while (it.hasNext()) {
            if (TextUtils.equals(it.next().f353a, str)) {
                it.remove();
            }
        }
    }

    public synchronized co a(JSONObject jSONObject) {
        this.f335a = jSONObject.optString("net");
        this.f19349b = jSONObject.getLong(RemoteMessageConst.TTL);
        this.f19348a = jSONObject.getDouble("pct");
        this.f334a = jSONObject.getLong("ts");
        this.d = jSONObject.optString("city");
        this.f19350c = jSONObject.optString("prv");
        this.g = jSONObject.optString(MapBundleKey.OfflineMapKey.OFFLINE_CITY_TYPE);
        this.e = jSONObject.optString("isp");
        this.f = jSONObject.optString("ip");
        this.f337b = jSONObject.optString(Constants.KEY_HOST);
        this.h = jSONObject.optString("xf");
        JSONArray jSONArray = jSONObject.getJSONArray("fbs");
        for (int i = 0; i < jSONArray.length(); i++) {
            a(new cx().a(jSONArray.getJSONObject(i)));
        }
        return this;
    }

    public synchronized String a() {
        if (!TextUtils.isEmpty(this.i)) {
            return this.i;
        }
        if (TextUtils.isEmpty(this.e)) {
            return "hardcode_isp";
        }
        String strA = bm.a(new String[]{this.e, this.f19350c, this.d, this.g, this.f}, HXBridgeUtil.UNDERLINE_STR);
        this.i = strA;
        return strA;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public synchronized ArrayList<String> m298a() {
        return a(false);
    }

    public ArrayList<String> a(String str) {
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("the url is empty.");
        }
        URL url = new URL(str);
        if (!TextUtils.equals(url.getHost(), this.f337b)) {
            throw new IllegalArgumentException("the url is not supported by the fallback");
        }
        ArrayList<String> arrayList = new ArrayList<>();
        Iterator<String> it = a(true).iterator();
        while (it.hasNext()) {
            cq cqVarA = cq.a(it.next(), url.getPort());
            arrayList.add(new URL(url.getProtocol(), cqVarA.m306a(), cqVarA.a(), url.getFile()).toString());
        }
        return arrayList;
    }

    public synchronized ArrayList<String> a(boolean z) {
        ArrayList<String> arrayList;
        int iIndexOf;
        int size = this.f336a.size();
        cx[] cxVarArr = new cx[size];
        this.f336a.toArray(cxVarArr);
        Arrays.sort(cxVarArr);
        arrayList = new ArrayList<>();
        for (int i = 0; i < size; i++) {
            cx cxVar = cxVarArr[i];
            String strSubstring = (z || (iIndexOf = cxVar.f353a.indexOf(com.xiaomi.mipush.sdk.Constants.COLON_SEPARATOR)) == -1) ? cxVar.f353a : cxVar.f353a.substring(0, iIndexOf);
            arrayList.add(strSubstring);
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public synchronized JSONObject m299a() {
        JSONObject jSONObject;
        jSONObject = new JSONObject();
        jSONObject.put("net", this.f335a);
        jSONObject.put(RemoteMessageConst.TTL, this.f19349b);
        jSONObject.put("pct", this.f19348a);
        jSONObject.put("ts", this.f334a);
        jSONObject.put("city", this.d);
        jSONObject.put("prv", this.f19350c);
        jSONObject.put(MapBundleKey.OfflineMapKey.OFFLINE_CITY_TYPE, this.g);
        jSONObject.put("isp", this.e);
        jSONObject.put("ip", this.f);
        jSONObject.put(Constants.KEY_HOST, this.f337b);
        jSONObject.put("xf", this.h);
        JSONArray jSONArray = new JSONArray();
        Iterator<cx> it = this.f336a.iterator();
        while (it.hasNext()) {
            jSONArray.put(it.next().a());
        }
        jSONObject.put("fbs", jSONArray);
        return jSONObject;
    }

    public void a(double d) {
        this.f19348a = d;
    }

    public void a(long j) {
        if (j > 0) {
            this.f19349b = j;
            return;
        }
        throw new IllegalArgumentException("the duration is invalid " + j);
    }

    synchronized void a(cx cxVar) {
        c(cxVar.f353a);
        this.f336a.add(cxVar);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public synchronized void m300a(String str) {
        a(new cx(str));
    }

    public void a(String str, int i, long j, long j2, Exception exc) {
        a(str, new cn(i, j, j2, exc));
    }

    public void a(String str, long j, long j2) {
        try {
            b(new URL(str).getHost(), j, j2);
        } catch (MalformedURLException unused) {
        }
    }

    public void a(String str, long j, long j2, Exception exc) {
        try {
            b(new URL(str).getHost(), j, j2, exc);
        } catch (MalformedURLException unused) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x001b, code lost:
    
        r1.a(r5);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public synchronized void a(java.lang.String r4, com.xiaomi.push.cn r5) {
        /*
            r3 = this;
            monitor-enter(r3)
            java.util.ArrayList<com.xiaomi.push.cx> r0 = r3.f336a     // Catch: java.lang.Throwable -> L20
            java.util.Iterator r0 = r0.iterator()     // Catch: java.lang.Throwable -> L20
        L7:
            boolean r1 = r0.hasNext()     // Catch: java.lang.Throwable -> L20
            if (r1 == 0) goto L1e
            java.lang.Object r1 = r0.next()     // Catch: java.lang.Throwable -> L20
            com.xiaomi.push.cx r1 = (com.xiaomi.push.cx) r1     // Catch: java.lang.Throwable -> L20
            java.lang.String r2 = r1.f353a     // Catch: java.lang.Throwable -> L20
            boolean r2 = android.text.TextUtils.equals(r4, r2)     // Catch: java.lang.Throwable -> L20
            if (r2 == 0) goto L7
            r1.a(r5)     // Catch: java.lang.Throwable -> L20
        L1e:
            monitor-exit(r3)
            return
        L20:
            r4 = move-exception
            monitor-exit(r3)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xiaomi.push.co.a(java.lang.String, com.xiaomi.push.cn):void");
    }

    public synchronized void a(String[] strArr) {
        int i;
        int size = this.f336a.size() - 1;
        while (true) {
            i = 0;
            if (size < 0) {
                break;
            }
            int length = strArr.length;
            while (true) {
                if (i < length) {
                    if (TextUtils.equals(this.f336a.get(size).f353a, strArr[i])) {
                        this.f336a.remove(size);
                        break;
                    }
                    i++;
                }
            }
            size--;
        }
        Iterator<cx> it = this.f336a.iterator();
        int i2 = 0;
        while (it.hasNext()) {
            int i3 = it.next().f19360a;
            if (i3 > i2) {
                i2 = i3;
            }
        }
        while (i < strArr.length) {
            a(new cx(strArr[i], (strArr.length + i2) - i));
            i++;
        }
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m301a() {
        return TextUtils.equals(this.f335a, cs.m307a());
    }

    public boolean a(co coVar) {
        return TextUtils.equals(this.f335a, coVar.f335a);
    }

    public void b(String str) {
        this.j = str;
    }

    public void b(String str, long j, long j2) {
        a(str, 0, j, j2, null);
    }

    public void b(String str, long j, long j2, Exception exc) {
        a(str, -1, j, j2, exc);
    }

    public boolean b() {
        return System.currentTimeMillis() - this.f334a < this.f19349b;
    }

    boolean c() {
        long j = this.f19349b;
        if (864000000 >= j) {
            j = 864000000;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j2 = this.f334a;
        return jCurrentTimeMillis - j2 > j || (jCurrentTimeMillis - j2 > this.f19349b && this.f335a.startsWith("WIFI-"));
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f335a);
        sb.append("\n");
        sb.append(a());
        for (cx cxVar : this.f336a) {
            sb.append("\n");
            sb.append(cxVar.toString());
        }
        sb.append("\n");
        return sb.toString();
    }
}
