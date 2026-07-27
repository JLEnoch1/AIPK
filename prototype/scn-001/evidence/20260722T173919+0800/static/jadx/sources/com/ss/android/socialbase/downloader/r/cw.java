package com.ss.android.socialbase.downloader.r;

/* JADX INFO: loaded from: classes5.dex */
public abstract class cw implements a {
    private static final String j = "cw";

    @Override // com.ss.android.socialbase.downloader.r.a
    public void cw(com.ss.android.socialbase.downloader.ae.cw cwVar) {
        if (!com.ss.android.socialbase.downloader.m.j.j() || cwVar == null || cwVar.ka() == 0) {
            return;
        }
        com.ss.android.socialbase.downloader.m.j.xt(j, String.format("onProgress %s %.2f%%", cwVar.tl(), Float.valueOf((cwVar.uq() / cwVar.ka()) * 100.0f)));
    }

    @Override // com.ss.android.socialbase.downloader.r.a
    public void g(com.ss.android.socialbase.downloader.ae.cw cwVar) {
        if (!com.ss.android.socialbase.downloader.m.j.j() || cwVar == null) {
            return;
        }
        com.ss.android.socialbase.downloader.m.j.xt(j, " onFirstSuccess -- " + cwVar.tl());
    }

    @Override // com.ss.android.socialbase.downloader.r.a
    public void j(com.ss.android.socialbase.downloader.ae.cw cwVar) {
        if (!com.ss.android.socialbase.downloader.m.j.j() || cwVar == null) {
            return;
        }
        com.ss.android.socialbase.downloader.m.j.xt(j, " onPrepare -- " + cwVar.tl());
    }

    @Override // com.ss.android.socialbase.downloader.r.a
    public void m(com.ss.android.socialbase.downloader.ae.cw cwVar) {
        if (!com.ss.android.socialbase.downloader.m.j.j() || cwVar == null) {
            return;
        }
        com.ss.android.socialbase.downloader.m.j.xt(j, " onCanceled -- " + cwVar.tl());
    }

    public void oq(com.ss.android.socialbase.downloader.ae.cw cwVar) {
        if (!com.ss.android.socialbase.downloader.m.j.j() || cwVar == null) {
            return;
        }
        com.ss.android.socialbase.downloader.m.j.xt(j, " onIntercept -- " + cwVar.tl());
    }

    @Override // com.ss.android.socialbase.downloader.r.a
    public void r(com.ss.android.socialbase.downloader.ae.cw cwVar) {
        if (!com.ss.android.socialbase.downloader.m.j.j() || cwVar == null) {
            return;
        }
        com.ss.android.socialbase.downloader.m.j.xt(j, " onPause -- " + cwVar.tl());
    }

    @Override // com.ss.android.socialbase.downloader.r.a
    public void tl(com.ss.android.socialbase.downloader.ae.cw cwVar) {
        if (!com.ss.android.socialbase.downloader.m.j.j() || cwVar == null) {
            return;
        }
        com.ss.android.socialbase.downloader.m.j.xt(j, " onFirstStart -- " + cwVar.tl());
    }

    @Override // com.ss.android.socialbase.downloader.r.a
    public void up(com.ss.android.socialbase.downloader.ae.cw cwVar) {
        if (!com.ss.android.socialbase.downloader.m.j.j() || cwVar == null) {
            return;
        }
        com.ss.android.socialbase.downloader.m.j.xt(j, " onSuccessed -- " + cwVar.tl() + " " + cwVar.t());
    }

    @Override // com.ss.android.socialbase.downloader.r.a
    public void xt(com.ss.android.socialbase.downloader.ae.cw cwVar) {
        if (!com.ss.android.socialbase.downloader.m.j.j() || cwVar == null) {
            return;
        }
        com.ss.android.socialbase.downloader.m.j.xt(j, " onStart -- " + cwVar.tl());
    }

    @Override // com.ss.android.socialbase.downloader.r.a
    public void j(com.ss.android.socialbase.downloader.ae.cw cwVar, com.ss.android.socialbase.downloader.up.j jVar) {
        if (!com.ss.android.socialbase.downloader.m.j.j() || cwVar == null) {
            return;
        }
        String str = j;
        Object[] objArr = new Object[2];
        objArr[0] = cwVar.tl();
        objArr[1] = jVar != null ? jVar.xt() : "unkown";
        com.ss.android.socialbase.downloader.m.j.xt(str, String.format("onFailed on %s because of : %s", objArr));
    }

    @Override // com.ss.android.socialbase.downloader.r.a
    public void xt(com.ss.android.socialbase.downloader.ae.cw cwVar, com.ss.android.socialbase.downloader.up.j jVar) {
        if (!com.ss.android.socialbase.downloader.m.j.j() || cwVar == null) {
            return;
        }
        String str = j;
        Object[] objArr = new Object[2];
        objArr[0] = cwVar.tl();
        objArr[1] = jVar != null ? jVar.xt() : "unkown";
        com.ss.android.socialbase.downloader.m.j.xt(str, String.format("onRetry on %s because of : %s", objArr));
    }

    @Override // com.ss.android.socialbase.downloader.r.a
    public void cw(com.ss.android.socialbase.downloader.ae.cw cwVar, com.ss.android.socialbase.downloader.up.j jVar) {
        if (!com.ss.android.socialbase.downloader.m.j.j() || cwVar == null) {
            return;
        }
        String str = j;
        Object[] objArr = new Object[2];
        objArr[0] = cwVar.tl();
        objArr[1] = jVar != null ? jVar.xt() : "unkown";
        com.ss.android.socialbase.downloader.m.j.xt(str, String.format("onRetryDelay on %s because of : %s", objArr));
    }
}
