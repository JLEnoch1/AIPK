package com.ss.android.socialbase.downloader.downloader;

import android.app.Notification;
import android.content.Intent;
import android.os.IBinder;
import com.ss.android.socialbase.downloader.downloader.CSJDownloadService;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes5.dex */
public interface i<T extends CSJDownloadService> {
    void cw();

    void cw(com.ss.android.socialbase.downloader.ae.r rVar);

    IBinder j(Intent intent);

    void j(int i);

    void j(int i, Notification notification);

    void j(Intent intent, int i, int i2);

    void j(av avVar);

    void j(WeakReference<T> weakReference);

    void j(boolean z);

    boolean j();

    void r();

    void startService();

    void xt(com.ss.android.socialbase.downloader.ae.r rVar);

    boolean xt();
}
