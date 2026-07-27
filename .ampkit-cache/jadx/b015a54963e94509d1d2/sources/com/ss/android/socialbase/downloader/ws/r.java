package com.ss.android.socialbase.downloader.ws;

import android.util.SparseArray;
import com.bytedance.sdk.component.utils.vl;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes5.dex */
public class r {
    private static ExecutorService j = new com.bytedance.sdk.component.oq.r.r(2, 2, 60, TimeUnit.SECONDS, new LinkedBlockingQueue(), new j("Download_OP_Thread"));
    private int cw = 0;
    private volatile SparseArray<cw> xt = new SparseArray<>();

    private void xt() {
        try {
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < this.xt.size(); i++) {
                int iKeyAt = this.xt.keyAt(i);
                if (!this.xt.get(iKeyAt).r()) {
                    arrayList.add(Integer.valueOf(iKeyAt));
                }
            }
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                try {
                    Integer num = (Integer) arrayList.get(i2);
                    if (num != null) {
                        this.xt.remove(num.intValue());
                    }
                } catch (Throwable th) {
                    vl.j(th);
                }
            }
        } catch (Throwable th2) {
            vl.j(th2);
        }
    }

    public void cw(int i) {
        synchronized (r.class) {
            xt();
            cw cwVar = this.xt.get(i);
            if (cwVar != null) {
                cwVar.j();
                cw(cwVar);
                this.xt.remove(i);
            }
        }
    }

    public void j(cw cwVar) {
        cwVar.m();
        synchronized (r.class) {
            int i = this.cw;
            if (i >= 500) {
                xt();
                this.cw = 0;
            } else {
                this.cw = i + 1;
            }
            this.xt.put(cwVar.up(), cwVar);
        }
        com.ss.android.socialbase.downloader.ae.r rVarCw = cwVar.cw();
        try {
            ExecutorService executorServiceAz = com.ss.android.socialbase.downloader.downloader.cw.az();
            if (rVarCw != null && rVarCw.j() != null) {
                if ("mime_type_plg".equals(rVarCw.j().xw()) && com.ss.android.socialbase.downloader.jy.j.cw().j("divide_plugin", 1) == 1) {
                    rVarCw.j().j("executor_group", (Object) 3);
                }
                int iMp = rVarCw.j().mp();
                if (iMp == 3) {
                    executorServiceAz = com.ss.android.socialbase.downloader.downloader.cw.jy();
                } else if (iMp == 4) {
                    executorServiceAz = com.ss.android.socialbase.downloader.downloader.cw.ws();
                }
            }
            if (executorServiceAz == null) {
                com.ss.android.socialbase.downloader.tl.j.j(rVarCw.up(), rVarCw.j(), new com.ss.android.socialbase.downloader.up.j(1003, "execute failed cpu thread executor service is null"), rVarCw.j() != null ? rVarCw.j().i() : 0);
            } else if (com.ss.android.socialbase.downloader.jy.j.j(cwVar.up()).xt("pause_with_interrupt", false)) {
                cwVar.j(executorServiceAz.submit(cwVar));
            } else {
                executorServiceAz.execute(cwVar);
            }
        } catch (Exception e) {
            if (rVarCw != null) {
                com.ss.android.socialbase.downloader.tl.j.j(rVarCw.up(), rVarCw.j(), new com.ss.android.socialbase.downloader.up.j(1003, com.ss.android.socialbase.downloader.az.m.xt(e, "DownloadThreadPoolExecute")), rVarCw.j() != null ? rVarCw.j().i() : 0);
            }
            vl.j(e);
        } catch (OutOfMemoryError e2) {
            if (rVarCw != null) {
                com.ss.android.socialbase.downloader.tl.j.j(rVarCw.up(), rVarCw.j(), new com.ss.android.socialbase.downloader.up.j(1003, "execute OOM"), rVarCw.j() != null ? rVarCw.j().i() : 0);
            }
            vl.j(e2);
        }
    }

    private void cw(cw cwVar) {
        Future futureAe;
        if (cwVar == null) {
            return;
        }
        try {
            ExecutorService executorServiceAz = com.ss.android.socialbase.downloader.downloader.cw.az();
            com.ss.android.socialbase.downloader.ae.r rVarCw = cwVar.cw();
            if (rVarCw != null && rVarCw.j() != null) {
                int iMp = rVarCw.j().mp();
                if (iMp == 3) {
                    executorServiceAz = com.ss.android.socialbase.downloader.downloader.cw.jy();
                } else if (iMp == 4) {
                    executorServiceAz = com.ss.android.socialbase.downloader.downloader.cw.ws();
                }
            }
            if (executorServiceAz == null || !(executorServiceAz instanceof ThreadPoolExecutor)) {
                return;
            }
            ((ThreadPoolExecutor) executorServiceAz).remove(cwVar);
            if (!com.ss.android.socialbase.downloader.jy.j.j(cwVar.up()).xt("pause_with_interrupt", false) || (futureAe = cwVar.ae()) == null) {
                return;
            }
            futureAe.cancel(true);
        } catch (Exception e) {
            vl.j(e);
        }
    }

    public void xt(cw cwVar) {
        if (cwVar == null) {
            return;
        }
        synchronized (r.class) {
            try {
                if (com.ss.android.socialbase.downloader.az.j.j(524288)) {
                    int iIndexOfValue = this.xt.indexOfValue(cwVar);
                    if (iIndexOfValue >= 0) {
                        this.xt.removeAt(iIndexOfValue);
                    }
                } else {
                    this.xt.remove(cwVar.up());
                }
            } finally {
            }
        }
    }

    public cw xt(int i) {
        synchronized (r.class) {
            xt();
            cw cwVar = this.xt.get(i);
            if (cwVar == null) {
                return null;
            }
            cwVar.xt();
            cw(cwVar);
            this.xt.remove(i);
            return cwVar;
        }
    }

    public boolean j(int i) {
        synchronized (r.class) {
            boolean z = false;
            if (this.xt != null && this.xt.size() > 0) {
                cw cwVar = this.xt.get(i);
                if (cwVar != null && cwVar.r()) {
                    z = true;
                }
                return z;
            }
            return false;
        }
    }

    public List<Integer> j() {
        ArrayList arrayList;
        synchronized (r.class) {
            xt();
            arrayList = new ArrayList();
            for (int i = 0; i < this.xt.size(); i++) {
                cw cwVar = this.xt.get(this.xt.keyAt(i));
                if (cwVar != null) {
                    arrayList.add(Integer.valueOf(cwVar.up()));
                }
            }
        }
        return arrayList;
    }

    public void j(int i, long j2) {
        this.xt.get(i);
    }
}
