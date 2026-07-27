package com.ss.android.socialbase.downloader.qv;

import com.baidu.mapapi.http.HttpClient;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public final class g {
    private int ae;
    private final long cw;
    volatile jy j;
    private long m;
    private final AtomicLong r;
    private JSONObject tl;
    private volatile long up;
    int xt;

    public g(long j, long j2) {
        AtomicLong atomicLong = new AtomicLong();
        this.r = atomicLong;
        this.xt = 0;
        this.cw = j;
        atomicLong.set(j);
        this.up = j;
        if (j2 >= j) {
            this.m = j2;
        } else {
            this.m = -1L;
        }
    }

    public int ae() {
        return this.ae;
    }

    public long cw() {
        return this.cw;
    }

    void g() {
        this.xt--;
    }

    public long j() {
        return this.r.get() - this.cw;
    }

    public long m() {
        return this.m;
    }

    int oq() {
        return this.xt;
    }

    public JSONObject qv() throws JSONException {
        JSONObject jSONObject = this.tl;
        if (jSONObject == null) {
            jSONObject = new JSONObject();
            this.tl = jSONObject;
        }
        jSONObject.put("st", cw());
        jSONObject.put("cu", r());
        jSONObject.put("en", m());
        return jSONObject;
    }

    public long r() {
        long j = this.r.get();
        long j2 = this.m;
        if (j2 > 0) {
            long j3 = j2 + 1;
            if (j > j3) {
                return j3;
            }
        }
        return j;
    }

    void tl() {
        this.xt++;
    }

    public String toString() {
        return "Segment{startOffset=" + this.cw + ",\t currentOffset=" + this.r + ",\t currentOffsetRead=" + up() + ",\t endOffset=" + this.m + '}';
    }

    public long up() {
        jy jyVar = this.j;
        if (jyVar != null) {
            long jR = jyVar.r();
            if (jR > this.up) {
                return jR;
            }
        }
        return this.up;
    }

    public long xt() {
        long j = this.m;
        if (j >= this.cw) {
            return (j - up()) + 1;
        }
        return -1L;
    }

    void cw(long j) {
        if (j >= this.cw) {
            this.m = j;
            return;
        }
        com.bytedance.sdk.component.utils.vl.xt("Segment", "setEndOffset: endOffset = " + j + ", segment = " + this);
        if (j == -1) {
            this.m = j;
        }
    }

    public void j(long j) {
        long j2 = this.cw;
        if (j < j2) {
            j = j2;
        }
        long j3 = this.m;
        if (j3 > 0) {
            long j4 = j3 + 1;
            if (j > j4) {
                j = j4;
            }
        }
        this.r.set(j);
    }

    public void r(long j) {
        if (j >= this.r.get()) {
            this.up = j;
        }
    }

    void xt(long j) {
        this.r.addAndGet(j);
    }

    void xt(int i) {
        this.xt = i;
    }

    void j(int i) {
        this.ae = i;
    }

    public static String j(List<g> list) {
        if (list == null || list.isEmpty()) {
            return null;
        }
        Collections.sort(list, new Comparator<g>() { // from class: com.ss.android.socialbase.downloader.qv.g.1
            @Override // java.util.Comparator
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public int compare(g gVar, g gVar2) {
                return (int) (gVar.cw() - gVar2.cw());
            }
        });
        StringBuilder sb = new StringBuilder();
        Iterator<g> it = list.iterator();
        while (it.hasNext()) {
            sb.append(it.next());
            sb.append(HttpClient.NEWLINE);
        }
        return sb.toString();
    }

    public g(g gVar) {
        AtomicLong atomicLong = new AtomicLong();
        this.r = atomicLong;
        this.xt = 0;
        this.cw = gVar.cw;
        this.m = gVar.m;
        atomicLong.set(gVar.r.get());
        this.up = atomicLong.get();
        this.ae = gVar.ae;
    }

    public g(JSONObject jSONObject) {
        this.r = new AtomicLong();
        this.xt = 0;
        this.cw = jSONObject.optLong("st");
        cw(jSONObject.optLong("en"));
        j(jSONObject.optLong("cu"));
        r(r());
    }
}
