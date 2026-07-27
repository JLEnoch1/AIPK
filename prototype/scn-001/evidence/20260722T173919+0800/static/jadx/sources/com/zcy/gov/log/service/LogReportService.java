package com.zcy.gov.log.service;

import android.content.Context;
import android.content.Intent;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import android.os.Build;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.app.JobIntentService;
import androidx.core.app.SafeJobIntentService;
import com.zcy.gov.log.greendao.EventInfo;
import com.zcy.gov.log.greendao.ExitInfo;
import com.zcy.gov.log.greendao.InitInfo;
import com.zcy.gov.log.greendao.PageInfo;
import defpackage.hz1;
import defpackage.lz1;
import defpackage.oz1;
import defpackage.xv1;
import defpackage.y60;
import java.util.ArrayList;
import java.util.HashMap;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/* JADX INFO: loaded from: classes5.dex */
public class LogReportService extends SafeJobIntentService {

    class a implements Callback<String> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ long f19871a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f19872b;

        a(long j, String str) {
            this.f19871a = j;
            this.f19872b = str;
        }

        @Override // retrofit2.Callback
        public void onFailure(Call<String> call, Throwable th) {
            hz1.n().I("exit_", this.f19872b, this.f19871a);
            oz1.a("LogHelper#Report#", "onFailure... ");
        }

