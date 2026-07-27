package com.google.android.exoplayer2.decoder;

import java.util.ArrayDeque;

/* JADX INFO: loaded from: classes.dex */
public abstract class l implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Thread f3734a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f3735b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ArrayDeque f3736c = new ArrayDeque();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final ArrayDeque f3737d = new ArrayDeque();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final j[] f3738e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final k[] f3739f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f3740g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f3741h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private j f3742i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private i f3743j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f3744k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f3745l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f3746m;

    class a extends Thread {
        a(String str) {
            super(str);
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            l.this.u();
        }
    }

    protected l(j[] jVarArr, k[] kVarArr) {
        this.f3738e = jVarArr;
        this.f3740g = jVarArr.length;
        for (int i6 = 0; i6 < this.f3740g; i6++) {
            this.f3738e[i6] = h();
        }
        this.f3739f = kVarArr;
        this.f3741h = kVarArr.length;
        for (int i7 = 0; i7 < this.f3741h; i7++) {
            this.f3739f[i7] = i();
        }
        a aVar = new a("ExoPlayer:SimpleDecoder");
        this.f3734a = aVar;
        aVar.start();
    }

    private boolean g() {
        return !this.f3736c.isEmpty() && this.f3741h > 0;
    }

    private boolean l() {
        i iVarJ;
        synchronized (this.f3735b) {
            while (!this.f3745l && !g()) {
                this.f3735b.wait();
            }
            if (this.f3745l) {
                return false;
            }
            j jVar = (j) this.f3736c.removeFirst();
            k[] kVarArr = this.f3739f;
            int i6 = this.f3741h - 1;
            this.f3741h = i6;
            k kVar = kVarArr[i6];
            boolean z5 = this.f3744k;
            this.f3744k = false;
            if (jVar.isEndOfStream()) {
                kVar.addFlag(4);
            } else {
                if (jVar.isDecodeOnly()) {
                    kVar.addFlag(Integer.MIN_VALUE);
                }
                try {
                    iVarJ = k(jVar, kVar, z5);
                } catch (OutOfMemoryError | RuntimeException e6) {
                    iVarJ = j(e6);
                }
                if (iVarJ != null) {
                    synchronized (this.f3735b) {
                        this.f3743j = iVarJ;
                    }
                    return false;
                }
            }
            synchronized (this.f3735b) {
                if (this.f3744k) {
                    kVar.release();
                    r(jVar);
                } else if (kVar.isDecodeOnly()) {
                    this.f3746m++;
                    kVar.release();
                    r(jVar);
                } else {
                    kVar.skippedOutputBufferCount = this.f3746m;
                    this.f3746m = 0;
                    this.f3737d.addLast(kVar);
                    r(jVar);
                }
            }
            return true;
        }
    }

    private void o() {
        if (g()) {
            this.f3735b.notify();
        }
    }

    private void p() throws i {
        i iVar = this.f3743j;
        if (iVar != null) {
            throw iVar;
        }
    }

    private void r(j jVar) {
        jVar.clear();
        j[] jVarArr = this.f3738e;
        int i6 = this.f3740g;
        this.f3740g = i6 + 1;
        jVarArr[i6] = jVar;
    }

    private void t(k kVar) {
        kVar.clear();
        k[] kVarArr = this.f3739f;
        int i6 = this.f3741h;
        this.f3741h = i6 + 1;
        kVarArr[i6] = kVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void u() {
        do {
            try {
            } catch (InterruptedException e6) {
                throw new IllegalStateException(e6);
            }
        } while (l());
    }

    @Override // com.google.android.exoplayer2.decoder.g
    public void a() {
        synchronized (this.f3735b) {
            this.f3745l = true;
            this.f3735b.notify();
        }
        try {
            this.f3734a.join();
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
        }
    }

    @Override // com.google.android.exoplayer2.decoder.g
    public final void flush() {
        synchronized (this.f3735b) {
            this.f3744k = true;
            this.f3746m = 0;
            j jVar = this.f3742i;
            if (jVar != null) {
                r(jVar);
                this.f3742i = null;
            }
            while (!this.f3736c.isEmpty()) {
                r((j) this.f3736c.removeFirst());
            }
            while (!this.f3737d.isEmpty()) {
                ((k) this.f3737d.removeFirst()).release();
            }
        }
    }

    protected abstract j h();

    protected abstract k i();

    protected abstract i j(Throwable th);

    protected abstract i k(j jVar, k kVar, boolean z5);

    @Override // com.google.android.exoplayer2.decoder.g
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public final j e() {
        j jVar;
        synchronized (this.f3735b) {
            p();
            com.google.android.exoplayer2.util.a.g(this.f3742i == null);
            int i6 = this.f3740g;
            if (i6 == 0) {
                jVar = null;
            } else {
                j[] jVarArr = this.f3738e;
                int i7 = i6 - 1;
                this.f3740g = i7;
                jVar = jVarArr[i7];
            }
            this.f3742i = jVar;
        }
        return jVar;
    }

    @Override // com.google.android.exoplayer2.decoder.g
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public final k d() {
        synchronized (this.f3735b) {
            p();
            if (this.f3737d.isEmpty()) {
                return null;
            }
            return (k) this.f3737d.removeFirst();
        }
    }

    @Override // com.google.android.exoplayer2.decoder.g
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public final void c(j jVar) {
        synchronized (this.f3735b) {
            p();
            com.google.android.exoplayer2.util.a.a(jVar == this.f3742i);
            this.f3736c.addLast(jVar);
            o();
            this.f3742i = null;
        }
    }

    protected void s(k kVar) {
        synchronized (this.f3735b) {
            t(kVar);
            o();
        }
    }

    protected final void v(int i6) {
        com.google.android.exoplayer2.util.a.g(this.f3740g == this.f3738e.length);
        for (j jVar : this.f3738e) {
            jVar.f(i6);
        }
    }
}
