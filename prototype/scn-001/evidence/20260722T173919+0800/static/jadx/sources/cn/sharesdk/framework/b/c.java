package cn.sharesdk.framework.b;

import android.text.TextUtils;
import android.util.Base64;
import cn.sharesdk.framework.ShareSDK;
import cn.sharesdk.framework.b.a.e;
import cn.sharesdk.framework.utils.SSDKLog;
import com.baidu.idl.face.platform.common.ConstantHelper;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.icinfo.hxcertcore.hxJSBridge.HXBridgeUtil;
import com.mob.MobCommunicator;
import com.mob.MobSDK;
import com.mob.tools.network.KVPair;
import com.mob.tools.network.NetworkHelper;
import com.mob.tools.utils.Data;
import com.mob.tools.utils.DeviceHelper;
import com.mob.tools.utils.Hashon;
import com.mob.tools.utils.ResHelper;
import com.xiaomi.mipush.sdk.Constants;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public class c {
    private static MobCommunicator i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private e f2715a = e.a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private DeviceHelper f2716b = DeviceHelper.getInstance(MobSDK.getContext());

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private NetworkHelper f2717c = new NetworkHelper();
    private Hashon d = new Hashon();
    private String e;
    private String f;
    private boolean g;
    private HashMap<String, String> h;

    public c() {
        try {
            this.h = (HashMap) this.f2715a.k("buffered_server_paths");
        } catch (Throwable unused) {
            this.h = new HashMap<>();
        }
        h();
    }

    private String e(String str) throws Throwable {
        boolean zC = this.f2715a.c();
        boolean zD = this.f2715a.d();
        StringBuilder sb = new StringBuilder();
        sb.append(Data.urlEncode(this.f2716b.getPackageName(), "utf-8"));
        sb.append(HiAnalyticsConstant.REPORT_VAL_SEPARATOR);
        sb.append(Data.urlEncode(this.f2716b.getAppVersionName(), "utf-8"));
        sb.append(HiAnalyticsConstant.REPORT_VAL_SEPARATOR);
        sb.append(Data.urlEncode(String.valueOf(ShareSDK.SDK_VERSION_CODE), "utf-8"));
        sb.append(HiAnalyticsConstant.REPORT_VAL_SEPARATOR);
        sb.append(Data.urlEncode(String.valueOf(this.f2716b.getPlatformCode()), "utf-8"));
        sb.append(HiAnalyticsConstant.REPORT_VAL_SEPARATOR);
        sb.append(Data.urlEncode(this.f2716b.getDetailNetworkTypeForStatic(), "utf-8"));
        sb.append(HiAnalyticsConstant.REPORT_VAL_SEPARATOR);
        if (zC) {
            sb.append(Data.urlEncode(String.valueOf(this.f2716b.getOSVersionInt()), "utf-8"));
            sb.append(HiAnalyticsConstant.REPORT_VAL_SEPARATOR);
            sb.append(Data.urlEncode(this.f2716b.getScreenSize(), "utf-8"));
            sb.append(HiAnalyticsConstant.REPORT_VAL_SEPARATOR);
            sb.append(Data.urlEncode(this.f2716b.getManufacturer(), "utf-8"));
            sb.append(HiAnalyticsConstant.REPORT_VAL_SEPARATOR);
            sb.append(Data.urlEncode(this.f2716b.getModel(), "utf-8"));
            sb.append(HiAnalyticsConstant.REPORT_VAL_SEPARATOR);
            sb.append(Data.urlEncode(this.f2716b.getCarrier(), "utf-8"));
            sb.append(HiAnalyticsConstant.REPORT_VAL_SEPARATOR);
        } else {
            sb.append("|||||");
        }
        if (zD) {
            sb.append(str);
        } else {
            sb.append(str.split("\\|")[0]);
            sb.append("|||||");
        }
        String string = sb.toString();
        SSDKLog.b().i("shorLinkMsg ===>>>>", string);
        return Base64.encodeToString(Data.AES128Encode(Data.rawMD5(String.format("%s:%s", this.f2716b.getDeviceKey(), MobSDK.getAppkey())), string), 2);
    }

    private static synchronized MobCommunicator g() {
        if (i == null) {
            i = new MobCommunicator(1024, "bb7addd7e33383b74e82aba9b1d274c73aea6c0c71fcc88730270f630dbe490e1d162004f74e9532f98e17004630fbea9b346de63c23e83a7dfad70dd47cebfd", "288e7c44e01569a905386e6341baabfcde63ec37d0f0835cc662c299a5d0072970808a7fa434f0a51fa581d09d5ec4350ba5d548eafbe1fd956fb3afd678c1fb6134c904668652ec5cceb5d85da337a0f2f13ea457cca74a01b3ba0f4c809ad30d382bba2562ec9b996ae44c3700731c1b914997ef826331759e4084a019a03f");
        }
        return i;
    }

    private void h() {
        this.e = (this.f2716b.getPackageName() + HXBridgeUtil.SPLIT_MARK + this.f2716b.getAppVersionName()) + " ShareSDK/3.9.1 " + ("Android/" + this.f2716b.getOSVersionInt());
        try {
            this.f = MobSDK.dynamicModifyUrl("api.share.mob.com");
        } catch (Throwable th) {
            this.f = MobSDK.checkRequestUrl("api.share.mob.com");
            SSDKLog.b().d("001 dynamicModifyUrl catch, no problem " + th, new Object[0]);
        }
        this.g = true;
    }

    private String i() {
        return this.f + "/conn";
    }

    private String j() {
        HashMap<String, String> map = this.h;
        if (map == null || !map.containsKey("/date")) {
            return this.f + "/date";
        }
        return this.h.get("/date") + "/date";
    }

    private String k() {
        return this.f + "/conf5";
    }

    private String l() {
        try {
            return MobSDK.dynamicModifyUrl("up.mob.com/upload/image");
        } catch (Throwable th) {
            SSDKLog.b().d("002 dynamicModifyUrl catch, no problem " + th, new Object[0]);
            return MobSDK.checkRequestUrl("up.mob.com/upload/image");
        }
    }

    private String m() {
        HashMap<String, String> map = this.h;
        if (map == null || !map.containsKey("/log4")) {
            return this.f + "/log4";
        }
        return this.h.get("/log4") + "/log4";
    }

    private String n() {
        try {
            return MobSDK.dynamicModifyUrl("l.mob.com/url/shareSdkEncryptMapping.do");
        } catch (Throwable th) {
            SSDKLog.b().d("003 dynamicModifyUrl catch, no problem " + th, new Object[0]);
            return MobSDK.checkRequestUrl("l.mob.com/url/shareSdkEncryptMapping.do");
        }
    }

    private String o() {
        HashMap<String, String> map = this.h;
        if (map == null || !map.containsKey("/snsconf")) {
            return this.f + "/snsconf";
        }
        return this.h.get("/snsconf") + "/snsconf";
    }

    public void a(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        SSDKLog.b().d("duid === " + str, new Object[0]);
        this.e += " " + str;
    }

    public void b(String str) {
        this.f = str;
    }

    public HashMap<String, Object> c() throws Throwable {
        String appkey = MobSDK.getAppkey();
        ArrayList<KVPair<String>> arrayList = new ArrayList<>();
        arrayList.add(new KVPair<>("appkey", appkey));
        arrayList.add(new KVPair<>(ConstantHelper.LOG_DE, this.f2716b.getDeviceKey()));
        arrayList.add(new KVPair<>("plat", String.valueOf(this.f2716b.getPlatformCode())));
        arrayList.add(new KVPair<>("apppkg", this.f2716b.getPackageName()));
        arrayList.add(new KVPair<>("appver", String.valueOf(this.f2716b.getAppVersion())));
        arrayList.add(new KVPair<>("sdkver", String.valueOf(ShareSDK.SDK_VERSION_CODE)));
        arrayList.add(new KVPair<>("networktype", this.f2716b.getDetailNetworkTypeForStatic()));
        ArrayList<KVPair<String>> arrayList2 = new ArrayList<>();
        arrayList2.add(new KVPair<>("User-Identity", cn.sharesdk.framework.a.a.a()));
        NetworkHelper.NetworkTimeOut networkTimeOut = new NetworkHelper.NetworkTimeOut();
        networkTimeOut.readTimout = 10000;
        networkTimeOut.connectionTimeout = 10000;
        String strHttpPost = this.f2717c.httpPost(k(), arrayList, (KVPair<String>) null, arrayList2, networkTimeOut);
        try {
            HashMap mapFromJson = new Hashon().fromJson(strHttpPost);
            if (mapFromJson.containsKey("error")) {
                if (String.valueOf(mapFromJson.get("error")).contains("'appkey' is illegal")) {
                    if (TextUtils.isEmpty(appkey)) {
                        cn.sharesdk.framework.b.a().b();
                    } else {
                        cn.sharesdk.framework.a.f2654a = true;
                    }
                }
            } else if (!TextUtils.isEmpty(appkey)) {
                cn.sharesdk.framework.a.f2655b = appkey;
            }
        } catch (Throwable th) {
            SSDKLog.b().d(th);
        }
        SSDKLog.b().i(" get server config response == %s", strHttpPost);
        return this.d.fromJson(strHttpPost);
    }

    public HashMap<String, Object> d() throws Throwable {
        ArrayList<KVPair<String>> arrayList = new ArrayList<>();
        arrayList.add(new KVPair<>("appkey", MobSDK.getAppkey()));
        arrayList.add(new KVPair<>(ConstantHelper.LOG_DE, this.f2716b.getDeviceKey()));
        ArrayList<KVPair<String>> arrayList2 = new ArrayList<>();
        arrayList2.add(new KVPair<>("User-Identity", cn.sharesdk.framework.a.a.a()));
        NetworkHelper.NetworkTimeOut networkTimeOut = new NetworkHelper.NetworkTimeOut();
        networkTimeOut.readTimout = 10000;
        networkTimeOut.connectionTimeout = 10000;
        return this.d.fromJson(this.f2717c.httpPost(o(), arrayList, (KVPair<String>) null, arrayList2, networkTimeOut));
    }

    public HashMap<String, Object> f() throws Throwable {
        return this.d.fromJson(this.f2715a.i());
    }

    public long b() throws Throwable {
        String strHttpGet;
        if (!this.f2715a.k()) {
            return 0L;
        }
        try {
            strHttpGet = this.f2717c.httpGet(j(), null, null, null);
        } catch (Throwable th) {
            SSDKLog.b().d(th);
            strHttpGet = "{}";
        }
        HashMap mapFromJson = this.d.fromJson(strHttpGet);
        if (!mapFromJson.containsKey("timestamp")) {
            return this.f2715a.b();
        }
        try {
            long jCurrentTimeMillis = System.currentTimeMillis() - ResHelper.parseLong(String.valueOf(mapFromJson.get("timestamp")));
            this.f2715a.a("service_time", Long.valueOf(jCurrentTimeMillis));
            return jCurrentTimeMillis;
        } catch (Throwable th2) {
            SSDKLog.b().d(th2);
            return this.f2715a.b();
        }
    }

    public void a(HashMap<String, String> map) {
        this.h = map;
        this.f2715a.a("buffered_server_paths", map);
    }

    public HashMap<String, Object> a() throws Throwable {
        ArrayList<KVPair<String>> arrayList = new ArrayList<>();
        arrayList.add(new KVPair<>("appkey", MobSDK.getAppkey()));
        ArrayList<KVPair<String>> arrayList2 = new ArrayList<>();
        arrayList2.add(new KVPair<>("User-Identity", cn.sharesdk.framework.a.a.a()));
        NetworkHelper.NetworkTimeOut networkTimeOut = new NetworkHelper.NetworkTimeOut();
        networkTimeOut.readTimout = 30000;
        networkTimeOut.connectionTimeout = 30000;
        String strHttpPost = this.f2717c.httpPost(i(), arrayList, (KVPair<String>) null, arrayList2, networkTimeOut);
        SSDKLog.b().i(" isConnectToServer response == %s", strHttpPost);
        return this.d.fromJson(strHttpPost);
    }

    public HashMap<String, Object> d(String str) throws Throwable {
        return this.d.fromJson(new String(Data.AES128Decode(Data.rawMD5(MobSDK.getAppkey() + Constants.COLON_SEPARATOR + this.f2716b.getDeviceKey()), Base64.decode(str, 2)), "UTF-8").trim());
    }

    public void b(HashMap<String, Object> map) throws Throwable {
        this.f2715a.g(this.d.fromHashMap(map));
    }

    public boolean a(String str, boolean z) {
        try {
            if (!MobSDK.isMob()) {
                return true;
            }
            if (!"none".equals(this.f2716b.getDetailNetworkTypeForStatic())) {
                ArrayList<KVPair<String>> arrayList = new ArrayList<>();
                arrayList.add(new KVPair<>("m", str));
                arrayList.add(new KVPair<>("t", z ? "1" : "0"));
                ArrayList<KVPair<String>> arrayList2 = new ArrayList<>();
                arrayList2.add(new KVPair<>("User-Identity", cn.sharesdk.framework.a.a.a()));
                NetworkHelper.NetworkTimeOut networkTimeOut = new NetworkHelper.NetworkTimeOut();
                networkTimeOut.readTimout = 30000;
                networkTimeOut.connectionTimeout = 30000;
                String strHttpPost = this.f2717c.httpPost(m(), arrayList, (KVPair<String>) null, arrayList2, networkTimeOut);
                SSDKLog.b().i("> Upload All Log  resp: %s", strHttpPost);
                return TextUtils.isEmpty(strHttpPost) || ((Integer) this.d.fromJson(strHttpPost).get("status")).intValue() == 200;
            }
            throw new IllegalStateException("network is disconnected!");
        } catch (Throwable th) {
            SSDKLog.b().d(th);
            return false;
        }
    }

    public ArrayList<cn.sharesdk.framework.b.a.c> e() throws Throwable {
        ArrayList<cn.sharesdk.framework.b.a.c> arrayListA = cn.sharesdk.framework.b.a.d.a();
        return arrayListA == null ? new ArrayList<>() : arrayListA;
    }

    public HashMap<String, Object> c(String str) throws Throwable {
        KVPair<String> kVPair = new KVPair<>("file", str);
        ArrayList<KVPair<String>> arrayList = new ArrayList<>();
        arrayList.add(new KVPair<>("User-Identity", cn.sharesdk.framework.a.a.a()));
        String strHttpPost = this.f2717c.httpPost(l(), (ArrayList<KVPair<String>>) null, kVPair, arrayList, (NetworkHelper.NetworkTimeOut) null);
        SSDKLog.b().i("upload file response == %s", strHttpPost);
        return this.d.fromJson(strHttpPost);
    }

    public HashMap<String, Object> a(String str, ArrayList<String> arrayList, int i2, String str2) throws Throwable {
        if (!this.g) {
            return null;
        }
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(new KVPair("key", MobSDK.getAppkey()));
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            arrayList2.add(new KVPair("urls", arrayList.get(i3).toString()));
        }
        arrayList2.add(new KVPair("deviceid", this.f2716b.getDeviceKey()));
        arrayList2.add(new KVPair("snsplat", String.valueOf(i2)));
        String strE = e(str2);
        if (TextUtils.isEmpty(strE)) {
            return null;
        }
        arrayList2.add(new KVPair("m", strE));
        new ArrayList().add(new KVPair("User-Identity", cn.sharesdk.framework.a.a.a()));
        NetworkHelper.NetworkTimeOut networkTimeOut = new NetworkHelper.NetworkTimeOut();
        networkTimeOut.readTimout = 5000;
        networkTimeOut.connectionTimeout = 5000;
        HashMap<String, Object> map = new HashMap<>();
        map.put("key", MobSDK.getAppkey());
        ArrayList arrayList3 = new ArrayList();
        for (int i4 = 0; i4 < arrayList.size(); i4++) {
            arrayList3.add(URLEncoder.encode(arrayList.get(i4), "UTF-8"));
        }
        map.put("urls", arrayList3);
        map.put("deviceid", this.f2716b.getDeviceKey());
        map.put("snsplat", Integer.valueOf(i2));
        if (TextUtils.isEmpty(strE)) {
            return null;
        }
        map.put("m", strE);
        HashMap<String, Object> map2 = (HashMap) g().requestSynchronized(map, n(), false);
        SSDKLog.b().i("> SERVER_SHORT_LINK_URL  resp: %s", map2);
        if (map2.size() == 0) {
            this.g = false;
            return null;
        }
        if (map2.get("data") == null) {
            return null;
        }
        return map2;
    }

    public void a(cn.sharesdk.framework.b.b.c cVar) throws Throwable {
        cn.sharesdk.framework.b.a.d.a(cVar.toString(), cVar.e);
    }

    public void a(ArrayList<String> arrayList) throws Throwable {
        cn.sharesdk.framework.b.a.d.a(arrayList);
    }
}
