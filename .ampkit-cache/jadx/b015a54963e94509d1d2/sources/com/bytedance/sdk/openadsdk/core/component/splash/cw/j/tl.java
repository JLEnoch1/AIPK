package com.bytedance.sdk.openadsdk.core.component.splash.cw.j;

import com.bytedance.sdk.openadsdk.core.tj.n;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes3.dex */
public class tl extends j {
    private com.bytedance.sdk.openadsdk.i.cw.xt.xt av;
    private boolean az;
    private long g;
    private String i;
    private String jy;
    private com.bytedance.sdk.component.g.xt m;
    private long oq;
    private long qv;
    private com.bytedance.sdk.openadsdk.core.v.j.xt r;
    private Map<String, String> vl;
    private long w;
    private boolean ws;
    private boolean up = false;
    private boolean ae = false;
    private boolean tl = false;
    private AtomicBoolean mi = new AtomicBoolean(false);

    public tl(n nVar, boolean z) {
        this.xt = nVar;
        this.ws = z;
    }

    public long ae() {
        return this.g;
    }

    public boolean az() {
        return this.mi.get();
    }

    public void cw(long j) {
        this.oq = j;
    }

    public Map<String, String> g() {
        return this.vl;
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.splash.cw.j.j
    public int j() {
        return this.j;
    }

    public String jy() {
        return this.i;
    }

    public boolean m() {
        return this.ae;
    }

    public boolean oq() {
        return this.tl;
    }

    public boolean qv() {
        return this.ws;
    }

    public com.bytedance.sdk.openadsdk.core.v.j.xt r() {
        return this.r;
    }

    public long tl() {
        return this.qv;
    }

    public boolean up() {
        return this.up;
    }

    public com.bytedance.sdk.openadsdk.i.cw.xt.xt vl() {
        return this.av;
    }

    public long ws() {
        return this.w;
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.splash.cw.j.j
    public n xt() {
        return this.xt;
    }

    public void cw(boolean z) {
        this.tl = z;
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.splash.cw.j.j
    public void j(int i) {
        this.j = i;
    }

    public void r(long j) {
        this.qv = j;
    }

    public void up(long j) {
        this.w = j;
    }

    public void xt(boolean z) {
        this.ae = z;
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.splash.cw.j.j
    public void j(n nVar) {
        this.xt = nVar;
    }

    public void r(boolean z) {
        this.az = z;
    }

    public void up(boolean z) {
        this.mi.set(z);
    }

    public void xt(long j) {
        this.g = j;
    }

    public void j(boolean z) {
        this.up = z;
    }

    public void xt(String str) {
        this.i = str;
    }

    public void j(com.bytedance.sdk.component.g.xt xtVar) {
        this.m = xtVar;
    }

    public void j(Map<String, String> map) {
        this.vl = map;
    }

    public void j(String str) {
        this.jy = str;
    }

    public tl(com.bytedance.sdk.openadsdk.core.v.j.xt xtVar, n nVar, boolean z) {
        this.r = xtVar;
        this.xt = nVar;
        this.ws = z;
    }

    public void j(com.bytedance.sdk.openadsdk.i.cw.xt.xt xtVar) {
        this.av = xtVar;
    }
}
