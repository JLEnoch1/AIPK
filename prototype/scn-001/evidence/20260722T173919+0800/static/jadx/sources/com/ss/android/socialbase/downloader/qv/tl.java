package com.ss.android.socialbase.downloader.qv;

import androidx.annotation.NonNull;
import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
class tl implements up {
    private final up j;
    private final up xt;

    tl(up upVar, up upVar2) {
        this.j = upVar;
        this.xt = upVar2;
    }

    @Override // com.ss.android.socialbase.downloader.qv.up
    public void xt(@NonNull j jVar) throws IOException {
        jVar.xt = this.xt;
        this.j.xt(jVar);
    }
}
