package com.bytedance.sdk.component.cw.j;

import com.bykv.vk.component.ttvideo.player.C;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
public class j extends kt {
    static j j;
    private static final long r;
    private static final long xt;
    private long ae;
    private j m;
    private boolean up;

    /* JADX INFO: renamed from: com.bytedance.sdk.component.cw.j.j$j, reason: collision with other inner class name */
    private static final class C0282j extends com.bytedance.sdk.component.oq.r.cw {
        C0282j() {
            super("Okio Watchdog");
            setDaemon(true);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x0015, code lost:
        
            r1.m_();
         */
        @Override // java.lang.Thread, java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void run() {
            /*
                r3 = this;
            L0:
                java.lang.Class<com.bytedance.sdk.component.cw.j.j> r0 = com.bytedance.sdk.component.cw.j.j.class
                monitor-enter(r0)     // Catch: java.lang.InterruptedException -> L0 java.lang.Throwable -> L1c
                com.bytedance.sdk.component.cw.j.j r1 = com.bytedance.sdk.component.cw.j.j.r()     // Catch: java.lang.Throwable -> L19
                if (r1 != 0) goto Lb
                monitor-exit(r0)     // Catch: java.lang.Throwable -> L19
                goto L0
            Lb:
                com.bytedance.sdk.component.cw.j.j r2 = com.bytedance.sdk.component.cw.j.j.j     // Catch: java.lang.Throwable -> L19
                if (r1 != r2) goto L14
                r1 = 0
                com.bytedance.sdk.component.cw.j.j.j = r1     // Catch: java.lang.Throwable -> L19
                monitor-exit(r0)     // Catch: java.lang.Throwable -> L19
                return
            L14:
                monitor-exit(r0)     // Catch: java.lang.Throwable -> L19
                r1.m_()     // Catch: java.lang.InterruptedException -> L0 java.lang.Throwable -> L1c
                goto L0
            L19:
                r1 = move-exception
                monitor-exit(r0)     // Catch: java.lang.Throwable -> L19
                throw r1     // Catch: java.lang.InterruptedException -> L0 java.lang.Throwable -> L1c
            L1c:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.component.cw.j.j.C0282j.run():void");
        }
    }

    static {
        long millis = TimeUnit.SECONDS.toMillis(60L);
        xt = millis;
        r = TimeUnit.MILLISECONDS.toNanos(millis);
    }

    static j r() throws InterruptedException {
        j jVar = j.m;
        if (jVar == null) {
            long jNanoTime = System.nanoTime();
            j.class.wait(xt);
            if (j.m != null || System.nanoTime() - jNanoTime < r) {
                return null;
            }
            return j;
        }
        long jXt = jVar.xt(System.nanoTime());
        if (jXt > 0) {
            long j2 = jXt / C.MICROS_PER_SECOND;
            j.class.wait(j2, (int) (jXt - (C.MICROS_PER_SECOND * j2)));
            return null;
        }
        j.m = jVar.m;
        jVar.m = null;
        return jVar;
    }

    public final void j() {
        if (this.up) {
            return;
        }
        long jN_ = n_();
        boolean zCw = cw();
        if (jN_ != 0 || zCw) {
            this.up = true;
            j(this, jN_, zCw);
        }
    }

    protected void m_() {
    }

    public final boolean xt() {
        if (!this.up) {
            return false;
        }
        this.up = false;
        return j(this);
    }

    private long xt(long j2) {
        return this.ae - j2;
    }

    protected IOException xt(IOException iOException) {
        InterruptedIOException interruptedIOException = new InterruptedIOException("timeout");
        if (iOException != null) {
            interruptedIOException.initCause(iOException);
        }
        return interruptedIOException;
    }

    private static synchronized void j(j jVar, long j2, boolean z) {
        if (j == null) {
            j = new j();
            C0282j c0282j = new C0282j();
            c0282j.setName("csj_watch_dog");
            try {
                c0282j.start();
            } catch (Throwable unused) {
            }
        }
        long jNanoTime = System.nanoTime();
        if (j2 != 0 && z) {
            jVar.ae = Math.min(j2, jVar.o_() - jNanoTime) + jNanoTime;
        } else if (j2 != 0) {
            jVar.ae = j2 + jNanoTime;
        } else if (z) {
            jVar.ae = jVar.o_();
        } else {
            throw new AssertionError();
        }
        long jXt = jVar.xt(jNanoTime);
        j jVar2 = j;
        while (true) {
            j jVar3 = jVar2.m;
            if (jVar3 == null || jXt < jVar3.xt(jNanoTime)) {
                break;
            } else {
                jVar2 = jVar2.m;
            }
        }
        jVar.m = jVar2.m;
        jVar2.m = jVar;
        if (jVar2 == j) {
            j.class.notify();
        }
    }

    private static synchronized boolean j(j jVar) {
        j jVar2 = j;
        while (jVar2 != null) {
            j jVar3 = jVar2.m;
            if (jVar3 == jVar) {
                jVar2.m = jVar.m;
                jVar.m = null;
                return false;
            }
            jVar2 = jVar3;
        }
        return true;
    }

    public final w j(final w wVar) {
        return new w() { // from class: com.bytedance.sdk.component.cw.j.j.1
            @Override // com.bytedance.sdk.component.cw.j.w
            public void a_(cw cwVar, long j2) throws IOException {
                try {
                    tj.j(cwVar.xt, 0L, j2);
                    while (true) {
                        long j3 = 0;
                        if (j2 <= 0) {
                            return;
                        }
                        az azVar = cwVar.j;
                        while (true) {
                            if (j3 >= 65536) {
                                break;
                            }
                            j3 += (long) (azVar.cw - azVar.xt);
                            if (j3 >= j2) {
                                j3 = j2;
                                break;
                            }
                            azVar = azVar.m;
                        }
                        j.this.j();
                        try {
                            try {
                                wVar.a_(cwVar, j3);
                                j2 -= j3;
                                j.this.j(true);
                            } catch (IOException e) {
                                throw j.this.j(e);
                            }
                        } catch (Throwable th) {
                            j.this.j(false);
                            throw th;
                        }
                    }
                } catch (Exception e2) {
                    throw new IOException(e2);
                }
            }

            @Override // com.bytedance.sdk.component.cw.j.w, java.io.Closeable, java.lang.AutoCloseable
            public void close() throws IOException {
                j.this.j();
                try {
                    try {
                        wVar.close();
                        j.this.j(true);
                    } catch (IOException e) {
                        throw j.this.j(e);
                    }
                } catch (Throwable th) {
                    j.this.j(false);
                    throw th;
                }
            }

            @Override // com.bytedance.sdk.component.cw.j.w, java.io.Flushable
            public void flush() throws IOException {
                j.this.j();
                try {
                    try {
                        wVar.flush();
                        j.this.j(true);
                    } catch (IOException e) {
                        throw j.this.j(e);
                    }
                } catch (Throwable th) {
                    j.this.j(false);
                    throw th;
                }
            }

            @Override // com.bytedance.sdk.component.cw.j.w
            public kt j() {
                return j.this;
            }

            public String toString() {
                return "AsyncTimeout.sink(" + wVar + ")";
            }
        };
    }

    public final mi j(final mi miVar) {
        return new mi() { // from class: com.bytedance.sdk.component.cw.j.j.2
            @Override // com.bytedance.sdk.component.cw.j.mi, java.io.Closeable, java.lang.AutoCloseable
            public void close() throws IOException {
                j.this.j();
                try {
                    try {
                        miVar.close();
                        j.this.j(true);
                    } catch (IOException e) {
                        throw j.this.j(e);
                    }
                } catch (Throwable th) {
                    j.this.j(false);
                    throw th;
                }
            }

            @Override // com.bytedance.sdk.component.cw.j.mi
            public long j(cw cwVar, long j2) throws IOException {
                j.this.j();
                try {
                    try {
                        long j3 = miVar.j(cwVar, j2);
                        j.this.j(true);
                        return j3;
                    } catch (IOException e) {
                        throw j.this.j(e);
                    }
                } catch (Throwable th) {
                    j.this.j(false);
                    throw th;
                }
            }

            public String toString() {
                return "AsyncTimeout.source(" + miVar + ")";
            }

            @Override // com.bytedance.sdk.component.cw.j.mi
            public kt j() {
                return j.this;
            }
        };
    }

    final void j(boolean z) throws IOException {
        if (xt() && z) {
            throw xt((IOException) null);
        }
    }

    final IOException j(IOException iOException) throws IOException {
        return !xt() ? iOException : xt(iOException);
    }
}
