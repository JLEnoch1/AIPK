package com.huawei.hms.opendevice;

import android.content.Context;
import android.text.TextUtils;
import com.huawei.agconnect.config.AGConnectServicesConfig;
import com.huawei.hms.support.log.HMSLog;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
class m extends Thread {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Context f12437a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f12438b;

    public m(Context context, String str) {
        this.f12437a = context;
        this.f12438b = str;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() throws Throwable {
        if (!p.a()) {
            HMSLog.d("ReportAaidToken", "Not HW Phone.");
            return;
        }
        if (n.b(this.f12437a)) {
            return;
        }
        String strA = o.a(this.f12437a);
        if (TextUtils.isEmpty(strA)) {
            HMSLog.w("ReportAaidToken", "AAID is empty.");
            return;
        }
        if (!n.d(this.f12437a, strA, this.f12438b)) {
            HMSLog.d("ReportAaidToken", "This time need not report.");
            return;
        }
        String string = AGConnectServicesConfig.fromContext(this.f12437a).getString("region");
        if (TextUtils.isEmpty(string)) {
            HMSLog.i("ReportAaidToken", "The data storage region is empty.");
            return;
        }
        String strA2 = e.a(this.f12437a, "com.huawei.hms.opendevicesdk", "ROOT", null, string);
        if (TextUtils.isEmpty(strA2)) {
            return;
        }
        String strC = n.c(this.f12437a, strA, this.f12438b);
        n.b(this.f12437a, d.a(this.f12437a, strA2 + "/rest/appdata/v1/aaid/report", strC, (Map<String, String>) null), strA, this.f12438b);
    }
}
