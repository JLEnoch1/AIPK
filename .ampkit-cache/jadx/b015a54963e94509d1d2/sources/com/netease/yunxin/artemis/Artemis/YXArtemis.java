package com.netease.yunxin.artemis.Artemis;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.telephony.TelephonyManager;
import androidx.annotation.Keep;
import com.netease.yunxin.artemis.Artemis.YXArtemis;
import com.netease.yunxin.artemis.ArtemisTask.YXArtemisDig;
import com.netease.yunxin.artemis.ArtemisTask.YXArtemisHttp;
import com.netease.yunxin.artemis.ArtemisTask.YXArtemisIcmp;
import com.netease.yunxin.artemis.ArtemisTask.YXArtemisTcp;
import com.netease.yunxin.artemis.ArtemisTask.YXArtemisTelnet;
import com.netease.yunxin.artemis.ArtemisTask.YXArtemisTraceRouter;
import com.netease.yunxin.artemis.ArtemisTask.YXArtemisUdp;
import com.netease.yunxin.artemis.a.f;
import com.netease.yunxin.artemis.a.g;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
@Keep
public class YXArtemis {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f17571a = 0;
    private static YXArtemis artemis;

    static {
        System.loadLibrary("artemis");
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0097  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private YXArtemis(Context context) {
        NetworkInfo activeNetworkInfo;
        NetworkInfo.State state;
        Context applicationContext = context.getApplicationContext();
        com.netease.yunxin.artemis.Network.b.a().f17585a = applicationContext;
        c.a().f17579c = applicationContext;
        g.a().f17599a = applicationContext;
        c cVarA = c.a();
        cVarA.d = a.a(cVarA.f17579c);
        f.a("artemis engine start");
        com.netease.yunxin.artemis.Network.b bVarA = com.netease.yunxin.artemis.Network.b.a();
        ConnectivityManager connectivityManager = (ConnectivityManager) bVarA.f17585a.getSystemService("connectivity");
        String str = "NONETWORK";
        if (connectivityManager != null && (activeNetworkInfo = connectivityManager.getActiveNetworkInfo()) != null && activeNetworkInfo.isAvailable()) {
            NetworkInfo networkInfo = connectivityManager.getNetworkInfo(1);
            if (networkInfo == null || (state = networkInfo.getState()) == null || !(state == NetworkInfo.State.CONNECTED || state == NetworkInfo.State.CONNECTING)) {
                TelephonyManager telephonyManager = (TelephonyManager) bVarA.f17585a.getSystemService("phone");
                if (telephonyManager != null && Build.VERSION.SDK_INT >= 23 && bVarA.f17585a.checkSelfPermission("android.permission.READ_PHONE_STATE") == 0) {
                    int networkType = telephonyManager.getNetworkType();
                    if (networkType == 19) {
                        str = "4G";
                    } else if (networkType != 20) {
                        switch (networkType) {
                            case 1:
                            case 2:
                            case 4:
                            case 7:
                            case 11:
                                str = "2G";
                                break;
                            case 3:
                            case 5:
                            case 6:
                            case 8:
                            case 9:
                            case 10:
                            case 12:
                            case 14:
                            case 15:
                                str = "3G";
                                break;
                        }
                    } else {
                        str = "5G";
                    }
                }
            } else {
                str = "WIFI";
            }
        }
        com.netease.yunxin.artemis.a.c.f17595b = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$runTask$0(String str) {
    }

    public static void runTask(Map<String, Object> map) {
        runTask(map, new YXArtemisRunTaskCallback() { // from class: ch4
            @Override // com.netease.yunxin.artemis.Artemis.YXArtemisRunTaskCallback
            public final void onCompleted(String str) {
                YXArtemis.lambda$runTask$0(str);
            }
        });
    }

    public static void setLogCallback(YXArtemisLogCallback yXArtemisLogCallback) {
        f.f17597a = yXArtemisLogCallback;
    }

    public static synchronized void startWithAppKey(Context context, String str, String str2, String str3, String str4, String str5, boolean z) {
        if (artemis != null) {
            f.a("artemis already started");
            return;
        }
        artemis = new YXArtemis(context);
        if (str == null) {
            str = "";
        }
        com.netease.yunxin.artemis.a.c.f17594a = str;
        if (str2 == null) {
            str2 = "";
        }
        com.netease.yunxin.artemis.a.c.f17596c = str2;
        if (str3 == null) {
            str3 = "";
        }
        com.netease.yunxin.artemis.a.c.d = str3;
        if (str4 == null) {
            str4 = "";
        }
        com.netease.yunxin.artemis.a.c.e = str4;
        if (str5 == null) {
            str5 = "";
        }
        com.netease.yunxin.artemis.a.c.f = str5;
        com.netease.yunxin.artemis.a.c.g = z;
    }

    public static void runTask(Map<String, Object> map, YXArtemisRunTaskCallback yXArtemisRunTaskCallback) {
        String str;
        int iIntValue;
        if (artemis == null) {
            f.a("artemis is null, please call startWithAppKey first");
            return;
        }
        c cVarA = c.a();
        try {
            Object obj = map.get("task_type");
            if (!(obj instanceof Integer)) {
                throw new Exception("task_type 'null' or 'not int'");
            }
            switch (((Integer) obj).intValue()) {
                case 1:
                    Context context = cVarA.f17579c;
                    Object obj2 = map.get("task_id");
                    if (!(obj2 instanceof String)) {
                        throw new IllegalArgumentException("task_id 'null' or 'not string'");
                    }
                    String str2 = (String) map.get("hostname");
                    String str3 = (String) map.get("port");
                    Integer num = (Integer) map.get("count");
                    JSONObject jSONObject = new JSONObject();
                    if (str2 == null) {
                        str2 = "";
                    }
                    jSONObject.put("hostname", str2);
                    if (str3 == null) {
                        str3 = "";
                    }
                    jSONObject.put("port", str3);
                    jSONObject.put("count", num != null ? num.intValue() : 0);
                    c.a().a(new YXArtemisTcp("0.0.0.0", "0.0.0.0", (String) obj2, 1, jSONObject, null, null, 0, null, context, null, yXArtemisRunTaskCallback));
                    return;
                case 2:
                    Context context2 = cVarA.f17579c;
                    Object obj3 = map.get("task_id");
                    if (!(obj3 instanceof String)) {
                        throw new IllegalArgumentException("task_id 'null' or 'not String'");
                    }
                    String str4 = (String) map.get("hostname");
                    String str5 = (String) map.get("port");
                    Integer num2 = (Integer) map.get("count");
                    JSONObject jSONObject2 = new JSONObject();
                    if (str4 == null) {
                        str4 = "";
                    }
                    jSONObject2.put("hostname", str4);
                    if (str5 == null) {
                        str5 = "";
                    }
                    jSONObject2.put("port", str5);
                    jSONObject2.put("count", num2 != null ? num2.intValue() : 0);
                    c.a().a(new YXArtemisUdp("0.0.0.0", "0.0.0.0", (String) obj3, 2, jSONObject2, null, null, 0, null, context2, null, yXArtemisRunTaskCallback));
                    return;
                case 3:
                    Context context3 = cVarA.f17579c;
                    Object obj4 = map.get("task_id");
                    if (!(obj4 instanceof String)) {
                        throw new IllegalArgumentException("task_id 'null' or 'not String'");
                    }
                    String str6 = (String) map.get("hostname");
                    Integer num3 = (Integer) map.get("count");
                    JSONObject jSONObject3 = new JSONObject();
                    if (str6 == null) {
                        str6 = "";
                    }
                    jSONObject3.put("hostname", str6);
                    jSONObject3.put("count", num3 != null ? num3.intValue() : 0);
                    c.a().a(new YXArtemisIcmp("0.0.0.0", "0.0.0.0", (String) obj4, 3, jSONObject3, null, null, 0, null, context3, null, yXArtemisRunTaskCallback));
                    return;
                case 4:
                    Context context4 = cVarA.f17579c;
                    Object obj5 = map.get("task_id");
                    if (!(obj5 instanceof String)) {
                        throw new IllegalArgumentException("task_id 'null' or 'not String'");
                    }
                    String str7 = (String) map.get("hostname");
                    String str8 = (String) map.get("port");
                    JSONObject jSONObject4 = new JSONObject();
                    if (str7 == null) {
                        str7 = "";
                    }
                    jSONObject4.put("hostname", str7);
                    if (str8 == null) {
                        str8 = "";
                    }
                    jSONObject4.put("port", str8);
                    c.a().a(new YXArtemisTelnet("0.0.0.0", "0.0.0.0", (String) obj5, 4, jSONObject4, null, null, 0, null, context4, null, yXArtemisRunTaskCallback));
                    return;
                case 5:
                    Context context5 = cVarA.f17579c;
                    Object obj6 = map.get("task_id");
                    if (!(obj6 instanceof String)) {
                        throw new IllegalArgumentException("task_id 'null' or 'not String'");
                    }
                    String str9 = (String) map.get("hostname");
                    Integer num4 = (Integer) map.get("max_ttl");
                    Integer num5 = (Integer) map.get("nflag");
                    Integer num6 = (Integer) map.get("port");
                    Integer num7 = (Integer) map.get("nprobes");
                    String str10 = (String) map.get("route");
                    Integer num8 = (Integer) map.get("tos");
                    Integer num9 = (Integer) map.get("waittime");
                    Integer num10 = (Integer) map.get("datalen");
                    JSONObject jSONObject5 = new JSONObject();
                    if (str9 == null) {
                        str9 = "";
                    }
                    jSONObject5.put("hostname", str9);
                    jSONObject5.put("max_ttl", num4 != null ? num4.intValue() : 30);
                    jSONObject5.put("nflag", num5 != null ? num5.intValue() : 0);
                    jSONObject5.put("port", num6 != null ? num6.intValue() : 33434);
                    jSONObject5.put("nprobes", num7 != null ? num7.intValue() : 3);
                    if (str10 == null) {
                        str10 = "";
                    }
                    jSONObject5.put("route", str10);
                    jSONObject5.put("tos", num8 != null ? num8.intValue() : 0);
                    jSONObject5.put("waittime", num9 != null ? num9.intValue() : 0);
                    if (num10 != null) {
                        iIntValue = num10.intValue();
                        str = "datalen";
                    } else {
                        str = "datalen";
                        iIntValue = 0;
                    }
                    jSONObject5.put(str, iIntValue);
                    c.a().a(new YXArtemisTraceRouter("0.0.0.0", "0.0.0.0", (String) obj6, 5, jSONObject5, null, null, 0, null, context5, null, yXArtemisRunTaskCallback));
                    return;
                case 6:
                    Context context6 = cVarA.f17579c;
                    Object obj7 = map.get("task_id");
                    if (!(obj7 instanceof String)) {
                        throw new IllegalArgumentException("task_id 'null' or 'not String'");
                    }
                    String str11 = (String) map.get("method");
                    String str12 = (String) map.get("url");
                    JSONObject jSONObject6 = (JSONObject) map.get("params");
                    JSONObject jSONObject7 = (JSONObject) map.get("headers");
                    JSONObject jSONObject8 = new JSONObject();
                    if (str11 == null) {
                        str11 = "";
                    }
                    jSONObject8.put("method", str11);
                    if (str12 == null) {
                        str12 = "";
                    }
                    jSONObject8.put("url", str12);
                    if (jSONObject6 == null) {
                        jSONObject6 = new JSONObject();
                    }
                    jSONObject8.put("params", jSONObject6);
                    if (jSONObject7 == null) {
                        jSONObject7 = new JSONObject();
                    }
                    jSONObject8.put("headers", jSONObject7);
                    c.a().a(new YXArtemisHttp("0.0.0.0", "0.0.0.0", (String) obj7, 6, jSONObject8, null, null, 0, null, context6, null, yXArtemisRunTaskCallback));
                    return;
                case 7:
                    Context context7 = cVarA.f17579c;
                    Object obj8 = map.get("task_id");
                    if (!(obj8 instanceof String)) {
                        throw new IllegalArgumentException("task_id 'null' or 'not String'");
                    }
                    String str13 = (String) map.get("hostname");
                    JSONObject jSONObject9 = new JSONObject();
                    if (str13 == null) {
                        str13 = "";
                    }
                    jSONObject9.put("hostname", str13);
                    c.a().a(new YXArtemisDig("0.0.0.0", "0.0.0.0", (String) obj8, 7, jSONObject9, null, null, 0, null, context7, null, yXArtemisRunTaskCallback));
                    return;
                default:
                    return;
            }
        } catch (Throwable unused) {
        }
    }
}
