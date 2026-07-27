package com.xiaomi.clientreport.manager;

import android.content.Context;
import com.xiaomi.clientreport.data.Config;
import com.xiaomi.clientreport.data.EventClientReport;
import com.xiaomi.clientreport.data.PerfClientReport;
import com.xiaomi.clientreport.processor.IEventProcessor;
import com.xiaomi.clientreport.processor.IPerfProcessor;
import com.xiaomi.push.ai;
import com.xiaomi.push.bm;
import com.xiaomi.push.bn;
import com.xiaomi.push.bo;
import com.xiaomi.push.bp;
import com.xiaomi.push.bq;
import com.xiaomi.push.bt;
import com.xiaomi.push.l;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: classes5.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int f19183a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static volatile a f173a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private Context f174a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private Config f175a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private IEventProcessor f176a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private IPerfProcessor f177a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private String f178a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private ExecutorService f180a = Executors.newSingleThreadExecutor();

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private HashMap<String, HashMap<String, com.xiaomi.clientreport.data.a>> f179a = new HashMap<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private HashMap<String, ArrayList<com.xiaomi.clientreport.data.a>> f19184b = new HashMap<>();

    static {
        f19183a = l.m674a() ? 30 : 10;
    }

    private a(Context context) {
        this.f174a = context;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int a() {
        HashMap<String, ArrayList<com.xiaomi.clientreport.data.a>> map = this.f19184b;
        if (map == null) {
            return 0;
        }
        Iterator<String> it = map.keySet().iterator();
        int size = 0;
        while (it.hasNext()) {
            ArrayList<com.xiaomi.clientreport.data.a> arrayList = this.f19184b.get(it.next());
            size += arrayList != null ? arrayList.size() : 0;
        }
        return size;
    }

    public static a a(Context context) {
        if (f173a == null) {
            synchronized (a.class) {
                if (f173a == null) {
                    f173a = new a(context);
                }
            }
        }
        return f173a;
    }

    private void a(ai.a aVar, int i) {
        ai.a(this.f174a).b(aVar, i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int b() {
        HashMap<String, HashMap<String, com.xiaomi.clientreport.data.a>> map = this.f179a;
        int i = 0;
        if (map != null) {
            Iterator<String> it = map.keySet().iterator();
            while (it.hasNext()) {
                HashMap<String, com.xiaomi.clientreport.data.a> map2 = this.f179a.get(it.next());
                if (map2 != null) {
                    Iterator<String> it2 = map2.keySet().iterator();
                    while (it2.hasNext()) {
                        com.xiaomi.clientreport.data.a aVar = map2.get(it2.next());
                        if (aVar instanceof PerfClientReport) {
                            i = (int) (((long) i) + ((PerfClientReport) aVar).perfCounts);
                        }
                    }
                }
            }
        }
        return i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(EventClientReport eventClientReport) {
        IEventProcessor iEventProcessor = this.f176a;
        if (iEventProcessor != null) {
            iEventProcessor.mo156a(eventClientReport);
            if (a() < 10) {
                a(new d(this), f19183a);
            } else {
                d();
                ai.a(this.f174a).m221a("100888");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(PerfClientReport perfClientReport) {
        IPerfProcessor iPerfProcessor = this.f177a;
        if (iPerfProcessor != null) {
            iPerfProcessor.mo156a(perfClientReport);
            if (b() < 10) {
                a(new f(this), f19183a);
            } else {
                e();
                ai.a(this.f174a).m221a("100889");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d() {
        try {
            this.f176a.b();
        } catch (Exception e) {
            com.xiaomi.channel.commonutils.logger.b.d("we: " + e.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e() {
        try {
            this.f177a.b();
        } catch (Exception e) {
            com.xiaomi.channel.commonutils.logger.b.d("wp: " + e.getMessage());
        }
    }

    private void f() {
        if (a(this.f174a).m153a().isEventUploadSwitchOpen()) {
            bn bnVar = new bn(this.f174a);
            int eventUploadFrequency = (int) a(this.f174a).m153a().getEventUploadFrequency();
            if (eventUploadFrequency < 1800) {
                eventUploadFrequency = 1800;
            }
            if (System.currentTimeMillis() - bt.a(this.f174a).a("sp_client_report_status", "event_last_upload_time", 0L) > eventUploadFrequency * 1000) {
                ai.a(this.f174a).a(new h(this, bnVar), 10);
            }
            synchronized (a.class) {
                if (!ai.a(this.f174a).a((ai.a) bnVar, eventUploadFrequency)) {
                    ai.a(this.f174a).m221a("100886");
                    ai.a(this.f174a).a((ai.a) bnVar, eventUploadFrequency);
                }
            }
        }
    }

    private void g() {
        if (a(this.f174a).m153a().isPerfUploadSwitchOpen()) {
            bo boVar = new bo(this.f174a);
            int perfUploadFrequency = (int) a(this.f174a).m153a().getPerfUploadFrequency();
            if (perfUploadFrequency < 1800) {
                perfUploadFrequency = 1800;
            }
            if (System.currentTimeMillis() - bt.a(this.f174a).a("sp_client_report_status", "perf_last_upload_time", 0L) > perfUploadFrequency * 1000) {
                ai.a(this.f174a).a(new i(this, boVar), 15);
            }
            synchronized (a.class) {
                if (!ai.a(this.f174a).a((ai.a) boVar, perfUploadFrequency)) {
                    ai.a(this.f174a).m221a("100887");
                    ai.a(this.f174a).a((ai.a) boVar, perfUploadFrequency);
                }
            }
        }
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public synchronized Config m153a() {
        if (this.f175a == null) {
            this.f175a = Config.defaultConfig(this.f174a);
        }
        return this.f175a;
    }

    public EventClientReport a(int i, String str) {
        EventClientReport eventClientReport = new EventClientReport();
        eventClientReport.eventContent = str;
        eventClientReport.eventTime = System.currentTimeMillis();
        eventClientReport.eventType = i;
        eventClientReport.eventId = bm.a(6);
        eventClientReport.production = 1000;
        eventClientReport.reportType = 1001;
        eventClientReport.clientInterfaceId = "E100004";
        eventClientReport.setAppPackageName(this.f174a.getPackageName());
        eventClientReport.setSdkVersion(this.f178a);
        return eventClientReport;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public void m154a() {
        a(this.f174a).f();
        a(this.f174a).g();
    }

    public void a(Config config, IEventProcessor iEventProcessor, IPerfProcessor iPerfProcessor) {
        this.f175a = config;
        this.f176a = iEventProcessor;
        this.f177a = iPerfProcessor;
        iEventProcessor.setEventMap(this.f19184b);
        this.f177a.setPerfMap(this.f179a);
    }

    public void a(EventClientReport eventClientReport) {
        if (m153a().isEventUploadSwitchOpen()) {
            this.f180a.execute(new b(this, eventClientReport));
        }
    }

    public void a(PerfClientReport perfClientReport) {
        if (m153a().isPerfUploadSwitchOpen()) {
            this.f180a.execute(new c(this, perfClientReport));
        }
    }

    public void a(String str) {
        this.f178a = str;
    }

    public void a(boolean z, boolean z2, long j, long j2) {
        Config config = this.f175a;
        if (config != null) {
            if (z == config.isEventUploadSwitchOpen() && z2 == this.f175a.isPerfUploadSwitchOpen() && j == this.f175a.getEventUploadFrequency() && j2 == this.f175a.getPerfUploadFrequency()) {
                return;
            }
            long eventUploadFrequency = this.f175a.getEventUploadFrequency();
            long perfUploadFrequency = this.f175a.getPerfUploadFrequency();
            Config configBuild = Config.getBuilder().setAESKey(bq.a(this.f174a)).setEventEncrypted(this.f175a.isEventEncrypted()).setEventUploadSwitchOpen(z).setEventUploadFrequency(j).setPerfUploadSwitchOpen(z2).setPerfUploadFrequency(j2).build(this.f174a);
            this.f175a = configBuild;
            if (!configBuild.isEventUploadSwitchOpen()) {
                ai.a(this.f174a).m221a("100886");
            } else if (eventUploadFrequency != configBuild.getEventUploadFrequency()) {
                com.xiaomi.channel.commonutils.logger.b.c(this.f174a.getPackageName() + "reset event job " + configBuild.getEventUploadFrequency());
                f();
            }
            if (!this.f175a.isPerfUploadSwitchOpen()) {
                ai.a(this.f174a).m221a("100887");
                return;
            }
            if (perfUploadFrequency != configBuild.getPerfUploadFrequency()) {
                com.xiaomi.channel.commonutils.logger.b.c(this.f174a.getPackageName() + "reset perf job " + configBuild.getPerfUploadFrequency());
                g();
            }
        }
    }

    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    public void m155b() {
        if (m153a().isEventUploadSwitchOpen()) {
            bp bpVar = new bp();
            bpVar.a(this.f174a);
            bpVar.a(this.f176a);
            this.f180a.execute(bpVar);
        }
    }

    public void c() {
        if (m153a().isPerfUploadSwitchOpen()) {
            bp bpVar = new bp();
            bpVar.a(this.f177a);
            bpVar.a(this.f174a);
            this.f180a.execute(bpVar);
        }
    }
}
