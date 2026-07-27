package com.ss.android.socialbase.downloader.vl;

import android.app.Notification;
import android.app.NotificationManager;
import android.content.Context;
import android.content.Intent;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.text.TextUtils;
import android.util.SparseArray;
import com.bytedance.sdk.component.utils.vl;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.ss.android.socialbase.downloader.ae.cw;
import com.ss.android.socialbase.downloader.az.m;
import com.ss.android.socialbase.downloader.ws.ae;
import com.ss.android.socialbase.downloader.xt.up;
import io.flutter.plugins.connectivity.ConnectivityBroadcastReceiver;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes5.dex */
public class j {
    private static volatile j ae;
    private volatile long j;
    private volatile ae r;
    private volatile long xt;
    private long cw = 1000;
    private final SparseArray<Notification> up = new SparseArray<>(2);
    private AtomicBoolean m = new AtomicBoolean(false);

    public void xt() {
        if (this.m.compareAndSet(false, true)) {
            this.r = new ae("DownloaderNotifyThread");
            this.r.j();
            long j = com.ss.android.socialbase.downloader.jy.j.cw().j("notification_time_window", 1000L);
            this.cw = j;
            if (j < 0 || j > 1200) {
                this.cw = 1000L;
            }
        }
    }

    public static j j() {
        if (ae == null) {
            synchronized (j.class) {
                if (ae == null) {
                    ae = new j();
                }
            }
        }
        return ae;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void xt(Intent intent) {
        ConnectivityManager connectivityManager;
        NetworkInfo activeNetworkInfo;
        cw cwVarTl;
        Context contextNd = com.ss.android.socialbase.downloader.downloader.cw.nd();
        if (contextNd == null) {
            return;
        }
        String action = intent.getAction();
        NotificationManager notificationManager = (NotificationManager) contextNd.getSystemService(RemoteMessageConst.NOTIFICATION);
        int intExtra = intent.getIntExtra("DOWNLOAD_NOTIFICATION_BUNDLE_EXTRA_ID", 0);
        if ("android.ss.intent.action.DOWNLOAD_NOTIFICATION_NOTIFY".equals(action)) {
            Notification notification = (Notification) intent.getParcelableExtra("DOWNLOAD_NOTIFICATION_BUNDLE_EXTRA");
            int intExtra2 = intent.getIntExtra("DOWNLOAD_NOTIFICATION_EXTRA_STATUS", 0);
            if (intExtra == 0 || notification == null || notificationManager == null) {
                return;
            }
            if (intExtra2 != 4) {
                if (intExtra2 != -2 && intExtra2 != -3) {
                    j(notificationManager, intExtra, notification);
                    return;
                } else {
                    j(notificationManager, intExtra, notification);
                    return;
                }
            }
            if (com.ss.android.socialbase.downloader.downloader.ae.xt(com.ss.android.socialbase.downloader.downloader.cw.nd()).ae(intExtra) && (cwVarTl = com.ss.android.socialbase.downloader.downloader.ae.xt(com.ss.android.socialbase.downloader.downloader.cw.nd()).tl(intExtra)) != null && cwVarTl.j() && System.currentTimeMillis() - this.xt > this.cw) {
                xt(notificationManager, intExtra, notification);
                cwVarTl.xt();
                return;
            }
            return;
        }
        if ("android.ss.intent.action.DOWNLOAD_NOTIFICATION_CANCEL".equals(action)) {
            if (intExtra != 0) {
                xt(notificationManager, intExtra);
                return;
            }
            return;
        }
        if (ConnectivityBroadcastReceiver.CONNECTIVITY_ACTION.equals(action)) {
            try {
                if (m.j(contextNd, "android.permission.ACCESS_NETWORK_STATE") && (connectivityManager = (ConnectivityManager) contextNd.getSystemService("connectivity")) != null && (activeNetworkInfo = connectivityManager.getActiveNetworkInfo()) != null && activeNetworkInfo.isConnected()) {
                    ArrayList arrayList = new ArrayList();
                    if (!TextUtils.isEmpty(up.j)) {
                        arrayList.add(up.j);
                    }
                    arrayList.add("mime_type_plg");
                    com.ss.android.socialbase.downloader.downloader.ae.xt(contextNd).j(arrayList);
                    com.ss.android.socialbase.downloader.downloader.ae.xt(contextNd).xt(arrayList);
                    return;
                }
                return;
            } catch (Exception e) {
                vl.j(e);
                return;
            }
        }
        if ("android.intent.action.MEDIA_UNMOUNTED".equals(action) || "android.intent.action.MEDIA_REMOVED".equals(action) || "android.intent.action.MEDIA_BAD_REMOVAL".equals(action) || "android.intent.action.MEDIA_EJECT".equals(action)) {
            try {
                com.ss.android.socialbase.downloader.downloader.ae.xt(com.ss.android.socialbase.downloader.downloader.cw.nd()).j();
            } catch (Exception e2) {
                vl.j(e2);
            }
        }
    }

    public void j(final Intent intent) {
        if (intent == null || TextUtils.isEmpty(intent.getAction())) {
            return;
        }
        xt();
        if (this.r == null) {
            return;
        }
        this.r.j(new Runnable() { // from class: com.ss.android.socialbase.downloader.vl.j.1
            @Override // java.lang.Runnable
            public void run() {
                j.this.xt(intent);
            }
        });
    }

    private void j(final NotificationManager notificationManager, final int i, Notification notification) {
        synchronized (this.up) {
            int iIndexOfKey = this.up.indexOfKey(i);
            if (iIndexOfKey >= 0 && iIndexOfKey < this.up.size()) {
                this.up.setValueAt(iIndexOfKey, notification);
                return;
            }
            long jCurrentTimeMillis = this.cw - (System.currentTimeMillis() - this.j);
            if (jCurrentTimeMillis <= 0) {
                jCurrentTimeMillis = 0;
            }
            if (jCurrentTimeMillis > 20000) {
                jCurrentTimeMillis = 20000;
            }
            long jCurrentTimeMillis2 = System.currentTimeMillis() + jCurrentTimeMillis;
            this.xt = jCurrentTimeMillis2;
            this.j = jCurrentTimeMillis2;
            if (jCurrentTimeMillis <= 0) {
                xt(notificationManager, i, notification);
            } else if (this.r != null) {
                synchronized (this.up) {
                    this.up.put(i, notification);
                }
                this.r.j(new Runnable() { // from class: com.ss.android.socialbase.downloader.vl.j.2
                    @Override // java.lang.Runnable
                    public void run() {
                        j.this.j(notificationManager, i);
                    }
                }, jCurrentTimeMillis);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j(NotificationManager notificationManager, int i) {
        Notification notification;
        synchronized (this.up) {
            notification = this.up.get(i);
            this.up.remove(i);
        }
        if (notification != null) {
            xt(notificationManager, i, notification);
        }
    }

    private void xt(NotificationManager notificationManager, int i, Notification notification) {
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (this.j < jCurrentTimeMillis) {
                this.j = jCurrentTimeMillis;
            }
            notificationManager.notify(i, notification);
        } catch (Throwable unused) {
        }
    }

    private void xt(NotificationManager notificationManager, int i) {
        try {
            notificationManager.cancel(i);
        } catch (Throwable unused) {
        }
    }
}
