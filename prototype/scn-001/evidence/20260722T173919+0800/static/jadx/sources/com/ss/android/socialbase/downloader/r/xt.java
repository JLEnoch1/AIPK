package com.ss.android.socialbase.downloader.r;

import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public abstract class xt implements x {
    private boolean j = false;

    @Override // com.ss.android.socialbase.downloader.r.x
    public void j(List<String> list) {
        if (list == null || list.isEmpty()) {
            return;
        }
        this.j = true;
    }

    @Override // com.ss.android.socialbase.downloader.r.x
    public boolean j() {
        return this.j;
    }
}
