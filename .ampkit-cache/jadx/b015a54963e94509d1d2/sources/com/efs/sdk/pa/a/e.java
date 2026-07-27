package com.efs.sdk.pa.a;

import android.os.SystemClock;
import android.util.Printer;
import java.util.Iterator;
import java.util.Vector;

/* JADX INFO: loaded from: classes3.dex */
final class e implements Printer {
    private long f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f8925b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f8926c = null;
    private long d = -1;
    private long e = -1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    Vector<d> f8924a = new Vector<>();

    e() {
    }

    @Override // android.util.Printer
    public final void println(String str) {
        if (str.startsWith(">")) {
            this.d = SystemClock.elapsedRealtime();
            this.e = SystemClock.currentThreadTimeMillis();
            this.f8926c = str;
            this.f8925b = true;
            Iterator<d> it = this.f8924a.iterator();
            while (it.hasNext()) {
                it.next();
            }
            return;
        }
        if (this.f8925b && str.startsWith("<")) {
            this.f8925b = false;
            long jElapsedRealtime = SystemClock.elapsedRealtime() - this.d;
            if (jElapsedRealtime > this.f) {
                long jCurrentThreadTimeMillis = SystemClock.currentThreadTimeMillis() - this.e;
                Iterator<d> it2 = this.f8924a.iterator();
                while (it2.hasNext()) {
                    it2.next().a(this.f8926c, jElapsedRealtime, jCurrentThreadTimeMillis);
                }
            }
        }
    }
}
