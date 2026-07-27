package com.bytedance.sdk.component.oq;

import com.icinfo.hxcertcore.hxJSBridge.HXBridgeUtil;
import java.lang.Thread;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
public class r {
    public static final r j = new r();
    private xt cw;
    private j r;
    private final List<WeakReference<ThreadPoolExecutor>> xt = new ArrayList();

    public interface j {
    }

    public interface xt {
    }

    private r() {
        xt().schedule(new Runnable() { // from class: com.bytedance.sdk.component.oq.r.4
            @Override // java.lang.Runnable
            public void run() {
            }
        }, 1L, TimeUnit.MINUTES);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void cw() {
        List<ThreadPoolExecutor> listJ = j(null, false, false);
        if (listJ == null || listJ.size() == 0) {
            return;
        }
        if (this.cw != null) {
            up.j();
        }
        HashMap map = new HashMap();
        for (ThreadPoolExecutor threadPoolExecutor : listJ) {
            if (threadPoolExecutor != null) {
                ThreadFactory threadFactory = threadPoolExecutor.getThreadFactory();
                if (threadFactory instanceof oq) {
                    map.put(((oq) threadFactory).j + HXBridgeUtil.UNDERLINE_STR + threadPoolExecutor.hashCode(), Integer.valueOf(threadPoolExecutor.getPoolSize()));
                } else if (threadFactory instanceof com.bytedance.sdk.component.oq.j.r) {
                    map.put(((com.bytedance.sdk.component.oq.j.r) threadFactory).j() + HXBridgeUtil.UNDERLINE_STR + threadPoolExecutor.hashCode(), Integer.valueOf(threadPoolExecutor.getPoolSize()));
                } else {
                    map.put(threadFactory.getClass().getName() + HXBridgeUtil.UNDERLINE_STR + threadPoolExecutor.hashCode(), Integer.valueOf(threadPoolExecutor.getPoolSize()));
                }
                j(threadPoolExecutor);
            }
        }
        if (this.cw != null) {
            up.j();
        }
    }

    private ScheduledExecutorService xt() {
        return qv.xt.vl();
    }

    public synchronized void j(com.bytedance.sdk.component.oq.r.r rVar) {
        xt(rVar);
        this.xt.add(new WeakReference<>(rVar));
    }

    public synchronized void xt(com.bytedance.sdk.component.oq.r.r rVar) {
        Iterator<WeakReference<ThreadPoolExecutor>> it = this.xt.iterator();
        while (it.hasNext()) {
            if (it.next().get() == rVar) {
                it.remove();
            }
        }
    }

    public String j(BlockingQueue blockingQueue) {
        if (blockingQueue instanceof com.bytedance.sdk.component.oq.j.j) {
            return ((com.bytedance.sdk.component.oq.j.j) blockingQueue).j();
        }
        return blockingQueue.getClass().getName();
    }

    public ThreadPoolExecutor j(String str, String str2) {
        List<ThreadPoolExecutor> listJ = j(str2, false, true);
        j(listJ, str);
        ThreadPoolExecutor threadPoolExecutor = listJ.size() > 0 ? listJ.get(0) : null;
        j();
        return threadPoolExecutor;
    }

    private synchronized List<ThreadPoolExecutor> j(String str, boolean z, boolean z2) {
        ArrayList arrayList;
        ThreadPoolExecutor threadPoolExecutor;
        boolean z3;
        arrayList = new ArrayList();
        for (WeakReference<ThreadPoolExecutor> weakReference : this.xt) {
            if (weakReference != null && (threadPoolExecutor = weakReference.get()) != null) {
                BlockingQueue<Runnable> queue = threadPoolExecutor.getQueue();
                if (queue instanceof com.bytedance.sdk.component.oq.j.j) {
                    z3 = ((com.bytedance.sdk.component.oq.j.j) queue).xt() instanceof PriorityBlockingQueue;
                } else {
                    z3 = queue instanceof PriorityBlockingQueue;
                }
                if (!threadPoolExecutor.isShutdown() && !threadPoolExecutor.isTerminated() && !threadPoolExecutor.isTerminating() && threadPoolExecutor.getQueue().isEmpty() && (str == null || !z3)) {
                    if (threadPoolExecutor.getActiveCount() < threadPoolExecutor.getPoolSize()) {
                        arrayList.add(threadPoolExecutor);
                        if (z) {
                            break;
                        }
                    } else {
                        continue;
                    }
                }
            }
        }
        if (z2 && !z) {
            try {
                Collections.sort(arrayList, new Comparator<ThreadPoolExecutor>() { // from class: com.bytedance.sdk.component.oq.r.1
                    @Override // java.util.Comparator
                    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
                    public int compare(ThreadPoolExecutor threadPoolExecutor2, ThreadPoolExecutor threadPoolExecutor3) {
                        int poolSize = threadPoolExecutor2.getPoolSize() - threadPoolExecutor2.getActiveCount();
                        int poolSize2 = threadPoolExecutor3.getPoolSize() - threadPoolExecutor3.getActiveCount();
                        if (poolSize2 > poolSize) {
                            return 1;
                        }
                        return poolSize > poolSize2 ? -1 : 0;
                    }
                });
            } catch (Exception e) {
                com.bytedance.sdk.component.utils.vl.j(e);
            }
            arrayList.size();
            this.xt.size();
        } else {
            arrayList.size();
            this.xt.size();
        }
        return arrayList;
    }

    public void j() {
        if (qv.xt.j()) {
            xt().schedule(new Runnable() { // from class: com.bytedance.sdk.component.oq.r.2
                @Override // java.lang.Runnable
                public void run() {
                    r.this.cw();
                }
            }, 100L, TimeUnit.MILLISECONDS);
        }
    }

    private void j(final ThreadPoolExecutor threadPoolExecutor) {
        TimeUnit timeUnit = TimeUnit.NANOSECONDS;
        final long keepAliveTime = threadPoolExecutor.getKeepAliveTime(timeUnit);
        final boolean zAllowsCoreThreadTimeOut = threadPoolExecutor.allowsCoreThreadTimeOut();
        threadPoolExecutor.setKeepAliveTime(1L, timeUnit);
        if (zAllowsCoreThreadTimeOut) {
            threadPoolExecutor.allowCoreThreadTimeOut(false);
        }
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        xt().schedule(new Runnable() { // from class: com.bytedance.sdk.component.oq.r.3
            @Override // java.lang.Runnable
            public void run() {
                ThreadPoolExecutor threadPoolExecutor2 = threadPoolExecutor;
                long j2 = keepAliveTime;
                if (j2 == 0) {
                    j2 = 60;
                }
                threadPoolExecutor2.setKeepAliveTime(j2, TimeUnit.NANOSECONDS);
                threadPoolExecutor.allowCoreThreadTimeOut(zAllowsCoreThreadTimeOut);
            }
        }, 10L, TimeUnit.MILLISECONDS);
    }

    private void j(List<ThreadPoolExecutor> list, String str) {
        if (list == null || list.size() == 0 || this.r == null) {
            return;
        }
        HashMap map = new HashMap();
        for (ThreadPoolExecutor threadPoolExecutor : list) {
            if (threadPoolExecutor != null) {
                ThreadFactory threadFactory = threadPoolExecutor.getThreadFactory();
                if (threadFactory instanceof oq) {
                    map.put(((oq) threadFactory).j + HXBridgeUtil.UNDERLINE_STR + threadPoolExecutor.hashCode(), Integer.valueOf(threadPoolExecutor.getPoolSize()));
                } else if (threadFactory instanceof com.bytedance.sdk.component.oq.j.r) {
                    map.put(((com.bytedance.sdk.component.oq.j.r) threadFactory).j() + HXBridgeUtil.UNDERLINE_STR + threadPoolExecutor.hashCode(), Integer.valueOf(threadPoolExecutor.getPoolSize()));
                } else {
                    map.put(threadFactory.getClass().getName() + HXBridgeUtil.UNDERLINE_STR + threadPoolExecutor.hashCode(), Integer.valueOf(threadPoolExecutor.getPoolSize()));
                }
            }
        }
        HashMap map2 = new HashMap();
        ThreadGroup threadGroupXt = up.xt();
        int iActiveCount = threadGroupXt.activeCount();
        Thread[] threadArr = new Thread[iActiveCount + (iActiveCount / 2)];
        int iEnumerate = threadGroupXt.enumerate(threadArr);
        for (int i = 0; i < iEnumerate; i++) {
            Thread thread = threadArr[i];
            Thread.State state = thread.getState();
            if (state == Thread.State.BLOCKED || state == Thread.State.WAITING || state == Thread.State.TIMED_WAITING) {
                String strReplaceAll = thread.getName().replaceAll("[0-9]", "");
                Integer num = (Integer) map2.get(strReplaceAll);
                map2.put(strReplaceAll, Integer.valueOf(num != null ? 1 + num.intValue() : 1));
            }
        }
    }

    public void j(String str) {
        List<ThreadPoolExecutor> listJ = j(null, false, true);
        if (listJ == null || listJ.size() == 0) {
            return;
        }
        j(listJ, str);
        listJ.size();
        ThreadPoolExecutor threadPoolExecutor = listJ.get(0);
        if (threadPoolExecutor != null) {
            j(threadPoolExecutor);
        }
        j();
    }
}
