package com.taobao.accs.ut.a;

import com.taobao.accs.utl.ALog;
import com.taobao.accs.utl.UTMini;
import java.util.HashMap;

/* JADX INFO: loaded from: classes5.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f18042a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f18043b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f18044c;
    public String d;
    public String e;
    public String f;
    private boolean g = false;

    public void a() {
        String str;
        String strValueOf;
        if (this.g) {
            return;
        }
        this.g = true;
        HashMap map = new HashMap();
        try {
            str = this.f18042a;
            try {
                strValueOf = String.valueOf(222);
                try {
                    map.put("device_id", this.f18042a);
                    map.put("session_id", this.f18043b);
                    map.put("data_id", this.f18044c);
                    map.put("ack_date", this.d);
                    map.put("service_id", this.e);
                    map.put("fail_reasons", this.f);
                    UTMini.getInstance().commitEvent(66001, "sendAck", str, (Object) null, strValueOf, map);
                } catch (Throwable th) {
                    th = th;
                    ALog.d("accs.SendAckStatistic", UTMini.getCommitInfo(66001, str, (String) null, strValueOf, map) + " " + th.toString(), new Object[0]);
                }
            } catch (Throwable th2) {
                th = th2;
                strValueOf = null;
            }
        } catch (Throwable th3) {
            th = th3;
            str = null;
            strValueOf = null;
        }
    }
}
