package com.huawei.hms.framework.network.grs.g;

import android.content.Context;
import anet.channel.strategy.dispatch.DispatchConstants;
import com.baidu.mapapi.SDKInitializer;
import com.huawei.hms.framework.common.ExceptionCode;
import com.huawei.hms.framework.common.Logger;
import com.huawei.hms.framework.common.NetworkUtil;
import com.huawei.hms.framework.common.StringUtils;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.huawei.hms.framework.common.hianalytics.HianalyticsHelper;
import com.huawei.hms.framework.common.hianalytics.LinkedHashMapPack;
import com.umeng.analytics.pro.bt;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class f {

    static class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ long f12272a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Context f12273b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ ArrayList f12274c;
        final /* synthetic */ JSONArray d;

        a(long j, Context context, ArrayList arrayList, JSONArray jSONArray) {
            this.f12272a = j;
            this.f12273b = context;
            this.f12274c = arrayList;
            this.d = jSONArray;
        }

        @Override // java.lang.Runnable
        public void run() {
            boolean z;
            com.huawei.hms.framework.network.grs.g.l.a aVar = new com.huawei.hms.framework.network.grs.g.l.a();
            aVar.put("total_time", this.f12272a);
            aVar.put(bt.T, NetworkUtil.netWork(this.f12273b));
            Iterator it = this.f12274c.iterator();
            while (true) {
                if (!it.hasNext()) {
                    z = false;
                    break;
                }
                e eVar = (e) it.next();
                if (eVar.m()) {
                    aVar.put(f.b(eVar));
                    it.remove();
                    z = true;
                    break;
                }
            }
            if (!z && this.f12274c.size() > 0) {
                ArrayList arrayList = this.f12274c;
                e eVar2 = (e) arrayList.get(arrayList.size() - 1);
                aVar.put(f.b(eVar2));
                this.f12274c.remove(eVar2);
            }
            if (this.f12274c.size() > 0) {
                Iterator it2 = this.f12274c.iterator();
                while (it2.hasNext()) {
                    this.d.put(new JSONObject(f.b((e) it2.next())));
                }
            }
            if (this.d.length() > 0) {
                aVar.put("failed_info", this.d.toString());
            }
            Logger.d("HaReportHelper", "grssdk report data to aiops is: %s", new JSONObject(aVar.get()));
            HianalyticsHelper.getInstance().onEvent(aVar.get(), "grs_request");
        }
    }

    public static void a(ArrayList<e> arrayList, long j, JSONArray jSONArray, Context context) {
        if (context == null || arrayList == null || arrayList.size() <= 0 || !HianalyticsHelper.getInstance().isEnableReportNoSeed(context)) {
            return;
        }
        HianalyticsHelper.getInstance().getReportExecutor().submit(new a(j, context, arrayList, jSONArray));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static LinkedHashMap<String, String> b(e eVar) {
        LinkedHashMapPack linkedHashMapPack = new LinkedHashMapPack();
        Exception excD = eVar.d();
        if (excD != null) {
            linkedHashMapPack.put(SDKInitializer.SDK_BROADTCAST_INTENT_EXTRA_INFO_KEY_ERROR_CODE, ExceptionCode.getErrorCodeFromException(excD));
            linkedHashMapPack.put(CrashHianalyticsData.EXCEPTION_NAME, excD.getClass().getSimpleName());
            linkedHashMapPack.put("message", StringUtils.anonymizeMessage(excD.getMessage()));
        } else {
            linkedHashMapPack.put(SDKInitializer.SDK_BROADTCAST_INTENT_EXTRA_INFO_KEY_ERROR_CODE, eVar.b());
            linkedHashMapPack.put(CrashHianalyticsData.EXCEPTION_NAME, eVar.c());
        }
        try {
            linkedHashMapPack.put(DispatchConstants.DOMAIN, new URL(eVar.k()).getHost());
        } catch (MalformedURLException e) {
            Logger.w("HaReportHelper", "report host MalformedURLException", e);
        }
        linkedHashMapPack.put("req_start_time", eVar.g());
        linkedHashMapPack.put("req_end_time", eVar.f());
        linkedHashMapPack.put("req_total_time", eVar.h());
        return linkedHashMapPack.getAll();
    }
}
