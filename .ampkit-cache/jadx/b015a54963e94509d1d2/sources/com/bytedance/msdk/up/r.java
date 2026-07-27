package com.bytedance.msdk.up;

import android.text.TextUtils;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes2.dex */
public class r {
    public String ae;
    public String av;
    public String az;
    public String cw;
    public long g;
    public int i;
    public String j;
    public String jy;
    public String m;
    public String oq;
    public String qv;
    public String r;
    public String tj;
    public String tl;
    public String up;
    public String vl;
    public long w;
    public int ws;
    public String xt;
    public int mi = -1;
    public int kt = -1;
    public Map<String, Object> f = new ConcurrentHashMap();
    private long v = -1;

    protected r() {
    }

    public r ae(String str) {
        this.up = str;
        return this;
    }

    public r cw(String str) {
        this.oq = str;
        return this;
    }

    public r g(String str) {
        this.ae = str;
        return this;
    }

    public r j(int i) {
        this.jy = String.valueOf(i);
        return this;
    }

    public r m(String str) {
        this.r = str;
        return this;
    }

    public r oq(String str) {
        this.qv = str;
        return this;
    }

    public r qv(String str) {
        this.tj = str;
        return this;
    }

    public r r(String str) {
        this.xt = str;
        return this;
    }

    public r setResult(int i) {
        this.mi = i;
        return this;
    }

    public r tl(String str) {
        this.m = str;
        return this;
    }

    public r up(String str) {
        this.cw = str;
        return this;
    }

    public r xt(String str) {
        this.tl = str;
        return this;
    }

    public r cw(int i) {
        this.az = String.valueOf(i);
        return this;
    }

    public r j(long j) {
        this.w = j;
        return this;
    }

    public r m(int i) {
        this.kt = i;
        return this;
    }

    public r r(int i) {
        this.av = String.valueOf(i);
        return this;
    }

    public r up(int i) {
        this.i = i;
        return this;
    }

    public r xt(long j) {
        this.g = j;
        return this;
    }

    public r cw(long j) {
        this.v = j;
        return this;
    }

    public r j(String str) {
        this.j = str;
        return this;
    }

    public r xt(int i) {
        this.ws = i;
        return this;
    }

    public static r cw() {
        r rVar = new r();
        rVar.cw(System.currentTimeMillis());
        return rVar;
    }

    public static r xt() {
        return new r();
    }

    public r j(String str, Object obj) {
        if (!TextUtils.isEmpty(str) && obj != null) {
            this.f.put(str, obj);
        }
        return this;
    }

    public r j(Map<String, Object> map) {
        if (map != null && map.size() > 0) {
            this.f.putAll(map);
        }
        return this;
    }

    public long j() {
        return this.v;
    }
}
