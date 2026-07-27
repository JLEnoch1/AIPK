package com.bytedance.sdk.component.oq.xt;

import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import com.bytedance.sdk.component.utils.l;

/* JADX INFO: loaded from: classes2.dex */
public class j {
    private Handler cw;
    private final r<xt> j;
    private Handler xt;

    /* JADX INFO: renamed from: com.bytedance.sdk.component.oq.xt.j$j, reason: collision with other inner class name */
    private static class C0292j {
        private static final j j = new j();
    }

    public Handler cw() {
        if (this.cw == null) {
            synchronized (j.class) {
                if (this.cw == null) {
                    this.cw = j("csj_main_handler");
                }
            }
        }
        return this.cw;
    }

    public Handler xt() {
        if (this.xt == null) {
            synchronized (j.class) {
                if (this.xt == null) {
                    this.xt = j("csj_io_handler");
                }
            }
        }
        return this.xt;
    }

    private j() {
        this.j = r.j(2);
    }

    public static j j() {
        return C0292j.j;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j(final Handler handler, final Handler handler2) {
        if (Build.VERSION.SDK_INT >= 23) {
            if (handler.getLooper().getQueue().isIdle()) {
                handler.removeCallbacksAndMessages(null);
                handler.getLooper().quit();
            } else {
                handler2.postDelayed(new Runnable() { // from class: com.bytedance.sdk.component.oq.xt.j.1
                    @Override // java.lang.Runnable
                    public void run() {
                        j.this.j(handler, handler2);
                    }
                }, 1000L);
            }
        }
    }

    private xt xt(l.j jVar, String str) {
        HandlerThread handlerThread = new HandlerThread(str);
        handlerThread.start();
        return new xt(handlerThread, jVar);
    }

    public l j(l.j jVar, final String str) {
        xt xtVar = (xt) this.j.j();
        if (xtVar != null) {
            xtVar.j(jVar);
            xtVar.post(new Runnable() { // from class: com.bytedance.sdk.component.oq.xt.j.2
                @Override // java.lang.Runnable
                public void run() {
                    Thread.currentThread().setName(str);
                }
            });
            return xtVar;
        }
        return xt(jVar, str);
    }

    public l j(String str) {
        return j((l.j) null, str);
    }

    public boolean j(l lVar) {
        if (!(lVar instanceof xt)) {
            return false;
        }
        xt xtVar = (xt) lVar;
        if (this.j.j(xtVar)) {
            return true;
        }
        xtVar.xt();
        return true;
    }
}
