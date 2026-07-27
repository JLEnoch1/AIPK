package com.ss.android.socialbase.downloader.az;

/* JADX INFO: loaded from: classes5.dex */
public class up {
    private int cw;
    private j j;
    private int r = 10;
    private j xt;

    private static class j {
        j cw;
        long j;
        j r;
        long xt;

        private j() {
        }
    }

    public boolean j(long j2, long j3) {
        synchronized (this) {
            j jVar = this.j;
            if (jVar != null) {
                if (j2 >= jVar.j && j3 >= jVar.xt) {
                    j jVar2 = jVar.cw;
                    if (jVar2 != null && j3 - jVar2.xt < 1000) {
                        jVar.j = j2;
                        jVar.xt = j3;
                        return true;
                    }
                }
                return false;
            }
            j jVarJ = j();
            jVarJ.j = j2;
            jVarJ.xt = j3;
            if (jVar != null) {
                jVarJ.cw = jVar;
                jVar.r = jVarJ;
            }
            this.j = jVarJ;
            return true;
        }
    }

    public long xt(long j2, long j3) {
        synchronized (this) {
            j jVar = this.j;
            if (jVar == null) {
                return -1L;
            }
            j jVarJ = j(j2);
            if (jVarJ == null) {
                return -1L;
            }
            long j4 = jVar.j - jVarJ.j;
            long j5 = j3 - jVarJ.xt;
            if (j4 < 0 || j5 <= 0) {
                return -1L;
            }
            return j4 / j5;
        }
    }

    private j j() {
        j jVar;
        int i = this.cw;
        if (i >= this.r && (jVar = this.xt) != null) {
            j jVar2 = jVar.r;
            jVar.r = null;
            this.xt = jVar2;
            if (jVar2 != null) {
                jVar2.cw = null;
            }
            return jVar;
        }
        this.cw = i + 1;
        return new j();
    }

    private j j(long j2) {
        j jVar = this.j;
        j jVar2 = null;
        while (jVar != null && jVar.xt > j2) {
            jVar2 = jVar;
            jVar = jVar.cw;
        }
        return (jVar == null || jVar2 == null || jVar == jVar2 || j2 - jVar.xt >= jVar2.xt - j2) ? jVar2 : jVar;
    }
}
