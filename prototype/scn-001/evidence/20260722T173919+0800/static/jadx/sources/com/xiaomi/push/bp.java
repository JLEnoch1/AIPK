package com.xiaomi.push;

import android.content.Context;
import com.xiaomi.clientreport.processor.IEventProcessor;
import com.xiaomi.clientreport.processor.IPerfProcessor;

/* JADX INFO: loaded from: classes5.dex */
public class bp implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f19318a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private com.xiaomi.clientreport.processor.c f301a;

    public void a(Context context) {
        this.f19318a = context;
    }

    public void a(com.xiaomi.clientreport.processor.c cVar) {
        this.f301a = cVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        bt btVarA;
        String str;
        long jCurrentTimeMillis;
        try {
            com.xiaomi.clientreport.processor.c cVar = this.f301a;
            if (cVar != null) {
                cVar.a();
            }
            com.xiaomi.channel.commonutils.logger.b.c("begin read and send perf / event");
            com.xiaomi.clientreport.processor.c cVar2 = this.f301a;
            if (cVar2 instanceof IEventProcessor) {
                btVarA = bt.a(this.f19318a);
                str = "event_last_upload_time";
                jCurrentTimeMillis = System.currentTimeMillis();
            } else {
                if (!(cVar2 instanceof IPerfProcessor)) {
                    return;
                }
                btVarA = bt.a(this.f19318a);
                str = "perf_last_upload_time";
                jCurrentTimeMillis = System.currentTimeMillis();
            }
            btVarA.m267a("sp_client_report_status", str, jCurrentTimeMillis);
        } catch (Exception e) {
            com.xiaomi.channel.commonutils.logger.b.a(e);
        }
    }
}
