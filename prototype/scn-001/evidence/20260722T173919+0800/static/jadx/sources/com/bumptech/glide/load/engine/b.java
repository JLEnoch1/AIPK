package com.bumptech.glide.load.engine;

import androidx.annotation.NonNull;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.e;
import defpackage.ct1;
import defpackage.pb2;
import defpackage.q70;
import java.io.File;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
class b implements e, q70.a<Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<ct1> f7791a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final f<?> f7792b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final e.a f7793c;
    private int d;
    private ct1 e;
    private List<pb2<File, ?>> f;
    private int g;
    private volatile pb2.a<?> h;
    private File i;

    b(f<?> fVar, e.a aVar) {
        this(fVar.c(), fVar, aVar);
    }

    private boolean a() {
        return this.g < this.f.size();
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x001b, code lost:
    
        if (a() == false) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x001d, code lost:
    
        r0 = r7.f;
        r3 = r7.g;
        r7.g = r3 + 1;
        r7.h = r0.get(r3).b(r7.i, r7.f7792b.t(), r7.f7792b.f(), r7.f7792b.k());
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0047, code lost:
    
        if (r7.h == null) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0057, code lost:
    
        if (r7.f7792b.u(r7.h.f25207c.a()) == false) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0059, code lost:
    
        r7.h.f25207c.d(r7.f7792b.l(), r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0066, code lost:
    
        r1 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x006b, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0012, code lost:
    
        r7.h = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0015, code lost:
    
        if (r1 != false) goto L39;
     */
    @Override // com.bumptech.glide.load.engine.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean b() {
        /*
            r7 = this;
            java.lang.String r0 = "DataCacheGenerator.startNext"
            defpackage.sa1.a(r0)
        L5:
            java.util.List<pb2<java.io.File, ?>> r0 = r7.f     // Catch: java.lang.Throwable -> Lae
            r1 = 0
            r2 = 1
            if (r0 == 0) goto L6c
            boolean r0 = r7.a()     // Catch: java.lang.Throwable -> Lae
            if (r0 != 0) goto L12
            goto L6c
        L12:
            r0 = 0
            r7.h = r0     // Catch: java.lang.Throwable -> Lae
        L15:
            if (r1 != 0) goto L68
            boolean r0 = r7.a()     // Catch: java.lang.Throwable -> Lae
            if (r0 == 0) goto L68
            java.util.List<pb2<java.io.File, ?>> r0 = r7.f     // Catch: java.lang.Throwable -> Lae
            int r3 = r7.g     // Catch: java.lang.Throwable -> Lae
            int r4 = r3 + 1
            r7.g = r4     // Catch: java.lang.Throwable -> Lae
            java.lang.Object r0 = r0.get(r3)     // Catch: java.lang.Throwable -> Lae
            pb2 r0 = (defpackage.pb2) r0     // Catch: java.lang.Throwable -> Lae
            java.io.File r3 = r7.i     // Catch: java.lang.Throwable -> Lae
            com.bumptech.glide.load.engine.f<?> r4 = r7.f7792b     // Catch: java.lang.Throwable -> Lae
            int r4 = r4.t()     // Catch: java.lang.Throwable -> Lae
            com.bumptech.glide.load.engine.f<?> r5 = r7.f7792b     // Catch: java.lang.Throwable -> Lae
            int r5 = r5.f()     // Catch: java.lang.Throwable -> Lae
            com.bumptech.glide.load.engine.f<?> r6 = r7.f7792b     // Catch: java.lang.Throwable -> Lae
            po2 r6 = r6.k()     // Catch: java.lang.Throwable -> Lae
            pb2$a r0 = r0.b(r3, r4, r5, r6)     // Catch: java.lang.Throwable -> Lae
            r7.h = r0     // Catch: java.lang.Throwable -> Lae
            pb2$a<?> r0 = r7.h     // Catch: java.lang.Throwable -> Lae
            if (r0 == 0) goto L15
            com.bumptech.glide.load.engine.f<?> r0 = r7.f7792b     // Catch: java.lang.Throwable -> Lae
            pb2$a<?> r3 = r7.h     // Catch: java.lang.Throwable -> Lae
            q70<Data> r3 = r3.f25207c     // Catch: java.lang.Throwable -> Lae
            java.lang.Class r3 = r3.a()     // Catch: java.lang.Throwable -> Lae
            boolean r0 = r0.u(r3)     // Catch: java.lang.Throwable -> Lae
            if (r0 == 0) goto L15
            pb2$a<?> r0 = r7.h     // Catch: java.lang.Throwable -> Lae
            q70<Data> r0 = r0.f25207c     // Catch: java.lang.Throwable -> Lae
            com.bumptech.glide.load.engine.f<?> r1 = r7.f7792b     // Catch: java.lang.Throwable -> Lae
            com.bumptech.glide.Priority r1 = r1.l()     // Catch: java.lang.Throwable -> Lae
            r0.d(r1, r7)     // Catch: java.lang.Throwable -> Lae
            r1 = 1
            goto L15
        L68:
            defpackage.sa1.e()
            return r1
        L6c:
            int r0 = r7.d     // Catch: java.lang.Throwable -> Lae
            int r0 = r0 + r2
            r7.d = r0     // Catch: java.lang.Throwable -> Lae
            java.util.List<ct1> r2 = r7.f7791a     // Catch: java.lang.Throwable -> Lae
            int r2 = r2.size()     // Catch: java.lang.Throwable -> Lae
            if (r0 < r2) goto L7d
            defpackage.sa1.e()
            return r1
        L7d:
            java.util.List<ct1> r0 = r7.f7791a     // Catch: java.lang.Throwable -> Lae
            int r2 = r7.d     // Catch: java.lang.Throwable -> Lae
            java.lang.Object r0 = r0.get(r2)     // Catch: java.lang.Throwable -> Lae
            ct1 r0 = (defpackage.ct1) r0     // Catch: java.lang.Throwable -> Lae
            com.bumptech.glide.load.engine.c r2 = new com.bumptech.glide.load.engine.c     // Catch: java.lang.Throwable -> Lae
            com.bumptech.glide.load.engine.f<?> r3 = r7.f7792b     // Catch: java.lang.Throwable -> Lae
            ct1 r3 = r3.p()     // Catch: java.lang.Throwable -> Lae
            r2.<init>(r0, r3)     // Catch: java.lang.Throwable -> Lae
            com.bumptech.glide.load.engine.f<?> r3 = r7.f7792b     // Catch: java.lang.Throwable -> Lae
            mi0 r3 = r3.d()     // Catch: java.lang.Throwable -> Lae
            java.io.File r2 = r3.a(r2)     // Catch: java.lang.Throwable -> Lae
            r7.i = r2     // Catch: java.lang.Throwable -> Lae
            if (r2 == 0) goto L5
            r7.e = r0     // Catch: java.lang.Throwable -> Lae
            com.bumptech.glide.load.engine.f<?> r0 = r7.f7792b     // Catch: java.lang.Throwable -> Lae
            java.util.List r0 = r0.j(r2)     // Catch: java.lang.Throwable -> Lae
            r7.f = r0     // Catch: java.lang.Throwable -> Lae
            r7.g = r1     // Catch: java.lang.Throwable -> Lae
            goto L5
        Lae:
            r0 = move-exception
            defpackage.sa1.e()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.engine.b.b():boolean");
    }

    @Override // q70.a
    public void c(@NonNull Exception exc) {
        this.f7793c.c(this.e, exc, this.h.f25207c, DataSource.DATA_DISK_CACHE);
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
        this.f7793c.a(this.e, obj, this.h.f25207c, DataSource.DATA_DISK_CACHE, this.e);
    }

    b(List<ct1> list, f<?> fVar, e.a aVar) {
        this.d = -1;
        this.f7791a = list;
        this.f7792b = fVar;
        this.f7793c = aVar;
    }
}
