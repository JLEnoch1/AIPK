package com.ss.android.socialbase.downloader.impls;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.ThreadPoolExecutor;

/* JADX INFO: loaded from: classes5.dex */
public class up extends j {
    private static com.ss.android.socialbase.downloader.ws.r xt;

    public up() {
        xt = new com.ss.android.socialbase.downloader.ws.r();
    }

    public static void cw(List<Callable<Object>> list) throws InterruptedException {
        ExecutorService executorServiceAv = com.ss.android.socialbase.downloader.downloader.cw.av();
        if (executorServiceAv != null) {
            executorServiceAv.invokeAll(list);
        }
    }

    public static List<Future> r(List<Runnable> list) {
        ExecutorService executorServiceAv = com.ss.android.socialbase.downloader.downloader.cw.av();
        ArrayList arrayList = new ArrayList(list.size());
        Iterator<Runnable> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(executorServiceAv.submit(it.next()));
        }
        return arrayList;
    }

    public static Runnable up(List<Future> list) {
        BlockingQueue<Runnable> queue;
        Runnable runnable;
        if (list != null && !list.isEmpty()) {
            try {
                ExecutorService executorServiceAv = com.ss.android.socialbase.downloader.downloader.cw.av();
                if ((executorServiceAv instanceof ThreadPoolExecutor) && (queue = ((ThreadPoolExecutor) executorServiceAv).getQueue()) != null && !queue.isEmpty()) {
                    Iterator<Future> it = list.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            runnable = null;
                            break;
                        }
                        Future next = it.next();
                        if ((next instanceof Runnable) && queue.remove(next)) {
                            runnable = (Runnable) next;
                            break;
                        }
                    }
                    if (runnable != null) {
                        list.remove(runnable);
                        return runnable;
                    }
                }
            } catch (Throwable th) {
                com.ss.android.socialbase.downloader.m.j.r("DefaultDownloadEngine", "getUnstartedTask() error: " + th.toString());
            }
        }
        return null;
    }

    @Override // com.ss.android.socialbase.downloader.impls.j
    public boolean j(int i) {
        com.ss.android.socialbase.downloader.ae.cw cwVarR;
        com.ss.android.socialbase.downloader.ws.r rVar = xt;
        if (rVar == null || !rVar.j(i) || (cwVarR = r(i)) == null) {
            return false;
        }
        if (com.ss.android.socialbase.downloader.xt.m.xt(cwVarR.i())) {
            return true;
        }
        xt(i);
        return false;
    }

    @Override // com.ss.android.socialbase.downloader.impls.j
    public void xt(int i) {
        com.ss.android.socialbase.downloader.ws.r rVar = xt;
        if (rVar == null) {
            return;
        }
        rVar.cw(i);
    }

    @Override // com.ss.android.socialbase.downloader.impls.j
    protected com.ss.android.socialbase.downloader.ws.cw cw(int i) {
        com.ss.android.socialbase.downloader.ws.r rVar = xt;
        if (rVar == null) {
            return null;
        }
        return rVar.xt(i);
    }

    @Override // com.ss.android.socialbase.downloader.impls.j
    public void j(com.ss.android.socialbase.downloader.ws.cw cwVar) {
        com.ss.android.socialbase.downloader.ws.r rVar = xt;
        if (rVar == null) {
            return;
        }
        rVar.xt(cwVar);
    }

    @Override // com.ss.android.socialbase.downloader.impls.j
    public void j(int i, com.ss.android.socialbase.downloader.ae.r rVar) {
        if (rVar == null) {
            return;
        }
        com.ss.android.socialbase.downloader.m.j.xt("DownloadTask", "start doDownload for task : ".concat(String.valueOf(i)));
        xt.j(new com.ss.android.socialbase.downloader.ws.cw(rVar, this.j));
    }

    @Override // com.ss.android.socialbase.downloader.impls.j
    public List<Integer> j() {
        return xt.j();
    }

    @Override // com.ss.android.socialbase.downloader.impls.j
    public void j(int i, long j) {
        com.ss.android.socialbase.downloader.ws.r rVar = xt;
        if (rVar == null) {
            return;
        }
        rVar.j(i, j);
    }
}
