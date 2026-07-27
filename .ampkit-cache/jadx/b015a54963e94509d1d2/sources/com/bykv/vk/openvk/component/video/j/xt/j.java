package com.bykv.vk.openvk.component.video.j.xt;

import anet.channel.request.Request;
import com.bykv.vk.openvk.component.video.j.xt.g;
import com.bykv.vk.openvk.component.video.j.xt.vl;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import xyz.adscope.common.network.Headers;

/* JADX INFO: loaded from: classes2.dex */
abstract class j implements qv {
    private static final AtomicLong jy = new AtomicLong();
    protected volatile String ae;
    protected volatile g g;
    protected volatile com.bykv.vk.openvk.component.video.j.xt.j.j j;
    protected volatile List<g.xt> m;
    protected volatile vl oq;
    protected volatile String tl;
    protected com.bykv.vk.openvk.component.video.j.xt.r.j up;
    protected final com.bykv.vk.openvk.component.video.j.xt.xt.cw xt;
    protected final AtomicInteger cw = new AtomicInteger();
    protected final AtomicLong r = new AtomicLong();
    protected volatile boolean qv = false;
    public final long vl = jy.incrementAndGet();
    private final AtomicInteger ws = new AtomicInteger(0);
    private int az = -1;

    public j(com.bykv.vk.openvk.component.video.j.xt.j.j jVar, com.bykv.vk.openvk.component.video.j.xt.xt.cw cwVar) {
        this.j = jVar;
        this.xt = cwVar;
    }

    protected boolean ae() {
        return m() == 1;
    }

    protected void cw() {
        this.ws.compareAndSet(0, 2);
    }

    protected int m() {
        return this.g != null ? this.g.cw.j : this.j instanceof com.bykv.vk.openvk.component.video.j.xt.j.xt ? 1 : 0;
    }

    public boolean r() {
        return this.ws.get() == 2;
    }

    protected void up() throws com.bykv.vk.openvk.component.video.j.xt.cw.j {
        if (xt()) {
            throw new com.bykv.vk.openvk.component.video.j.xt.cw.j();
        }
    }

    public boolean xt() {
        return this.ws.get() == 1;
    }

    public void j() {
        this.ws.compareAndSet(0, 1);
    }

    protected com.bykv.vk.openvk.component.video.j.xt.up.j j(vl.j jVar, int i, int i2, String str) throws IOException {
        com.bykv.vk.openvk.component.video.j.xt.up.xt xtVarXt = com.bykv.vk.openvk.component.video.j.xt.up.cw.j().xt();
        com.bykv.vk.openvk.component.video.j.xt.up.up upVar = new com.bykv.vk.openvk.component.video.j.xt.up.up();
        HashMap map = new HashMap();
        upVar.xt = jVar.j;
        upVar.j = 0;
        if (Request.Method.HEAD.equalsIgnoreCase(str)) {
            upVar.j = 4;
        }
        List<g.xt> list = this.m;
        if (list != null && !list.isEmpty()) {
            for (g.xt xtVar : list) {
                if (!Headers.KEY_RANGE.equalsIgnoreCase(xtVar.j) && !"Connection".equalsIgnoreCase(xtVar.j) && !"Proxy-Connection".equalsIgnoreCase(xtVar.j) && !"Host".equalsIgnoreCase(xtVar.j)) {
                    map.put(xtVar.j, xtVar.xt);
                }
            }
        }
        String strJ = com.bykv.vk.openvk.component.video.j.cw.j.j(i, i2);
        if (strJ != null) {
            map.put(Headers.KEY_RANGE, strJ);
        }
        if (up.m) {
            map.put("Cache-Control", "no-cache");
        }
        r rVarCw = r.cw();
        m mVarJ = m.j();
        boolean z = this.g == null;
        cw cwVarJ = z ? rVarCw.j() : mVarJ.xt();
        cw cwVarXt = z ? rVarCw.xt() : mVarJ.cw();
        if (cwVarJ != null || cwVarXt != null) {
            if (cwVarJ != null) {
                upVar.cw = cwVarJ.j(jVar.xt);
            }
            if (cwVarXt != null) {
                upVar.r = cwVarXt.j(jVar.xt);
            }
        }
        upVar.up = map;
        if (this.qv) {
            this.qv = false;
            return null;
        }
        return xtVarXt.j(upVar);
    }

    protected void j(int i, int i2) {
        if (i <= 0 || i2 < 0) {
            return;
        }
        int i3 = up.ae;
        int iM = m();
        if (i3 == 1 || (i3 == 2 && iM == 1)) {
            int i4 = (int) ((i2 / i) * 100.0f);
            if (i4 > 100) {
                i4 = 100;
            }
            synchronized (this) {
                if (i4 <= this.az) {
                    return;
                }
                this.az = i4;
                com.bykv.vk.openvk.component.video.j.cw.j.j(new Runnable() { // from class: com.bykv.vk.openvk.component.video.j.xt.j.1
                    @Override // java.lang.Runnable
                    public void run() {
                        j jVar = j.this;
                        if (jVar.up != null) {
                            vl vlVar = jVar.oq;
                            int unused = j.this.az;
                        }
                    }
                });
            }
        }
    }
}