        @Override // retrofit2.Callback
        public void onResponse(Call<String> call, Response<String> response) {
            if (response.isSuccessful()) {
                oz1.a("LogHelper#Report#", "hunyi response...  isSuccessful... ");
                oz1.a("LogHelper#Report#", "clear config priority  ... ");
                oz1.a("LogHelper#Report#", "delete ... ");
                y60.y().f(this.f19871a);
                hz1.n().I("exit_", this.f19872b, this.f19871a);
                return;
            }
            oz1.a("LogHelper#Report#", "response...  error... ");
            oz1.a("LogHelper#Report#", "response...  " + response.body());
            hz1.n().I("exit_", this.f19872b, this.f19871a);
        }
    }

    class b implements Callback<String> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ long f19874a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f19875b;

        b(long j, String str) {
            this.f19874a = j;
            this.f19875b = str;
        }

        @Override // retrofit2.Callback
        public void onFailure(Call<String> call, Throwable th) {
            hz1.n().I("init_", this.f19875b, this.f19874a);
            oz1.a("LogHelper#Report#", "onFailure... ");
        }

        @Override // retrofit2.Callback
        public void onResponse(Call<String> call, Response<String> response) {
            if (response.isSuccessful()) {
                oz1.a("LogHelper#Report#", "hunyi response...  isSuccessful... ");
                oz1.a("LogHelper#Report#", "clear db info ... ");
                oz1.a("LogHelper#Report#", "delete ... ");
                y60.y().h(this.f19874a);
                hz1.n().I("init_", this.f19875b, this.f19874a);
                return;
            }
            oz1.a("LogHelper#Report#", "response...  error... ");
            oz1.a("LogHelper#Report#", "response...  " + response.body());
            hz1.n().I("init_", this.f19875b, this.f19874a);
        }
    }

    class c implements Callback<String> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ long f19877a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f19878b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ PageInfo f19879c;

        c(long j, String str, PageInfo pageInfo) {
            this.f19877a = j;
            this.f19878b = str;
            this.f19879c = pageInfo;
        }

        private void a() {
            ArrayList arrayList = new ArrayList();
            HashMap map = new HashMap();
            map.put("utmCnt_b", this.f19879c.getUtmCnt_b());
            map.put("bdata", this.f19879c.getBdata());
            map.put("logType", this.f19879c.getLogType());
            map.put("createTime", this.f19879c.getCreateTime());
            map.put("utmUrl", this.f19879c.getUtmUrl());
            arrayList.add(map);
            hz1.n().p().invokeMethod("updateCallBack", arrayList);
        }

        @Override // retrofit2.Callback
        public void onFailure(Call<String> call, Throwable th) {
            hz1.n().I("page_", this.f19878b, this.f19877a);
        }

        @Override // retrofit2.Callback
        public void onResponse(Call<String> call, Response<String> response) {
            if (!response.isSuccessful()) {
                hz1.n().I("page_", this.f19878b, this.f19877a);
                return;
            }
            oz1.a("LogHelper#Report#", "delete ... ");
            y60.y().j(this.f19877a);
            hz1.n().I("page_", this.f19878b, this.f19877a);
            a();
        }
    }

    class d implements Callback<String> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ long f19880a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f19881b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ EventInfo f19882c;

        d(long j, String str, EventInfo eventInfo) {
            this.f19880a = j;
            this.f19881b = str;
            this.f19882c = eventInfo;
        }

        private void a() {
            ArrayList arrayList = new ArrayList();
            HashMap map = new HashMap();
            map.put("utmCnt_b", this.f19882c.getUtmCnt_b());
            map.put("utmCnt_c", this.f19882c.getUtmCnt_c());
            map.put("utmCnt_d", this.f19882c.getUtmCnt_d());
            map.put("evt", this.f19882c.getEvt());
            map.put("createTime", this.f19882c.getCreateTime());
            map.put("tech", this.f19882c.getTech());
            map.put("bData", this.f19882c.getBdata());
            arrayList.add(map);
            hz1.n().p().invokeMethod("updateCallBack", arrayList);
        }

        @Override // retrofit2.Callback
        public void onFailure(Call<String> call, Throwable th) {
            hz1.n().I("event_", this.f19881b, this.f19880a);
        }

        @Override // retrofit2.Callback
        public void onResponse(Call<String> call, Response<String> response) {
            if (!response.isSuccessful()) {
                hz1.n().I("event_", this.f19881b, this.f19880a);
                return;
            }
            oz1.a("LogHelper#Report#", "delete ... ");
            y60.y().d(this.f19880a);
            hz1.n().I("event_", this.f19881b, this.f19880a);
            a();
        }
    }

    public static void a(Context context, Intent intent) {
        JobIntentService.enqueueWork(context, (Class<?>) LogReportService.class, 1000, intent);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:20:0x003e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void b(java.lang.String r6, long r7) {
        /*
            r5 = this;
            int r0 = r6.hashCode()     // Catch: java.lang.Exception -> L5a
            r1 = 4
            r2 = 3
            r3 = 2
            r4 = 1
            switch(r0) {
                case 48: goto L34;
                case 49: goto L2a;
                case 50: goto L20;
                case 51: goto L16;
                case 52: goto Lc;
                default: goto Lb;
            }     // Catch: java.lang.Exception -> L5a
        Lb:
            goto L3e
        Lc:
            java.lang.String r0 = "4"
            boolean r0 = r6.equals(r0)     // Catch: java.lang.Exception -> L5a
            if (r0 == 0) goto L3e
            r0 = 1
            goto L3f
        L16:
            java.lang.String r0 = "3"
            boolean r0 = r6.equals(r0)     // Catch: java.lang.Exception -> L5a
            if (r0 == 0) goto L3e
            r0 = 3
            goto L3f
        L20:
            java.lang.String r0 = "2"
            boolean r0 = r6.equals(r0)     // Catch: java.lang.Exception -> L5a
            if (r0 == 0) goto L3e
            r0 = 4
            goto L3f
        L2a:
            java.lang.String r0 = "1"
            boolean r0 = r6.equals(r0)     // Catch: java.lang.Exception -> L5a
            if (r0 == 0) goto L3e
            r0 = 2
            goto L3f
        L34:
            java.lang.String r0 = "0"
            boolean r0 = r6.equals(r0)     // Catch: java.lang.Exception -> L5a
            if (r0 == 0) goto L3e
            r0 = 0
            goto L3f
        L3e:
            r0 = -1
        L3f:
            if (r0 == 0) goto L56
            if (r0 == r4) goto L52
            if (r0 == r3) goto L4e
            if (r0 == r2) goto L4e
            if (r0 == r1) goto L4a
            goto L6d
        L4a:
            r5.c(r6, r7)     // Catch: java.lang.Exception -> L5a
            goto L6d
        L4e:
            r5.f(r6, r7)     // Catch: java.lang.Exception -> L5a
            goto L6d
        L52:
            r5.d(r6, r7)     // Catch: java.lang.Exception -> L5a
            goto L6d
        L56:
            r5.e(r6, r7)     // Catch: java.lang.Exception -> L5a
            goto L6d
        L5a:
            r6 = move-exception
            java.lang.String r7 = r6.getMessage()
            if (r7 != 0) goto L64
            java.lang.String r6 = "Exception"
            goto L68
        L64:
            java.lang.String r6 = r6.getMessage()
        L68:
            java.lang.String r7 = "LogHelper#Report#"
            defpackage.oz1.b(r7, r6)
        L6d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.zcy.gov.log.service.LogReportService.b(java.lang.String, long):void");
    }

    private void c(String str, long j) {
        oz1.a("LogHelper#Report#", "reportEventLog...  dbId:" + j);
        if (hz1.n().x("event_", str, j)) {
            oz1.a("LogHelper#", "this log is sending,return , logType: " + str + ",dbId: " + j);
            return;
        }
        oz1.a("LogHelper#", "LogReportService  do report , logType: " + str);
        hz1.n().j("event_", str, j, "multi_event");
        EventInfo eventInfoM = y60.y().m(j);
        if (eventInfoM == null) {
            return;
        }
        HashMap map = new HashMap();
        map.put("utmCnt_b", eventInfoM.getUtmCnt_b());
        map.put("utmCnt_a", eventInfoM.getUtmCnt_a());
        map.put("scr", eventInfoM.getScr());
        map.put("mx", eventInfoM.getMx());
        map.put("my", eventInfoM.getMy());
        map.put("uuid", eventInfoM.getUuid());
        map.put("uid", eventInfoM.getUid());
        map.put("evt", eventInfoM.getEvt());
        map.put("logType", eventInfoM.getLogType());
        map.put("utmCnt_c", eventInfoM.getUtmCnt_c());
        map.put("utmCnt_d", eventInfoM.getUtmCnt_d());
        map.put("utmCnt_e", eventInfoM.getUtmCnt_e());
        map.put("launchId", eventInfoM.getLaunchId());
        map.put("bdata", eventInfoM.getBdata());
        map.put("createTime", eventInfoM.getCreateTime());
        map.put("tech", eventInfoM.getTech());
        map.put("lver", eventInfoM.getLver());
        map.put("os", eventInfoM.getOs());
        map.put("phoneModel", eventInfoM.getPhoneModel());
        oz1.a("LogHelper#Report#", "push data to hunyi... ");
        Call<String> callStatistics = lz1.c(xv1.c().e(), xv1.c().a(), xv1.c().b(), xv1.c().d()).statistics(map);
        oz1.a("LogHelper#", "request url: " + callStatistics.request().url());
        callStatistics.enqueue(new d(j, str, eventInfoM));
    }

    private void d(String str, long j) {
        oz1.a("LogHelper#Report#", "reportExitLog...  dbId:" + j);
        if (hz1.n().x("exit_", str, j)) {
            oz1.a("LogHelper#", "this log is sending,return , logType: " + str + ",dbId: " + j);
            return;
        }
        oz1.a("LogHelper#", "LogReportService  do report , logType: " + str);
        hz1.n().j("exit_", str, j, "single_exit");
        ExitInfo exitInfoQ = y60.y().q(j);
        if (exitInfoQ == null) {
            return;
        }
        HashMap map = new HashMap();
        map.put("logType", exitInfoQ.getLogType());
        map.put("uuid", exitInfoQ.getUuid());
        map.put("uid", exitInfoQ.getUid());
        map.put("launchId", exitInfoQ.getLaunchId());
        map.put("utmCnt", exitInfoQ.getUtmCnt());
        map.put("bdata", exitInfoQ.getBdata());
        map.put("createTime", exitInfoQ.getCreateTime());
        map.put("tech", exitInfoQ.getTech());
        map.put("lver", exitInfoQ.getLver());
        map.put("os", exitInfoQ.getOs());
        map.put("phoneModel", exitInfoQ.getPhoneModel());
        map.put("utmCnt_a", exitInfoQ.getUtmCnt_a());
        oz1.a("LogHelper#Report#", "push data to hunyi... ");
        Call<String> callStatistics = lz1.c(xv1.c().e(), xv1.c().a(), xv1.c().b(), xv1.c().d()).statistics(map);
        oz1.a("LogHelper#", "request url: " + callStatistics.request().url());
        callStatistics.enqueue(new a(j, str));
    }

    private void e(String str, long j) {
        oz1.a("LogHelper#Report#", "reportInitLog...  dbId:" + j);
        if (hz1.n().x("init_", str, j)) {
            oz1.a("LogHelper#", "this log is sending,return , logType: " + str + ",dbId: " + j);
            return;
        }
        oz1.a("LogHelper#", "LogReportService  do report , logType: " + str);
        hz1.n().j("init_", str, j, "single_init");
        InitInfo initInfoU = y60.y().u(j);
        if (initInfoU == null) {
            return;
        }
        HashMap map = new HashMap();
        map.put("logType", initInfoU.getLogType());
        map.put("uuid", initInfoU.getUuid());
        map.put("uid", initInfoU.getUid());
        map.put("launchId", initInfoU.getLaunchId());
        map.put("utmCnt_a", initInfoU.getUtmCnt_a());
        map.put("lver", initInfoU.getLver());
        map.put("bdata", initInfoU.getBdata());
        map.put("ipAdder", initInfoU.getIpAdder());
        map.put("lat", initInfoU.getLat());
        map.put("lng", initInfoU.getLng());
        map.put("phoneModel", initInfoU.getPhoneModel());
        map.put("carrier", initInfoU.getCarrier());
        map.put("network", initInfoU.getNetwork());
        map.put("scr", initInfoU.getScr());
        map.put("os", initInfoU.getOs());
        map.put("createTime", initInfoU.getCreateTime());
        map.put("b", initInfoU.getB());
        map.put("tech", initInfoU.getTech());
        oz1.a("LogHelper#Report#", "push data to hunyi... ");
        Call<String> callStatistics = lz1.c(xv1.c().e(), xv1.c().a(), xv1.c().b(), xv1.c().d()).statistics(map);
        oz1.a("LogHelper#", "request url: " + callStatistics.request().url());
        callStatistics.enqueue(new b(j, str));
    }

    private void f(String str, long j) {
        oz1.a("LogHelper#Report#", "reportPageLog...  dbId:" + j);
        if (hz1.n().x("page_", str, j)) {
            oz1.a("LogHelper#", "this log is sending,return , logType: " + str + ",dbId: " + j);
            return;
        }
        oz1.a("LogHelper#", "LogReportService  do report , logType: " + str);
        hz1.n().j("page_", str, j, "single_page");
        PageInfo pageInfoZ = y60.y().z(j);
        if (pageInfoZ == null) {
            return;
        }
        HashMap map = new HashMap();
        map.put("utmCnt_b", pageInfoZ.getUtmCnt_b());
        map.put("utmCnt_a", pageInfoZ.getUtmCnt_a());
        map.put("uuid", pageInfoZ.getUuid());
        map.put("utmUrl", pageInfoZ.getUtmUrl());
        map.put("logType", pageInfoZ.getLogType());
        map.put("launchId", pageInfoZ.getLaunchId());
        map.put("utmCnt_e", pageInfoZ.getUtmCnt_e());
        map.put("bdata", pageInfoZ.getBdata());
        map.put("createTime", pageInfoZ.getCreateTime());
        map.put("pageName", pageInfoZ.getPageName());
        map.put("tech", pageInfoZ.getTech());
        map.put("lver", pageInfoZ.getLver());
        map.put("os", pageInfoZ.getOs());
        map.put("phoneModel", pageInfoZ.getPhoneModel());
        map.put("uid", pageInfoZ.getUid());
        oz1.a("LogHelper#Report#", "push data to hunyi... ");
        Call<String> callStatistics = lz1.c(xv1.c().e(), xv1.c().a(), xv1.c().b(), xv1.c().d()).statistics(map);
        oz1.a("LogHelper#", "request url: " + callStatistics.request().url());
        callStatistics.enqueue(new c(j, str, pageInfoZ));
    }

    @Override // androidx.core.app.SafeJobIntentService, androidx.core.app.JobIntentService, android.app.Service
    public void onCreate() {
        oz1.a("LogHelper#Report#", "onCreate...");
        super.onCreate();
    }

    @Override // androidx.core.app.JobIntentService, android.app.Service
    public void onDestroy() {
        oz1.a("LogHelper#Report#", "onDestroy...");
        super.onDestroy();
    }

    @Override // androidx.core.app.JobIntentService
    protected void onHandleWork(@NonNull Intent intent) {
        NetworkCapabilities networkCapabilities;
        oz1.a("LogHelper#Report#", "onHandleWork...  currentThreadName:" + Thread.currentThread().getName());
        String stringExtra = intent.getStringExtra("INTENT_PARAM_LOGTYPE");
        long longExtra = intent.getLongExtra("INTENT_PARAM_DBID", -1L);
        int intExtra = intent.getIntExtra("INTENT_PARAM_PRIORITY", -1);
        oz1.a("LogHelper#Report#", "onHandleWork...  dbId:" + longExtra + " currentLogType：" + stringExtra + " currentLogPriority：" + intExtra);
        if (Integer.parseInt(stringExtra) < 0 || longExtra < 0) {
            return;
        }
        ConnectivityManager connectivityManager = (ConnectivityManager) getSystemService("connectivity");
        if (Build.VERSION.SDK_INT < 23) {
            oz1.a("LogHelper#Report#", "SDK < 23");
            ConnectivityManager connectivityManager2 = (ConnectivityManager) getSystemService("connectivity");
            NetworkInfo networkInfo = connectivityManager2.getNetworkInfo(1);
            NetworkInfo networkInfo2 = connectivityManager2.getNetworkInfo(0);
            if (!networkInfo.isConnected() && !networkInfo2.isConnected()) {
                oz1.a("LogHelper#Report#", "WIFI已断开,移动数据已断开");
                return;
            }
            oz1.a("LogHelper#Report#", "priority == " + intExtra);
            if (intExtra == 0) {
                b(stringExtra, longExtra);
            } else if (intExtra == 10) {
                if (hz1.n().K(this, 10, false)) {
                    b(stringExtra, longExtra);
                }
            } else if (intExtra == 1 && hz1.n().K(this, 1, false)) {
                oz1.a("LogHelper#Report#", "call sendLogToServerNow： true ...");
                b(stringExtra, longExtra);
            }
            if (networkInfo.isConnected()) {
                oz1.a("LogHelper#Report#", "wifi is connected... ");
                if (intExtra == 1) {
                    oz1.a("LogHelper#Report#", "send now ...");
                    b(stringExtra, longExtra);
                    return;
                } else {
                    if (intExtra == 20 && hz1.n().K(this, 10, false)) {
                        oz1.a("LogHelper#Report#", "call sendLogToServerNow： true ...");
                        b(stringExtra, longExtra);
                        return;
                    }
                    return;
                }
            }
            return;
        }
        oz1.a("LogHelper#Report#", "SDK >= 23");
        Network activeNetwork = connectivityManager.getActiveNetwork();
        if (activeNetwork == null || (networkCapabilities = connectivityManager.getNetworkCapabilities(activeNetwork)) == null) {
            return;
        }
        if (!networkCapabilities.hasTransport(1) && !networkCapabilities.hasTransport(0)) {
            oz1.a("LogHelper#Report#", "WIFI已断开,移动数据已断开");
            return;
        }
        oz1.a("LogHelper#Report#", "priority == " + intExtra);
        if (intExtra == 0) {
            b(stringExtra, longExtra);
        } else if (intExtra == 10) {
            if (hz1.n().K(this, 10, false)) {
                oz1.a("LogHelper#Report#", "call sendLogToServerNow： true ...");
                b(stringExtra, longExtra);
            }
        } else if (intExtra == 1 && hz1.n().K(this, 1, false)) {
            oz1.a("LogHelper#Report#", "call sendLogToServerNow： true ...");
            b(stringExtra, longExtra);
        }
        if (networkCapabilities.hasTransport(1)) {
            oz1.a("LogHelper#Report#", "wifi is connected... ");
            if (intExtra == 1) {
                oz1.a("LogHelper#Report#", "send now ...");
                b(stringExtra, longExtra);
            } else if (intExtra == 20 && hz1.n().K(this, 10, false)) {
                oz1.a("LogHelper#Report#", "call sendLogToServerNow： true ...");
                b(stringExtra, longExtra);
            }
        }
    }

    @Override // android.app.Service
    public void onStart(@Nullable Intent intent, int i) {
        oz1.a("LogHelper#Report#", "onStart...");
        super.onStart(intent, i);
    }

    @Override // androidx.core.app.JobIntentService, android.app.Service
    public int onStartCommand(@Nullable Intent intent, int i, int i2) {
        oz1.a("LogHelper#Report#", "onStartCommand...");
        return super.onStartCommand(intent, i, i2);
    }
}
