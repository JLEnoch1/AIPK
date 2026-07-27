package com.bumptech.glide.load.engine;

import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.core.util.Pools;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.DecodeJob;
import com.bumptech.glide.load.engine.m;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import defpackage.b04;
import defpackage.ct1;
import defpackage.g73;
import defpackage.i73;
import defpackage.mi0;
import defpackage.ni0;
import defpackage.nz1;
import defpackage.pa1;
import defpackage.po2;
import defpackage.pz2;
import defpackage.qi0;
import defpackage.s62;
import defpackage.vu0;
import java.util.Map;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes2.dex */
public class h implements j, s62.a, m.a {
    private static final boolean i = Log.isLoggable("Engine", 2);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final n f7805a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final l f7806b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final s62 f7807c;
    private final b d;
    private final s e;
    private final c f;
    private final a g;
    private final com.bumptech.glide.load.engine.a h;

    @VisibleForTesting
    static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final DecodeJob.e f7808a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Pools.Pool<DecodeJob<?>> f7809b = vu0.d(MediaPlayer.MEDIA_PLAYER_OPTION_GET_VIDEO_OUTPUT_FPS, new C0173a());

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f7810c;

        /* JADX INFO: renamed from: com.bumptech.glide.load.engine.h$a$a, reason: collision with other inner class name */
        class C0173a implements vu0.d<DecodeJob<?>> {
            C0173a() {
            }

            @Override // vu0.d
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public DecodeJob<?> create() {
                a aVar = a.this;
                return new DecodeJob<>(aVar.f7808a, aVar.f7809b);
            }
        }

        a(DecodeJob.e eVar) {
            this.f7808a = eVar;
        }

