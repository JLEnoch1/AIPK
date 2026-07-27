package com.bytedance.sdk.openadsdk.core.p;

import com.bytedance.sdk.openadsdk.TTAdConstant;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class j {
    public int ch;
    public List<String> i;
    public String j;
    public int x;
    public int xt = 1;
    public int cw = 1;
    public int r = 2;
    public int up = 1;
    public int m = 0;
    public int ae = 1;
    public int tl = 3;
    public int g = 0;
    public int oq = 0;
    public int qv = 0;
    public int vl = 1;
    public int jy = 0;
    public int ws = TTAdConstant.STYLE_SIZE_RADIO_3_2;
    public int az = 2000;
    public boolean av = false;
    public int w = 2;
    public int mi = 100;
    public int kt = 0;
    public boolean tj = false;
    public boolean f = false;
    public long v = 0;

    private j() {
    }

    public static j j() {
        return new j();
    }

    public j ae(int i) {
        this.g = i;
        return this;
    }

    public j av(int i) {
        this.w = i;
        return this;
    }

    public j az(int i) {
        this.vl = i;
        return this;
    }

    public int cw() {
        return this.x;
    }

    public j g(int i) {
        this.xt = i;
        return this;
    }

    public j i(int i) {
        this.mi = i;
        return this;
    }

    public j jy(int i) {
        this.m = i;
        return this;
    }

    public j m(int i) {
        this.qv = i;
        return this;
    }

    public j oq(int i) {
        this.cw = i;
        return this;
    }

    public j qv(int i) {
        this.r = i;
        return this;
    }

    public j r(int i) {
        this.jy = i;
        return this;
    }

    public j tl(int i) {
        this.oq = i;
        return this;
    }

    public j up(int i) {
        this.ws = i;
        return this;
    }

    public j vl(int i) {
        this.up = i;
        return this;
    }

    public j w(int i) {
        this.kt = i;
        return this;
    }

    public j ws(int i) {
        this.ae = i;
        return this;
    }

    public int xt() {
        return this.ch;
    }

    public j cw(int i) {
        this.az = i;
        return this;
    }

    public j j(int i) {
        this.ch = i;
        return this;
    }

    public j xt(int i) {
        this.x = i;
        return this;
    }

    public j cw(boolean z) {
        this.av = z;
        return this;
    }

    public j j(boolean z) {
        this.tj = z;
        return this;
    }

    public j xt(boolean z) {
        this.f = z;
        return this;
    }

    public j j(long j) {
        this.v = j;
        return this;
    }

    public j j(String str) {
        this.j = str;
        return this;
    }
}
