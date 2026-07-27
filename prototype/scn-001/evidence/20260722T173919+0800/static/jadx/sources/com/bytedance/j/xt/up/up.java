package com.bytedance.j.xt.up;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.util.Printer;
import android.util.SparseArray;
import com.bytedance.j.xt.tl.oq;
import java.lang.reflect.Field;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class up implements Handler.Callback {
    private static Printer j;
    private static final Printer oq = new Printer() { // from class: com.bytedance.j.xt.up.up.1
        @Override // android.util.Printer
        public void println(String str) {
            if (str == null) {
                return;
            }
            if (str.startsWith(">>>>> Dispatching")) {
                up.j().j(str);
            } else if (str.startsWith("<<<<< Finished")) {
                up.j().xt(str);
            }
            if (up.j == null || up.j == up.oq) {
                return;
            }
            up.j.println(str);
        }
    };
    private static up xt;
    private long m;
    private long up;
    private boolean vl;
    private int r = 0;
    private final SparseArray<List<Runnable>> ae = new SparseArray<>();
    private final List<Printer> tl = new LinkedList();
    private final List<Printer> g = new LinkedList();
    private boolean qv = false;
    private Handler cw = new Handler(ae.j().getLooper(), this);

    private up() {
        xt();
    }

    public static up j() {
        if (xt == null) {
            synchronized (up.class) {
                if (xt == null) {
                    xt = new up();
                }
            }
        }
        return xt;
    }

    private Printer up() {
        try {
            Field declaredField = Class.forName("android.os.Looper").getDeclaredField("mLogging");
            declaredField.setAccessible(true);
            return (Printer) declaredField.get(Looper.getMainLooper());
        } catch (Exception e) {
            oq.xt(e);
            return null;
        }
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        if (this.cw.hasMessages(0)) {
            return true;
        }
        int i = message.what;
        if (i == 0) {
            this.r = 0;
            if (this.ae.size() != 0 && this.ae.keyAt(0) == 0) {
                j(this.ae.valueAt(0));
                this.r++;
            }
        } else {
            if (i == 1) {
                this.cw.removeMessages(2);
                if (this.ae.size() != 0) {
                    SparseArray<List<Runnable>> sparseArray = this.ae;
                    if (sparseArray.keyAt(sparseArray.size() - 1) == 0) {
                        j(this.ae.get(Integer.MAX_VALUE));
                    }
                }
                return true;
            }
            if (i == 2) {
                j(this.ae.valueAt(this.r));
                this.r++;
            }
        }
        if (this.r >= this.ae.size()) {
            return true;
        }
        long jKeyAt = this.ae.keyAt(this.r);
        if (jKeyAt != 2147483647L) {
            this.cw.sendEmptyMessageAtTime(2, this.up + jKeyAt);
        }
        return true;
    }

    public void xt() {
        if (this.qv) {
            return;
        }
        this.qv = true;
        Printer printerUp = up();
        j = printerUp;
        Printer printer = oq;
        if (printerUp == printer) {
            j = null;
        }
        Looper.getMainLooper().setMessageLogging(printer);
    }

    public void j(long j2, Runnable runnable) {
        j(j2, runnable, 1, 0L);
    }

    void xt(String str) {
        this.m = SystemClock.uptimeMillis();
        try {
            this.cw.removeMessages(2);
            j(this.g, str);
            this.cw.sendEmptyMessage(1);
        } catch (Exception e) {
            oq.xt(e);
        }
    }

    public void j(long j2, Runnable runnable, int i, long j3) {
        if (j2 < 0) {
            return;
        }
        for (int i2 = 0; i2 < i; i2++) {
            int i3 = (int) j2;
            List<Runnable> linkedList = this.ae.get(i3);
            if (linkedList == null) {
                synchronized (this.ae) {
                    linkedList = this.ae.get(i3);
                    if (linkedList == null) {
                        linkedList = new LinkedList<>();
                        this.ae.put(i3, linkedList);
                    }
                }
            }
            linkedList.add(runnable);
            j2 += j3;
        }
    }

    void j(String str) {
        if (!this.vl) {
            m.j(32L);
            this.vl = true;
        }
        this.up = SystemClock.uptimeMillis();
        try {
            j(this.tl, str);
            this.cw.sendEmptyMessage(0);
        } catch (Exception e) {
            oq.j(e);
        }
    }

    private static void j(List<? extends Runnable> list) {
        if (list == null || list.isEmpty()) {
            return;
        }
        try {
            Iterator<? extends Runnable> it = list.iterator();
            while (it.hasNext()) {
                it.next().run();
            }
        } catch (Exception e) {
            oq.j(e);
        }
    }

    private synchronized void j(List<? extends Printer> list, String str) {
        if (list != null) {
            if (!list.isEmpty()) {
                try {
                    Iterator<? extends Printer> it = list.iterator();
                    while (it.hasNext()) {
                        it.next().println(str);
                    }
                } catch (Exception e) {
                    oq.j(e);
                }
            }
        }
    }
}
