package com.ss.android.downloadlib.addownload.compliance;

import com.ss.android.socialbase.downloader.az.tl;
import defpackage.pl5;

/* JADX INFO: loaded from: classes5.dex */
public class cw extends tl<Long, pl5> {

    private static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static cw f17772a = new cw();
    }

    public static cw j() {
        return b.f17772a;
    }

    private cw() {
        super(16, 16);
    }

    public void j(pl5 pl5Var) {
        if (pl5Var == null) {
            return;
        }
        put(Long.valueOf(pl5Var.a()), pl5Var);
    }

    public pl5 j(long j, long j2) {
        return get(get(Long.valueOf(j)) != null ? Long.valueOf(j) : Long.valueOf(j2));
    }

    public pl5 j(long j) {
        return get(Long.valueOf(j));
    }
}
