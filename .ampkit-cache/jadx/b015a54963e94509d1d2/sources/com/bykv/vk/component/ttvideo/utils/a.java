package com.bykv.vk.component.ttvideo.utils;

import android.os.SystemClock;

/* JADX INFO: loaded from: classes2.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f8051a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f8052b = 2;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f8053c = 2;
    private int d = 0;
    private long e = 0;

    public void a() {
        this.d = 0;
        if (this.f8053c == this.f8051a) {
            this.e = SystemClock.elapsedRealtime();
        }
    }

    public int b() {
        if (this.f8053c == this.f8051a) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            int i = (int) (jElapsedRealtime - this.e);
            if (i >= 0) {
                this.d += i;
            }
            this.e = jElapsedRealtime;
        }
        return this.d;
    }

    public void c() {
        this.f8053c = this.f8052b;
        this.d = 0;
        this.e = 0L;
    }

    public void d() {
        if (this.f8053c == this.f8052b) {
            this.f8053c = this.f8051a;
            this.e = SystemClock.elapsedRealtime();
        }
    }

    public void e() {
        if (this.f8053c == this.f8051a) {
            this.f8053c = this.f8052b;
            int iElapsedRealtime = (int) (SystemClock.elapsedRealtime() - this.e);
            if (iElapsedRealtime >= 0) {
                this.d += iElapsedRealtime;
            }
        }
    }
}
