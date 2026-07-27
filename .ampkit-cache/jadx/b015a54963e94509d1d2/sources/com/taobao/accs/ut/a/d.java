package com.taobao.accs.ut.a;

import com.taobao.accs.utl.ALog;
import com.taobao.accs.utl.UTMini;
import java.util.HashMap;

/* JADX INFO: loaded from: classes5.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f18039a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f18040b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f18041c;
    public String d;
    public String e;
    public String f;
    public String g;
    public String i;
    public boolean h = false;
    private boolean j = false;

    public void a() {
        String str;
        String strValueOf;
        if (this.j) {
            return;
        }
        this.j = true;
        HashMap map = new HashMap();
        try {
            str = this.f18039a;
            try {
                strValueOf = String.valueOf(222);
                try {
                    map.put("device_id", this.f18039a);
                    map.put("data_id", this.f18040b);
                    map.put("receive_date", this.f18041c);
                    map.put("to_bz_date", this.d);
                    map.put("service_id", this.e);
                    map.put("data_length", this.f);
                    map.put("msg_type", this.g);
                    map.put("repeat", this.h ? "y" : "n");
                    map.put("user_id", this.i);
                    UTMini.getInstance().commitEvent(66001, "receiveMessage", str, (Object) null, strValueOf, map);
                } catch (Throwable th) {
                    th = th;
                    ALog.d("ReceiveMessage", UTMini.getCommitInfo(66001, str, (String) null, strValueOf, map) + " " + th.toString(), new Object[0]);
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
