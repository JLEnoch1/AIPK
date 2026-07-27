package com.zcy.gov.log.service;

import android.content.Context;
import android.content.Intent;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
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
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import retrofit2.Call;

/* JADX INFO: loaded from: classes5.dex */
public class LogCheckService extends SafeJobIntentService {

    class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ List f19867a;

        a(List list) {
            this.f19867a = list;
        }

        @Override // java.lang.Runnable
        public void run() {
            hz1.n().p().invokeMethod("updateCallBack", this.f19867a);
        }
    }

    class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ List f19869a;

        b(List list) {
            this.f19869a = list;
        }

        @Override // java.lang.Runnable
        public void run() {
            hz1.n().p().invokeMethod("updateCallBack", this.f19869a);
        }
    }

    public static void a(Context context, Intent intent) {
        oz1.a("LogHelper#CheckService#", "enqueueWork...");
        JobIntentService.enqueueWork(context, (Class<?>) LogCheckService.class, 2000, intent);
    }

    private void b(int i) {
        try {
            e(i);
            d(i);
            f(i);
            c(i);
        } catch (Exception e) {
            oz1.b("LogHelper#CheckService#", e.getMessage() == null ? "Exception" : e.getMessage());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x0384 A[LOOP:0: B:5:0x0072->B:47:0x0384, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x038b A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void c(int i) {
        oz1.a("LogHelper#CheckService#", "pushEventLog ... ");
        long jP = y60.y().p(i);
        if (jP <= 0) {
            return;
        }
        oz1.a("LogHelper#CheckService#", "handleLog ... pushEventLog ... record > 0 ");
        oz1.a("LogHelper#CheckService#", "#############################################");
        oz1.a("LogHelper#CheckService#", "记录总条数：" + jP);
        long jQ = ((((long) hz1.n().q()) + jP) - 1) / ((long) hz1.n().q());
        oz1.a("LogHelper#CheckService#", "总页数：" + jQ);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        String str = "";
        int i2 = 0;
        while (true) {
            i2++;
            oz1.a("LogHelper#CheckService#", "event 页面编号：" + i2);
            int iQ = (i2 + (-1)) * hz1.n().q();
            oz1.a("LogHelper#CheckService#", "offset：" + iQ);
            int iQ2 = (int) (jP - ((long) iQ));
            if (hz1.n().q() <= iQ2) {
                iQ2 = hz1.n().q();
            }
            oz1.a("LogHelper#CheckService#", "limit：" + iQ2);
            arrayList3.clear();
            arrayList3.addAll(y60.y().n(iQ, iQ2));
            oz1.a("LogHelper#CheckService#", "event 初始获取 dbDataListForOneCycle  length " + arrayList3.size());
            if (arrayList3.size() == 0) {
                return;
            }
            ArrayList arrayList4 = new ArrayList();
            Iterator<EventInfo> it = arrayList3.iterator();
            String logType = str;
            while (it.hasNext()) {
                EventInfo next = it.next();
                long j = jP;
                if (hz1.n().x("event_", next.getLogType(), next.getId().longValue())) {
                    oz1.a("LogHelper#CheckService#", "event 本条记录正在上报，当前任务不再上报 , logType: " + next.getLogType() + ",dbId: " + next.getId());
                    it.remove();
                } else {
                    hz1.n().j("event_", next.getLogType(), next.getId().longValue(), "multi_event");
                    arrayList2.add(next.getId());
                    if (TextUtils.isEmpty(logType)) {
                        logType = next.getLogType();
                    }
                    HashMap map = new HashMap();
                    map.put("utmCnt_b", next.getUtmCnt_b());
                    map.put("utmCnt_a", next.getUtmCnt_a());
                    map.put("scr", next.getScr());
                    map.put("mx", next.getMx());
                    map.put("my", next.getMy());
                    map.put("uuid", next.getUuid());
                    map.put("uid", next.getUid());
                    map.put("evt", next.getEvt());
                    map.put("logType", next.getLogType());
                    map.put("utmCnt_c", next.getUtmCnt_c());
                    map.put("utmCnt_d", next.getUtmCnt_d());
                    map.put("utmCnt_e", next.getUtmCnt_e());
                    map.put("launchId", next.getLaunchId());
                    map.put("bdata", next.getBdata());
                    map.put("createTime", next.getCreateTime());
                    map.put("tech", next.getTech());
                    map.put("lver", next.getLver());
                    map.put("os", next.getOs());
                    map.put("phoneModel", next.getPhoneModel());
                    arrayList4.add(map);
                }
                jP = j;
            }
            long j2 = jP;
            if (arrayList4.size() > 0) {
                ArrayList arrayList5 = new ArrayList();
                Iterator<EventInfo> it2 = arrayList3.iterator();
                while (it2.hasNext()) {
                    arrayList5.add(it2.next().getId());
                }
                oz1.a("LogHelper#CheckService#", "event 实际应发送第" + i2 + "页的，" + arrayList3.size() + "条数据");
                Call<String> callStatisticsBatch = lz1.c(xv1.c().e(), xv1.c().a(), xv1.c().b(), xv1.c().d()).statisticsBatch(arrayList4);
                StringBuilder sb = new StringBuilder();
                sb.append("request url: ");
                sb.append(callStatisticsBatch.request().url());
                oz1.a("LogHelper#", sb.toString());
                try {
                } catch (IOException e) {
                    e = e;
                }
                if (callStatisticsBatch.execute().isSuccessful()) {
                    arrayList.addAll(arrayList3);
                    oz1.a("LogHelper#CheckService#", "event onResponse：isSuccessful dbDataListForOneCycle size:" + arrayList3.size());
                    oz1.a("LogHelper#CheckService#", "event onResponse：isSuccessful dbDataListForDelete size:" + arrayList.size());
                    oz1.a("LogHelper#CheckService#", "clear event info ...sendIds size: " + arrayList5.size());
                    y60.y().e(arrayList);
                    hz1.n().J("event_", logType, arrayList5);
                    try {
                        g(arrayList3, i2);
                    } catch (IOException e2) {
                        e = e2;
                        e.printStackTrace();
                        hz1.n().J("event_", logType, arrayList5);
                        oz1.a("LogHelper#CheckService#", "event onResponse：is IOException ,current page" + i2);
                    }
                } else {
                    oz1.a("LogHelper#CheckService#", "event onResponse：error");
                    hz1.n().J("event_", logType, arrayList5);
                    oz1.a("LogHelper#CheckService#", "event onResponse：is unsuccessful ,current page" + i2);
                    if (i2 < jQ) {
                        return;
                    }
                    str = logType;
                    jP = j2;
                }
            }
            oz1.a("LogHelper#CheckService#", "event -------------------------------");
            if (i2 < jQ) {
            }
        }
    }

    private void d(int i) {
        oz1.a("LogHelper#CheckService#", "pushExitLog ... ");
        long jT = y60.y().t(i);
        if (jT <= 0) {
            return;
        }
        oz1.a("LogHelper#CheckService#", "handleLog ... pushExitLog ... record > 0");
        oz1.a("LogHelper#CheckService#", "#############################################");
        oz1.a("LogHelper#CheckService#", "记录总条数：" + jT);
        long jQ = ((((long) hz1.n().q()) + jT) - 1) / ((long) hz1.n().q());
        oz1.a("LogHelper#CheckService#", "总页数：" + jQ);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        String str = "";
        int i2 = 0;
        while (true) {
            i2++;
            oz1.a("LogHelper#CheckService#", "exitInfo 页面编号：" + i2);
            int iQ = (i2 + (-1)) * hz1.n().q();
            oz1.a("LogHelper#CheckService#", "offset：" + iQ);
            int iQ2 = (int) (jT - ((long) iQ));
            if (hz1.n().q() <= iQ2) {
                iQ2 = hz1.n().q();
            }
            oz1.a("LogHelper#CheckService#", "exitInfo limit：" + iQ2);
            arrayList3.clear();
            arrayList3.addAll(y60.y().r(iQ, iQ2));
            if (arrayList3.size() == 0) {
                return;
            }
            ArrayList arrayList4 = new ArrayList();
            Iterator it = arrayList3.iterator();
            String logType = str;
            while (it.hasNext()) {
                ExitInfo exitInfo = (ExitInfo) it.next();
                long j = jT;
                long j2 = jQ;
                if (hz1.n().x("event_", exitInfo.getLogType(), exitInfo.getId().longValue())) {
                    oz1.a("LogHelper#CheckService#", "exitInfo 本条记录正在上报，当前任务不再上报 , logType: " + exitInfo.getLogType() + ",dbId: " + exitInfo.getId());
                    it.remove();
                } else {
                    hz1.n().j("exit_", exitInfo.getLogType(), exitInfo.getId().longValue(), "multi_exit");
                    arrayList2.add(exitInfo.getId());
                    if (TextUtils.isEmpty(logType)) {
                        logType = exitInfo.getLogType();
                    }
                    HashMap map = new HashMap();
                    map.put("logType", exitInfo.getLogType());
                    map.put("uuid", exitInfo.getUuid());
                    map.put("uid", exitInfo.getUid());
                    map.put("launchId", exitInfo.getLaunchId());
                    map.put("utmCnt", exitInfo.getUtmCnt());
                    map.put("bdata", exitInfo.getBdata());
                    map.put("createTime", exitInfo.getCreateTime());
                    map.put("tech", exitInfo.getTech());
                    map.put("lver", exitInfo.getLver());
                    map.put("os", exitInfo.getOs());
                    map.put("phoneModel", exitInfo.getPhoneModel());
                    map.put("utmCnt_a", exitInfo.getUtmCnt_a());
                    arrayList4.add(map);
                }
                jT = j;
                jQ = j2;
            }
            long j3 = jT;
            long j4 = jQ;
            if (arrayList4.size() > 0) {
                oz1.a("LogHelper#CheckService#", "实际应发送记录总数：" + arrayList3.size() + "current page:" + i2);
                ArrayList arrayList5 = new ArrayList();
                Iterator it2 = arrayList3.iterator();
                while (it2.hasNext()) {
                    arrayList5.add(((ExitInfo) it2.next()).getId());
                }
                Call<String> callStatisticsBatch = lz1.c(xv1.c().e(), xv1.c().a(), xv1.c().b(), xv1.c().d()).statisticsBatch(arrayList4);
                oz1.a("LogHelper#", "request url: " + callStatisticsBatch.request().url());
                try {
                    if (callStatisticsBatch.execute().isSuccessful()) {
                        arrayList.addAll(arrayList3);
                        oz1.a("LogHelper#CheckService#", "onResponse： pushExitLog isSuccessful dbDataListForOneCycle:" + arrayList3.size());
                        oz1.a("LogHelper#CheckService#", "clear init info ... dbDataListForDelete size:" + arrayList.size());
                        y60.y().g(arrayList);
                        hz1.n().J("exit_", logType, arrayList5);
                        oz1.a("LogHelper#CheckService#", "-------------------------------");
                    } else {
                        oz1.a("LogHelper#CheckService#", "onResponse：pushExitLog error");
                        hz1.n().J("exit_", logType, arrayList5);
                    }
                } catch (IOException e) {
                    e.printStackTrace();
                    oz1.a("LogHelper#CheckService#", "onFailure:pushExitLog ");
                    hz1.n().J("exit_", logType, arrayList5);
                }
            } else {
                oz1.a("LogHelper#CheckService#", "-------------------------------");
            }
            if (i2 >= j4) {
                return;
            }
            str = logType;
            jT = j3;
            jQ = j4;
        }
    }

    private void e(int i) {
        oz1.a("LogHelper#CheckService#", "pushInitLog ... ");
        long jX = y60.y().x(i);
        if (jX <= 0) {
            return;
        }
        oz1.a("LogHelper#CheckService#", "handleLog ... pushInitLog ... record > 0 ");
        oz1.a("LogHelper#CheckService#", "#############################################");
        oz1.a("LogHelper#CheckService#", "记录总条数：" + jX);
        long jQ = ((((long) hz1.n().q()) + jX) - 1) / ((long) hz1.n().q());
        oz1.a("LogHelper#CheckService#", "总页数：" + jQ);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        String str = "";
        int i2 = 0;
        while (true) {
            i2++;
            oz1.a("LogHelper#CheckService#", "页面编号：" + i2);
            int iQ = (i2 + (-1)) * hz1.n().q();
            oz1.a("LogHelper#CheckService#", "offset：" + iQ);
            int iQ2 = (int) (jX - ((long) iQ));
            if (hz1.n().q() <= iQ2) {
                iQ2 = hz1.n().q();
            }
            oz1.a("LogHelper#CheckService#", "limit：" + iQ2);
            arrayList3.clear();
            arrayList3.addAll(y60.y().v(iQ, iQ2));
            if (arrayList3.size() == 0) {
                return;
            }
            ArrayList arrayList4 = new ArrayList();
            Iterator it = arrayList3.iterator();
            String logType = str;
            while (it.hasNext()) {
                InitInfo initInfo = (InitInfo) it.next();
                long j = jX;
                long j2 = jQ;
                if (hz1.n().x("event_", initInfo.getLogType(), initInfo.getId().longValue())) {
                    oz1.a("LogHelper#CheckService#", "init 本条记录正在上报，当前任务不再上报 , logType: " + initInfo.getLogType() + ",dbId: " + initInfo.getId());
                    it.remove();
                } else {
                    hz1.n().j("init_", initInfo.getLogType(), initInfo.getId().longValue(), "multi_init");
                    arrayList2.add(initInfo.getId());
                    if (TextUtils.isEmpty(logType)) {
                        logType = initInfo.getLogType();
                    }
                    HashMap map = new HashMap();
                    map.put("logType", initInfo.getLogType());
                    map.put("uuid", initInfo.getUuid());
                    map.put("uid", initInfo.getUid());
                    map.put("launchId", initInfo.getLaunchId());
                    map.put("utmCnt_a", initInfo.getUtmCnt_a());
                    map.put("lver", initInfo.getLver());
                    map.put("bdata", initInfo.getBdata());
                    map.put("ipAdder", initInfo.getIpAdder());
                    map.put("lat", initInfo.getLat());
                    map.put("lng", initInfo.getLng());
                    map.put("phoneModel", initInfo.getPhoneModel());
                    map.put("carrier", initInfo.getCarrier());
                    map.put("network", initInfo.getNetwork());
                    map.put("scr", initInfo.getScr());
                    map.put("os", initInfo.getOs());
                    map.put("createTime", initInfo.getCreateTime());
                    map.put("b", initInfo.getB());
                    map.put("tech", initInfo.getTech());
                    arrayList4.add(map);
                }
                jX = j;
                jQ = j2;
            }
            long j3 = jX;
            long j4 = jQ;
            if (arrayList4.size() > 0) {
                oz1.a("LogHelper#CheckService#", "init 实际应发送记录总数：" + arrayList3.size() + "current page：" + i2);
                ArrayList arrayList5 = new ArrayList();
                Iterator it2 = arrayList3.iterator();
                while (it2.hasNext()) {
                    arrayList5.add(((InitInfo) it2.next()).getId());
                }
                Call<String> callStatisticsBatch = lz1.c(xv1.c().e(), xv1.c().a(), xv1.c().b(), xv1.c().d()).statisticsBatch(arrayList4);
                oz1.a("LogHelper#", "request url: " + callStatisticsBatch.request().url());
                try {
                    if (callStatisticsBatch.execute().isSuccessful()) {
                        arrayList.addAll(arrayList3);
                        oz1.a("LogHelper#CheckService#", "onResponse：push Init Log isSuccessful dbDataList:" + arrayList3.size());
                        oz1.a("LogHelper#CheckService#", "clear init info ...dbDataListForDelete size: " + arrayList.size());
                        y60.y().i(arrayList);
                        hz1.n().J("init_", logType, arrayList5);
                        oz1.a("LogHelper#CheckService#", "init -------------------------------");
                    } else {
                        oz1.a("LogHelper#CheckService#", "onResponse：push Init Log error");
                        hz1.n().J("init_", logType, arrayList5);
                    }
                } catch (IOException e) {
                    e.printStackTrace();
                    oz1.a("LogHelper#CheckService#", "onFailure：pushInitLog");
                    hz1.n().J("init_", logType, arrayList5);
                }
            } else {
                oz1.a("LogHelper#CheckService#", "init -------------------------------");
            }
            if (i2 >= j4) {
                return;
            }
            str = logType;
            jX = j3;
            jQ = j4;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x0320 A[LOOP:0: B:5:0x0084->B:47:0x0320, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0329 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void f(int i) {
        hz1.n().s().get("event_2");
        oz1.a("LogHelper#CheckService#", "pushPageLog ... ");
        long jC = y60.y().C(i);
        if (jC <= 0) {
            return;
        }
        oz1.a("LogHelper#CheckService#", "handleLog ... pushPageLog ...  record > 0 ");
        oz1.a("LogHelper#CheckService#", "#############################################");
        oz1.a("LogHelper#CheckService#", "记录总条数：" + jC);
        long jQ = ((((long) hz1.n().q()) + jC) - 1) / ((long) hz1.n().q());
        oz1.a("LogHelper#CheckService#", "总页数：" + jQ);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        String str = "";
        int i2 = 0;
        while (true) {
            i2++;
            oz1.a("LogHelper#CheckService#", "页面编号：" + i2);
            int iQ = (i2 + (-1)) * hz1.n().q();
            oz1.a("LogHelper#CheckService#", "offset：" + iQ);
            int iQ2 = (int) (jC - ((long) iQ));
            if (hz1.n().q() <= iQ2) {
                iQ2 = hz1.n().q();
            }
            oz1.a("LogHelper#CheckService#", "limit：" + iQ2);
            arrayList3.clear();
            arrayList3.addAll(y60.y().A(iQ, iQ2));
            if (arrayList3.size() == 0) {
                return;
            }
            ArrayList arrayList4 = new ArrayList();
            Iterator<PageInfo> it = arrayList3.iterator();
            String logType = str;
            while (it.hasNext()) {
                PageInfo next = it.next();
                long j = jC;
                long j2 = jQ;
                if (hz1.n().x("event_", next.getLogType(), next.getId().longValue())) {
                    oz1.a("LogHelper#CheckService#", "page 本条记录正在上报，当前任务不再上报 , logType: " + next.getLogType() + ",dbId: " + next.getId());
                    it.remove();
                } else {
                    hz1.n().j("page_", next.getLogType(), next.getId().longValue(), "multi_page");
                    arrayList2.add(next.getId());
                    if (TextUtils.isEmpty(logType)) {
                        logType = next.getLogType();
                    }
                    HashMap map = new HashMap();
                    map.put("utmCnt_b", next.getUtmCnt_b());
                    map.put("utmCnt_a", next.getUtmCnt_a());
                    map.put("uuid", next.getUuid());
                    map.put("utmUrl", next.getUtmUrl());
                    map.put("logType", next.getLogType());
                    map.put("launchId", next.getLaunchId());
                    map.put("utmCnt_e", next.getUtmCnt_e());
                    map.put("bdata", next.getBdata());
                    map.put("createTime", next.getCreateTime());
                    map.put("pageName", next.getPageName());
                    map.put("tech", next.getTech());
                    map.put("lver", next.getLver());
                    map.put("os", next.getOs());
                    map.put("phoneModel", next.getPhoneModel());
                    map.put("uid", next.getUid());
                    arrayList4.add(map);
                }
                jC = j;
                jQ = j2;
            }
            long j3 = jC;
            long j4 = jQ;
            if (arrayList4.size() > 0) {
                oz1.a("LogHelper#CheckService#", "page 实际应发送记录总数：" + arrayList4.size() + "---第" + i2 + "页");
                ArrayList arrayList5 = new ArrayList();
                Iterator<PageInfo> it2 = arrayList3.iterator();
                while (it2.hasNext()) {
                    arrayList5.add(it2.next().getId());
                }
                Call<String> callStatisticsBatch = lz1.c(xv1.c().e(), xv1.c().a(), xv1.c().b(), xv1.c().d()).statisticsBatch(arrayList4);
                oz1.a("LogHelper#", "request url: " + callStatisticsBatch.request().url());
                try {
                } catch (IOException e) {
                    e = e;
                }
                if (callStatisticsBatch.execute().isSuccessful()) {
                    arrayList.addAll(arrayList3);
                    oz1.a("LogHelper#CheckService#", "onResponse：page isSuccessful dbDataList size:" + arrayList3.size());
                    oz1.a("LogHelper#CheckService#", "clear page info ..:  dbDataListForDelete size:" + arrayList.size());
                    y60.y().k(arrayList);
                    try {
                        h(arrayList3, i2);
                        hz1.n().J("page_", logType, arrayList5);
                    } catch (IOException e2) {
                        e = e2;
                        e.printStackTrace();
                        hz1.n().J("page_", logType, arrayList5);
                    }
                } else {
                    oz1.a("LogHelper#CheckService#", "onResponse：page error");
                    hz1.n().J("page_", logType, arrayList5);
                    if (i2 < j4) {
                        return;
                    }
                    str = logType;
                    jC = j3;
                    jQ = j4;
                }
            }
            oz1.a("LogHelper#CheckService#", "page -------------------------------");
            if (i2 < j4) {
            }
        }
    }

    private void g(List<EventInfo> list, int i) {
        ArrayList arrayList = new ArrayList();
        for (EventInfo eventInfo : list) {
            HashMap map = new HashMap();
            map.put("utmCnt_b", eventInfo.getUtmCnt_b());
            map.put("utmCnt_c", eventInfo.getUtmCnt_c());
            map.put("utmCnt_d", eventInfo.getUtmCnt_d());
            map.put("evt", eventInfo.getEvt());
            map.put("createTime", eventInfo.getCreateTime());
            map.put("tech", eventInfo.getTech());
            map.put("bData", eventInfo.getBdata());
            arrayList.add(map);
        }
        oz1.a("LogHelper#CheckService#", "event update data to flutter,size:" + list.size() + "-----current page " + i);
        new Handler(Looper.getMainLooper()).post(new b(arrayList));
    }

    private void h(List<PageInfo> list, int i) {
        ArrayList arrayList = new ArrayList();
        for (PageInfo pageInfo : list) {
            HashMap map = new HashMap();
            map.put("utmCnt_b", pageInfo.getUtmCnt_b());
            map.put("bdata", pageInfo.getBdata());
            map.put("logType", pageInfo.getLogType());
            map.put("createTime", pageInfo.getCreateTime());
            map.put("utmUrl", pageInfo.getUtmUrl());
            arrayList.add(map);
        }
        oz1.a("LogHelper#CheckService#", "event update data to flutter,size:" + list.size() + "-----current page " + i);
        new Handler(getMainLooper()).post(new a(arrayList));
    }

    @Override // androidx.core.app.SafeJobIntentService, androidx.core.app.JobIntentService, android.app.Service
    public void onCreate() {
        oz1.a("LogHelper#CheckService#", "onCreate...");
        super.onCreate();
    }

    @Override // androidx.core.app.JobIntentService, android.app.Service
    public void onDestroy() {
        oz1.a("LogHelper#CheckService#", "onDestroy...");
        super.onDestroy();
    }

    @Override // androidx.core.app.JobIntentService
    protected void onHandleWork(@NonNull Intent intent) {
        NetworkCapabilities networkCapabilities;
        oz1.a("LogHelper#CheckService#", "onHandleWork... currentThreadName: " + Thread.currentThread().getName());
        ConnectivityManager connectivityManager = (ConnectivityManager) getSystemService("connectivity");
        if (Build.VERSION.SDK_INT < 23) {
            oz1.a("LogHelper#CheckService#", "SDK < 23");
            ConnectivityManager connectivityManager2 = (ConnectivityManager) getSystemService("connectivity");
            NetworkInfo networkInfo = connectivityManager2.getNetworkInfo(1);
            NetworkInfo networkInfo2 = connectivityManager2.getNetworkInfo(0);
            if (!networkInfo.isConnected() && !networkInfo2.isConnected()) {
                oz1.a("LogHelper#CheckService#", "WIFI已断开,移动数据已断开");
                return;
            }
            oz1.a("LogHelper#CheckService#", "WIFI or DATA NET is connected ... do log push (priority: 0 or 10) ...");
            b(0);
            if (hz1.n().K(this, 10, true)) {
                b(10);
            }
            if (networkInfo.isConnected()) {
                oz1.a("LogHelper#CheckService#", "WIFI is connected ... do log push (priority: 1 or 20) ...");
                b(1);
                if (hz1.n().K(this, 20, true)) {
                    b(20);
                    return;
                }
                return;
            }
            return;
        }
        oz1.a("LogHelper#CheckService#", "SDK >= 23");
        Network activeNetwork = connectivityManager.getActiveNetwork();
        if (activeNetwork == null || (networkCapabilities = connectivityManager.getNetworkCapabilities(activeNetwork)) == null) {
            return;
        }
        if (!networkCapabilities.hasTransport(1) && !networkCapabilities.hasTransport(0)) {
            oz1.a("LogHelper#CheckService#", "WIFI已断开,移动数据已断开");
            return;
        }
        oz1.a("LogHelper#CheckService#", "WIFI or DATA NET is connected ... do log push (priority: 0 or 10) ...");
        b(0);
        if (hz1.n().K(this, 10, true)) {
            b(10);
        }
        if (networkCapabilities.hasTransport(1)) {
            oz1.a("LogHelper#CheckService#", "WIFI is connected ... do log push (priority: 1 or 20) ...");
            b(1);
            if (hz1.n().K(this, 20, true)) {
                b(20);
            }
        }
    }

    @Override // android.app.Service
    public void onStart(@Nullable Intent intent, int i) {
        oz1.a("LogHelper#CheckService#", "onStart...");
        super.onStart(intent, i);
    }

    @Override // androidx.core.app.JobIntentService, android.app.Service
    public int onStartCommand(@Nullable Intent intent, int i, int i2) {
        oz1.a("LogHelper#CheckService#", "onStartCommand...");
        return super.onStartCommand(intent, i, i2);
    }
}
