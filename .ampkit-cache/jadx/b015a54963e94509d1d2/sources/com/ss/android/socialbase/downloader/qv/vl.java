package com.ss.android.socialbase.downloader.qv;

import androidx.annotation.NonNull;
import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
class vl implements up {
    private final up cw;
    private final g j;
    private final com.ss.android.socialbase.downloader.ae.ae xt;

    public vl(com.ss.android.socialbase.downloader.ae.cw cwVar, xt xtVar, g gVar) throws com.ss.android.socialbase.downloader.up.j {
        this.j = gVar;
        this.xt = j(cwVar, gVar);
        this.cw = new tl(xtVar, this);
    }

    public void cw() throws IOException {
        this.xt.cw();
    }

    public up j() {
        return this.cw;
    }

    public void r() {
        com.ss.android.socialbase.downloader.az.m.j(this.xt);
    }

    public g up() {
        return this.j;
    }

    @Override // com.ss.android.socialbase.downloader.qv.up
    public void xt(@NonNull j jVar) throws IOException {
        this.xt.j(jVar.j, 0, jVar.cw);
        this.j.xt(jVar.cw);
    }

    private com.ss.android.socialbase.downloader.ae.ae j(com.ss.android.socialbase.downloader.ae.cw cwVar, g gVar) throws com.ss.android.socialbase.downloader.up.j {
        com.ss.android.socialbase.downloader.ae.ae aeVarJ = com.ss.android.socialbase.downloader.az.m.j(cwVar, cwVar.vl(), cwVar.jy(), com.ss.android.socialbase.downloader.jy.j.j(cwVar.ae()).j("flush_buffer_size_byte", -1));
        try {
            aeVarJ.j(gVar.up());
            return aeVarJ;
        } catch (IOException e) {
            throw new com.ss.android.socialbase.downloader.up.j(1054, e);
        }
    }

    public void xt() throws IOException {
        this.xt.xt();
    }
}
