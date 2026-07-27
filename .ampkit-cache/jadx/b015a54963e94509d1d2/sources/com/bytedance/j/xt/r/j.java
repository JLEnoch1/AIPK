package com.bytedance.j.xt.r;

import android.os.SystemClock;
import com.bytedance.j.xt.m;
import com.bytedance.j.xt.tl;
import com.bytedance.j.xt.tl.oq;
import com.bytedance.j.xt.tl.ws;
import com.bytedance.j.xt.up.j.up;
import com.bytedance.sdk.component.utils.vl;
import java.lang.Thread;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class j implements Thread.UncaughtExceptionHandler {
    private static j j;
    private xt r;
    private Thread.UncaughtExceptionHandler xt;
    private HashSet<Thread.UncaughtExceptionHandler> cw = new HashSet<>();
    private long up = -1;

    private j() {
        xt();
    }

    private void cw(Thread thread, Throwable th) {
        try {
            Iterator<Thread.UncaughtExceptionHandler> it = this.cw.iterator();
            while (it.hasNext()) {
                try {
                    it.next().uncaughtException(thread, th);
                } catch (Throwable unused) {
                }
            }
            this.xt.uncaughtException(thread, th);
        } catch (Throwable unused2) {
        }
    }

    public static j j() {
        if (j == null) {
            j = new j();
        }
        return j;
    }

    private void xt() {
        Thread.UncaughtExceptionHandler defaultUncaughtExceptionHandler = Thread.getDefaultUncaughtExceptionHandler();
        if (defaultUncaughtExceptionHandler != this) {
            Thread.setDefaultUncaughtExceptionHandler(this);
            if (this.xt == null) {
                this.xt = defaultUncaughtExceptionHandler;
            } else {
                this.cw.add(defaultUncaughtExceptionHandler);
            }
        }
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public void uncaughtException(Thread thread, Throwable th) {
        xt xtVar;
        if (SystemClock.uptimeMillis() - this.up < 20000) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            this.up = SystemClock.uptimeMillis();
            boolean zJ = j(thread, th);
            if (zJ) {
                com.bytedance.j.xt.cw cwVar = com.bytedance.j.xt.cw.LAUNCH;
                xt(thread, th);
                if (zJ && (xtVar = this.r) != null && xtVar.j(th)) {
                    this.r.j(jCurrentTimeMillis, thread, th);
                    vl.j("crash_dispatcher", "end dispose ".concat(String.valueOf(th)));
                }
            }
        } catch (Throwable th2) {
            try {
                oq.j(th2);
            } finally {
                cw(thread, th);
            }
        }
    }

    public void j(xt xtVar) {
        this.r = xtVar;
    }

    private boolean j(Thread thread, Throwable th) {
        m mVarR = tl.xt().r();
        if (mVarR != null) {
            try {
                if (!mVarR.j(th, thread)) {
                    return false;
                }
            } catch (Throwable unused) {
            }
        }
        return true;
    }

    private void xt(Thread thread, Throwable th) {
        List<Object> listXt = tl.xt().xt();
        com.bytedance.j.xt.cw cwVar = com.bytedance.j.xt.cw.LAUNCH;
        Iterator<Object> it = listXt.iterator();
        while (it.hasNext()) {
            it.next();
            try {
                ws.j(th);
            } catch (Throwable th2) {
                oq.xt(th2);
            }
        }
    }

    public static void j(final String str) {
        if (str == null) {
            return;
        }
        com.bytedance.j.cw.j.xt.j.j().j(new com.bytedance.j.cw.j.xt.cw() { // from class: com.bytedance.j.xt.r.j.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    com.bytedance.j.xt.cw.j jVar = new com.bytedance.j.xt.cw.j();
                    jVar.j("data", str);
                    jVar.j("userdefine", (Object) 1);
                    com.bytedance.j.xt.cw.j jVarJ = up.j().j(com.bytedance.j.xt.cw.CUSTOM_JAVA, jVar);
                    if (jVarJ != null) {
                        com.bytedance.j.xt.ae.j.j().cw(jVarJ.j());
                    }
                } catch (Throwable unused) {
                }
            }
        });
    }
}
