package com.ss.android.socialbase.downloader.notification;

import android.app.Notification;
import android.content.Context;
import android.content.Intent;
import android.database.sqlite.SQLiteException;
import android.util.SparseArray;
import com.bytedance.sdk.component.utils.vl;
import com.ss.android.socialbase.downloader.ae.cw;
import com.ss.android.socialbase.downloader.downloader.ae;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes5.dex */
public class xt {
    private static volatile xt cw;
    private static final Object up = new Object();
    private final long j = 1000;
    private final Map<Integer, Long> xt = new HashMap();
    private final Set<String> r = new HashSet();
    private final SparseArray<j> m = new SparseArray<>();

    private xt() {
    }

    static boolean cw(cw cwVar) {
        return cwVar.hw() && xt(cwVar.qo());
    }

    public static xt j() {
        if (cw == null) {
            synchronized (xt.class) {
                if (cw == null) {
                    cw = new xt();
                }
            }
        }
        return cw;
    }

    static boolean xt(int i) {
        return i == 1 || i == 3;
    }

    public void m(int i) {
        r(i);
        if (i != 0) {
            j().cw(i);
        }
    }

    public j r(int i) {
        j jVar;
        if (i == 0) {
            return null;
        }
        synchronized (this.m) {
            jVar = this.m.get(i);
            if (jVar != null) {
                this.m.remove(i);
                com.ss.android.socialbase.downloader.m.j.j("removeNotificationId ".concat(String.valueOf(i)));
            }
        }
        return jVar;
    }

    public j up(int i) {
        j jVar;
        if (i == 0) {
            return null;
        }
        synchronized (this.m) {
            jVar = this.m.get(i);
        }
        return jVar;
    }

    void xt(cw cwVar) {
        if (cw(cwVar)) {
            m(cwVar.ae());
        }
    }

    public void cw(int i) {
        Context contextNd = com.ss.android.socialbase.downloader.downloader.cw.nd();
        if (contextNd == null || i == 0) {
            return;
        }
        Intent intent = new Intent(contextNd, (Class<?>) DownloadNotificationService.class);
        try {
            intent.setAction("android.ss.intent.action.DOWNLOAD_NOTIFICATION_CANCEL");
            intent.putExtra("DOWNLOAD_NOTIFICATION_BUNDLE_EXTRA_ID", i);
            if (com.ss.android.socialbase.downloader.jy.j.cw().xt("enable_target_34") > 0) {
                com.ss.android.socialbase.downloader.vl.j.j().j(intent);
            } else {
                contextNd.startService(intent);
            }
        } catch (Throwable th) {
            vl.j(th);
            if (com.ss.android.socialbase.downloader.jy.j.cw().xt("enable_target_34") > 0) {
                com.ss.android.socialbase.downloader.vl.j.j().j(intent);
            }
        }
    }

    SparseArray<j> xt() {
        SparseArray<j> sparseArray;
        synchronized (this.m) {
            sparseArray = this.m;
        }
        return sparseArray;
    }

    public void j(int i) {
        cw cwVarTl = ae.xt(com.ss.android.socialbase.downloader.downloader.cw.nd()).tl(i);
        if (cwVarTl == null) {
            return;
        }
        j(cwVarTl);
        xt(cwVarTl);
    }

    void j(cw cwVar) {
        com.ss.android.socialbase.downloader.downloader.vl vlVarX = com.ss.android.socialbase.downloader.downloader.cw.x();
        if (vlVarX != null && cwVar.hw()) {
            cwVar.m(3);
            try {
                vlVarX.j(cwVar);
            } catch (SQLiteException e) {
                vl.j(e);
            }
        }
    }

    public void j(int i, int i2, Notification notification) {
        Context contextNd = com.ss.android.socialbase.downloader.downloader.cw.nd();
        if (contextNd == null || i == 0 || notification == null) {
            return;
        }
        if (i2 == 4) {
            synchronized (this.xt) {
                Long l = this.xt.get(Integer.valueOf(i));
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (l != null && Math.abs(jCurrentTimeMillis - l.longValue()) < 1000) {
                    return;
                } else {
                    this.xt.put(Integer.valueOf(i), Long.valueOf(jCurrentTimeMillis));
                }
            }
        }
        Intent intent = new Intent(contextNd, (Class<?>) DownloadNotificationService.class);
        try {
            intent.setAction("android.ss.intent.action.DOWNLOAD_NOTIFICATION_NOTIFY");
            intent.putExtra("DOWNLOAD_NOTIFICATION_EXTRA_STATUS", i2);
            intent.putExtra("DOWNLOAD_NOTIFICATION_BUNDLE_EXTRA_ID", i);
            intent.putExtra("DOWNLOAD_NOTIFICATION_BUNDLE_EXTRA", notification);
            if (com.ss.android.socialbase.downloader.jy.j.cw().xt("enable_target_34") > 0) {
                com.ss.android.socialbase.downloader.vl.j.j().j(intent);
            } else {
                contextNd.startService(intent);
            }
        } catch (Throwable th) {
            vl.j(th);
            if (com.ss.android.socialbase.downloader.jy.j.cw().xt("enable_target_34") > 0) {
                com.ss.android.socialbase.downloader.vl.j.j().j(intent);
            }
        }
    }

    public void j(j jVar) {
        if (jVar == null) {
            return;
        }
        synchronized (this.m) {
            this.m.put(jVar.j(), jVar);
        }
    }
}
