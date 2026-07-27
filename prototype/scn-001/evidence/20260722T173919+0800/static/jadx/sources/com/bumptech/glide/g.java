package com.bumptech.glide;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import androidx.annotation.CheckResult;
import androidx.annotation.GuardedBy;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.load.resource.gif.GifDrawable;
import defpackage.is3;
import defpackage.iu1;
import defpackage.ks3;
import defpackage.mu1;
import defpackage.n63;
import defpackage.o20;
import defpackage.o54;
import defpackage.p20;
import defpackage.qi0;
import defpackage.t63;
import defpackage.u63;
import defpackage.v63;
import defpackage.x63;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes2.dex */
public class g implements ComponentCallbacks2, mu1 {
    private static final v63 l = v63.q0(Bitmap.class).O();
    private static final v63 m = v63.q0(GifDrawable.class).O();
    private static final v63 n = v63.r0(qi0.f25581c).a0(Priority.LOW).j0(true);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final com.bumptech.glide.a f7741a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final Context f7742b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final iu1 f7743c;

    @GuardedBy("this")
    private final x63 d;

    @GuardedBy("this")
    private final u63 e;

    @GuardedBy("this")
    private final ks3 f;
    private final Runnable g;
    private final o20 h;
    private final CopyOnWriteArrayList<t63<Object>> i;

    @GuardedBy("this")
    private v63 j;
    private boolean k;

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            g gVar = g.this;
            gVar.f7743c.a(gVar);
        }
    }

    private class b implements o20.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @GuardedBy("RequestManager.this")
        private final x63 f7745a;

        b(@NonNull x63 x63Var) {
            this.f7745a = x63Var;
        }

        @Override // o20.a
        public void a(boolean z) {
            if (z) {
                synchronized (g.this) {
                    this.f7745a.e();
                }
            }
        }
    }

    public g(@NonNull com.bumptech.glide.a aVar, @NonNull iu1 iu1Var, @NonNull u63 u63Var, @NonNull Context context) {
        this(aVar, iu1Var, u63Var, new x63(), aVar.h(), context);
    }

    private void y(@NonNull is3<?> is3Var) {
        boolean zX = x(is3Var);
        n63 n63VarG = is3Var.g();
        if (zX || this.f7741a.p(is3Var) || n63VarG == null) {
            return;
        }
        is3Var.l(null);
        n63VarG.clear();
    }

    @NonNull
    @CheckResult
    public <ResourceType> f<ResourceType> a(@NonNull Class<ResourceType> cls) {
        return new f<>(this.f7741a, this, cls, this.f7742b);
    }

    @NonNull
    @CheckResult
    public f<Bitmap> b() {
        return a(Bitmap.class).a(l);
    }

    @NonNull
    @CheckResult
    public f<Drawable> c() {
        return a(Drawable.class);
    }

    @NonNull
    @CheckResult
    public f<GifDrawable> d() {
        return a(GifDrawable.class).a(m);
    }

    public void e(@Nullable is3<?> is3Var) {
        if (is3Var == null) {
            return;
        }
        y(is3Var);
    }

    List<t63<Object>> f() {
        return this.i;
    }

    synchronized v63 o() {
        return this.j;
    }

    @Override // android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
    }

    @Override // defpackage.mu1
    public synchronized void onDestroy() {
        this.f.onDestroy();
        Iterator<is3<?>> it = this.f.b().iterator();
        while (it.hasNext()) {
            e(it.next());
        }
        this.f.a();
        this.d.b();
        this.f7743c.b(this);
        this.f7743c.b(this.h);
        o54.v(this.g);
        this.f7741a.s(this);
    }

    @Override // android.content.ComponentCallbacks
    public void onLowMemory() {
    }

    @Override // defpackage.mu1
    public synchronized void onStart() {
        u();
        this.f.onStart();
    }

    @Override // defpackage.mu1
    public synchronized void onStop() {
        t();
        this.f.onStop();
    }

    @Override // android.content.ComponentCallbacks2
    public void onTrimMemory(int i) {
        if (i == 60 && this.k) {
            s();
        }
    }

    @NonNull
    <T> h<?, T> p(Class<T> cls) {
        return this.f7741a.i().e(cls);
    }

    @NonNull
    @CheckResult
    public f<Drawable> q(@Nullable String str) {
        return c().G0(str);
    }

    public synchronized void r() {
        this.d.c();
    }

    public synchronized void s() {
        r();
        Iterator<g> it = this.e.a().iterator();
        while (it.hasNext()) {
            it.next().r();
        }
    }

    public synchronized void t() {
        this.d.d();
    }

    public synchronized String toString() {
        return super.toString() + "{tracker=" + this.d + ", treeNode=" + this.e + "}";
    }

    public synchronized void u() {
        this.d.f();
    }

    protected synchronized void v(@NonNull v63 v63Var) {
        this.j = v63Var.d().b();
    }

    synchronized void w(@NonNull is3<?> is3Var, @NonNull n63 n63Var) {
        this.f.c(is3Var);
        this.d.g(n63Var);
    }

    synchronized boolean x(@NonNull is3<?> is3Var) {
        n63 n63VarG = is3Var.g();
        if (n63VarG == null) {
            return true;
        }
        if (!this.d.a(n63VarG)) {
            return false;
        }
        this.f.d(is3Var);
        is3Var.l(null);
        return true;
    }

    g(com.bumptech.glide.a aVar, iu1 iu1Var, u63 u63Var, x63 x63Var, p20 p20Var, Context context) {
        this.f = new ks3();
        a aVar2 = new a();
        this.g = aVar2;
        this.f7741a = aVar;
        this.f7743c = iu1Var;
        this.e = u63Var;
        this.d = x63Var;
        this.f7742b = context;
        o20 o20VarA = p20Var.a(context.getApplicationContext(), new b(x63Var));
        this.h = o20VarA;
        aVar.o(this);
        if (o54.q()) {
            o54.u(aVar2);
        } else {
            iu1Var.a(this);
        }
        iu1Var.a(o20VarA);
        this.i = new CopyOnWriteArrayList<>(aVar.i().c());
        v(aVar.i().d());
    }
}
