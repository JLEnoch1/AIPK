package defpackage;

import androidx.annotation.CallSuper;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.decoder.DecoderException;
import com.google.android.exoplayer2.decoder.DecoderInputBuffer;
import defpackage.ba0;
import java.util.ArrayDeque;

/* JADX INFO: loaded from: classes3.dex */
public abstract class sl3<I extends DecoderInputBuffer, O extends ba0, E extends DecoderException> implements x90<I, O, E> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Thread f26255a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f26256b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ArrayDeque<I> f26257c = new ArrayDeque<>();
    private final ArrayDeque<O> d = new ArrayDeque<>();
    private final I[] e;
    private final O[] f;
    private int g;
    private int h;

    @Nullable
    private I i;

    @Nullable
    private E j;
    private boolean k;
    private boolean l;
    private int m;

    class a extends Thread {
        a(String str) {
            super(str);
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            sl3.this.t();
        }
    }

    protected sl3(I[] iArr, O[] oArr) {
        this.e = iArr;
        this.g = iArr.length;
        for (int i = 0; i < this.g; i++) {
            ((I[]) this.e)[i] = g();
        }
        this.f = oArr;
        this.h = oArr.length;
        for (int i2 = 0; i2 < this.h; i2++) {
            ((O[]) this.f)[i2] = h();
        }
        a aVar = new a("ExoPlayer:SimpleDecoder");
        this.f26255a = aVar;
        aVar.start();
    }

    private boolean f() {
        return !this.f26257c.isEmpty() && this.h > 0;
    }

    private boolean k() throws InterruptedException {
        E e;
        synchronized (this.f26256b) {
            while (!this.l && !f()) {
                this.f26256b.wait();
            }
            if (this.l) {
                return false;
            }
            I iRemoveFirst = this.f26257c.removeFirst();
            O[] oArr = this.f;
            int i = this.h - 1;
            this.h = i;
            O o = oArr[i];
            boolean z = this.k;
            this.k = false;
            if (iRemoveFirst.l()) {
                o.f(4);
            } else {
                if (iRemoveFirst.k()) {
                    o.f(Integer.MIN_VALUE);
                }
                if (iRemoveFirst.m()) {
                    o.f(134217728);
                }
                try {
                    e = (E) j(iRemoveFirst, o, z);
                } catch (OutOfMemoryError e2) {
                    e = (E) i(e2);
                } catch (RuntimeException e3) {
                    e = (E) i(e3);
                }
                if (e != null) {
                    synchronized (this.f26256b) {
                        this.j = e;
                    }
                    return false;
                }
            }
            synchronized (this.f26256b) {
                if (this.k) {
                    o.p();
                } else if (o.k()) {
                    this.m++;
                    o.p();
                } else {
                    o.f2050c = this.m;
                    this.m = 0;
                    this.d.addLast(o);
                }
                q(iRemoveFirst);
            }
            return true;
        }
    }

    private void n() {
        if (f()) {
            this.f26256b.notify();
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: E extends com.google.android.exoplayer2.decoder.DecoderException */
    private void o() throws E, DecoderException {
        E e = this.j;
        if (e != null) {
            throw e;
        }
    }

    private void q(I i) {
        i.g();
        I[] iArr = this.e;
        int i2 = this.g;
        this.g = i2 + 1;
        iArr[i2] = i;
    }

    private void s(O o) {
        o.g();
        O[] oArr = this.f;
        int i = this.h;
        this.h = i + 1;
        oArr[i] = o;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void t() {
        do {
            try {
            } catch (InterruptedException e) {
                throw new IllegalStateException(e);
            }
        } while (k());
    }

    @Override // defpackage.x90
    public final void flush() {
        synchronized (this.f26256b) {
            this.k = true;
            this.m = 0;
            I i = this.i;
            if (i != null) {
                q(i);
                this.i = null;
            }
            while (!this.f26257c.isEmpty()) {
                q(this.f26257c.removeFirst());
            }
            while (!this.d.isEmpty()) {
                this.d.removeFirst().p();
            }
        }
    }

    protected abstract I g();

    protected abstract O h();

    protected abstract E i(Throwable th);

    @Nullable
    protected abstract E j(I i, O o, boolean z);

    @Override // defpackage.x90
    @Nullable
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public final I d() throws DecoderException {
        I i;
        synchronized (this.f26256b) {
            o();
            mf.g(this.i == null);
            int i2 = this.g;
            if (i2 == 0) {
                i = null;
            } else {
                I[] iArr = this.e;
                int i3 = i2 - 1;
                this.g = i3;
                i = iArr[i3];
            }
            this.i = i;
        }
        return i;
    }

    @Override // defpackage.x90
    @Nullable
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public final O b() throws DecoderException {
        synchronized (this.f26256b) {
            o();
            if (this.d.isEmpty()) {
                return null;
            }
            return this.d.removeFirst();
        }
    }

    @Override // defpackage.x90
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public final void c(I i) throws DecoderException {
        synchronized (this.f26256b) {
            o();
            mf.a(i == this.i);
            this.f26257c.addLast(i);
            n();
            this.i = null;
        }
    }

    @CallSuper
    protected void r(O o) {
        synchronized (this.f26256b) {
            s(o);
            n();
        }
    }

    @Override // defpackage.x90
    @CallSuper
    public void release() {
        synchronized (this.f26256b) {
            this.l = true;
            this.f26256b.notify();
        }
        try {
            this.f26255a.join();
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
        }
    }

    protected final void u(int i) {
        mf.g(this.g == this.e.length);
        for (I i2 : this.e) {
            i2.q(i);
        }
    }
}
