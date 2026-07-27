package com.ss.android.socialbase.downloader.notification;

import android.app.Notification;
import android.app.NotificationManager;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.os.IBinder;
import android.text.TextUtils;
import android.util.SparseArray;
import com.bytedance.sdk.component.utils.vl;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.ss.android.socialbase.downloader.az.m;
import com.ss.android.socialbase.downloader.downloader.az;
import com.ss.android.socialbase.downloader.downloader.cw;
import com.ss.android.socialbase.downloader.downloader.r;
import com.ss.android.socialbase.downloader.ws.ae;
import com.ss.android.socialbase.downloader.xt.up;
import io.flutter.plugins.connectivity.ConnectivityBroadcastReceiver;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes5.dex */
public class DownloadNotificationService extends Service {
    private static volatile long ae = 0;
    private static int cw = -1;
    private static long g = 900;
    private static final String j = "DownloadNotificationService";
    private static volatile long m = 0;
    private static boolean r = true;
    private static boolean tl = false;
    private static boolean up = false;
    private static int xt = -1;
    private ae oq;
    private final SparseArray<Notification> qv = new SparseArray<>(2);

    private void r() {
        if (this.oq == null) {
            ae aeVar = new ae("DownloaderNotifyThread");
            this.oq = aeVar;
            aeVar.j();
        }
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        r();
        cw.j(this);
        com.ss.android.socialbase.downloader.jy.j jVarCw = com.ss.android.socialbase.downloader.jy.j.cw();
        int iJ = jVarCw.j("download_service_foreground", 0);
        if ((iJ == 1 || iJ == 3) && xt == -1) {
            xt = 0;
        }
        if ((iJ == 2 || iJ == 3) && cw == -1) {
            cw = 0;
        }
        up = jVarCw.xt("non_going_notification_foreground", false);
        tl = jVarCw.xt("notify_too_fast", false);
        long j2 = jVarCw.j("notification_time_window", 900L);
        g = j2;
        if (j2 < 0 || j2 > 1200) {
            g = 900L;
        }
    }

    @Override // android.app.Service
    public void onDestroy() {
        super.onDestroy();
        ae aeVar = this.oq;
        if (aeVar != null) {
            try {
                aeVar.xt();
            } catch (Throwable unused) {
            }
            this.oq = null;
        }
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) {
        j(intent);
        return 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void xt(NotificationManager notificationManager, int i, Notification notification) {
        if (j(i, notification)) {
            try {
                boolean z = false;
                boolean z2 = r.j().j(i) == 1 && !m.cw();
                if ((!z2 && xt == 0) || (z2 && cw == 0)) {
                    z = true;
                }
                if (z) {
                    az azVarCw = r.j().cw(i);
                    if (azVarCw.ae() && !azVarCw.xt()) {
                        com.ss.android.socialbase.downloader.m.j.cw(j, "doNotify, startForeground, ======== id = " + i + ", isIndependentProcess = " + z2);
                        if (z2) {
                            cw = i;
                        } else {
                            xt = i;
                        }
                        azVarCw.j(i, notification);
                    } else {
                        com.ss.android.socialbase.downloader.m.j.cw(j, "doNotify: canStartForeground = true, but proxy can not startForeground, isIndependentProcess = ".concat(String.valueOf(z2)));
                    }
                }
            } catch (Throwable th) {
                vl.j(th);
            }
        } else if ((xt == i || cw == i) && up && (notification.flags & 2) == 0) {
            xt(notificationManager, i);
        }
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (m < jCurrentTimeMillis) {
                m = jCurrentTimeMillis;
            }
            notificationManager.notify(i, notification);
        } catch (Throwable unused) {
        }
    }

