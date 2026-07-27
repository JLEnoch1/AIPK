package com.xiaomi.push;

import android.app.ActivityManager;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Uri;
import android.net.wifi.WifiManager;
import android.os.Process;
import android.text.TextUtils;
import androidx.exifinterface.media.ExifInterface;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.litepal_n.parser.LitePalParser;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.push.service.module.PushChannelRegion;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.UnsupportedEncodingException;
import java.net.URL;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class cs {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected static Context f19353a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static a f340a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static cs f341a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static String f19355c;
    private static String d;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private long f343a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private cr f344a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    protected b f345a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private String f346a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    protected Map<String, cp> f347a;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    private final long f348b;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    private String f349b;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    private long f350c;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected static Map<String, co> f19354b = new HashMap();

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    protected static boolean f342a = false;

    public interface a {
        cs a(Context context, cr crVar, b bVar, String str);
    }

    public interface b {
        String a(String str);
    }

    protected cs(Context context, cr crVar, b bVar, String str) {
        this(context, crVar, bVar, str, null, null);
    }

    protected cs(Context context, cr crVar, b bVar, String str, String str2, String str3) {
        this.f347a = new HashMap();
        this.f346a = "0";
        this.f343a = 0L;
        this.f348b = 15L;
        this.f350c = 0L;
        this.f349b = "isp_prov_city_country_ip";
        this.f345a = bVar;
        this.f344a = crVar == null ? new ct(this) : crVar;
        this.f346a = str;
        f19355c = str2 == null ? context.getPackageName() : str2;
        d = str3 == null ? f() : str3;
    }

    public static synchronized cs a() {
        cs csVar;
        csVar = f341a;
        if (csVar == null) {
            throw new IllegalStateException("the host manager is not initialized yet.");
        }
        return csVar;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    static String m307a() {
        ConnectivityManager connectivityManager;
        NetworkInfo activeNetworkInfo;
        Context context = f19353a;
        if (context == null) {
            return "unknown";
        }
        try {
            connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        } catch (Throwable unused) {
        }
        if (connectivityManager == null || (activeNetworkInfo = connectivityManager.getActiveNetworkInfo()) == null) {
            return "unknown";
        }
        if (activeNetworkInfo.getType() != 1) {
            return activeNetworkInfo.getTypeName() + Constants.ACCEPT_TIME_SEPARATOR_SERVER + activeNetworkInfo.getSubtypeName();
        }
        WifiManager wifiManager = (WifiManager) f19353a.getSystemService("wifi");
        if (wifiManager != null && wifiManager.getConnectionInfo() != null) {
            return "WIFI-" + wifiManager.getConnectionInfo().getSSID();
        }
        return "unknown";
    }

    static String a(String str) {
        try {
            int length = str.length();
            byte[] bytes = str.getBytes("UTF-8");
            for (int i = 0; i < bytes.length; i++) {
                byte b2 = bytes[i];
                int i2 = b2 & 240;
                if (i2 != 240) {
                    bytes[i] = (byte) (((b2 & com.umeng.analytics.pro.ei.m) ^ ((byte) (((b2 >> 4) + length) & 15))) | i2);
                }
            }
            return new String(bytes);
        } catch (UnsupportedEncodingException unused) {
            return str;
        }
    }

    private ArrayList<co> a(ArrayList<String> arrayList) {
        JSONObject jSONObject;
        JSONObject jSONObject2;
        m316d();
        synchronized (this.f347a) {
            m312a();
            for (String str : this.f347a.keySet()) {
                if (!arrayList.contains(str)) {
                    arrayList.add(str);
                }
            }
        }
        boolean zIsEmpty = f19354b.isEmpty();
        synchronized (f19354b) {
            for (Object obj : f19354b.values().toArray()) {
                co coVar = (co) obj;
                if (!coVar.b()) {
                    f19354b.remove(coVar.f337b);
                    zIsEmpty = true;
                }
            }
        }
        if (!arrayList.contains(b())) {
            arrayList.add(b());
        }
        ArrayList<co> arrayList2 = new ArrayList<>(arrayList.size());
        for (int i = 0; i < arrayList.size(); i++) {
            arrayList2.add(null);
        }
        try {
            String str2 = bg.e(f19353a) ? "wifi" : "wap";
            String strA = a(arrayList, str2, this.f346a, zIsEmpty);
            if (!TextUtils.isEmpty(strA)) {
                JSONObject jSONObject3 = new JSONObject(strA);
                com.xiaomi.channel.commonutils.logger.b.b(strA);
                if ("OK".equalsIgnoreCase(jSONObject3.getString(ExifInterface.LATITUDE_SOUTH))) {
                    JSONObject jSONObject4 = jSONObject3.getJSONObject("R");
                    String string = jSONObject4.getString("province");
                    String string2 = jSONObject4.getString("city");
                    String string3 = jSONObject4.getString("isp");
                    String string4 = jSONObject4.getString("ip");
                    String string5 = jSONObject4.getString(com.umeng.analytics.pro.bt.O);
                    JSONObject jSONObject5 = jSONObject4.getJSONObject(str2);
                    com.xiaomi.channel.commonutils.logger.b.c("get bucket: net=" + string3 + ", hosts=" + jSONObject5.toString());
                    int i2 = 0;
                    while (i2 < arrayList.size()) {
                        String str3 = arrayList.get(i2);
                        JSONArray jSONArrayOptJSONArray = jSONObject5.optJSONArray(str3);
                        if (jSONArrayOptJSONArray == null) {
                            com.xiaomi.channel.commonutils.logger.b.m148a("no bucket found for " + str3);
                            jSONObject = jSONObject5;
                        } else {
                            co coVar2 = new co(str3);
                            int i3 = 0;
                            while (i3 < jSONArrayOptJSONArray.length()) {
                                String string6 = jSONArrayOptJSONArray.getString(i3);
                                if (TextUtils.isEmpty(string6)) {
                                    jSONObject2 = jSONObject5;
                                } else {
                                    jSONObject2 = jSONObject5;
                                    coVar2.a(new cx(string6, jSONArrayOptJSONArray.length() - i3));
                                }
                                i3++;
                                jSONObject5 = jSONObject2;
                            }
                            jSONObject = jSONObject5;
                            arrayList2.set(i2, coVar2);
                            coVar2.g = string5;
                            coVar2.f19350c = string;
                            coVar2.e = string3;
                            coVar2.f = string4;
                            coVar2.d = string2;
                            if (jSONObject4.has("stat-percent")) {
                                coVar2.a(jSONObject4.getDouble("stat-percent"));
                            }
                            if (jSONObject4.has("stat-domain")) {
                                coVar2.b(jSONObject4.getString("stat-domain"));
                            }
                            if (jSONObject4.has(RemoteMessageConst.TTL)) {
                                coVar2.a(((long) jSONObject4.getInt(RemoteMessageConst.TTL)) * 1000);
                            }
                            m311a(coVar2.a());
                        }
                        i2++;
                        jSONObject5 = jSONObject;
                    }
                    JSONObject jSONObjectOptJSONObject = jSONObject4.optJSONObject("reserved");
                    if (jSONObjectOptJSONObject != null) {
                        long j = jSONObject4.has("reserved-ttl") ? ((long) jSONObject4.getInt("reserved-ttl")) * 1000 : 604800000L;
                        Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
                        while (itKeys.hasNext()) {
                            String next = itKeys.next();
                            JSONArray jSONArrayOptJSONArray2 = jSONObjectOptJSONObject.optJSONArray(next);
                            if (jSONArrayOptJSONArray2 == null) {
                                com.xiaomi.channel.commonutils.logger.b.m148a("no bucket found for " + next);
                            } else {
                                co coVar3 = new co(next);
                                coVar3.a(j);
                                for (int i4 = 0; i4 < jSONArrayOptJSONArray2.length(); i4++) {
                                    String string7 = jSONArrayOptJSONArray2.getString(i4);
                                    if (!TextUtils.isEmpty(string7)) {
                                        coVar3.a(new cx(string7, jSONArrayOptJSONArray2.length() - i4));
                                    }
                                }
                                synchronized (f19354b) {
                                    if (this.f344a.a(next)) {
                                        f19354b.put(next, coVar3);
                                    }
                                }
                            }
                        }
                    }
                }
            }
        } catch (Exception e) {
            com.xiaomi.channel.commonutils.logger.b.m148a("failed to get bucket " + e.getMessage());
        }
        for (int i5 = 0; i5 < arrayList.size(); i5++) {
            co coVar4 = arrayList2.get(i5);
            if (coVar4 != null) {
                a(arrayList.get(i5), coVar4);
            }
        }
        m315c();
        return arrayList2;
    }

    public static synchronized void a(Context context, cr crVar, b bVar, String str, String str2, String str3) {
        Context applicationContext = context.getApplicationContext();
        f19353a = applicationContext;
        if (applicationContext == null) {
            f19353a = context;
        }
        if (f341a == null) {
            a aVar = f340a;
            if (aVar == null) {
                f341a = new cs(context, crVar, bVar, str, str2, str3);
            } else {
                f341a = aVar.a(context, crVar, bVar, str);
            }
        }
    }

    public static synchronized void a(a aVar) {
        f340a = aVar;
        f341a = null;
    }

    public static void a(String str, String str2) {
        co coVar = f19354b.get(str);
        synchronized (f19354b) {
            if (coVar == null) {
                co coVar2 = new co(str);
                coVar2.a(604800000L);
                coVar2.m300a(str2);
                f19354b.put(str, coVar2);
            } else {
                coVar.m300a(str2);
            }
        }
    }

    private String f() {
        try {
            PackageInfo packageInfo = f19353a.getPackageManager().getPackageInfo(f19353a.getPackageName(), 16384);
            return packageInfo != null ? packageInfo.versionName : "0";
        } catch (Exception unused) {
            return "0";
        }
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public co m308a(String str) {
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("the url is empty");
        }
        return a(new URL(str).getHost(), true);
    }

    public co a(String str, boolean z) {
        co coVarD;
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("the host is empty");
        }
        if (!this.f344a.a(str)) {
            return null;
        }
        co coVarC = c(str);
        return (coVarC == null || !coVarC.b()) ? (z && bg.b(f19353a) && (coVarD = d(str)) != null) ? coVarD : new cu(this, str, coVarC) : coVarC;
    }

    protected String a(ArrayList<String> arrayList, String str, String str2, boolean z) throws IOException {
        ArrayList<String> arrayList2 = new ArrayList<>();
        ArrayList<bf> arrayList3 = new ArrayList();
        arrayList3.add(new bd("type", str));
        if (str.equals("wap")) {
            arrayList3.add(new bd("conpt", a(bg.m251a(f19353a))));
        }
        if (z) {
            arrayList3.add(new bd("reserved", "1"));
        }
        arrayList3.add(new bd("uuid", str2));
        arrayList3.add(new bd(LitePalParser.NODE_LIST, bm.a(arrayList, Constants.ACCEPT_TIME_SEPARATOR_SP)));
        arrayList3.add(new bd("countrycode", com.xiaomi.push.service.a.a(f19353a).b()));
        co coVarC = c(b());
        String str3 = String.format(Locale.US, "https://%1$s/gslb/?ver=4.0", b());
        if (coVarC == null) {
            arrayList2.add(str3);
            synchronized (f19354b) {
                co coVar = f19354b.get("resolver.msg.xiaomi.net");
                if (coVar != null) {
                    Iterator<String> it = coVar.a(true).iterator();
                    while (it.hasNext()) {
                        arrayList2.add(String.format(Locale.US, "https://%1$s/gslb/?ver=4.0", it.next()));
                    }
                }
            }
        } else {
            arrayList2 = coVarC.a(str3);
        }
        Iterator<String> it2 = arrayList2.iterator();
        IOException e = null;
        while (it2.hasNext()) {
            Uri.Builder builderBuildUpon = Uri.parse(it2.next()).buildUpon();
            for (bf bfVar : arrayList3) {
                builderBuildUpon.appendQueryParameter(bfVar.a(), bfVar.b());
            }
            try {
                b bVar = this.f345a;
                return bVar == null ? bg.a(f19353a, new URL(builderBuildUpon.toString())) : bVar.a(builderBuildUpon.toString());
            } catch (IOException e2) {
                e = e2;
            }
        }
        if (e == null) {
            return null;
        }
        com.xiaomi.channel.commonutils.logger.b.m148a("network exception: " + e.getMessage());
        throw e;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    protected JSONObject m309a() {
        JSONObject jSONObject;
        synchronized (this.f347a) {
            jSONObject = new JSONObject();
            jSONObject.put("ver", 2);
            JSONArray jSONArray = new JSONArray();
            Iterator<cp> it = this.f347a.values().iterator();
            while (it.hasNext()) {
                jSONArray.put(it.next().m304a());
            }
            jSONObject.put("data", jSONArray);
            JSONArray jSONArray2 = new JSONArray();
            Iterator<co> it2 = f19354b.values().iterator();
            while (it2.hasNext()) {
                jSONArray2.put(it2.next().m299a());
            }
            jSONObject.put("reserved", jSONArray2);
        }
        return jSONObject;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public void m310a() {
        synchronized (this.f347a) {
            this.f347a.clear();
        }
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public void m311a(String str) {
        this.f349b = str;
    }

    public void a(String str, co coVar) {
        if (TextUtils.isEmpty(str) || coVar == null) {
            throw new IllegalArgumentException("the argument is invalid " + str + ", " + coVar);
        }
        if (this.f344a.a(str)) {
            synchronized (this.f347a) {
                m312a();
                if (this.f347a.containsKey(str)) {
                    this.f347a.get(str).a(coVar);
                } else {
                    cp cpVar = new cp(str);
                    cpVar.a(coVar);
                    this.f347a.put(str, cpVar);
                }
            }
        }
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    protected boolean m312a() {
        synchronized (this.f347a) {
            if (f342a) {
                return true;
            }
            f342a = true;
            this.f347a.clear();
            try {
                String strD = d();
                if (!TextUtils.isEmpty(strD)) {
                    m314b(strD);
                    com.xiaomi.channel.commonutils.logger.b.b("loading the new hosts succeed");
                    return true;
                }
            } catch (Throwable th) {
                com.xiaomi.channel.commonutils.logger.b.m148a("load bucket failure: " + th.getMessage());
            }
            return false;
        }
    }

    public co b(String str) {
        return a(str, true);
    }

    protected String b() {
        String strA = com.xiaomi.push.service.a.a(f19353a).a();
        return (TextUtils.isEmpty(strA) || PushChannelRegion.China.name().equals(strA)) ? "resolver.msg.xiaomi.net" : "resolver.msg.global.xiaomi.net";
    }

    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    public void m313b() {
        ArrayList<String> arrayList;
        synchronized (this.f347a) {
            m312a();
            arrayList = new ArrayList<>(this.f347a.keySet());
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                cp cpVar = this.f347a.get(arrayList.get(size));
                if (cpVar != null && cpVar.a() != null) {
                    arrayList.remove(size);
                }
            }
        }
        ArrayList<co> arrayListA = a(arrayList);
        for (int i = 0; i < arrayList.size(); i++) {
            if (arrayListA.get(i) != null) {
                a(arrayList.get(i), arrayListA.get(i));
            }
        }
    }

    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    protected void m314b(String str) {
        synchronized (this.f347a) {
            this.f347a.clear();
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.optInt("ver") != 2) {
                throw new JSONException("Bad version");
            }
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("data");
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                cp cpVarA = new cp().a(jSONArrayOptJSONArray.getJSONObject(i));
                this.f347a.put(cpVarA.m302a(), cpVarA);
            }
            JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("reserved");
            for (int i2 = 0; i2 < jSONArrayOptJSONArray2.length(); i2++) {
                co coVarA = new co("").a(jSONArrayOptJSONArray2.getJSONObject(i2));
                f19354b.put(coVarA.f337b, coVarA);
            }
        }
    }

    protected co c(String str) {
        cp cpVar;
        co coVarA;
        synchronized (this.f347a) {
            m312a();
            cpVar = this.f347a.get(str);
        }
        if (cpVar == null || (coVarA = cpVar.a()) == null) {
            return null;
        }
        return coVarA;
    }

    public String c() {
        StringBuilder sb = new StringBuilder();
        synchronized (this.f347a) {
            for (Map.Entry<String, cp> entry : this.f347a.entrySet()) {
                sb.append(entry.getKey());
                sb.append(":\n");
                sb.append(entry.getValue().toString());
                sb.append("\n");
            }
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: c, reason: collision with other method in class */
    public void m315c() {
        synchronized (this.f347a) {
            try {
                BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(f19353a.openFileOutput(e(), 0)));
                String string = m309a().toString();
                if (!TextUtils.isEmpty(string)) {
                    bufferedWriter.write(string);
                }
                bufferedWriter.close();
            } catch (Exception e) {
                com.xiaomi.channel.commonutils.logger.b.m148a("persist bucket failure: " + e.getMessage());
            }
        }
    }

    protected co d(String str) {
        if (System.currentTimeMillis() - this.f350c <= this.f343a * 60 * 1000) {
            return null;
        }
        this.f350c = System.currentTimeMillis();
        ArrayList<String> arrayList = new ArrayList<>();
        arrayList.add(str);
        co coVar = a(arrayList).get(0);
        if (coVar != null) {
            this.f343a = 0L;
            return coVar;
        }
        long j = this.f343a;
        if (j >= 15) {
            return null;
        }
        this.f343a = j + 1;
        return null;
    }

    protected String d() {
        BufferedReader bufferedReader;
        File file;
        try {
            file = new File(f19353a.getFilesDir(), e());
        } catch (Throwable th) {
            th = th;
            bufferedReader = null;
        }
        try {
            if (!file.isFile()) {
                y.a((Closeable) null);
                return null;
            }
            bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(file)));
            try {
                StringBuilder sb = new StringBuilder();
                while (true) {
                    String line = bufferedReader.readLine();
                    if (line == null) {
                        return sb.toString();
                    }
                    sb.append(line);
                }
            } catch (Throwable th2) {
                th = th2;
            }
            com.xiaomi.channel.commonutils.logger.b.m148a("load host exception " + th.getMessage());
            return null;
        } finally {
            y.a(bufferedReader);
        }
    }

    /* JADX INFO: renamed from: d, reason: collision with other method in class */
    public void m316d() {
        String next;
        synchronized (this.f347a) {
            Iterator<cp> it = this.f347a.values().iterator();
            while (it.hasNext()) {
                it.next().a(true);
            }
            while (true) {
                for (boolean z = false; !z; z = true) {
                    Iterator<String> it2 = this.f347a.keySet().iterator();
                    while (it2.hasNext()) {
                        next = it2.next();
                        if (this.f347a.get(next).m303a().isEmpty()) {
                            break;
                        }
                    }
                }
                this.f347a.remove(next);
            }
        }
    }

    protected String e() {
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = ((ActivityManager) f19353a.getSystemService("activity")).getRunningAppProcesses();
        if (runningAppProcesses == null) {
            return "com.xiaomi";
        }
        for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
            if (runningAppProcessInfo.pid == Process.myPid()) {
                return runningAppProcessInfo.processName;
            }
        }
        return "com.xiaomi";
    }
}
