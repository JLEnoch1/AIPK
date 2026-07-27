package com.taobao.accs.ut.monitor;

import android.content.Context;
import android.text.TextUtils;
import anet.channel.appmonitor.AppMonitor;
import anet.channel.statist.Dimension;
import anet.channel.statist.Measure;
import anet.channel.statist.Monitor;
import com.taobao.accs.client.GlobalClientInfo;
import com.taobao.accs.utl.ALog;
import com.taobao.accs.utl.BaseMonitor;
import com.taobao.accs.utl.UtilityImpl;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.android.agoo.common.AgooConstants;

/* JADX INFO: loaded from: classes5.dex */
public class TrafficsMonitor {
    private final Context d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<String, List<a>> f18047a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map<String, String> f18048b = new HashMap<String, String>() { // from class: com.taobao.accs.ut.monitor.TrafficsMonitor.1
        {
            put("im", "512");
            put("motu", "513");
            put("acds", "514");
            put(GlobalClientInfo.AGOO_SERVICE_ID, "515");
            put(AgooConstants.AGOO_SERVICE_AGOOACK, "515");
            put("agooTokenReport", "515");
            put("accsSelf", "1000");
        }
    };

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f18049c = 0;
    private String e = "";

    @Monitor(module = "NetworkSDK", monitorPoint = "TrafficStats")
    public static class StatTrafficMonitor extends BaseMonitor {

        @Dimension
        public String bizId;

        @Dimension
        public String date;

        @Dimension
        public String host;

        @Dimension
        public boolean isBackground;

        @Dimension
        public String serviceId;

        @Measure
        public long size;
    }

    public TrafficsMonitor(Context context) {
        this.d = context;
    }

    private void b() {
        String str;
        boolean z;
        synchronized (this.f18047a) {
            String strA = UtilityImpl.a(System.currentTimeMillis());
            if (TextUtils.isEmpty(this.e) || this.e.equals(strA)) {
                str = strA;
                z = false;
            } else {
                str = this.e;
                z = true;
            }
            Iterator<String> it = this.f18047a.keySet().iterator();
            while (it.hasNext()) {
                for (a aVar : this.f18047a.get(it.next())) {
                    if (aVar != null) {
                        com.taobao.accs.a.a aVarA = com.taobao.accs.a.a.a(this.d);
                        String str2 = aVar.e;
                        String str3 = aVar.f18053c;
                        aVarA.a(str2, str3, this.f18048b.get(str3), aVar.d, aVar.f, str);
                    }
                }
            }
            ALog.Level level = ALog.Level.D;
            if (ALog.isPrintLog(level)) {
                ALog.d("TrafficsMonitor", "savetoDay:" + str + " saveTraffics" + this.f18047a.toString(), new Object[0]);
            }
            if (z) {
                this.f18047a.clear();
                c();
            } else if (ALog.isPrintLog(level)) {
                ALog.d("TrafficsMonitor", "no need commit lastsaveDay:" + this.e + " currday:" + strA, new Object[0]);
            }
            this.e = strA;
            this.f18049c = 0;
        }
    }

    private void c() {
        List<a> listA = com.taobao.accs.a.a.a(this.d).a(false);
        if (listA == null) {
            return;
        }
        try {
            for (a aVar : listA) {
                if (aVar != null) {
                    StatTrafficMonitor statTrafficMonitor = new StatTrafficMonitor();
                    statTrafficMonitor.bizId = aVar.f18052b;
                    statTrafficMonitor.date = aVar.f18051a;
                    statTrafficMonitor.host = aVar.e;
                    statTrafficMonitor.isBackground = aVar.d;
                    statTrafficMonitor.size = aVar.f;
                    AppMonitor.getInstance().commitStat(statTrafficMonitor);
                }
            }
            com.taobao.accs.a.a.a(this.d).a();
        } catch (Throwable th) {
            ALog.e("", th.toString(), new Object[0]);
            th.printStackTrace();
        }
    }

    public void a(a aVar) {
        boolean z;
        String str;
        if (aVar == null || aVar.e == null || aVar.f <= 0) {
            return;
        }
        aVar.f18053c = TextUtils.isEmpty(aVar.f18053c) ? "accsSelf" : aVar.f18053c;
        synchronized (this.f18047a) {
            String str2 = this.f18048b.get(aVar.f18053c);
            if (TextUtils.isEmpty(str2)) {
                return;
            }
            aVar.f18052b = str2;
            List<a> arrayList = this.f18047a.get(str2);
            if (arrayList != null) {
                Iterator<a> it = arrayList.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        z = true;
                        break;
                    }
                    a next = it.next();
                    if (next.d == aVar.d && (str = next.e) != null && str.equals(aVar.e)) {
                        next.f += aVar.f;
                        z = false;
                        break;
                    }
                }
                if (z) {
                    arrayList.add(aVar);
                }
            } else {
                arrayList = new ArrayList<>();
                arrayList.add(aVar);
            }
            this.f18047a.put(str2, arrayList);
            int i = this.f18049c + 1;
            this.f18049c = i;
            if (i >= 10) {
                b();
            }
        }
    }

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        String f18051a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        String f18052b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        String f18053c;
        boolean d;
        String e;
        long f;

        public a(String str, boolean z, String str2, long j) {
            this.f18053c = str;
            this.d = z;
            this.e = str2;
            this.f = j;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder();
            sb.append("date:" + this.f18051a);
            sb.append(" ");
            sb.append("bizId:" + this.f18052b);
            sb.append(" ");
            sb.append("serviceId:" + this.f18053c);
            sb.append(" ");
            sb.append("host:" + this.e);
            sb.append(" ");
            sb.append("isBackground:" + this.d);
            sb.append(" ");
            sb.append("size:" + this.f);
            return sb.toString();
        }

        public a(String str, String str2, String str3, boolean z, String str4, long j) {
            this.f18051a = str;
            this.f18052b = str2;
            this.f18053c = str3;
            this.d = z;
            this.e = str4;
            this.f = j;
        }
    }

    public void a() {
        try {
            synchronized (this.f18047a) {
                this.f18047a.clear();
            }
            List<a> listA = com.taobao.accs.a.a.a(this.d).a(true);
            if (listA == null) {
                return;
            }
            Iterator<a> it = listA.iterator();
            while (it.hasNext()) {
                a(it.next());
            }
        } catch (Exception e) {
            ALog.w("TrafficsMonitor", e.toString(), new Object[0]);
        }
    }
}
