package com.ss.android.socialbase.downloader.downloader;

import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes5.dex */
public class CSJIndependentProcessDownloadService extends CSJDownloadService {
    @Override // com.ss.android.socialbase.downloader.downloader.CSJDownloadService, android.app.Service
    public void onCreate() {
        super.onCreate();
        cw.j(this);
        if (cw.b() == null) {
            cw.j(new v());
        }
        i iVarS = cw.s();
        this.j = iVarS;
        iVarS.j(new WeakReference(this));
    }
}
