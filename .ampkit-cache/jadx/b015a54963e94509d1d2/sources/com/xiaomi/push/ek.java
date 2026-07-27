package com.xiaomi.push;

import android.content.Context;
import android.text.TextUtils;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.xiaomi.clientreport.data.Config;
import com.xiaomi.clientreport.data.EventClientReport;
import com.xiaomi.clientreport.data.PerfClientReport;
import com.xiaomi.clientreport.manager.ClientReportClient;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class ek {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static a f19435a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static Map<String, hp> f463a;

    public interface a {
        void uploader(Context context, hj hjVar);
    }

    public static int a(int i) {
        if (i > 0) {
            return i + 1000;
        }
        return -1;
    }

    public static int a(Enum r1) {
        if (r1 != null) {
            if (r1 instanceof hf) {
                return r1.ordinal() + 1001;
            }
            if (r1 instanceof hp) {
                return r1.ordinal() + 2001;
            }
            if (r1 instanceof ev) {
                return r1.ordinal() + 3001;
            }
        }
        return -1;
    }

    public static Config a(Context context) {
        boolean zA = com.xiaomi.push.service.aq.a(context).a(hk.PerfUploadSwitch.a(), false);
        boolean zA2 = com.xiaomi.push.service.aq.a(context).a(hk.EventUploadNewSwitch.a(), false);
        return Config.getBuilder().setEventUploadSwitchOpen(zA2).setEventUploadFrequency(com.xiaomi.push.service.aq.a(context).a(hk.EventUploadFrequency.a(), RemoteMessageConst.DEFAULT_TTL)).setPerfUploadSwitchOpen(zA).setPerfUploadFrequency(com.xiaomi.push.service.aq.a(context).a(hk.PerfUploadFrequency.a(), RemoteMessageConst.DEFAULT_TTL)).build(context);
    }

    public static EventClientReport a(Context context, String str, String str2, int i, long j, String str3) {
        EventClientReport eventClientReportA = a(str);
        eventClientReportA.eventId = str2;
        eventClientReportA.eventType = i;
        eventClientReportA.eventTime = j;
        eventClientReportA.eventContent = str3;
        return eventClientReportA;
    }

    public static EventClientReport a(String str) {
        EventClientReport eventClientReport = new EventClientReport();
        eventClientReport.production = 1000;
        eventClientReport.reportType = 1001;
        eventClientReport.clientInterfaceId = str;
        return eventClientReport;
    }

    public static PerfClientReport a() {
        PerfClientReport perfClientReport = new PerfClientReport();
        perfClientReport.production = 1000;
        perfClientReport.reportType = 1000;
        perfClientReport.clientInterfaceId = "P100000";
        return perfClientReport;
    }

    public static PerfClientReport a(Context context, int i, long j, long j2) {
        PerfClientReport perfClientReportA = a();
        perfClientReportA.code = i;
        perfClientReportA.perfCounts = j;
        perfClientReportA.perfLatencies = j2;
        return perfClientReportA;
    }

    public static hj a(Context context, String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        hj hjVar = new hj();
        hjVar.d("category_client_report_data");
        hjVar.a("push_sdk_channel");
        hjVar.a(1L);
        hjVar.b(str);
        hjVar.a(true);
        hjVar.b(System.currentTimeMillis());
        hjVar.g(context.getPackageName());
        hjVar.e("com.xiaomi.xmsf");
        hjVar.f(com.xiaomi.push.service.bm.a());
        hjVar.c("quality_support");
        return hjVar;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static hp m414a(String str) {
        if (f463a == null) {
            synchronized (hp.class) {
                if (f463a == null) {
                    f463a = new HashMap();
                    for (hp hpVar : hp.values()) {
                        f463a.put(hpVar.f652a.toLowerCase(), hpVar);
                    }
                }
            }
        }
        hp hpVar2 = f463a.get(str.toLowerCase());
        return hpVar2 != null ? hpVar2 : hp.Invalid;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static String m415a(int i) {
        return i == 1000 ? "E100000" : i == 3000 ? "E100002" : i == 2000 ? "E100001" : i == 6000 ? "E100003" : "";
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static void m416a(Context context) {
        ClientReportClient.updateConfig(context, a(context));
    }

    public static void a(Context context, Config config) {
        ClientReportClient.init(context, config, new ei(context), new ej(context));
    }

    private static void a(Context context, hj hjVar) {
        if (m417a(context.getApplicationContext())) {
            com.xiaomi.push.service.bn.a(context.getApplicationContext(), hjVar);
            return;
        }
        a aVar = f19435a;
        if (aVar != null) {
            aVar.uploader(context, hjVar);
        }
    }

    public static void a(Context context, List<String> list) {
        if (list == null) {
            return;
        }
        try {
            Iterator<String> it = list.iterator();
            while (it.hasNext()) {
                hj hjVarA = a(context, it.next());
                if (!com.xiaomi.push.service.bm.a(hjVarA, false)) {
                    a(context, hjVarA);
                }
            }
        } catch (Throwable th) {
            com.xiaomi.channel.commonutils.logger.b.d(th.getMessage());
        }
    }

    public static void a(a aVar) {
        f19435a = aVar;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static boolean m417a(Context context) {
        return (context == null || TextUtils.isEmpty(context.getPackageName()) || !"com.xiaomi.xmsf".equals(context.getPackageName())) ? false : true;
    }
}
