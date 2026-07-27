package com.bytedance.adsdk.lottie;

import android.os.Handler;
import android.os.Looper;
import com.bytedance.component.sdk.annotation.RestrictTo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.FutureTask;

/* JADX INFO: loaded from: classes2.dex */
public class jy<T> {
    public static Executor j = com.bytedance.sdk.component.oq.cw.xt(new com.bytedance.sdk.component.oq.oq("ie/LottieTask"));
    private final Set<oq<Throwable>> cw;
    private final Handler r;
    private volatile vl<T> up;
    private final Set<oq<T>> xt;

    private class j extends FutureTask<vl<T>> {
        j(Callable<vl<T>> callable) {
            super(callable);
        }

        @Override // java.util.concurrent.FutureTask
        protected void done() {
            if (isCancelled()) {
                return;
            }
            try {
                jy.this.setResult(get());
            } catch (InterruptedException | ExecutionException e) {
                jy.this.setResult(new vl(e));
            }
        }
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public jy(Callable<vl<T>> callable) {
        this(callable, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setResult(vl<T> vlVar) {
        if (this.up != null) {
            throw new IllegalStateException("A task may only be set once.");
        }
        this.up = vlVar;
        j();
    }

    public synchronized jy<T> cw(oq<Throwable> oqVar) {
        vl<T> vlVar = this.up;
        if (vlVar != null && vlVar.xt() != null) {
            oqVar.j(vlVar.xt());
        }
        this.cw.add(oqVar);
        return this;
    }

    public synchronized jy<T> r(oq<Throwable> oqVar) {
        this.cw.remove(oqVar);
        return this;
    }

    public synchronized jy<T> xt(oq<T> oqVar) {
        this.xt.remove(oqVar);
        return this;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    jy(Callable<vl<T>> callable, boolean z) {
        this.xt = new LinkedHashSet(1);
        this.cw = new LinkedHashSet(1);
        this.r = new Handler(Looper.getMainLooper());
        this.up = null;
        if (!z) {
            j.execute(new j(callable));
            return;
        }
        try {
            setResult(callable.call());
        } catch (Throwable th) {
            setResult(new vl<>(th));
        }
    }

    public synchronized jy<T> j(oq<T> oqVar) {
        vl<T> vlVar = this.up;
        if (vlVar != null && vlVar.j() != null) {
            oqVar.j(vlVar.j());
        }
        this.xt.add(oqVar);
        return this;
    }

    private void j() {
        this.r.post(new Runnable() { // from class: com.bytedance.adsdk.lottie.jy.1
            @Override // java.lang.Runnable
            public void run() {
                vl vlVar = jy.this.up;
                if (vlVar == null) {
                    return;
                }
                if (vlVar.j() != null) {
                    jy.this.j(vlVar.j());
                } else {
                    jy.this.j(vlVar.xt());
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void j(T t) {
        Iterator it = new ArrayList(this.xt).iterator();
        while (it.hasNext()) {
            ((oq) it.next()).j(t);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void j(Throwable th) {
        ArrayList arrayList = new ArrayList(this.cw);
        if (arrayList.isEmpty()) {
            com.bytedance.adsdk.lottie.up.up.j("Lottie encountered an error but no failure listener was added:", th);
            return;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((oq) it.next()).j(th);
        }
    }
}
