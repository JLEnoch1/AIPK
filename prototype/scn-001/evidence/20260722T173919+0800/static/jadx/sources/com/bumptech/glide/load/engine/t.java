package com.bumptech.glide.load.engine;

import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.e;
import defpackage.ct1;
import defpackage.mi0;
import defpackage.no0;
import defpackage.nz1;
import defpackage.pb2;
import defpackage.q70;
import defpackage.qi0;
import java.io.IOException;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
class t implements e, e.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final f<?> f7851a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final e.a f7852b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private volatile int f7853c;
    private volatile b d;
    private volatile Object e;
    private volatile pb2.a<?> f;
    private volatile c g;

    class a implements q70.a<Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ pb2.a f7854a;

        a(pb2.a aVar) {
            this.f7854a = aVar;
        }

        @Override // q70.a
        public void c(@NonNull Exception exc) {
            if (t.this.g(this.f7854a)) {
                t.this.i(this.f7854a, exc);
            }
        }

        @Override // q70.a
        public void e(@Nullable Object obj) {
            if (t.this.g(this.f7854a)) {
                t.this.h(this.f7854a, obj);
            }
        }
    }

    t(f<?> fVar, e.a aVar) {
        this.f7851a = fVar;
        this.f7852b = aVar;
    }

    private boolean d(Object obj) throws Throwable {
        long jB = nz1.b();
        boolean z = false;
        try {
            com.bumptech.glide.load.data.a<T> aVarO = this.f7851a.o(obj);
            Object objA = aVarO.a();
            no0<X> no0VarQ = this.f7851a.q(objA);
            d dVar = new d(no0VarQ, objA, this.f7851a.k());
            c cVar = new c(this.f.f25205a, this.f7851a.p());
            mi0 mi0VarD = this.f7851a.d();
            mi0VarD.b(cVar, dVar);
            if (Log.isLoggable("SourceGenerator", 2)) {
                Log.v("SourceGenerator", "Finished encoding source to cache, key: " + cVar + ", data: " + obj + ", encoder: " + no0VarQ + ", duration: " + nz1.a(jB));
            }
            if (mi0VarD.a(cVar) != null) {
                this.g = cVar;
                this.d = new b(Collections.singletonList(this.f.f25205a), this.f7851a, this);
                this.f.f25207c.b();
                return true;
            }
            if (Log.isLoggable("SourceGenerator", 3)) {
                Log.d("SourceGenerator", "Attempt to write: " + this.g + ", data: " + obj + " to the disk cache failed, maybe the disk cache is disabled? Trying to decode the data directly...");
            }
            try {
                this.f7852b.a(this.f.f25205a, aVarO.a(), this.f.f25207c, this.f.f25207c.getDataSource(), this.f.f25205a);
                return false;
            } catch (Throwable th) {
                th = th;
                z = true;
                if (!z) {
                    this.f.f25207c.b();
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    private boolean f() {
        return this.f7853c < this.f7851a.g().size();
    }

    private void j(pb2.a<?> aVar) {
        this.f.f25207c.d(this.f7851a.l(), new a(aVar));
    }

    @Override // com.bumptech.glide.load.engine.e.a
    public void a(ct1 ct1Var, Object obj, q70<?> q70Var, DataSource dataSource, ct1 ct1Var2) {
        this.f7852b.a(ct1Var, obj, q70Var, this.f.f25207c.getDataSource(), ct1Var);
    }

    @Override // com.bumptech.glide.load.engine.e
    public boolean b() {
        if (this.e != null) {
            Object obj = this.e;
            this.e = null;
            try {
                if (!d(obj)) {
                    return true;
                }
            } catch (IOException e) {
                if (Log.isLoggable("SourceGenerator", 3)) {
                    Log.d("SourceGenerator", "Failed to properly rewind or write data to cache", e);
                }
            }
        }
        if (this.d != null && this.d.b()) {
            return true;
        }
        this.d = null;
        this.f = null;
        boolean z = false;
        while (!z && f()) {
            List<pb2.a<?>> listG = this.f7851a.g();
            int i = this.f7853c;
            this.f7853c = i + 1;
            this.f = listG.get(i);
            if (this.f != null && (this.f7851a.e().c(this.f.f25207c.getDataSource()) || this.f7851a.u(this.f.f25207c.a()))) {
                j(this.f);
                z = true;
            }
        }
        return z;
    }

    @Override // com.bumptech.glide.load.engine.e.a
    public void c(ct1 ct1Var, Exception exc, q70<?> q70Var, DataSource dataSource) {
        this.f7852b.c(ct1Var, exc, q70Var, this.f.f25207c.getDataSource());
    }

    @Override // com.bumptech.glide.load.engine.e
    public void cancel() {
        pb2.a<?> aVar = this.f;
        if (aVar != null) {
            aVar.f25207c.cancel();
        }
    }

    @Override // com.bumptech.glide.load.engine.e.a
    public void e() {
        throw new UnsupportedOperationException();
    }

    boolean g(pb2.a<?> aVar) {
        pb2.a<?> aVar2 = this.f;
        return aVar2 != null && aVar2 == aVar;
    }

    void h(pb2.a<?> aVar, Object obj) {
        qi0 qi0VarE = this.f7851a.e();
        if (obj != null && qi0VarE.c(aVar.f25207c.getDataSource())) {
            this.e = obj;
            this.f7852b.e();
        } else {
            e.a aVar2 = this.f7852b;
            ct1 ct1Var = aVar.f25205a;
            q70<?> q70Var = aVar.f25207c;
            aVar2.a(ct1Var, obj, q70Var, q70Var.getDataSource(), this.g);
        }
    }

    void i(pb2.a<?> aVar, @NonNull Exception exc) {
        e.a aVar2 = this.f7852b;
        c cVar = this.g;
        q70<?> q70Var = aVar.f25207c;
        aVar2.c(cVar, exc, q70Var, q70Var.getDataSource());
    }
}
