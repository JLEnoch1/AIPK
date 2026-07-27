package defpackage;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Handler;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.umeng.analytics.MobclickAgent;
import com.umeng.commonsdk.UMConfigure;
import com.umeng.commonsdk.statistics.AnalyticsConstants;
import com.zcy.gov.log.greendao.EventInfo;
import com.zcy.gov.log.greendao.ExitInfo;
import com.zcy.gov.log.greendao.InitInfo;
import com.zcy.gov.log.greendao.PageInfo;
import com.zcy.gov.log.receiver.NetWorkStateReceiver;
import com.zcy.gov.log.service.LogCheckService;
import com.zcy.gov.log.service.LogReportService;
import defpackage.bz1;
import io.flutter.plugin.common.MethodChannel;
import io.flutter.plugins.connectivity.ConnectivityBroadcastReceiver;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import org.json.JSONException;
import org.json.JSONObject;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/* JADX INFO: loaded from: classes5.dex */
public class hz1 {
    private static hz1 v;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private NetWorkStateReceiver f22040a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f22042c;
    private String d;
    private String e;
    private String f;
    private String g;
    private String h;
    private String i;
    private String j;
    private String k;
    private long l;
    String n;
    private MethodChannel p;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f22041b = false;
    private Map<String, List<Long>> m = new ConcurrentHashMap();
    private long q = 300;
    private int r = 100;
    private int s = 10;
    Runnable t = null;
    Handler u = new Handler();
    private br0 o = new br0();

    class a implements Callback<bz1> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Context f22043a;

        a(Context context) {
            this.f22043a = context;
        }

        @Override // retrofit2.Callback
        public void onFailure(Call<bz1> call, Throwable th) {
            oz1.a("LogHepler#", "syncServerLogConfig:failed   " + call.toString());
        }

