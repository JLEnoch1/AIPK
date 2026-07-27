package com.taobao.accs.ut.a;

import com.taobao.accs.utl.ALog;
import com.taobao.accs.utl.UTMini;
import java.util.HashMap;

/* JADX INFO: loaded from: classes5.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f18036a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f18037b;
    public String f;
    public String g;
    public long h;
    public boolean i;
    public boolean j;
    private long k = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f18038c = false;
    public int d = 0;
    public int e = 0;

    public void a() {
        String strValueOf;
        String strValueOf2;
        long jCurrentTimeMillis = System.currentTimeMillis();
        ALog.Level level = ALog.Level.D;
        if (ALog.isPrintLog(level)) {
            ALog.d("MonitorStatistic", "commitUT interval:" + (jCurrentTimeMillis - this.k) + " interval1:" + (jCurrentTimeMillis - this.h), new Object[0]);
        }
        if (jCurrentTimeMillis - this.k <= 1200000 || jCurrentTimeMillis - this.h <= 60000) {
            return;
        }
        HashMap map = new HashMap();
        String str = null;
        try {
            String strValueOf3 = String.valueOf(this.d);
            try {
                strValueOf2 = String.valueOf(this.e);
                try {
                    strValueOf = String.valueOf(222);
                    try {
                        map.put("connStatus", String.valueOf(this.f18036a));
                        map.put("connType", String.valueOf(this.f18037b));
                        map.put("tcpConnected", String.valueOf(this.f18038c));
                        map.put("proxy", String.valueOf(this.f));
                        map.put("startServiceTime", String.valueOf(this.h));
                        map.put("commitTime", String.valueOf(jCurrentTimeMillis));
                        map.put("networkAvailable", String.valueOf(this.i));
                        map.put("threadIsalive", String.valueOf(this.j));
                        map.put("url", this.g);
                        if (ALog.isPrintLog(level)) {
                            try {
                                ALog.d("MonitorStatistic", UTMini.getCommitInfo(66001, strValueOf3, strValueOf2, strValueOf, map), new Object[0]);
                            } catch (Throwable th) {
                                th = th;
                                str = strValueOf3;
                                ALog.d("MonitorStatistic", UTMini.getCommitInfo(66001, str, strValueOf2, strValueOf, map) + " " + th.toString(), new Object[0]);
                            }
                        }
                    } catch (Throwable th2) {
                        th = th2;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    strValueOf = null;
                }
                try {
                    UTMini.getInstance().commitEvent(66001, "MONITOR", strValueOf3, strValueOf2, strValueOf, map);
                    this.k = jCurrentTimeMillis;
                } catch (Throwable th4) {
                    th = th4;
                    str = strValueOf3;
                    strValueOf = strValueOf;
                    strValueOf2 = strValueOf2;
                    ALog.d("MonitorStatistic", UTMini.getCommitInfo(66001, str, strValueOf2, strValueOf, map) + " " + th.toString(), new Object[0]);
                }
            } catch (Throwable th5) {
                th = th5;
                strValueOf = null;
                strValueOf2 = null;
            }
        } catch (Throwable th6) {
            th = th6;
            strValueOf = null;
            strValueOf2 = null;
        }
    }
}
