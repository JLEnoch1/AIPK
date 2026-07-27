package com.ss.android.socialbase.downloader.g.j;

import com.ss.android.socialbase.downloader.ae.up;
import com.ss.android.socialbase.downloader.g.ae;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import xyz.adscope.common.network.Headers;

/* JADX INFO: loaded from: classes5.dex */
public class cw implements ae {
    private static final ArrayList<String> up;
    private int ae;
    protected List<up> cw;
    private boolean g;
    protected final String j;
    private boolean oq;
    private ae qv;
    private long tl;
    protected final long xt;
    private Map<String, String> m = null;
    protected final Object r = new Object();

    static {
        ArrayList<String> arrayList = new ArrayList<>(6);
        up = arrayList;
        arrayList.add("Content-Length");
        arrayList.add(Headers.KEY_CONTENT_RANGE);
        arrayList.add("Transfer-Encoding");
        arrayList.add("Accept-Ranges");
        arrayList.add("Etag");
        arrayList.add(Headers.KEY_CONTENT_DISPOSITION);
    }

    public cw(String str, List<up> list, long j) {
        this.j = str;
        this.cw = list;
        this.xt = j;
    }

    public boolean ae() {
        return this.oq;
    }

    @Override // com.ss.android.socialbase.downloader.g.ae
    public void cw() {
        ae aeVar = this.qv;
        if (aeVar != null) {
            aeVar.cw();
        }
    }

    public Map<String, String> g() {
        return this.m;
    }

    public void j() throws Exception {
        if (this.m != null) {
            return;
        }
        try {
            this.oq = true;
            this.qv = com.ss.android.socialbase.downloader.downloader.cw.j(this.j, this.cw);
            synchronized (this.r) {
                if (this.qv != null) {
                    HashMap map = new HashMap();
                    this.m = map;
                    j(this.qv, map);
                    this.ae = this.qv.xt();
                    this.tl = System.currentTimeMillis();
                    this.g = j(this.ae);
                }
                this.oq = false;
                this.r.notifyAll();
            }
        } catch (Throwable th) {
            synchronized (this.r) {
                if (this.qv != null) {
                    HashMap map2 = new HashMap();
                    this.m = map2;
                    j(this.qv, map2);
                    this.ae = this.qv.xt();
                    this.tl = System.currentTimeMillis();
                    this.g = j(this.ae);
                }
                this.oq = false;
                this.r.notifyAll();
                throw th;
            }
        }
    }

    public boolean j(int i) {
        return i >= 200 && i < 300;
    }

    public boolean m() {
        return System.currentTimeMillis() - this.tl < xt.xt;
    }

    public void r() throws InterruptedException {
        synchronized (this.r) {
            if (this.oq && this.m == null) {
                this.r.wait();
            }
        }
    }

    public List<up> tl() {
        return this.cw;
    }

    public boolean up() {
        return this.g;
    }

    @Override // com.ss.android.socialbase.downloader.g.ae
    public int xt() throws IOException {
        return this.ae;
    }

    private void j(ae aeVar, Map<String, String> map) {
        if (aeVar == null || map == null) {
            return;
        }
        for (String str : up) {
            map.put(str, aeVar.j(str));
        }
    }

    @Override // com.ss.android.socialbase.downloader.g.ae
    public String j(String str) {
        Map<String, String> map = this.m;
        if (map != null) {
            return map.get(str);
        }
        ae aeVar = this.qv;
        if (aeVar != null) {
            return aeVar.j(str);
        }
        return null;
    }
}
