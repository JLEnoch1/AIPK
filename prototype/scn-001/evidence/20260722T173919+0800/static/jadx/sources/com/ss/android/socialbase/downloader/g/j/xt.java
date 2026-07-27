package com.ss.android.socialbase.downloader.g.j;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Process;
import android.text.TextUtils;
import com.bytedance.sdk.component.utils.vl;
import com.ss.android.socialbase.downloader.ae.up;
import com.ss.android.socialbase.downloader.az.m;
import com.ss.android.socialbase.downloader.g.qv;
import com.xiaomi.mipush.sdk.Constants;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class xt {
    private static final HandlerThread cw;
    static long j;
    private static final Handler r;
    static long xt;

    static {
        HandlerThread handlerThread = new HandlerThread("Downloader-preconnecter");
        cw = handlerThread;
        xt();
        handlerThread.start();
        Handler handler = new Handler(handlerThread.getLooper());
        r = handler;
        handler.post(new Runnable() { // from class: com.ss.android.socialbase.downloader.g.j.xt.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    Process.setThreadPriority(10);
                } catch (Throwable unused) {
                }
            }
        });
    }

    private static void xt() {
        j = com.ss.android.socialbase.downloader.jy.j.cw().j("preconnect_connection_outdate_time", Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL);
        xt = com.ss.android.socialbase.downloader.jy.j.cw().j("preconnect_head_info_outdate_time", Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL);
        j.j().j(com.ss.android.socialbase.downloader.jy.j.cw().j("preconnect_max_cache_size", 3));
    }

    public static Looper j() {
        return cw.getLooper();
    }

    public static void j(final String str, final qv qvVar) {
        r.post(new Runnable() { // from class: com.ss.android.socialbase.downloader.g.j.xt.2
            @Override // java.lang.Runnable
            public void run() throws Throwable {
                if (TextUtils.isEmpty(str)) {
                    qv qvVar2 = qvVar;
                    if (qvVar2 != null) {
                        qvVar2.j(null);
                        return;
                    }
                    return;
                }
                try {
                    try {
                        List<up> listXt = xt.xt(0L, null, null);
                        cwVarJ = j.j().j(str) ? j.j().j(str, listXt) : null;
                        if (cwVarJ == null) {
                            cw cwVar = new cw(str, listXt, 0L);
                            try {
                                cwVar.j();
                                if (cwVar.up()) {
                                    j.j().j(str, cwVar);
                                }
                                cwVarJ = cwVar;
                            } catch (Exception e) {
                                e = e;
                                cwVarJ = cwVar;
                                vl.j(e);
                                try {
                                    cwVarJ.cw();
                                    return;
                                } catch (Throwable unused) {
                                    return;
                                }
                            } catch (Throwable th) {
                                th = th;
                                cwVarJ = cwVar;
                                try {
                                    cwVarJ.cw();
                                } catch (Throwable unused2) {
                                }
                                throw th;
                            }
                        }
                        Map<String, String> mapG = cwVarJ.g();
                        qv qvVar3 = qvVar;
                        if (qvVar3 != null) {
                            qvVar3.j(mapG);
                        }
                        try {
                            cwVarJ.cw();
                        } catch (Throwable unused3) {
                        }
                    } catch (Exception e2) {
                        e = e2;
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static List<up> xt(long j2, com.ss.android.socialbase.downloader.ae.cw cwVar, List<up> list) {
        return m.j(list, cwVar == null ? null : cwVar.u(), j2, 0L);
    }
}
