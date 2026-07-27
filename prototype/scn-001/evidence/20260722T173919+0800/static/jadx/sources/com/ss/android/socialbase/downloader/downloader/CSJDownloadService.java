package com.ss.android.socialbase.downloader.downloader;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import java.lang.ref.WeakReference;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes5.dex */
public class CSJDownloadService extends Service {
    private static final String xt = "CSJDownloadService";
    protected i j;

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        String str = xt;
        StringBuilder sb = new StringBuilder("onBind downloadServiceHandler != null:");
        sb.append(this.j != null);
        com.ss.android.socialbase.downloader.m.j.xt(str, sb.toString());
        i iVar = this.j;
        if (iVar != null) {
            return iVar.j(intent);
        }
        return null;
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        cw.j(this);
        i iVarCh = cw.ch();
        this.j = iVarCh;
        iVarCh.j(new WeakReference(this));
    }

    @Override // android.app.Service
    public void onDestroy() {
        if (com.ss.android.socialbase.downloader.m.j.j()) {
            com.ss.android.socialbase.downloader.m.j.xt(xt, "Service onDestroy");
        }
        i iVar = this.j;
        if (iVar != null) {
            iVar.r();
            this.j = null;
        }
        super.onDestroy();
    }

    @Override // android.app.Service
    public int onStartCommand(final Intent intent, final int i, final int i2) {
        if (com.ss.android.socialbase.downloader.m.j.j()) {
            com.ss.android.socialbase.downloader.m.j.xt(xt, "DownloadService onStartCommand");
        }
        this.j.cw();
        ExecutorService executorServiceQv = cw.qv();
        if (executorServiceQv != null) {
            executorServiceQv.execute(new Runnable() { // from class: com.ss.android.socialbase.downloader.downloader.CSJDownloadService.1
                @Override // java.lang.Runnable
                public void run() {
                    i iVar = CSJDownloadService.this.j;
                    if (iVar != null) {
                        iVar.j(intent, i, i2);
                    }
                }
            });
        }
        return cw.g() ? 2 : 3;
    }
}