    private void j(final Intent intent) {
        ae aeVar;
        if (intent == null) {
            return;
        }
        final String action = intent.getAction();
        if (TextUtils.isEmpty(action) || (aeVar = this.oq) == null) {
            return;
        }
        aeVar.j(new Runnable() { // from class: com.ss.android.socialbase.downloader.notification.DownloadNotificationService.1
            @Override // java.lang.Runnable
            public void run() {
                ConnectivityManager connectivityManager;
                NetworkInfo activeNetworkInfo;
                final NotificationManager notificationManager = (NotificationManager) DownloadNotificationService.this.getSystemService(RemoteMessageConst.NOTIFICATION);
                final int intExtra = intent.getIntExtra("DOWNLOAD_NOTIFICATION_BUNDLE_EXTRA_ID", 0);
                if (!action.equals("android.ss.intent.action.DOWNLOAD_NOTIFICATION_NOTIFY")) {
                    if (action.equals("android.ss.intent.action.DOWNLOAD_NOTIFICATION_CANCEL")) {
                        if (intExtra != 0) {
                            DownloadNotificationService.this.xt(notificationManager, intExtra);
                            return;
                        }
                        return;
                    }
                    if (!action.equals(ConnectivityBroadcastReceiver.CONNECTIVITY_ACTION)) {
                        if (action.equals("android.intent.action.MEDIA_UNMOUNTED") || action.equals("android.intent.action.MEDIA_REMOVED") || action.equals("android.intent.action.MEDIA_BAD_REMOVAL") || action.equals("android.intent.action.MEDIA_EJECT")) {
                            try {
                                com.ss.android.socialbase.downloader.downloader.ae.xt(DownloadNotificationService.this).j();
                                return;
                            } catch (Exception e) {
                                vl.j(e);
                                return;
                            }
                        }
                        return;
                    }
                    try {
                        if (m.j((Context) DownloadNotificationService.this, "android.permission.ACCESS_NETWORK_STATE") && (connectivityManager = (ConnectivityManager) DownloadNotificationService.this.getApplicationContext().getSystemService("connectivity")) != null && (activeNetworkInfo = connectivityManager.getActiveNetworkInfo()) != null && activeNetworkInfo.isConnected()) {
                            ArrayList arrayList = new ArrayList();
                            if (!TextUtils.isEmpty(up.j)) {
                                arrayList.add(up.j);
                            }
                            arrayList.add("mime_type_plg");
                            Context applicationContext = DownloadNotificationService.this.getApplicationContext();
                            if (applicationContext != null) {
                                com.ss.android.socialbase.downloader.downloader.ae.xt(applicationContext).j(arrayList);
                                com.ss.android.socialbase.downloader.downloader.ae.xt(applicationContext).xt(arrayList);
                                return;
                            }
                            return;
                        }
                        return;
                    } catch (Exception e2) {
                        vl.j(e2);
                        return;
                    }
                }
                final Notification notification = (Notification) intent.getParcelableExtra("DOWNLOAD_NOTIFICATION_BUNDLE_EXTRA");
                int intExtra2 = intent.getIntExtra("DOWNLOAD_NOTIFICATION_EXTRA_STATUS", 0);
                if (intExtra == 0 || notification == null || notificationManager == null) {
                    return;
                }
                if (intExtra2 != 4) {
                    if (intExtra2 != -2 && intExtra2 != -3) {
                        if (DownloadNotificationService.tl) {
                            DownloadNotificationService.this.j(notificationManager, intExtra, notification);
                            return;
                        } else {
                            DownloadNotificationService.this.xt(notificationManager, intExtra, notification);
                            return;
                        }
                    }
                    if (DownloadNotificationService.tl) {
                        DownloadNotificationService.this.j(notificationManager, intExtra, notification);
                        return;
                    } else {
                        if (DownloadNotificationService.this.oq != null) {
                            DownloadNotificationService.this.oq.j(new Runnable() { // from class: com.ss.android.socialbase.downloader.notification.DownloadNotificationService.1.1
                                @Override // java.lang.Runnable
                                public void run() {
                                    DownloadNotificationService.this.xt(notificationManager, intExtra, notification);
                                }
                            }, intExtra2 == -2 ? 50L : 200L);
                            return;
                        }
                        return;
                    }
                }
                if (com.ss.android.socialbase.downloader.downloader.ae.xt(cw.nd()).ae(intExtra)) {
                    com.ss.android.socialbase.downloader.ae.cw cwVarTl = com.ss.android.socialbase.downloader.downloader.ae.xt(cw.nd()).tl(intExtra);
                    if (!DownloadNotificationService.tl) {
                        if (cwVarTl == null || !cwVarTl.j()) {
                            return;
                        }
                        DownloadNotificationService.this.xt(notificationManager, intExtra, notification);
                        cwVarTl.xt();
                        return;
                    }
                    if (cwVarTl == null || !cwVarTl.j() || System.currentTimeMillis() - DownloadNotificationService.ae <= DownloadNotificationService.g) {
                        return;
                    }
                    DownloadNotificationService.this.xt(notificationManager, intExtra, notification);
                    cwVarTl.xt();
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j(final NotificationManager notificationManager, final int i, Notification notification) {
        synchronized (this.qv) {
            int iIndexOfKey = this.qv.indexOfKey(i);
            if (iIndexOfKey >= 0 && iIndexOfKey < this.qv.size()) {
                this.qv.setValueAt(iIndexOfKey, notification);
                return;
            }
            long jCurrentTimeMillis = g - (System.currentTimeMillis() - m);
            if (jCurrentTimeMillis <= 0) {
                jCurrentTimeMillis = 0;
            }
            if (jCurrentTimeMillis > 20000) {
                jCurrentTimeMillis = 20000;
            }
            long jCurrentTimeMillis2 = System.currentTimeMillis() + jCurrentTimeMillis;
            ae = jCurrentTimeMillis2;
            m = jCurrentTimeMillis2;
            if (jCurrentTimeMillis <= 0) {
                xt(notificationManager, i, notification);
            } else if (this.oq != null) {
                synchronized (this.qv) {
                    this.qv.put(i, notification);
                }
                this.oq.j(new Runnable() { // from class: com.ss.android.socialbase.downloader.notification.DownloadNotificationService.2
                    @Override // java.lang.Runnable
                    public void run() {
                        DownloadNotificationService.this.j(notificationManager, i);
                    }
                }, jCurrentTimeMillis);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j(NotificationManager notificationManager, int i) {
        Notification notification;
        synchronized (this.qv) {
            notification = this.qv.get(i);
            this.qv.remove(i);
        }
        if (notification != null) {
            xt(notificationManager, i, notification);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void xt(NotificationManager notificationManager, int i) {
        boolean z;
        j jVarValueAt;
        int iJ;
        int i2 = xt;
        if (i2 != i && cw != i) {
            try {
                notificationManager.cancel(i);
                return;
            } catch (Throwable unused) {
                return;
            }
        }
        boolean z2 = true;
        if (i2 == i) {
            xt = 0;
            z = false;
        } else {
            cw = 0;
            z = true;
        }
        try {
            az azVarCw = r.j().cw(i);
            if (!azVarCw.xt()) {
                r = false;
                com.ss.android.socialbase.downloader.m.j.r(j, "try to stopForeground when is not Foreground, id = " + i + ", isIndependentProcess = " + z);
            }
            com.ss.android.socialbase.downloader.m.j.cw(j, "doCancel, ========== stopForeground id = " + i + ", isIndependentProcess = " + z);
            azVarCw.j(false, true);
        } catch (Throwable th) {
            vl.j(th);
        }
        try {
            notificationManager.cancel(i);
        } catch (Throwable unused2) {
        }
        if (r) {
            try {
                SparseArray<j> sparseArrayXt = xt.j().xt();
                if (sparseArrayXt != null) {
                    for (int size = sparseArrayXt.size() - 1; size >= 0; size--) {
                        jVarValueAt = sparseArrayXt.valueAt(size);
                        if (jVarValueAt != null && (iJ = jVarValueAt.j()) != i && iJ != xt && iJ != cw && jVarValueAt.tl()) {
                            if ((r.j().j(jVarValueAt.j()) == 1 && !m.cw()) == z) {
                                break;
                            }
                        }
                    }
                    jVarValueAt = null;
                } else {
                    jVarValueAt = null;
                }
                if (jVarValueAt != null) {
                    int iJ2 = jVarValueAt.j();
                    try {
                        notificationManager.cancel(iJ2);
                    } catch (Throwable th2) {
                        vl.j(th2);
                    }
                    if (com.ss.android.socialbase.downloader.downloader.ae.xt(this).m(iJ2) != 1) {
                        z2 = false;
                    }
                    com.ss.android.socialbase.downloader.m.j.cw(j, "doCancel, updateNotification id = ".concat(String.valueOf(iJ2)));
                    jVarValueAt.j((com.ss.android.socialbase.downloader.up.j) null, z2);
                }
            } catch (Throwable th3) {
                vl.j(th3);
            }
        }
    }

    private boolean j(int i, Notification notification) {
        int i2;
        int i3;
        if (!r || (i2 = xt) == i || (i3 = cw) == i) {
            return false;
        }
        if (i2 != 0 && i3 != 0) {
            return false;
        }
        if (up && (notification.flags & 2) == 0) {
            return false;
        }
        return Build.VERSION.SDK_INT < 26 || !TextUtils.isEmpty(notification.getChannelId());
    }
}
