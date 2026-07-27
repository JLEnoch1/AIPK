package com.ss.android.socialbase.downloader.downloader;

import android.app.Notification;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Binder;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.util.SparseArray;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public abstract class j implements i {
    private static final String up = "j";
    protected volatile boolean cw;
    private WeakReference<Service> m;
    protected final SparseArray<List<com.ss.android.socialbase.downloader.ae.r>> j = new SparseArray<>();
    protected volatile boolean xt = false;
    protected volatile boolean r = false;
    private Handler ae = new Handler(Looper.getMainLooper());
    private Runnable tl = new Runnable() { // from class: com.ss.android.socialbase.downloader.downloader.j.1
        @Override // java.lang.Runnable
        public void run() {
            if (com.ss.android.socialbase.downloader.m.j.j()) {
                com.ss.android.socialbase.downloader.m.j.xt(j.up, "tryDownload: 2 try");
            }
            if (j.this.xt) {
                return;
            }
            if (com.ss.android.socialbase.downloader.m.j.j()) {
                com.ss.android.socialbase.downloader.m.j.xt(j.up, "tryDownload: 2 error");
            }
            j.this.startService(cw.nd(), null);
        }
    };

    @Override // com.ss.android.socialbase.downloader.downloader.i
    public void cw() {
    }

    @Override // com.ss.android.socialbase.downloader.downloader.i
    public void cw(com.ss.android.socialbase.downloader.ae.r rVar) {
    }

    @Override // com.ss.android.socialbase.downloader.downloader.i
    public void j(Intent intent, int i, int i2) {
    }

    @Override // com.ss.android.socialbase.downloader.downloader.i
    public void j(av avVar) {
    }

    @Override // com.ss.android.socialbase.downloader.downloader.i
    public void j(WeakReference weakReference) {
        this.m = weakReference;
    }

    @Override // com.ss.android.socialbase.downloader.downloader.i
    public void r() {
        this.xt = false;
    }

    @Override // com.ss.android.socialbase.downloader.downloader.i
    public void startService() {
        if (this.xt) {
            return;
        }
        if (com.ss.android.socialbase.downloader.m.j.j()) {
            com.ss.android.socialbase.downloader.m.j.xt(up, "startService");
        }
        startService(cw.nd(), null);
    }

    protected void startService(Context context, ServiceConnection serviceConnection) {
    }

    protected void stopService(Context context, ServiceConnection serviceConnection) {
    }

    protected void up() {
        SparseArray<List<com.ss.android.socialbase.downloader.ae.r>> sparseArrayClone;
        synchronized (this.j) {
            com.ss.android.socialbase.downloader.m.j.xt(up, "resumePendingTask pendingTasks.size:" + this.j.size());
            sparseArrayClone = this.j.clone();
            this.j.clear();
        }
        com.ss.android.socialbase.downloader.impls.j jVarP = cw.p();
        if (jVarP != null) {
            for (int i = 0; i < sparseArrayClone.size(); i++) {
                List<com.ss.android.socialbase.downloader.ae.r> list = sparseArrayClone.get(sparseArrayClone.keyAt(i));
                if (list != null) {
                    for (com.ss.android.socialbase.downloader.ae.r rVar : list) {
                        com.ss.android.socialbase.downloader.m.j.xt(up, "resumePendingTask key:" + rVar.i());
                        jVarP.j(rVar);
                    }
                }
            }
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.i
    public boolean xt() {
        com.ss.android.socialbase.downloader.m.j.cw(up, "isServiceForeground = " + this.cw);
        return this.cw;
    }

    @Override // com.ss.android.socialbase.downloader.downloader.i
    public boolean j() {
        return this.xt;
    }

    @Override // com.ss.android.socialbase.downloader.downloader.i
    public IBinder j(Intent intent) {
        com.ss.android.socialbase.downloader.m.j.xt(up, "onBind Abs");
        return new Binder();
    }

    @Override // com.ss.android.socialbase.downloader.downloader.i
    public void xt(com.ss.android.socialbase.downloader.ae.r rVar) {
        if (rVar == null) {
            return;
        }
        if (!this.xt) {
            if (com.ss.android.socialbase.downloader.m.j.j()) {
                com.ss.android.socialbase.downloader.m.j.xt(up, "tryDownload but service is not alive");
            }
            if (com.ss.android.socialbase.downloader.az.j.j(262144)) {
                j(rVar);
                if (!this.r) {
                    if (com.ss.android.socialbase.downloader.m.j.j()) {
                        com.ss.android.socialbase.downloader.m.j.xt(up, "tryDownload: 1");
                    }
                    startService(cw.nd(), null);
                    this.r = true;
                    return;
                }
                this.ae.removeCallbacks(this.tl);
                this.ae.postDelayed(this.tl, 10L);
                return;
            }
            j(rVar);
            startService(cw.nd(), null);
            return;
        }
        String str = up;
        com.ss.android.socialbase.downloader.m.j.xt(str, "tryDownload when isServiceAlive");
        up();
        com.ss.android.socialbase.downloader.impls.j jVarP = cw.p();
        if (jVarP != null) {
            com.ss.android.socialbase.downloader.m.j.xt(str, "tryDownload current task: " + rVar.i());
            jVarP.j(rVar);
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.i
    public void j(int i, Notification notification) {
        WeakReference<Service> weakReference = this.m;
        if (weakReference != null && weakReference.get() != null) {
            com.ss.android.socialbase.downloader.m.j.cw(up, "startForeground  id = " + i + ", service = " + this.m.get() + ",  isServiceAlive = " + this.xt);
            try {
                this.m.get().startForeground(i, notification);
                this.cw = true;
                return;
            } catch (Exception e) {
                com.bytedance.sdk.component.utils.vl.j(e);
                return;
            }
        }
        com.ss.android.socialbase.downloader.m.j.r(up, "startForeground: downloadService is null, do nothing!");
    }

    @Override // com.ss.android.socialbase.downloader.downloader.i
    public void j(boolean z) {
        WeakReference<Service> weakReference = this.m;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        com.ss.android.socialbase.downloader.m.j.cw(up, "stopForeground  service = " + this.m.get() + ",  isServiceAlive = " + this.xt);
        try {
            this.cw = false;
            this.m.get().stopForeground(z);
        } catch (Exception e) {
            com.bytedance.sdk.component.utils.vl.j(e);
        }
    }

    public void j(com.ss.android.socialbase.downloader.ae.r rVar) {
        if (rVar == null) {
            return;
        }
        int i = rVar.i();
        synchronized (this.j) {
            String str = up;
            com.ss.android.socialbase.downloader.m.j.xt(str, "pendDownloadTask pendingTasks.size:" + this.j.size() + " downloadId:" + i);
            List<com.ss.android.socialbase.downloader.ae.r> arrayList = this.j.get(i);
            if (arrayList == null) {
                arrayList = new ArrayList<>();
                this.j.put(i, arrayList);
            }
            com.ss.android.socialbase.downloader.m.j.xt(str, "before pendDownloadTask taskArray.size:" + arrayList.size());
            arrayList.add(rVar);
            com.ss.android.socialbase.downloader.m.j.xt(str, "after pendDownloadTask pendingTasks.size:" + this.j.size());
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.i
    public void j(int i) {
        com.ss.android.socialbase.downloader.m.j.j(i);
    }
}