        @Override // retrofit2.Callback
        public void onResponse(Call<bz1> call, Response<bz1> response) {
            bz1.a.C0021a.C0022a c0022aC;
            boolean z;
            oz1.a("LogHelper#", "==================response start========================");
            if (response.body() != null && response.body().a() != null && response.body().a().size() > 0 && response.body().a().get(0) != null && response.body().a().get(0).a() != null && response.body().a().get(0).a().size() > 0) {
                oz1.a("LogHelper#", "handle response data,app type:" + hz1.this.d);
                bz1.a.C0021a c0021a = response.body().a().get(0).a().get(0);
                if (hz1.this.d.equals("a0200")) {
                    oz1.a("LogHelper#", "handle response data, zcy ...");
                    c0022aC = c0021a.e();
                } else if (hz1.this.d.equals("a0201")) {
                    oz1.a("LogHelper#", "handle response data, supplier ...");
                    c0022aC = c0021a.d();
                } else if (hz1.this.d.equals("a0202")) {
                    oz1.a("LogHelper#", "handle response data, food ...");
                    c0022aC = c0021a.a();
                } else if (hz1.this.d.equals("a0203")) {
                    oz1.a("LogHelper#", "handle response data, integration ...");
                    c0022aC = c0021a.b();
                } else if (hz1.this.d.equals("a0204")) {
                    oz1.a("LogHelper#", "handle response data, reimburse ...");
                    c0022aC = c0021a.c();
                } else {
                    c0022aC = null;
                }
                if (c0022aC != null) {
                    if (c0022aC.d() > 0 && c0022aC.d() != hz1.this.t()) {
                        hz1.this.P(this.f22043a, c0022aC.d());
                        oz1.a("LogHelper#", "handle response setSendRepeat:" + hz1.this.t());
                    }
                    if (c0022aC.b() > 0 && c0022aC.b() != hz1.this.u()) {
                        hz1.this.Q(this.f22043a, c0022aC.b());
                        oz1.a("LogHelper#", "handle response setSendThreshold:" + hz1.this.u());
                    }
                    if (c0022aC.c() > 0 && c0022aC.c() != hz1.this.q()) {
                        hz1.this.O(this.f22043a, c0022aC.c());
                        oz1.a("LogHelper#", "handle response setPageSize:" + hz1.this.q());
                    }
                    if (c0022aC.a() != null) {
                        y60.y().c();
                        bz1.a.C0021a.C0022a.C0023a c0023aA = c0022aC.a();
                        if (c0023aA.getType() == null || c0023aA.getType().size() <= 0) {
                            z = false;
                        } else {
                            loop0: while (true) {
                                z = false;
                                for (bz1.a.C0021a.C0022a.C0023a.c cVar : c0023aA.getType()) {
                                    String strA = cVar.a();
                                    int iB = cVar.b();
                                    oz1.a("LogHelper#", "handle response，updatePriority： use logtype  ...");
                                    y60.y().a("type", strA, iB);
                                    y60.y().G(strA, iB);
                                    if (!z) {
                                        if (iB == 100) {
                                            z = true;
                                        }
                                    }
                                }
                            }
                        }
                        if (c0023aA.a() != null && c0023aA.a().size() > 0) {
                            for (bz1.a.C0021a.C0022a.C0023a.C0024a c0024a : c0023aA.a()) {
                                String strA2 = c0024a.a();
                                int iB2 = c0024a.b();
                                oz1.a("LogHelper#", "handle response，updatePriority： use position  ...");
                                y60.y().a("position", strA2, iB2);
                                y60.y().H(strA2, iB2);
                                if (!z) {
                                    z = iB2 == 100;
                                }
                            }
                        }
                        if (c0023aA.b() != null && c0023aA.b().size() > 0) {
                            for (bz1.a.C0021a.C0022a.C0023a.b bVar : c0023aA.b()) {
                                int iA = bVar.a();
                                int iB3 = bVar.b();
                                oz1.a("LogHelper#", "handle response，updatePriority： use old priority  ...");
                                y60.y().a(RemoteMessageConst.Notification.PRIORITY, String.valueOf(iA), iB3);
                                y60.y().I(iA, iB3);
                                if (!z) {
                                    z = iB3 == 100;
                                }
                            }
                        }
                        if (z) {
                            y60.y().b(100);
                        }
                    }
                }
            }
            oz1.a("LogHelper#", "===================response end=======================");
        }
    }

    class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Context f22045a;

        b(Context context) {
            this.f22045a = context;
        }

        @Override // java.lang.Runnable
        public void run() {
            oz1.a("LogHelper#", "定时启动检测服务 ...  sendRepeat（秒）： " + hz1.this.q);
            LogCheckService.a(this.f22045a, new Intent(this.f22045a, (Class<?>) LogCheckService.class));
            hz1 hz1Var = hz1.this;
            hz1Var.u.postDelayed(this, hz1Var.q * 1000);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void A(JSONObject jSONObject, Context context) {
        M(System.currentTimeMillis());
        oz1.a("LogHelper#", "sdk onEventInitReport... launchid: " + this.l);
        String strOptString = jSONObject.optString("logType", "0");
        String strOptString2 = jSONObject.optString("uuid");
        String strOptString3 = jSONObject.optString("uid");
        String strOptString4 = jSONObject.optString("utmCnt_a");
        String strOptString5 = jSONObject.optString("lver");
        Integer numValueOf = Integer.valueOf(jSONObject.optInt(RemoteMessageConst.Notification.PRIORITY));
        k(jSONObject, this.h);
        String strOptString6 = jSONObject.optString("bdata");
        String strOptString7 = jSONObject.optString("ipAdder");
        double dOptDouble = jSONObject.optDouble("lat", 0.0d);
        double dOptDouble2 = jSONObject.optDouble("lng", 0.0d);
        String strOptString8 = jSONObject.optString("phoneModel");
        String strOptString9 = jSONObject.optString("carrier");
        String strOptString10 = jSONObject.optString("network");
        String strOptString11 = jSONObject.optString("scr");
        String strOptString12 = jSONObject.optString("os");
        Long lValueOf = Long.valueOf(jSONObject.optLong("createTime"));
        String strOptString13 = jSONObject.optString("b");
        String strOptString14 = jSONObject.optString("umEventId");
        x54.b().i(context, jSONObject);
        oz1.a("LogHelper#", "sdk onEventInitReport... \n params:" + jSONObject.toString());
        int iD = y60.y().D(RemoteMessageConst.Notification.PRIORITY, String.valueOf(numValueOf));
        if (iD > -1) {
            oz1.a("LogHelper#", "配置中对当前优先级：" + numValueOf + " 有新的修改，优先级改为：" + iD);
            numValueOf = Integer.valueOf(iD);
        }
        int iD2 = y60.y().D("type", strOptString);
        if (iD2 > -1) {
            oz1.a("LogHelper#", "配置中对当前日志类型：" + strOptString + " 有新的修改，优先级改为：" + iD2);
            numValueOf = Integer.valueOf(iD2);
        }
        Integer num = numValueOf;
        if (num.intValue() == 100) {
            oz1.a("LogHelper#", "priority is 100, do nothing");
            return;
        }
        oz1.a("LogHelper#", "info total:" + y60.y().w());
        oz1.a("LogHelper#", "onEventInitReport  save data...");
        InitInfo initInfo = new InitInfo(null, strOptString, strOptString3, strOptString2, Long.valueOf(this.l), strOptString4, strOptString5, num, strOptString6, strOptString7, Double.valueOf(dOptDouble), Double.valueOf(dOptDouble2), strOptString8, strOptString9, strOptString10, strOptString11, strOptString12, lValueOf, strOptString13, strOptString14, jSONObject.optString("tech"));
        y60.y().l().getInitInfoDao().save(initInfo);
        Long key2 = y60.y().l().getInitInfoDao().getKey(initInfo);
        oz1.a("LogHelper#", "info total:" + y60.y().w());
        Intent intent = new Intent(context, (Class<?>) LogReportService.class);
        intent.putExtra("INTENT_PARAM_LOGTYPE", strOptString);
        intent.putExtra("INTENT_PARAM_DBID", key2);
        intent.putExtra("INTENT_PARAM_PRIORITY", num);
        LogReportService.a(context, intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void B(JSONObject jSONObject, Context context) {
        String strOptString = jSONObject.optString("utmCnt_b");
        String strOptString2 = jSONObject.optString("utmCnt_a");
        String strOptString3 = jSONObject.optString("uuid");
        String strOptString4 = jSONObject.optString("utmUrl");
        String strOptString5 = jSONObject.optString("logType");
        long jOptLong = jSONObject.optLong("utmCnt_e");
        String strOptString6 = jSONObject.optString("umEventId");
        String strOptString7 = jSONObject.optString("pageName");
        int iOptInt = jSONObject.optInt(RemoteMessageConst.Notification.PRIORITY);
        k(jSONObject, this.h);
        String strOptString8 = jSONObject.optString("bdata");
        x54.b().i(context, jSONObject);
        oz1.a("LogHelper#", "sdk onEventPageReport... \n params:" + jSONObject.toString());
        int iD = y60.y().D(RemoteMessageConst.Notification.PRIORITY, String.valueOf(iOptInt));
        if (iD > -1) {
            oz1.a("LogHelper#", "配置中对当前优先级：" + iOptInt + " 有新的修改，优先级改为：" + iD);
            iOptInt = iD;
        }
        int iD2 = y60.y().D("type", strOptString5);
        if (iD2 > -1) {
            oz1.a("LogHelper#", "配置中对当前日志类型：" + strOptString5 + " 有新的修改，优先级改为：" + iD2);
        } else {
            iD2 = iOptInt;
        }
        if (iD2 == 100) {
            oz1.a("LogHelper#", "priority is 100, do nothing");
            return;
        }
        oz1.a("LogHelper#", "info total:" + y60.y().B());
        oz1.a("LogHelper#", "onEventPageReport  save data...");
        PageInfo pageInfo = new PageInfo(null, strOptString, strOptString2, strOptString3, strOptString4, strOptString5, Long.valueOf(this.l), Long.valueOf(jOptLong), strOptString6, strOptString7, Integer.valueOf(iD2), strOptString8, jSONObject.optString("tech"), Long.valueOf(System.currentTimeMillis()), this.i, this.e, this.j, this.f22042c);
        y60.y().l().getPageInfoDao().save(pageInfo);
        long jLongValue = y60.y().l().getPageInfoDao().getKey(pageInfo).longValue();
        oz1.a("LogHelper#", "info total:" + y60.y().B());
        oz1.a("LogHelper#", "push to server...");
        Intent intent = new Intent(context, (Class<?>) LogReportService.class);
        intent.putExtra("INTENT_PARAM_LOGTYPE", strOptString5);
        intent.putExtra("INTENT_PARAM_DBID", jLongValue);
        intent.putExtra("INTENT_PARAM_PRIORITY", iD2);
        LogReportService.a(context, intent);
    }

    private void G(Context context) {
        if (this.f22041b) {
            return;
        }
        if (this.f22040a == null) {
            this.f22040a = new NetWorkStateReceiver();
        }
        try {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction(ConnectivityBroadcastReceiver.CONNECTIVITY_ACTION);
            context.registerReceiver(this.f22040a, intentFilter);
            this.f22041b = true;
        } catch (Exception unused) {
            oz1.a("LogHelper#", "Register,Exception");
        }
    }

    private void H(Context context) {
        if (this.t == null) {
            oz1.a("LogHelper#", "create  checkRunnable...");
            b bVar = new b(context);
            this.t = bVar;
            this.u.postDelayed(bVar, 0L);
        }
    }

    private void L(Context context, String str, long j) {
        x54.b().h(context, str + "_sendtime", j);
    }

    private void M(long j) {
        this.l = j;
    }

    private void R(Context context) {
        oz1.a("LogHelper#", "syncServerLogConfig...");
        qq1 qq1Var = new qq1();
        qq1Var.p(r());
        br1 br1Var = new br1();
        br1Var.s("code", "APP_GLCONFIG_VALUE");
        br1 br1Var2 = new br1();
        qq1 qq1Var2 = new qq1();
        qq1Var2.o(null);
        qq1Var2.o(null);
        qq1Var2.o(null);
        qq1Var2.o(null);
        qq1Var2.p("CUSTOM");
        qq1Var2.o(qq1Var);
        br1Var2.o("params", qq1Var2);
        br1Var.o(RemoteMessageConst.MessageBody.PARAM, br1Var2);
        RequestBody requestBodyCreate = RequestBody.create(MediaType.parse("application/json; charset=utf-8"), br1Var.toString());
        oz1.a("LogHelper#", "==================request start========================");
        oz1.a("LogHelper#", br1Var.toString());
        oz1.a("LogHelper#", "===================request end=======================");
        try {
            Call<bz1> callStatisticsConfig = az1.c(this.f22042c, this.f, this.g, this.n).statisticsConfig(requestBodyCreate);
            oz1.a("LogHelper#", "request url: " + callStatisticsConfig.request().url());
            callStatisticsConfig.enqueue(new a(context));
        } catch (Exception e) {
            oz1.b("LogHepler#", "syncServerLogConfig:exception   " + e.toString());
        }
    }

    private void S() {
        try {
            Runnable runnable = this.t;
            if (runnable != null) {
                this.u.removeCallbacks(runnable);
                this.t = null;
                oz1.a("LogHelper#", "stop checkRunnable ...");
            }
        } catch (Exception unused) {
            oz1.a("LogHelper#", "unRegister,Exception");
        }
    }

    private void i(JSONObject jSONObject, String str) {
        try {
            jSONObject.put("bdata", "{\"channel\":\"" + str + "\"}");
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

    private void k(JSONObject jSONObject, String str) {
        if (!jSONObject.has("bdata")) {
            i(jSONObject, str);
            return;
        }
        try {
            JSONObject jSONObject2 = new JSONObject(jSONObject.optString("bdata"));
            if (jSONObject2.has("channel")) {
                return;
            }
            jSONObject2.put("channel", str);
            jSONObject.put("bdata", jSONObject2.toString());
        } catch (JSONException unused) {
            i(jSONObject, str);
        }
    }

    private void m(Context context) {
        G(context);
        H(context);
    }

    public static hz1 n() {
        if (v == null) {
            synchronized (hz1.class) {
                if (v == null) {
                    v = new hz1();
                }
            }
        }
        return v;
    }

    private long o(Context context, String str, long j) {
        return x54.b().d(context, str + "_sendtime", j);
    }

    private String r() {
        if (this.e.toUpperCase().equals("ANDROID")) {
            this.e = AnalyticsConstants.SDK_TYPE;
        } else if (this.e.toUpperCase().equals("IOS")) {
            this.e = "IOS";
        }
        if (this.d.equals("a0200")) {
            return "ZCY" + this.e + "LogConfig";
        }
        if (this.d.equals("a0201")) {
            return "Supplier" + this.e + "LogConfig";
        }
        if (this.d.equals("a0202")) {
            return "Food" + this.e + "LogConfig";
        }
        if (this.d.equals("a0203")) {
            return "Integration" + this.e + "LogConfig";
        }
        if (!this.d.equals("a0204")) {
            return "";
        }
        return "Reimburse" + this.e + "LogConfig";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public long t() {
        return this.q;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int u() {
        return this.r;
    }

    private void v(Context context) {
        this.q = x54.b().d(context, "LOG_SEND_REPEAT_KEY", this.q);
        this.r = x54.b().c(context, "LOG_SEND_THRESHOLD_KEY", this.r);
        this.s = x54.b().c(context, "LOG_SEND_PAGE_SIZE", this.s);
    }

    private void w(Context context, boolean z) {
        oz1.a("LogHelper#", "initUmeng...  ");
        UMConfigure.preInit(context, this.k, this.h);
        UMConfigure.init(context, this.k, this.h, 1, null);
        UMConfigure.setLogEnabled(z);
        UMConfigure.setEncryptEnabled(false);
        MobclickAgent.setPageCollectionMode(MobclickAgent.PageMode.MANUAL);
        MobclickAgent.setSessionContinueMillis(30000L);
        UMConfigure.setProcessEvent(true);
        String[] testDeviceInfo = UMConfigure.getTestDeviceInfo(context);
        if (testDeviceInfo == null || testDeviceInfo.length < 2) {
            return;
        }
        oz1.a("LogHelper#", "umeng deviceInfo... deviceId: " + testDeviceInfo[0] + "  mac: " + testDeviceInfo[1]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void y(JSONObject jSONObject, Context context) {
        String str;
        String strOptString = jSONObject.optString("utmCnt_b");
        String strOptString2 = jSONObject.optString("utmCnt_a");
        String strOptString3 = jSONObject.optString("scr");
        double dOptDouble = jSONObject.optDouble("mx", 0.0d);
        double dOptDouble2 = jSONObject.optDouble("my", 0.0d);
        String strOptString4 = jSONObject.optString("uuid");
        String strOptString5 = jSONObject.optString("uid");
        String strOptString6 = jSONObject.optString("evt");
        String strOptString7 = jSONObject.optString("logType");
        String strOptString8 = jSONObject.optString("utmCnt_c");
        String strOptString9 = jSONObject.optString("utmCnt_d");
        long jOptLong = jSONObject.optLong("utmCnt_e");
        int iOptInt = jSONObject.optInt(RemoteMessageConst.Notification.PRIORITY);
        String strOptString10 = jSONObject.optString("umEventId");
        k(jSONObject, this.h);
        String strOptString11 = jSONObject.optString("bdata");
        x54.b().i(context, jSONObject);
        oz1.a("LogHelper#", "sdk onEventCustomReport... \n params:" + jSONObject.toString());
        int iD = y60.y().D(RemoteMessageConst.Notification.PRIORITY, String.valueOf(iOptInt));
        if (iD > -1) {
            StringBuilder sb = new StringBuilder();
            str = strOptString2;
            sb.append("配置中对当前优先级：");
            sb.append(iOptInt);
            sb.append(" 有新的修改，优先级改为：");
            sb.append(iD);
            oz1.a("LogHelper#", sb.toString());
            iOptInt = iD;
        } else {
            str = strOptString2;
        }
        int iD2 = y60.y().D("type", strOptString7);
        if (iD2 > -1) {
            oz1.a("LogHelper#", "配置中对当前日志类型：" + strOptString7 + " 有新的修改，优先级改为：" + iD2);
            iOptInt = iD2;
        }
        int i = iOptInt;
        int iD3 = y60.y().D("position", strOptString + "." + strOptString8 + "." + strOptString9);
        if (iD3 > -1) {
            oz1.a("LogHelper#", "配置中对当前位置：" + strOptString + "." + strOptString8 + "." + strOptString9 + " 有新的修改，优先级改为：" + iD3);
        } else {
            iD3 = i;
        }
        if (iD3 == 100) {
            oz1.a("LogHelper#", "priority is 100, do nothing");
            return;
        }
        oz1.a("LogHelper#", "info total:" + y60.y().o());
        oz1.a("LogHelper#", "onEventCustomReport  save data...");
        EventInfo eventInfo = new EventInfo(null, strOptString, str, strOptString3, Double.valueOf(dOptDouble), Double.valueOf(dOptDouble2), strOptString4, strOptString5, strOptString6, strOptString7, strOptString8, strOptString9, Long.valueOf(jOptLong), Long.valueOf(this.l), strOptString10, Integer.valueOf(iD3), strOptString11, jSONObject.optString("tech"), Long.valueOf(System.currentTimeMillis()), this.i, this.e, this.j);
        y60.y().l().getEventInfoDao().save(eventInfo);
        long jLongValue = y60.y().l().getEventInfoDao().getKey(eventInfo).longValue();
        oz1.a("LogHelper#", "onEventCustomReport  save data... dbId:" + jLongValue);
        oz1.a("LogHelper#", "info total:" + y60.y().o());
        oz1.a("LogHelper#", "push to server...");
        Intent intent = new Intent(context, (Class<?>) LogReportService.class);
        intent.putExtra("INTENT_PARAM_LOGTYPE", strOptString7);
        intent.putExtra("INTENT_PARAM_DBID", jLongValue);
        intent.putExtra("INTENT_PARAM_PRIORITY", iD3);
        LogReportService.a(context, intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void z(JSONObject jSONObject, Context context) {
        oz1.a("LogHelper#", "sdk onEventExitReport...launchid: " + this.l);
        String strOptString = jSONObject.optString("logType", "4");
        String strOptString2 = jSONObject.optString("uuid");
        String strOptString3 = jSONObject.optString("uid");
        int iOptInt = jSONObject.optInt(RemoteMessageConst.Notification.PRIORITY);
        k(jSONObject, this.h);
        String strOptString4 = jSONObject.optString("bdata");
        String strOptString5 = jSONObject.optString("utmCnt");
        String strOptString6 = jSONObject.optString("umEventId");
        String strOptString7 = jSONObject.optString("utmCnt_a");
        x54.b().i(context, jSONObject);
        oz1.a("LogHelper#", "sdk onEventExitReport... \n params:" + jSONObject.toString());
        int iD = y60.y().D(RemoteMessageConst.Notification.PRIORITY, String.valueOf(iOptInt));
        if (iD > -1) {
            oz1.a("LogHelper#", "配置中对当前优先级：" + iOptInt + " 有新的修改，优先级改为：" + iD);
            iOptInt = iD;
        }
        int iD2 = y60.y().D("type", strOptString);
        if (iD2 > -1) {
            oz1.a("LogHelper#", "配置中对当前日志类型：" + strOptString + " 有新的修改，优先级改为：" + iD2);
        } else {
            iD2 = iOptInt;
        }
        if (iD2 == 100) {
            oz1.a("LogHelper#", "priority is 100, do nothing");
            return;
        }
        oz1.a("LogHelper#", "info total:" + y60.y().s());
        oz1.a("LogHelper#", "onEventExitReport  save data...");
        ExitInfo exitInfo = new ExitInfo(null, strOptString, strOptString2, strOptString3, Long.valueOf(this.l), strOptString5, strOptString6, Integer.valueOf(iD2), strOptString4, jSONObject.optString("tech"), Long.valueOf(System.currentTimeMillis()), this.i, this.e, this.j, strOptString7);
        y60.y().l().getExitInfoDao().save(exitInfo);
        long jLongValue = y60.y().l().getExitInfoDao().getKey(exitInfo).longValue();
        oz1.a("LogHelper#", "info total:" + y60.y().s());
        oz1.a("LogHelper#", "push to server...");
        Intent intent = new Intent(context, (Class<?>) LogReportService.class);
        intent.putExtra("INTENT_PARAM_LOGTYPE", strOptString);
        intent.putExtra("INTENT_PARAM_DBID", jLongValue);
        intent.putExtra("INTENT_PARAM_PRIORITY", iD2);
        LogReportService.a(context, intent);
    }

    public void C(final Context context, final JSONObject jSONObject) {
        oz1.a("LogHelper#", "sdk onEventCustomReport...");
        this.o.a().execute(new Runnable() { // from class: fz1
            @Override // java.lang.Runnable
            public final void run() {
                this.f21403a.y(jSONObject, context);
            }
        });
    }

    public void D(final Context context, final JSONObject jSONObject) {
        S();
        this.o.a().execute(new Runnable() { // from class: dz1
            @Override // java.lang.Runnable
            public final void run() {
                this.f20312a.z(jSONObject, context);
            }
        });
    }

    public void E(final Context context, final JSONObject jSONObject) {
        this.o.a().execute(new Runnable() { // from class: ez1
            @Override // java.lang.Runnable
            public final void run() {
                this.f20642a.A(jSONObject, context);
            }
        });
    }

    public void F(final Context context, final JSONObject jSONObject) {
        this.o.a().execute(new Runnable() { // from class: gz1
            @Override // java.lang.Runnable
            public final void run() {
                this.f21691a.B(jSONObject, context);
            }
        });
    }

    public void I(String str, String str2, long j) {
        List<Long> list;
        String str3 = str + str2;
        oz1.a("LogHelper#", "removeSendingInfo do remove ... dbId:" + j);
        if (this.m.containsKey(str3) && (list = this.m.get(str3)) != null && list.contains(Long.valueOf(j))) {
            list.remove(Long.valueOf(j));
            this.m.put(str3, list);
            oz1.a("LogHelper#", "removeSendingInfo ... removed...logType: " + str3 + " dbId: " + j);
        }
    }

    public void J(String str, String str2, List<Long> list) {
        if (list == null || list.size() == 0) {
            return;
        }
        for (int i = 0; i < list.size(); i++) {
            oz1.a("LogHelper#", "removeSendingInfo ... index: " + i + "  dbId:" + list.get(i));
            I(str, str2, list.get(i).longValue());
        }
    }

    public boolean K(Context context, int i, boolean z) {
        oz1.a("LogHelper#", "check sendLogToServerNow...");
        long jE = y60.y().E(i);
        long jCurrentTimeMillis = (System.currentTimeMillis() - o(context, String.valueOf(i), 0L)) / 1000;
        if (jE < u() && jCurrentTimeMillis < t()) {
            oz1.a("LogHelper#", "sendLogToServerNow... return false");
            return false;
        }
        if (z) {
            L(context, String.valueOf(i), System.currentTimeMillis());
        } else {
            LogCheckService.a(context, new Intent(context, (Class<?>) LogCheckService.class));
        }
        oz1.a("LogHelper#", "sendLogToServerNow... return true");
        return true;
    }

    public void N(MethodChannel methodChannel) {
        this.p = methodChannel;
    }

    public void O(Context context, int i) {
        this.s = i;
        x54.b().g(context, "LOG_SEND_PAGE_SIZE", i);
    }

    public void P(Context context, long j) {
        this.q = j;
        x54.b().h(context, "LOG_SEND_REPEAT_KEY", j);
    }

    public void Q(Context context, int i) {
        this.r = i;
        x54.b().g(context, "LOG_SEND_THRESHOLD_KEY", i);
    }

    public void j(String str, String str2, long j, String str3) {
        oz1.a("LogHelper#", "addSendingInfo ... " + str3 + "--dbid:" + j);
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(str2);
        String string = sb.toString();
        if (!this.m.containsKey(string)) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(Long.valueOf(j));
            this.m.put(string, arrayList);
        } else {
            List<Long> arrayList2 = this.m.get(string);
            if (arrayList2 == null) {
                arrayList2 = new ArrayList<>();
            }
            arrayList2.add(Long.valueOf(j));
            this.m.put(string, arrayList2);
        }
    }

    public void l(Context context, JSONObject jSONObject) {
        try {
            this.f22042c = jSONObject.optString("log_user_userid");
            this.d = jSONObject.optString("log_app_type", "");
            this.e = jSONObject.optString("log_app_os");
            this.f = jSONObject.optString("log_app_device_id");
            this.g = jSONObject.optString("districtCode");
            this.h = jSONObject.optString("log_app_channel");
            this.i = jSONObject.optString("lver");
            this.j = jSONObject.optString("phoneModel");
            oz1.f25089a = jSONObject.optBoolean("sdk_app_log_enable");
            this.k = jSONObject.optString("sdk_app_um_key");
            this.n = jSONObject.optString("log_config_server_url");
            oz1.a("LogHelper#", "doInit start ...   app type:" + this.d);
            xv1.c().f(this.f);
            xv1.c().i(this.f22042c);
            xv1.c().g(this.g);
            xv1.c().h(jSONObject.optString("log_server_url"));
            y60.y().F(context);
            v(context);
            w(context, oz1.f25089a);
            R(context);
            m(context);
            oz1.a("LogHelper#", "start check service ...   ");
        } catch (Exception e) {
            oz1.b("LogHelper#", e.getMessage() == null ? "Exception" : e.getMessage());
        }
    }

    public MethodChannel p() {
        return this.p;
    }

    public int q() {
        return this.s;
    }

    public Map<String, List<Long>> s() {
        return this.m;
    }

    public synchronized boolean x(String str, String str2, long j) {
        oz1.a("LogHelper#", "isSending ...");
        String str3 = str + str2;
        if (!this.m.containsKey(str3)) {
            return false;
        }
        List<Long> list = this.m.get(str3);
        if (list == null || !list.contains(Long.valueOf(j))) {
            return false;
        }
        oz1.a("LogHelper#", "isSending ... true .... " + str3 + " dbId: " + j);
        return true;
    }
}
