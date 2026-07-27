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
    */
    public boolean b() {
        sa1.a("DataCacheGenerator.startNext");
        while (true) {
            try {
                boolean z = false;
                if (this.f != null && a()) {
                    break;
                }
                int i = this.d + 1;
                this.d = i;
                if (i >= this.f7791a.size()) {
                    return false;
                }
                ct1 ct1Var = this.f7791a.get(this.d);
                File fileA = this.f7792b.d().a(new c(ct1Var, this.f7792b.p()));
                this.i = fileA;
                if (fileA != null) {
                    this.e = ct1Var;
                    this.f = this.f7792b.j(fileA);
                    this.g = 0;
                }
            } finally {
                sa1.e();
            }
        }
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
