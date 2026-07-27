package com.ss.android.socialbase.downloader.notification;

import android.app.Notification;
import com.ss.android.socialbase.downloader.ae.cw;

/* JADX INFO: loaded from: classes5.dex */
public abstract class j {
    private long ae;
    private long cw;
    private boolean g;
    protected Notification j;
    private int m = 0;
    private long r;
    private int tl;
    private String up;
    private int xt;

    public j(int i, String str) {
        this.xt = i;
        this.up = str;
    }

    public synchronized void ae() {
        this.tl++;
    }

    public long cw() {
        return this.r;
    }

    public void j(cw cwVar) {
        if (cwVar == null) {
            return;
        }
        this.xt = cwVar.ae();
        this.up = cwVar.g();
    }

    public abstract void j(com.ss.android.socialbase.downloader.up.j jVar, boolean z);

    public long m() {
        if (this.ae == 0) {
            this.ae = System.currentTimeMillis();
        }
        return this.ae;
    }

    public String r() {
        return this.up;
    }

    public boolean tl() {
        return this.g;
    }

    public int up() {
        return this.m;
    }

    public long xt() {
        return this.cw;
    }

    public void xt(long j) {
        this.r = j;
    }

    public int j() {
        return this.xt;
    }

    public void j(long j) {
        this.cw = j;
    }

    public void j(int i, com.ss.android.socialbase.downloader.up.j jVar, boolean z) {
        j(i, jVar, z, false);
    }

    public void j(int i, com.ss.android.socialbase.downloader.up.j jVar, boolean z, boolean z2) {
        if (z2 || this.m != i) {
            this.m = i;
            j(jVar, z);
        }
    }

    public void j(long j, long j2) {
        this.cw = j;
        this.r = j2;
        this.m = 4;
        j((com.ss.android.socialbase.downloader.up.j) null, false);
    }

    public void j(Notification notification) {
        if (this.xt == 0 || notification == null) {
            return;
        }
        xt.j().j(this.xt, this.m, notification);
    }
}
