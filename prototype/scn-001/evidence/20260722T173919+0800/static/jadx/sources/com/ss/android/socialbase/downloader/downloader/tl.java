package com.ss.android.socialbase.downloader.downloader;

import android.content.Context;
import com.ss.android.socialbase.downloader.r.la;
import com.ss.android.socialbase.downloader.r.wq;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes5.dex */
public class tl {
    private com.ss.android.socialbase.downloader.g.tl ae;
    private ExecutorService av;
    private ExecutorService az;
    private int ch;
    private jy cw;
    private ExecutorService f;
    private ws g;
    private ExecutorService i;
    private final Context j;
    private ExecutorService kt;
    private com.ss.android.socialbase.downloader.g.oq m;
    private ExecutorService mi;
    private g oq;
    private w qv;
    private oq r;
    private boolean s;
    private ExecutorService tj;
    private com.ss.android.socialbase.downloader.g.m tl;
    private wq up;
    private f v;
    private com.ss.android.socialbase.downloader.tl.xt vl;
    private ExecutorService w;
    private la ws;
    private int x;
    private vl xt;
    private List<com.ss.android.socialbase.downloader.r.ws> jy = new ArrayList();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f17857a = true;
    private int l = 1056964607;

    public tl(Context context) {
        this.j = context;
    }

    public com.ss.android.socialbase.downloader.g.m a() {
        return this.tl;
    }

    public ExecutorService ae() {
        return this.av;
    }

    public oq av() {
        return this.r;
    }

    public int az() {
        return this.x;
    }

    public la ch() {
        return this.ws;
    }

    public com.ss.android.socialbase.downloader.g.oq cw() {
        return this.m;
    }

    public f f() {
        return this.v;
    }

    public ExecutorService g() {
        return this.w;
    }

    public Context getContext() {
        return this.j;
    }

    public g i() {
        return this.oq;
    }

    public tl j(com.ss.android.socialbase.downloader.g.oq oqVar) {
        this.m = oqVar;
        return this;
    }

    public ExecutorService jy() {
        return this.f;
    }

    public w kt() {
        return this.qv;
    }

    public ae l() {
        return new ae(this);
    }

    public ExecutorService m() {
        return this.az;
    }

    public boolean mi() {
        return this.s;
    }

    public ExecutorService oq() {
        return this.mi;
    }

    public ExecutorService qv() {
        return this.kt;
    }

    public com.ss.android.socialbase.downloader.g.tl r() {
        return this.ae;
    }

    public com.ss.android.socialbase.downloader.tl.xt s() {
        return this.vl;
    }

    public int tj() {
        return this.l;
    }

    public ExecutorService tl() {
        return this.i;
    }

    public ws up() {
        return this.g;
    }

    public boolean v() {
        return this.f17857a;
    }

    public ExecutorService vl() {
        return this.tj;
    }

    public int w() {
        return this.ch;
    }

    public List<com.ss.android.socialbase.downloader.r.ws> ws() {
        return this.jy;
    }

    public wq x() {
        return this.up;
    }

    public jy xt() {
        return this.cw;
    }

    public tl j(com.ss.android.socialbase.downloader.r.ws wsVar) {
        synchronized (this.jy) {
            if (wsVar != null) {
                if (!this.jy.contains(wsVar)) {
                    this.jy.add(wsVar);
                    return this;
                }
            }
            return this;
        }
    }

    public tl j(wq wqVar) {
        this.up = wqVar;
        return this;
    }

    public tl j(la laVar) {
        this.ws = laVar;
        return this;
    }

    public vl j() {
        return this.xt;
    }
}
