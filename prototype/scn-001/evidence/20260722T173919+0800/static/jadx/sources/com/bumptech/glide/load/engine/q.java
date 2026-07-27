package com.bumptech.glide.load.engine;

import androidx.annotation.NonNull;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.e;
import defpackage.ct1;
import defpackage.pb2;
import defpackage.q70;
import defpackage.sa1;
import java.io.File;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
class q implements e, q70.a<Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final e.a f7844a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final f<?> f7845b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f7846c;
    private int d = -1;
    private ct1 e;
    private List<pb2<File, ?>> f;
    private int g;
    private volatile pb2.a<?> h;
    private File i;
    private r j;

    q(f<?> fVar, e.a aVar) {
        this.f7845b = fVar;
        this.f7844a = aVar;
    }

    private boolean a() {
        return this.g < this.f.size();
    }

    @Override // com.bumptech.glide.load.engine.e
    public boolean b() {
        sa1.a("ResourceCacheGenerator.startNext");
        try {
            List<ct1> listC = this.f7845b.c();
            boolean z = false;
            if (listC.isEmpty()) {
                return false;
            }
            List<Class<?>> listM = this.f7845b.m();
            if (listM.isEmpty()) {
                if (File.class.equals(this.f7845b.r())) {
                    return false;
                }
                throw new IllegalStateException("Failed to find any load path from " + this.f7845b.i() + " to " + this.f7845b.r());
            }
            while (true) {
                if (this.f != null && a()) {
                    this.h = null;
                    while (!z && a()) {
                        List<pb2<File, ?>> list = this.f;
                        int i = this.g;
                        this.g = i + 1;
                        this.h = list.get(i).b(this.i, this.f7845b.t(), this.f7845b.f(), this.f7845b.k());
                        if (this.h != null && this.f7845b.u(this.h.f25207c.a())) {
                            this.h.f25207c.d(this.f7845b.l(), this);
                            z = true;
                        }
                    }
                    return z;
                }
                int i2 = this.d + 1;
                this.d = i2;
                if (i2 >= listM.size()) {
                    int i3 = this.f7846c + 1;
                    this.f7846c = i3;
                    if (i3 >= listC.size()) {
                        return false;
                    }
                    this.d = 0;
                }
                ct1 ct1Var = listC.get(this.f7846c);
                Class<?> cls = listM.get(this.d);
                this.j = new r(this.f7845b.b(), ct1Var, this.f7845b.p(), this.f7845b.t(), this.f7845b.f(), this.f7845b.s(cls), cls, this.f7845b.k());
                File fileA = this.f7845b.d().a(this.j);
                this.i = fileA;
                if (fileA != null) {
                    this.e = ct1Var;
                    this.f = this.f7845b.j(fileA);
                    this.g = 0;
                }
            }
        } finally {
            sa1.e();
        }
    }

    @Override // q70.a
    public void c(@NonNull Exception exc) {
        this.f7844a.c(this.j, exc, this.h.f25207c, DataSource.RESOURCE_DISK_CACHE);
    }

    @Override // com.bumptech.glide.load.engine.e
    public void cancel() {
        pb2.a<?> aVar = this.h;
        if (aVar != null) {
            aVar.f25207c.cancel();
        }
    }

    @Override // q70.a
    public void e(Object obj) {
        this.f7844a.a(this.e, obj, this.h.f25207c, DataSource.RESOURCE_DISK_CACHE, this.j);
    }
}
