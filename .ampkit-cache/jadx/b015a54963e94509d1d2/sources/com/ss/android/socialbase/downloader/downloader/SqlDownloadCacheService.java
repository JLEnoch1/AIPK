package com.ss.android.socialbase.downloader.downloader;

import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Binder;
import android.os.IBinder;

/* JADX INFO: loaded from: classes5.dex */
public class SqlDownloadCacheService extends Service {
    private static final String j = "SqlDownloadCacheService";

    public static void j(Context context, ServiceConnection serviceConnection) {
        if (context != null) {
            try {
                Intent intent = new Intent(context, (Class<?>) SqlDownloadCacheService.class);
                if (serviceConnection != null) {
                    context.bindService(intent, serviceConnection, 1);
                }
                context.startService(intent);
            } catch (Throwable th) {
                com.bytedance.sdk.component.utils.vl.xt(j, "startServiceAndBind fail", th);
            }
        }
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        vl vlVarX = cw.x();
        tj tjVarM = vlVarX instanceof com.ss.android.socialbase.downloader.impls.r ? ((com.ss.android.socialbase.downloader.impls.r) vlVarX).m() : vlVarX instanceof tj ? (tj) vlVarX : null;
        return tjVarM instanceof IBinder ? (IBinder) tjVarM : new Binder();
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        cw.j(getApplicationContext());
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) {
        int iOnStartCommand = super.onStartCommand(intent, i, i2);
        if (cw.g()) {
            return 2;
        }
        return iOnStartCommand;
    }
}