        <R> DecodeJob<R> a(com.bumptech.glide.c cVar, Object obj, k kVar, ct1 ct1Var, int i, int i2, Class<?> cls, Class<R> cls2, Priority priority, qi0 qi0Var, Map<Class<?>, b04<?>> map, boolean z, boolean z2, boolean z3, po2 po2Var, DecodeJob.b<R> bVar) {
            DecodeJob decodeJob = (DecodeJob) pz2.d(this.f7809b.acquire());
            int i3 = this.f7810c;
            this.f7810c = i3 + 1;
            return decodeJob.o(cVar, obj, kVar, ct1Var, i, i2, cls, cls2, priority, qi0Var, map, z, z2, z3, po2Var, bVar, i3);
        }
    }

    @VisibleForTesting
    static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final pa1 f7812a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final pa1 f7813b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final pa1 f7814c;
        final pa1 d;
        final j e;
        final m.a f;
        final Pools.Pool<i<?>> g = vu0.d(MediaPlayer.MEDIA_PLAYER_OPTION_GET_VIDEO_OUTPUT_FPS, new a());

        class a implements vu0.d<i<?>> {
            a() {
            }

            @Override // vu0.d
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public i<?> create() {
                b bVar = b.this;
                return new i<>(bVar.f7812a, bVar.f7813b, bVar.f7814c, bVar.d, bVar.e, bVar.f, bVar.g);
            }
        }

        b(pa1 pa1Var, pa1 pa1Var2, pa1 pa1Var3, pa1 pa1Var4, j jVar, m.a aVar) {
            this.f7812a = pa1Var;
            this.f7813b = pa1Var2;
            this.f7814c = pa1Var3;
            this.d = pa1Var4;
            this.e = jVar;
            this.f = aVar;
        }

        <R> i<R> a(ct1 ct1Var, boolean z, boolean z2, boolean z3, boolean z4) {
            return ((i) pz2.d(this.g.acquire())).l(ct1Var, z, z2, z3, z4);
        }
    }

    private static class c implements DecodeJob.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final mi0.a f7816a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private volatile mi0 f7817b;

        c(mi0.a aVar) {
            this.f7816a = aVar;
        }

        @Override // com.bumptech.glide.load.engine.DecodeJob.e
        public mi0 a() {
            if (this.f7817b == null) {
                synchronized (this) {
                    if (this.f7817b == null) {
                        this.f7817b = this.f7816a.build();
                    }
                    if (this.f7817b == null) {
                        this.f7817b = new ni0();
                    }
                }
            }
            return this.f7817b;
        }
    }

    public class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final i<?> f7818a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final i73 f7819b;

        d(i73 i73Var, i<?> iVar) {
            this.f7819b = i73Var;
            this.f7818a = iVar;
        }

        public void a() {
            synchronized (h.this) {
                this.f7818a.r(this.f7819b);
            }
        }
    }

    public h(s62 s62Var, mi0.a aVar, pa1 pa1Var, pa1 pa1Var2, pa1 pa1Var3, pa1 pa1Var4, boolean z) {
        this(s62Var, aVar, pa1Var, pa1Var2, pa1Var3, pa1Var4, null, null, null, null, null, null, z);
    }

    private m<?> f(ct1 ct1Var) {
        g73<?> g73VarE = this.f7807c.e(ct1Var);
        if (g73VarE == null) {
            return null;
        }
        return g73VarE instanceof m ? (m) g73VarE : new m<>(g73VarE, true, true, ct1Var, this);
    }

    @Nullable
    private m<?> h(ct1 ct1Var) {
        m<?> mVarE = this.h.e(ct1Var);
        if (mVarE != null) {
            mVarE.c();
        }
        return mVarE;
    }

    private m<?> i(ct1 ct1Var) {
        m<?> mVarF = f(ct1Var);
        if (mVarF != null) {
            mVarF.c();
            this.h.a(ct1Var, mVarF);
        }
        return mVarF;
    }

    @Nullable
    private m<?> j(k kVar, boolean z, long j) {
        if (!z) {
            return null;
        }
        m<?> mVarH = h(kVar);
        if (mVarH != null) {
            if (i) {
                k("Loaded resource from active resources", j, kVar);
            }
            return mVarH;
        }
        m<?> mVarI = i(kVar);
        if (mVarI == null) {
            return null;
        }
        if (i) {
            k("Loaded resource from cache", j, kVar);
        }
        return mVarI;
    }

    private static void k(String str, long j, ct1 ct1Var) {
        Log.v("Engine", str + " in " + nz1.a(j) + "ms, key: " + ct1Var);
    }

    private <R> d m(com.bumptech.glide.c cVar, Object obj, ct1 ct1Var, int i2, int i3, Class<?> cls, Class<R> cls2, Priority priority, qi0 qi0Var, Map<Class<?>, b04<?>> map, boolean z, boolean z2, po2 po2Var, boolean z3, boolean z4, boolean z5, boolean z6, i73 i73Var, Executor executor, k kVar, long j) {
        i<?> iVarA = this.f7805a.a(kVar, z6);
        if (iVarA != null) {
            iVarA.e(i73Var, executor);
            if (i) {
                k("Added to existing load", j, kVar);
            }
            return new d(i73Var, iVarA);
        }
        i<R> iVarA2 = this.d.a(kVar, z3, z4, z5, z6);
        DecodeJob<R> decodeJobA = this.g.a(cVar, obj, kVar, ct1Var, i2, i3, cls, cls2, priority, qi0Var, map, z, z2, z6, po2Var, iVarA2);
        this.f7805a.c(kVar, iVarA2);
        iVarA2.e(i73Var, executor);
        iVarA2.s(decodeJobA);
        if (i) {
            k("Started new load", j, kVar);
        }
        return new d(i73Var, iVarA2);
    }

    @Override // com.bumptech.glide.load.engine.m.a
    public void a(ct1 ct1Var, m<?> mVar) {
        this.h.d(ct1Var);
        if (mVar.e()) {
            this.f7807c.c(ct1Var, mVar);
        } else {
            this.e.a(mVar, false);
        }
    }

    @Override // com.bumptech.glide.load.engine.j
    public synchronized void b(i<?> iVar, ct1 ct1Var, m<?> mVar) {
        if (mVar != null) {
            if (mVar.e()) {
                this.h.a(ct1Var, mVar);
            }
            this.f7805a.d(ct1Var, iVar);
        } else {
            this.f7805a.d(ct1Var, iVar);
        }
    }

    @Override // com.bumptech.glide.load.engine.j
    public synchronized void c(i<?> iVar, ct1 ct1Var) {
        this.f7805a.d(ct1Var, iVar);
    }

    @Override // s62.a
    public void d(@NonNull g73<?> g73Var) {
        this.e.a(g73Var, true);
    }

    public void e() {
        this.f.a().clear();
    }

    public <R> d g(com.bumptech.glide.c cVar, Object obj, ct1 ct1Var, int i2, int i3, Class<?> cls, Class<R> cls2, Priority priority, qi0 qi0Var, Map<Class<?>, b04<?>> map, boolean z, boolean z2, po2 po2Var, boolean z3, boolean z4, boolean z5, boolean z6, i73 i73Var, Executor executor) {
        long jB = i ? nz1.b() : 0L;
        k kVarA = this.f7806b.a(obj, ct1Var, i2, i3, map, cls, cls2, po2Var);
        synchronized (this) {
            m<?> mVarJ = j(kVarA, z3, jB);
            if (mVarJ == null) {
                return m(cVar, obj, ct1Var, i2, i3, cls, cls2, priority, qi0Var, map, z, z2, po2Var, z3, z4, z5, z6, i73Var, executor, kVarA, jB);
            }
            i73Var.b(mVarJ, DataSource.MEMORY_CACHE, false);
            return null;
        }
    }

    public void l(g73<?> g73Var) {
        if (!(g73Var instanceof m)) {
            throw new IllegalArgumentException("Cannot release anything but an EngineResource");
        }
        ((m) g73Var).f();
    }

    @VisibleForTesting
    h(s62 s62Var, mi0.a aVar, pa1 pa1Var, pa1 pa1Var2, pa1 pa1Var3, pa1 pa1Var4, n nVar, l lVar, com.bumptech.glide.load.engine.a aVar2, b bVar, a aVar3, s sVar, boolean z) {
        this.f7807c = s62Var;
        c cVar = new c(aVar);
        this.f = cVar;
        com.bumptech.glide.load.engine.a aVar4 = aVar2 == null ? new com.bumptech.glide.load.engine.a(z) : aVar2;
        this.h = aVar4;
        aVar4.f(this);
        this.f7806b = lVar == null ? new l() : lVar;
        this.f7805a = nVar == null ? new n() : nVar;
        this.d = bVar == null ? new b(pa1Var, pa1Var2, pa1Var3, pa1Var4, this, this) : bVar;
        this.g = aVar3 == null ? new a(cVar) : aVar3;
        this.e = sVar == null ? new s() : sVar;
        s62Var.d(this);
    }
}
