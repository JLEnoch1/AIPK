package com.bumptech.glide.load.resource.gif;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.bumptech.glide.f;
import com.bumptech.glide.g;
import defpackage.b04;
import defpackage.ct1;
import defpackage.da1;
import defpackage.f04;
import defpackage.hl2;
import defpackage.o54;
import defpackage.pz2;
import defpackage.qi0;
import defpackage.v63;
import defpackage.w60;
import defpackage.zn;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final da1 f7897a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Handler f7898b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List<b> f7899c;
    final g d;
    private final zn e;
    private boolean f;
    private boolean g;
    private boolean h;
    private f<Bitmap> i;
    private C0176a j;
    private boolean k;
    private C0176a l;
    private Bitmap m;
    private b04<Bitmap> n;
    private C0176a o;
    private int p;
    private int q;
    private int r;

    /* JADX INFO: renamed from: com.bumptech.glide.load.resource.gif.a$a, reason: collision with other inner class name */
    @VisibleForTesting
    static class C0176a extends w60<Bitmap> {
        private final Handler d;
        final int e;
        private final long f;
        private Bitmap g;

        C0176a(Handler handler, int i, long j) {
            this.d = handler;
            this.e = i;
            this.f = j;
        }

        Bitmap a() {
            return this.g;
        }

        @Override // defpackage.is3
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void i(@NonNull Bitmap bitmap, @Nullable f04<? super Bitmap> f04Var) {
            this.g = bitmap;
            this.d.sendMessageAtTime(this.d.obtainMessage(1, this), this.f);
        }

        @Override // defpackage.is3
        public void k(@Nullable Drawable drawable) {
            this.g = null;
        }
    }

    public interface b {
        void a();
    }

    private class c implements Handler.Callback {
        c() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            int i = message.what;
            if (i == 1) {
                a.this.m((C0176a) message.obj);
                return true;
            }
            if (i != 2) {
                return false;
            }
            a.this.d.e((C0176a) message.obj);
            return false;
        }
    }

    a(com.bumptech.glide.a aVar, da1 da1Var, int i, int i2, b04<Bitmap> b04Var, Bitmap bitmap) {
        this(aVar.g(), com.bumptech.glide.a.t(aVar.getContext()), da1Var, null, i(com.bumptech.glide.a.t(aVar.getContext()), i, i2), b04Var, bitmap);
    }

    private static ct1 g() {
        return new hl2(Double.valueOf(Math.random()));
    }

    private static f<Bitmap> i(g gVar, int i, int i2) {
        return gVar.b().a(v63.r0(qi0.f25580b).p0(true).j0(true).Y(i, i2));
    }

    private void l() {
        if (!this.f || this.g) {
            return;
        }
        if (this.h) {
            pz2.a(this.o == null, "Pending target must be null when starting from the first frame");
            this.f7897a.f();
            this.h = false;
        }
        C0176a c0176a = this.o;
        if (c0176a != null) {
            this.o = null;
            m(c0176a);
            return;
        }
        this.g = true;
        long jUptimeMillis = SystemClock.uptimeMillis() + ((long) this.f7897a.e());
        this.f7897a.b();
        this.l = new C0176a(this.f7898b, this.f7897a.g(), jUptimeMillis);
        this.i.a(v63.s0(g())).F0(this.f7897a).z0(this.l);
    }

    private void n() {
        Bitmap bitmap = this.m;
        if (bitmap != null) {
            this.e.c(bitmap);
            this.m = null;
        }
    }

    private void p() {
        if (this.f) {
            return;
        }
        this.f = true;
        this.k = false;
        l();
    }

    private void q() {
        this.f = false;
    }

    void a() {
        this.f7899c.clear();
        n();
        q();
        C0176a c0176a = this.j;
        if (c0176a != null) {
            this.d.e(c0176a);
            this.j = null;
        }
        C0176a c0176a2 = this.l;
        if (c0176a2 != null) {
            this.d.e(c0176a2);
            this.l = null;
        }
        C0176a c0176a3 = this.o;
        if (c0176a3 != null) {
            this.d.e(c0176a3);
            this.o = null;
        }
        this.f7897a.clear();
        this.k = true;
    }

    ByteBuffer b() {
        return this.f7897a.getData().asReadOnlyBuffer();
    }

    Bitmap c() {
        C0176a c0176a = this.j;
        return c0176a != null ? c0176a.a() : this.m;
    }

    int d() {
        C0176a c0176a = this.j;
        if (c0176a != null) {
            return c0176a.e;
        }
        return -1;
    }

    Bitmap e() {
        return this.m;
    }

    int f() {
        return this.f7897a.c();
    }

    int h() {
        return this.r;
    }

    int j() {
        return this.f7897a.h() + this.p;
    }

    int k() {
        return this.q;
    }

    @VisibleForTesting
    void m(C0176a c0176a) {
        this.g = false;
        if (this.k) {
            this.f7898b.obtainMessage(2, c0176a).sendToTarget();
            return;
        }
        if (!this.f) {
            if (this.h) {
                this.f7898b.obtainMessage(2, c0176a).sendToTarget();
                return;
            } else {
                this.o = c0176a;
                return;
            }
        }
        if (c0176a.a() != null) {
            n();
            C0176a c0176a2 = this.j;
            this.j = c0176a;
            for (int size = this.f7899c.size() - 1; size >= 0; size--) {
                this.f7899c.get(size).a();
            }
            if (c0176a2 != null) {
                this.f7898b.obtainMessage(2, c0176a2).sendToTarget();
            }
        }
        l();
    }

    void o(b04<Bitmap> b04Var, Bitmap bitmap) {
        this.n = (b04) pz2.d(b04Var);
        this.m = (Bitmap) pz2.d(bitmap);
        this.i = this.i.a(new v63().l0(b04Var));
        this.p = o54.h(bitmap);
        this.q = bitmap.getWidth();
        this.r = bitmap.getHeight();
    }

    void r(b bVar) {
        if (this.k) {
            throw new IllegalStateException("Cannot subscribe to a cleared frame loader");
        }
        if (this.f7899c.contains(bVar)) {
            throw new IllegalStateException("Cannot subscribe twice in a row");
        }
        boolean zIsEmpty = this.f7899c.isEmpty();
        this.f7899c.add(bVar);
        if (zIsEmpty) {
            p();
        }
    }

    void s(b bVar) {
        this.f7899c.remove(bVar);
        if (this.f7899c.isEmpty()) {
            q();
        }
    }

    a(zn znVar, g gVar, da1 da1Var, Handler handler, f<Bitmap> fVar, b04<Bitmap> b04Var, Bitmap bitmap) {
        this.f7899c = new ArrayList();
        this.d = gVar;
        handler = handler == null ? new Handler(Looper.getMainLooper(), new c()) : handler;
        this.e = znVar;
        this.f7898b = handler;
        this.i = fVar;
        this.f7897a = da1Var;
        o(b04Var, bitmap);
    }
}
