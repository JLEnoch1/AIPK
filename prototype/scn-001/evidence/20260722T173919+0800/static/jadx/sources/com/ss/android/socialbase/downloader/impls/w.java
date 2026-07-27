package com.ss.android.socialbase.downloader.impls;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkInfo;
import android.net.NetworkRequest;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.SparseArray;
import com.bykv.vk.component.ttvideo.ILivePlayer;
import com.ss.android.socialbase.downloader.downloader.mi;
import com.ss.android.socialbase.downloader.j.j;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class w implements Handler.Callback, j.InterfaceC0618j {
    private static xt g;
    private static volatile w j;
    private long m;
    private ConnectivityManager tl;
    private final boolean up;
    private final Handler cw = new Handler(Looper.getMainLooper(), this);
    private final SparseArray<j> r = new SparseArray<>();
    private int ae = 0;
    private final Context xt = com.ss.android.socialbase.downloader.downloader.cw.nd();

    private static class j {
        final int[] ae;
        final int cw;
        private int g;
        final int j;
        final boolean m;
        private boolean oq;
        private long qv;
        final int r;
        private int tl;
        final int up;
        private boolean vl;
        final int xt;

        j(int i, int i2, int i3, int i4, int i5, boolean z, int[] iArr) {
            i4 = i4 < 3000 ? 3000 : i4;
            i5 = i5 < 5000 ? 5000 : i5;
            this.j = i;
            this.xt = i2;
            this.cw = i3;
            this.r = i4;
            this.up = i5;
            this.m = z;
            this.ae = iArr;
            this.tl = i4;
        }

        void cw() {
            this.tl = this.r;
        }

        int r() {
            return this.tl;
        }

        boolean j(long j, int i, int i2, boolean z) {
            if (!this.vl) {
                com.ss.android.socialbase.downloader.m.j.cw("RetryScheduler", "canRetry: mIsWaitingRetry is false, return false!!!");
                return false;
            }
            if (this.xt < i || this.g >= this.cw) {
                return false;
            }
            if (!this.oq || i2 == 2) {
                return z || j - this.qv >= ((long) this.r);
            }
            return false;
        }

        synchronized void xt() {
            this.g++;
        }

        synchronized void j() {
            this.tl += this.up;
        }

        synchronized void j(long j) {
            this.qv = j;
        }
    }

    public interface xt {
        void j(com.ss.android.socialbase.downloader.ae.cw cwVar, long j, boolean z, int i);
    }

    private w() {
        m();
        this.up = com.ss.android.socialbase.downloader.az.m.cw();
        com.ss.android.socialbase.downloader.j.j.j().j(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int ae() {
        try {
            if (this.tl == null) {
                this.tl = (ConnectivityManager) this.xt.getApplicationContext().getSystemService("connectivity");
            }
            NetworkInfo activeNetworkInfo = this.tl.getActiveNetworkInfo();
            if (activeNetworkInfo != null && activeNetworkInfo.isConnected()) {
                return activeNetworkInfo.getType() == 1 ? 2 : 1;
            }
        } catch (Exception unused) {
        }
        return 0;
    }

    private void m() {
        if (com.ss.android.socialbase.downloader.jy.j.cw().j("use_network_callback", 0) != 1) {
            return;
        }
        com.ss.android.socialbase.downloader.downloader.cw.qv().execute(new Runnable() { // from class: com.ss.android.socialbase.downloader.impls.w.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    if (w.this.xt != null) {
                        w wVar = w.this;
                        wVar.tl = (ConnectivityManager) wVar.xt.getApplicationContext().getSystemService("connectivity");
                        w.this.tl.registerNetworkCallback(new NetworkRequest.Builder().build(), new ConnectivityManager.NetworkCallback() { // from class: com.ss.android.socialbase.downloader.impls.w.1.1
                            @Override // android.net.ConnectivityManager.NetworkCallback
                            public void onAvailable(Network network) {
                                com.ss.android.socialbase.downloader.m.j.xt("RetryScheduler", "network onAvailable: ");
                                w.this.j(1, true);
                            }
                        });
                    }
                } catch (Exception e) {
                    com.bytedance.sdk.component.utils.vl.j(e);
                }
            }
        });
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        if (message.what == 0) {
            xt(message.arg1, message.arg2 == 1);
        } else {
            com.ss.android.socialbase.downloader.m.j.cw("RetryScheduler", "handleMessage, doSchedulerRetry, id = " + message.what);
            j(message.what);
        }
        return true;
    }

    private void cw(int i) {
        synchronized (this.r) {
            this.r.remove(i);
        }
    }

    private j r(int i) {
        int[] iArrJ;
        int i2;
        int i3;
        boolean z;
        com.ss.android.socialbase.downloader.jy.j jVarJ = com.ss.android.socialbase.downloader.jy.j.j(i);
        boolean z2 = false;
        int iJ = jVarJ.j("retry_schedule", 0);
        JSONObject jSONObjectR = jVarJ.r("retry_schedule_config");
        int i4 = 60;
        if (jSONObjectR != null) {
            int iOptInt = jSONObjectR.optInt("max_count", 60);
            int iOptInt2 = jSONObjectR.optInt("interval_sec", 60);
            int iOptInt3 = jSONObjectR.optInt("interval_sec_acceleration", 60);
            if (g != null && jSONObjectR.optInt("use_job_scheduler", 0) == 1) {
                z2 = true;
            }
            iArrJ = j(jSONObjectR.optString("allow_error_code"));
            i2 = iOptInt3;
            z = z2;
            i3 = iOptInt;
            i4 = iOptInt2;
        } else {
            iArrJ = null;
            i2 = 60;
            i3 = 60;
            z = false;
        }
        return new j(i, iJ, i3, i4 * 1000, i2 * 1000, z, iArrJ);
    }

    private void xt(final int i, final boolean z) {
        com.ss.android.socialbase.downloader.downloader.cw.qv().execute(new Runnable() { // from class: com.ss.android.socialbase.downloader.impls.w.2
            @Override // java.lang.Runnable
            public void run() {
                int iAe;
                try {
                    if (w.this.ae > 0 && (iAe = w.this.ae()) != 0) {
                        com.ss.android.socialbase.downloader.m.j.cw("RetryScheduler", "doScheduleAllTaskRetry: mWaitingRetryTasksCount = " + w.this.ae);
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        ArrayList arrayList = new ArrayList();
                        synchronized (w.this.r) {
                            for (int i2 = 0; i2 < w.this.r.size(); i2++) {
                                j jVar = (j) w.this.r.valueAt(i2);
                                if (jVar != null && jVar.j(jCurrentTimeMillis, i, iAe, z)) {
                                    if (z) {
                                        jVar.cw();
                                    }
                                    arrayList.add(jVar);
                                }
                            }
                        }
                        if (arrayList.size() > 0) {
                            Iterator it = arrayList.iterator();
                            while (it.hasNext()) {
                                w.this.j(((j) it.next()).j, iAe, false);
                            }
                        }
                    }
                } catch (Exception unused) {
                }
            }
        });
    }

    public void up() {
        j(5, false);
    }

    private j xt(int i) {
        j jVarR = this.r.get(i);
        if (jVarR == null) {
            synchronized (this.r) {
                jVarR = this.r.get(i);
                if (jVarR == null) {
                    jVarR = r(i);
                }
                this.r.put(i, jVarR);
            }
        }
        return jVarR;
    }

    public static w j() {
        if (j == null) {
            synchronized (w.class) {
                if (j == null) {
                    j = new w();
                }
            }
        }
        return j;
    }

    @Override // com.ss.android.socialbase.downloader.j.j.InterfaceC0618j
    public void cw() {
        j(3, false);
    }

    @Override // com.ss.android.socialbase.downloader.j.j.InterfaceC0618j
    public void xt() {
        j(4, false);
    }

    public static void j(xt xtVar) {
        g = xtVar;
    }

    public void j(com.ss.android.socialbase.downloader.ae.cw cwVar) {
        if (cwVar == null || TextUtils.isEmpty(com.ss.android.socialbase.downloader.xt.up.j) || !com.ss.android.socialbase.downloader.xt.up.j.equals(cwVar.xw())) {
            return;
        }
        j(cwVar, cwVar.x() || cwVar.qb(), ae());
    }

    public void r() {
        j(2, true);
    }

    private void j(com.ss.android.socialbase.downloader.ae.cw cwVar, boolean z, int i) {
        com.ss.android.socialbase.downloader.up.j jVarHk = cwVar.hk();
        if (jVarHk == null) {
            return;
        }
        j jVarXt = xt(cwVar.ae());
        if (jVarXt.g > jVarXt.cw) {
            com.ss.android.socialbase.downloader.m.j.r("RetryScheduler", "tryStartScheduleRetry, id = " + jVarXt.j + ", mRetryCount = " + jVarXt.g + ", maxCount = " + jVarXt.cw);
            return;
        }
        int iJ = jVarHk.j();
        if (!com.ss.android.socialbase.downloader.az.m.tl(jVarHk) && !com.ss.android.socialbase.downloader.az.m.g(jVarHk) && (!cwVar.sm() || !cwVar.qb())) {
            if (!j(jVarXt, iJ)) {
                return;
            }
            com.ss.android.socialbase.downloader.m.j.cw("RetryScheduler", "allow error code, id = " + jVarXt.j + ", error code = " + iJ);
        }
        jVarXt.oq = z;
        synchronized (this.r) {
            if (!jVarXt.vl) {
                jVarXt.vl = true;
                this.ae++;
            }
        }
        int iR = jVarXt.r();
        com.ss.android.socialbase.downloader.m.j.cw("RetryScheduler", "tryStartScheduleRetry: id = " + jVarXt.j + ", delayTimeMills = " + iR + ", mWaitingRetryTasks = " + this.ae);
        if (!jVarXt.m) {
            if (z) {
                return;
            }
            this.cw.removeMessages(cwVar.ae());
            this.cw.sendEmptyMessageDelayed(cwVar.ae(), iR);
            return;
        }
        if (i == 0) {
            jVarXt.cw();
        }
        xt xtVar = g;
        if (xtVar != null) {
            xtVar.j(cwVar, iR, z, i);
        }
        if (this.up) {
            jVarXt.j(System.currentTimeMillis());
            jVarXt.xt();
            jVarXt.j();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j(int i, boolean z) {
        if (this.ae <= 0) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        synchronized (this) {
            if (!z) {
                if (jCurrentTimeMillis - this.m < ILivePlayer.RETRY_TIME_INTERVAL_DEFAULT) {
                    return;
                }
            }
            this.m = jCurrentTimeMillis;
            com.ss.android.socialbase.downloader.m.j.cw("RetryScheduler", "scheduleAllTaskRetry, level = [" + i + "], force = [" + z + "]");
            if (z) {
                this.cw.removeMessages(0);
            }
            Message messageObtain = Message.obtain();
            messageObtain.what = 0;
            messageObtain.arg1 = i;
            messageObtain.arg2 = z ? 1 : 0;
            this.cw.sendMessageDelayed(messageObtain, 2000L);
        }
    }

    public void j(final int i) {
        com.ss.android.socialbase.downloader.downloader.cw.qv().execute(new Runnable() { // from class: com.ss.android.socialbase.downloader.impls.w.3
            @Override // java.lang.Runnable
            public void run() {
                try {
                    w wVar = w.this;
                    wVar.j(i, wVar.ae(), true);
                } catch (Exception e) {
                    com.bytedance.sdk.component.utils.vl.j(e);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j(int i, int i2, boolean z) {
        mi miVarXt;
        boolean zJ;
        Context context = this.xt;
        if (context == null) {
            return;
        }
        synchronized (this.r) {
            j jVar = this.r.get(i);
            if (jVar == null) {
                return;
            }
            boolean z2 = true;
            if (jVar.vl) {
                jVar.vl = false;
                int i3 = this.ae - 1;
                this.ae = i3;
                if (i3 < 0) {
                    this.ae = 0;
                }
            }
            com.ss.android.socialbase.downloader.m.j.cw("RetryScheduler", "doSchedulerRetryInSubThread: downloadId = " + i + ", retryCount = " + jVar.g + ", mWaitingRetryTasksCount = " + this.ae);
            com.ss.android.socialbase.downloader.ae.cw cwVarTl = com.ss.android.socialbase.downloader.downloader.ae.xt(context).tl(i);
            if (cwVarTl == null) {
                cw(i);
                return;
            }
            com.ss.android.socialbase.downloader.m.j.up("RetryScheduler", "doSchedulerRetryInSubThread，id:".concat(String.valueOf(i)));
            int iV = cwVarTl.v();
            if (iV != -3 && iV != -4) {
                if (iV == -5 || (iV == -2 && cwVarTl.qb())) {
                    if (iV == -2 && (miVarXt = com.ss.android.socialbase.downloader.downloader.ae.xt(com.ss.android.socialbase.downloader.downloader.cw.nd()).xt()) != null) {
                        miVarXt.j(cwVarTl, 4, 3);
                    }
                    com.ss.android.socialbase.downloader.downloader.ws wsVarV = com.ss.android.socialbase.downloader.downloader.cw.v();
                    if (wsVarV != null) {
                        wsVarV.j(Collections.singletonList(cwVarTl), 3);
                    }
                    cw(i);
                    return;
                }
                if (iV != -1) {
                    return;
                }
                if (i2 != 0) {
                    zJ = true;
                } else if (!jVar.m) {
                    return;
                } else {
                    zJ = false;
                }
                com.ss.android.socialbase.downloader.up.j jVarHk = cwVarTl.hk();
                if (zJ && com.ss.android.socialbase.downloader.az.m.tl(jVarHk)) {
                    zJ = j(cwVarTl, jVarHk);
                }
                jVar.xt();
                if (zJ) {
                    com.ss.android.socialbase.downloader.m.j.cw("RetryScheduler", "doSchedulerRetry: restart task, ****** id = " + jVar.j);
                    jVar.j(System.currentTimeMillis());
                    if (z) {
                        jVar.j();
                    }
                    cwVarTl.xt(jVar.g);
                    if (cwVarTl.i() == -1) {
                        com.ss.android.socialbase.downloader.downloader.ae.xt(context).up(cwVarTl.ae());
                        return;
                    }
                    return;
                }
                if (z) {
                    jVar.j();
                }
                if (!cwVarTl.x() && !cwVarTl.qb()) {
                    z2 = false;
                }
                j(cwVarTl, z2, i2);
                return;
            }
            cw(i);
        }
    }

    private boolean j(j jVar, int i) {
        int[] iArr = jVar.ae;
        if (iArr != null && iArr.length != 0) {
            for (int i2 : iArr) {
                if (i2 == i) {
                    return true;
                }
            }
        }
        return false;
    }

    private int[] j(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            String[] strArrSplit = str.split(Constants.ACCEPT_TIME_SEPARATOR_SP);
            if (strArrSplit.length <= 0) {
                return null;
            }
            int[] iArr = new int[strArrSplit.length];
            for (int i = 0; i < strArrSplit.length; i++) {
                iArr[i] = Integer.parseInt(strArrSplit[i]);
            }
            return iArr;
        } catch (Throwable unused) {
            return null;
        }
    }

    private boolean j(com.ss.android.socialbase.downloader.ae.cw cwVar, com.ss.android.socialbase.downloader.up.j jVar) {
        long jR;
        long jKa;
        try {
            jR = com.ss.android.socialbase.downloader.az.m.r(cwVar.vl());
        } catch (com.ss.android.socialbase.downloader.up.j e) {
            com.bytedance.sdk.component.utils.vl.j(e);
            jR = 0;
        }
        if (jVar instanceof com.ss.android.socialbase.downloader.up.up) {
            jKa = ((com.ss.android.socialbase.downloader.up.up) jVar).up();
        } else {
            jKa = cwVar.ka() - cwVar.uq();
        }
        if (jR < jKa) {
            com.ss.android.socialbase.downloader.jy.j jVarJ = com.ss.android.socialbase.downloader.jy.j.j(cwVar.ae());
            if (jVarJ.j("space_fill_part_download", 0) == 1) {
                if (jR > 0) {
                    int iJ = jVarJ.j("space_fill_min_keep_mb", 100);
                    if (iJ > 0) {
                        long j2 = jR - (((long) iJ) * 1048576);
                        com.ss.android.socialbase.downloader.m.j.cw("RetryScheduler", "retry schedule: available = " + com.ss.android.socialbase.downloader.az.m.j(jR) + "MB, minKeep = " + iJ + "MB, canDownload = " + com.ss.android.socialbase.downloader.az.m.j(j2) + "MB");
                        if (j2 <= 0) {
                            com.ss.android.socialbase.downloader.m.j.r("RetryScheduler", "doSchedulerRetryInSubThread: canDownload <= 0 , canRetry = false !!!!");
                            return false;
                        }
                    }
                } else if (jVarJ.j("download_when_space_negative", 0) != 1) {
                }
            }
            return false;
        }
        return true;
    }
}
