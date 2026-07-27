package com.bytedance.embedapplog;

import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import com.bykv.vk.component.ttvideo.ILivePlayer;
import com.bytedance.embedapplog.collector.Collector;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

/* JADX INFO: loaded from: classes2.dex */
public class f implements Handler.Callback, Comparator<ya> {
    private static long jy;
    private static f xt;
    private wq ae;
    private mi cw;
    private ch g;
    public Application j;
    private sm m;
    private com.bytedance.embedapplog.util.j oq;
    private Handler qv;
    private rn r;
    private Handler tl;
    private final ArrayList<ya> up = new ArrayList<>(32);
    private x vl;

    private f() {
    }

    public static void j() {
        if (xt != null) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (Math.abs(jCurrentTimeMillis - jy) > ILivePlayer.RETRY_TIME_INTERVAL_DEFAULT) {
                jy = jCurrentTimeMillis;
                xt.j((String[]) null, true);
            }
        }
    }

    public static f m() {
        if (xt == null) {
            synchronized (f.class) {
                if (xt == null) {
                    xt = new f();
                }
            }
        }
        return xt;
    }

    private void oq() {
        if (this.r.tj()) {
            if (this.cw == null) {
                mi miVar = new mi(this);
                this.cw = miVar;
                this.tl.obtainMessage(6, miVar).sendToTarget();
                return;
            }
            return;
        }
        mi miVar2 = this.cw;
        if (miVar2 != null) {
            miVar2.up();
            this.cw = null;
        }
    }

    private void qv() {
        if (uc.xt) {
            uc.j("packAndSend once, " + this.g.j() + ", hadUI:" + this.g.xt(), null);
        }
        x xVar = this.vl;
        if (xVar != null) {
            xVar.tl();
        }
        if (this.tl != null) {
            this.vl.j(ri.j());
            this.tl.sendMessage(this.qv.obtainMessage(6, this.vl));
        }
    }

    public ch ae() {
        return this.g;
    }

    public sm cw() {
        return this.m;
    }

    public void g() {
        Handler handler = this.qv;
        if (handler == null || handler.hasMessages(89)) {
            return;
        }
        this.qv.sendEmptyMessage(89);
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        try {
            int i = message.what;
            if (i == 1) {
                uc.j = this.r.f();
                if (!this.ae.m()) {
                    this.qv.removeMessages(1);
                    this.qv.sendEmptyMessageDelayed(1, 1000L);
                } else if (this.r.i()) {
                    Looper looperXt = ri.xt(this.r);
                    if (looperXt == null) {
                        HandlerThread handlerThread = new HandlerThread("bd_tracker_n");
                        handlerThread.start();
                        looperXt = handlerThread.getLooper();
                    }
                    Handler handler = new Handler(looperXt, this);
                    this.tl = handler;
                    handler.sendEmptyMessage(2);
                    if (this.up.size() > 0) {
                        this.qv.removeMessages(4);
                        this.qv.sendEmptyMessageDelayed(4, 1000L);
                    }
                    uc.r("net|worker start", null);
                }
                a.j();
            } else if (i == 2) {
                ArrayList<kt> arrayList = new ArrayList(4);
                arrayList.add(new v(this));
                arrayList.add(new tj(this));
                x xVar = new x(this);
                this.vl = xVar;
                arrayList.add(xVar);
                for (kt ktVar : arrayList) {
                    if (ktVar instanceof x) {
                        this.vl.j(ri.j());
                    }
                    long jAe = ktVar.ae();
                    if (jAe < 864000000) {
                        this.tl.sendMessageDelayed(this.qv.obtainMessage(6, ktVar), jAe);
                    }
                }
                this.vl.j(true);
                oq();
            } else if (i == 4) {
                j((String[]) null, false);
            } else if (i == 5) {
                j((String[]) message.obj, false);
            } else if (i == 6) {
                kt ktVar2 = (kt) message.obj;
                if (!ktVar2.m()) {
                    long jAe2 = ktVar2.ae();
                    if (jAe2 < 864000000) {
                        this.tl.sendMessageDelayed(this.qv.obtainMessage(6, ktVar2), jAe2);
                    }
                    oq();
                }
                this.vl.j(true);
            } else if (i == 7) {
                synchronized (this.up) {
                    this.up.add(ch.up());
                }
                j((String[]) null, false);
            } else if (i != 89) {
                uc.xt((Throwable) null);
            } else {
                wq wqVar = this.ae;
                if (wqVar != null) {
                    wqVar.up();
                }
            }
        } catch (Throwable th) {
            uc.j("engine:" + th.getMessage());
        }
        return true;
    }

    public rn r() {
        return this.r;
    }

    public com.bytedance.embedapplog.util.j tl() {
        if (this.oq == null) {
            com.bytedance.embedapplog.util.j jVarQv = this.r.hh().qv();
            this.oq = jVarQv;
            if (jVarQv == null) {
                this.oq = com.bytedance.embedapplog.util.xt.j(0);
            }
        }
        return this.oq;
    }

    public wq up() {
        return this.ae;
    }

    public Context xt() {
        return this.j;
    }

    public void j(Application application, rn rnVar, wq wqVar, w wVar) {
        this.j = application;
        this.m = new sm(this);
        this.r = rnVar;
        this.ae = wqVar;
        this.g = new ch(this.ae, this.r);
        this.j.registerActivityLifecycleCallbacks(wVar);
        Looper looperJ = ri.j(rnVar);
        if (looperJ == null) {
            HandlerThread handlerThread = new HandlerThread("bd_tracker_w");
            handlerThread.start();
            looperJ = handlerThread.getLooper();
        }
        Handler handler = new Handler(looperJ, this);
        this.qv = handler;
        handler.sendEmptyMessage(1);
        im.j(rnVar.tl() != 0);
    }

    private void j(String[] strArr, boolean z) {
        ArrayList<ya> arrayList;
        synchronized (this.up) {
            arrayList = (ArrayList) this.up.clone();
            this.up.clear();
        }
        int i = 0;
        if (strArr != null) {
            arrayList.ensureCapacity(arrayList.size() + strArr.length);
            for (String str : strArr) {
                arrayList.add(ya.j(str));
            }
        }
        boolean zJ = this.r.j(arrayList);
        if (arrayList.size() > 0) {
            if (this.r.i()) {
                if (!zJ && arrayList.size() <= 100) {
                    synchronized (this.up) {
                        this.up.addAll(arrayList);
                    }
                    return;
                }
                Collections.sort(arrayList, this);
                ArrayList<ya> arrayList2 = new ArrayList<>(arrayList.size());
                boolean zJ2 = false;
                boolean zJ3 = false;
                for (ya yaVar : arrayList) {
                    zJ2 |= this.g.j(yaVar, arrayList2);
                    if (yaVar instanceof kc) {
                        zJ3 = ch.j(yaVar);
                        i = 1;
                    }
                }
                this.m.j(arrayList2);
                if (i != 0) {
                    if (zJ3) {
                        this.qv.removeMessages(7);
                    } else if (!ri.xt() && ri.j()) {
                        this.qv.sendEmptyMessageDelayed(7, this.r.v());
                    }
                }
                if (zJ2 || z) {
                    qv();
                    return;
                }
                return;
            }
            Intent intent = new Intent(this.j, (Class<?>) Collector.class);
            int size = arrayList.size();
            String[] strArr2 = new String[size];
            int length = 0;
            while (i < size) {
                String string = arrayList.get(i).up().toString();
                strArr2[i] = string;
                length += string.length();
                i++;
            }
            if (length >= 307200) {
                uc.xt((Throwable) null);
            }
            intent.putExtra("EMBED_K_DATA", strArr2);
            try {
                this.j.sendBroadcast(intent);
            } catch (Exception e) {
                uc.xt(e);
            }
        }
    }

    public static void j(ya yaVar) {
        int size;
        Handler handler;
        f fVar = xt;
        if (fVar == null) {
            uc.xt("Init comes First!", null);
            a.j(yaVar);
            return;
        }
        if (yaVar.xt == 0) {
            uc.xt((Throwable) null);
        }
        synchronized (fVar.up) {
            size = fVar.up.size();
            fVar.up.add(yaVar);
        }
        if (size % 10 != 0 || (handler = fVar.qv) == null) {
            return;
        }
        handler.removeMessages(4);
        fVar.qv.sendEmptyMessageDelayed(4, size == 0 ? 500L : 250L);
    }

    public static void j(String[] strArr) {
        f fVar = xt;
        if (fVar == null) {
            uc.xt(new RuntimeException("Init comes First!"));
            return;
        }
        Handler handler = fVar.qv;
        if (handler != null) {
            handler.removeMessages(4);
            fVar.qv.obtainMessage(5, strArr).sendToTarget();
        }
    }

    @Override // java.util.Comparator
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public int compare(ya yaVar, ya yaVar2) {
        long j = yaVar.xt - yaVar2.xt;
        if (j < 0) {
            return -1;
        }
        return j > 0 ? 1 : 0;
    }
}
