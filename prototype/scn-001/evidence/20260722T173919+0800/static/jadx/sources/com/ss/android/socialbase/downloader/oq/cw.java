package com.ss.android.socialbase.downloader.oq;

import com.ss.android.socialbase.downloader.az.m;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes5.dex */
public class cw implements xt {
    private final InputStream j;
    private final com.ss.android.socialbase.downloader.qv.j xt;

    public cw(InputStream inputStream, int i) {
        this.j = inputStream;
        this.xt = new com.ss.android.socialbase.downloader.qv.j(i);
    }

    @Override // com.ss.android.socialbase.downloader.oq.xt
    public com.ss.android.socialbase.downloader.qv.j j() throws IOException {
        com.ss.android.socialbase.downloader.qv.j jVar = this.xt;
        jVar.cw = this.j.read(jVar.j);
        return this.xt;
    }

    @Override // com.ss.android.socialbase.downloader.oq.xt
    public void j(com.ss.android.socialbase.downloader.qv.j jVar) {
    }

    @Override // com.ss.android.socialbase.downloader.oq.xt
    public void xt() {
        m.j(this.j);
    }
}
