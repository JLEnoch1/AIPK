package com.baidu.location.b;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.text.TextUtils;
import android.util.Base64;
import com.baidu.lbsapi.auth.LBSAuthManager;
import com.baidu.location.BDLocation;
import com.baidu.location.Jni;
import com.baidu.location.LocationClientOption;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.xiaomi.mipush.sdk.Constants;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class a {
    private static String z = "BDLocConfigManager";
    private SharedPreferences A;
    private long B;
    private String C;
    private C0065a D;
    private boolean E;
    private String F;
    private String G;
    private String H;
    private Context I;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f4031a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f4032b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public double f4033c;
    public int d;
    public int e;
    public double f;
    public int g;
    public int h;
    public int i;
    public int j;
    public int k;
    public int l;
    public double[] m;
    public int n;
    public int o;
    public int p;
    public int q;
    public int r;
    public float s;
    public float t;
    public int u;
    public int[] v;
    public int w;
    public int x;
    public int y;

    /* JADX INFO: renamed from: com.baidu.location.b.a$a, reason: collision with other inner class name */
    class C0065a extends com.baidu.location.h.g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        String f4034a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        boolean f4035b = false;

        public C0065a() {
            this.dB = new HashMap();
        }

        public void a(String str) {
            if (this.f4035b) {
                return;
            }
            this.f4035b = true;
            this.f4034a = str;
            e(com.baidu.location.h.d.d);
        }

        @Override // com.baidu.location.h.g
        public void a(boolean z) {
            if (z && this.dA != null) {
                try {
                    new JSONObject(this.dA);
                    if (a.this.A != null) {
                        SharedPreferences.Editor editorEdit = a.this.A.edit();
                        editorEdit.putString(a.z + "_newConfig", Base64.encodeToString(com.baidu.location.h.i.a(this.dA.getBytes()), 0));
                        editorEdit.apply();
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
            Map<String, Object> map = this.dB;
            if (map != null) {
                map.clear();
            }
            this.f4035b = false;
        }

        @Override // com.baidu.location.h.g
        public void b() {
            this.dz = 2;
            String strEncode = Jni.encode(this.f4034a);
            this.f4034a = null;
            this.dB.put("qt", "conf");
            this.dB.put(HiAnalyticsConstant.Direction.REQUEST, strEncode);
        }
    }

    private static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f4037a = new a();
    }

    private a() {
        this.A = null;
        this.f4031a = false;
        this.f4032b = 16;
        this.B = 300L;
        this.f4033c = 0.75d;
        this.d = 0;
        this.e = 1;
        this.f = -0.10000000149011612d;
        this.g = 0;
        this.h = 1;
        this.i = 1;
        this.j = 10;
        this.k = 3;
        this.l = 40;
        this.n = 1;
        this.o = 0;
        this.p = 1;
        this.q = 1;
        this.r = 0;
        this.s = 0.2f;
        this.t = 0.8f;
        this.u = 0;
        this.v = null;
        this.w = 8;
        this.x = 4000;
        this.y = 1;
        this.C = null;
        this.D = null;
        this.E = false;
        this.F = null;
        this.G = null;
        this.H = null;
        this.I = null;
    }

    public static a a() {
        return b.f4037a;
    }

    private void a(LocationClientOption locationClientOption) throws Throwable {
        String str = "&ver=" + com.baidu.location.h.i.x + "&usr=" + c() + "&app=" + this.F + "&prod=" + locationClientOption.prodName + "&newwf=1";
        String strSubstring = Build.VERSION.RELEASE;
        if (strSubstring != null && strSubstring.length() > 6) {
            strSubstring = strSubstring.substring(0, 6);
        }
        String str2 = str + "&sv=" + strSubstring;
        String strB = com.baidu.location.h.i.b("ro.miui.ui.version.name");
        if (!TextUtils.isEmpty(strB)) {
            str2 = str2 + "&miui=" + strB;
        }
        String strJ = com.baidu.location.h.i.j();
        if (!TextUtils.isEmpty(strJ)) {
            str2 = str2 + "&mtk=" + strJ;
        }
        SharedPreferences sharedPreferencesA = r.a(this.I);
        String string = sharedPreferencesA != null ? sharedPreferencesA.getString("mapcity", null) : null;
        if (!TextUtils.isEmpty(string)) {
            str2 = str2 + "&city=" + string;
        }
        String string2 = this.A.getString(z + "_loc", null);
        if (!TextUtils.isEmpty(string2)) {
            try {
                str2 = str2 + "&loc=" + new String(Base64.decode(string2, 0), "UTF-8");
            } catch (Exception unused) {
            }
        }
        if (this.D == null) {
            this.D = new C0065a();
        }
        this.D.a(str2);
    }

    private void a(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.has("is_check_Per") && jSONObject.getInt("is_check_Per") > 0) {
                this.f4031a = true;
            }
            if (jSONObject.has("wfnum")) {
                this.f4032b = jSONObject.getInt("wfnum");
            }
            if (jSONObject.has("freq")) {
                this.B = jSONObject.getLong("freq");
            }
            if (jSONObject.has("wfsm")) {
                this.f4033c = jSONObject.getDouble("wfsm");
            }
            if (jSONObject.has("idmoc")) {
                this.d = jSONObject.getInt("idmoc");
            }
            if (jSONObject.has("gnmcrm")) {
                this.f = jSONObject.getDouble("gnmcrm");
            }
            if (jSONObject.has("gnmcon")) {
                this.g = jSONObject.getInt("gnmcon");
            }
            if (jSONObject.has("lpcs")) {
                this.e = jSONObject.getInt("lpcs");
            }
            if (jSONObject.has("iupl")) {
                this.h = jSONObject.getInt("iupl");
            }
            if (jSONObject.has("opetco")) {
                this.i = jSONObject.getInt("opetco");
            }
            if (jSONObject.has("ct")) {
                this.j = jSONObject.getInt("ct");
            }
            if (jSONObject.has("suci")) {
                this.k = jSONObject.getInt("suci");
            }
            if (jSONObject.has("smn")) {
                this.l = jSONObject.getInt("smn");
            }
            if (jSONObject.has("bcar")) {
                a(jSONObject);
            }
            if (jSONObject.has("ums")) {
                this.n = jSONObject.getInt("ums");
            }
            if (jSONObject.has("hpdts")) {
                this.o = jSONObject.getInt("hpdts");
            }
            if (jSONObject.has("oldts")) {
                this.p = jSONObject.getInt("oldts");
            }
            if (jSONObject.has("nlp_loc_coarse")) {
                this.q = jSONObject.optInt("nlp_loc_coarse");
            }
            if (jSONObject.has("new_loc_cache_switch")) {
                this.r = jSONObject.optInt("new_loc_cache_switch");
            }
            if (jSONObject.has("nc_same_rate")) {
                this.s = (float) jSONObject.optDouble("nc_same_rate", 0.8d);
            }
            if (jSONObject.has("cl_str_change_rate")) {
                this.t = (float) jSONObject.optDouble("cl_str_change_rate", 0.2d);
            }
            if (jSONObject.has("cl_list_switch")) {
                this.u = jSONObject.optInt("cl_list_switch", 0);
            }
            if (jSONObject.has("cl_str_switch")) {
                String[] strArrSplit = jSONObject.optString("cl_str_switch", "").split(Constants.ACCEPT_TIME_SEPARATOR_SP);
                this.v = new int[strArrSplit.length];
                int i = 0;
                for (String str2 : strArrSplit) {
                    this.v[i] = 0;
                    if (str2.length() > 0) {
                        try {
                            this.v[i] = Integer.parseInt(str2);
                        } catch (Throwable unused) {
                        }
                    }
                    i++;
                }
            }
            if (jSONObject.has("cell_number")) {
                this.w = jSONObject.optInt("cell_number", 10);
            }
            if (jSONObject.has("loc_str_length")) {
                this.x = jSONObject.optInt("loc_str_length", 4000);
            }
            if (jSONObject.has("loc_to_foreground")) {
                this.y = jSONObject.optInt("loc_to_foreground", 1);
            }
            this.C = str;
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private String c() {
        StringBuilder sb = new StringBuilder();
        sb.append("v9.521|");
        sb.append(this.G);
        sb.append(HiAnalyticsConstant.REPORT_VAL_SEPARATOR);
        String str = Build.MODEL;
        sb.append(str);
        sb.append("&cu=");
        sb.append(this.G);
        sb.append("&mb=");
        sb.append(str);
        return sb.toString();
    }

    public synchronized void a(double d, double d2, String str) {
        SharedPreferences sharedPreferences;
        if (this.H == null && str != null) {
            try {
                if (str.equals("bd09") || str.equals("wgs84mc")) {
                    double[] dArrCoorEncrypt = Jni.coorEncrypt(d2, d, BDLocation.BDLOCATION_BD09_TO_GCJ02);
                    double d3 = dArrCoorEncrypt[1];
                    double d4 = dArrCoorEncrypt[0];
                    d = d3;
                    d2 = d4;
                }
                String str2 = String.format(Locale.US, "%.5f|%.5f", Double.valueOf(d2), Double.valueOf(d));
                this.H = str2;
                String strEncodeToString = Base64.encodeToString(str2.getBytes("UTF-8"), 0);
                if (strEncodeToString != null && (sharedPreferences = this.A) != null) {
                    SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                    editorEdit.putString(z + "_loc", strEncodeToString);
                    editorEdit.apply();
                }
            } catch (Exception unused) {
                this.H = null;
            }
        }
    }

    public synchronized void a(Context context, LocationClientOption locationClientOption, String str) {
        if (!this.E && context != null) {
            this.E = true;
            this.I = context;
            if (locationClientOption == null) {
                locationClientOption = new LocationClientOption();
            }
            this.F = context.getPackageName();
            try {
                this.G = LBSAuthManager.getInstance(context).getCUID();
            } catch (Throwable unused) {
                this.G = null;
            }
            if (this.A == null) {
                this.A = context.getSharedPreferences(z + "BDLocConfig", 0);
            }
            SharedPreferences sharedPreferences = this.A;
            if (sharedPreferences != null) {
                long j = sharedPreferences.getLong(z + "_lastCheckTime", 0L);
                String string = this.A.getString(z + "_config", "");
                String string2 = this.A.getString(z + "_newConfig", "");
                if (!TextUtils.isEmpty(string2)) {
                    a(new String(com.baidu.location.h.i.b(Base64.decode(string2, 0))));
                } else if (!TextUtils.isEmpty(string)) {
                    a(string);
                    SharedPreferences.Editor editorEdit = this.A.edit();
                    editorEdit.remove(z + "_config");
                    editorEdit.apply();
                }
                if (Math.abs((System.currentTimeMillis() / 1000) - j) > this.B) {
                    long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
                    SharedPreferences.Editor editorEdit2 = this.A.edit();
                    editorEdit2.putLong(z + "_lastCheckTime", jCurrentTimeMillis);
                    editorEdit2.apply();
                    a(locationClientOption);
                }
            }
        }
    }

    public void a(JSONObject jSONObject) {
        JSONArray jSONArray;
        if (jSONObject != null) {
            double[] dArr = this.m;
            if (dArr != null && dArr.length > 0) {
                this.m = null;
            }
            try {
                if (!jSONObject.has("bcar") || (jSONArray = jSONObject.getJSONArray("bcar")) == null || jSONArray.length() <= 0) {
                    return;
                }
                if (this.m == null) {
                    this.m = new double[jSONArray.length() * 4];
                }
                int i = 0;
                int i2 = 0;
                while (i < jSONArray.length()) {
                    int i3 = i2 + 1;
                    this.m[i2] = jSONArray.getJSONObject(i).getDouble("x1");
                    int i4 = i3 + 1;
                    this.m[i3] = jSONArray.getJSONObject(i).getDouble("y1");
                    int i5 = i4 + 1;
                    this.m[i4] = jSONArray.getJSONObject(i).getDouble("x2");
                    int i6 = i5 + 1;
                    this.m[i5] = jSONArray.getJSONObject(i).getDouble("y2");
                    i++;
                    i2 = i6;
                }
            } catch (Exception unused) {
            }
        }
    }
}
