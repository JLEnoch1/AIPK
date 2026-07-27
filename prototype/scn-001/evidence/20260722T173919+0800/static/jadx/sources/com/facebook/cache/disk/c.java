package com.facebook.cache.disk;

import android.content.Context;
import com.facebook.cache.common.CacheErrorLogger;
import com.facebook.cache.common.CacheEventListener;
import com.facebook.cache.disk.b;
import com.facebook.common.statfs.StatFsHelper;
import defpackage.aj0;
import defpackage.bj0;
import defpackage.cs;
import defpackage.fi3;
import defpackage.iv0;
import defpackage.rx;
import defpackage.su0;
import defpackage.ug4;
import defpackage.wo0;
import defpackage.wr3;
import defpackage.xl;
import defpackage.xr;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import javax.annotation.Nullable;
import javax.annotation.concurrent.GuardedBy;
import javax.annotation.concurrent.ThreadSafe;

/* JADX INFO: loaded from: classes3.dex */
@ThreadSafe
public class c implements iv0, aj0 {
    private static final Class<?> r = c.class;
    private static final long s = TimeUnit.HOURS.toMillis(2);
    private static final long t = TimeUnit.MINUTES.toMillis(30);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f9002a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f9003b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final CountDownLatch f9004c;
    private long d;
    private final CacheEventListener e;

    @GuardedBy
    final Set<String> f;
    private long g;
    private final long h;
    private final StatFsHelper i;
    private final com.facebook.cache.disk.b j;
    private final wo0 k;
    private final CacheErrorLogger l;
    private final boolean m;
    private final b n;
    private final rx o;
    private final Object p = new Object();
    private boolean q;

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (c.this.p) {
                c.this.k();
            }
            c.this.q = true;
            c.this.f9004c.countDown();
        }
    }

    static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f9006a = false;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private long f9007b = -1;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private long f9008c = -1;

        b() {
        }

        public synchronized long a() {
            return this.f9008c;
        }

        public synchronized long b() {
            return this.f9007b;
        }

        public synchronized void c(long j, long j2) {
            if (this.f9006a) {
                this.f9007b += j;
                this.f9008c += j2;
            }
        }

        public synchronized boolean d() {
            return this.f9006a;
        }

        public synchronized void e() {
            this.f9006a = false;
            this.f9008c = -1L;
            this.f9007b = -1L;
        }

        public synchronized void f(long j, long j2) {
            this.f9008c = j2;
            this.f9007b = j;
            this.f9006a = true;
        }
    }

    /* JADX INFO: renamed from: com.facebook.cache.disk.c$c, reason: collision with other inner class name */
    public static class C0407c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f9009a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f9010b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final long f9011c;

        public C0407c(long j, long j2, long j3) {
            this.f9009a = j;
            this.f9010b = j2;
            this.f9011c = j3;
        }
    }

    public c(com.facebook.cache.disk.b bVar, wo0 wo0Var, C0407c c0407c, CacheEventListener cacheEventListener, CacheErrorLogger cacheErrorLogger, @Nullable bj0 bj0Var, Context context, Executor executor, boolean z) {
        this.f9002a = c0407c.f9010b;
        long j = c0407c.f9011c;
        this.f9003b = j;
        this.d = j;
        this.i = StatFsHelper.d();
        this.j = bVar;
        this.k = wo0Var;
        this.g = -1L;
        this.e = cacheEventListener;
        this.h = c0407c.f9009a;
        this.l = cacheErrorLogger;
        this.n = new b();
        this.o = wr3.a();
        this.m = z;
        this.f = new HashSet();
        if (bj0Var != null) {
            bj0Var.a(this);
        }
        if (!z) {
            this.f9004c = new CountDownLatch(0);
        } else {
            this.f9004c = new CountDownLatch(1);
            executor.execute(new a());
        }
    }

    private xl g(b.InterfaceC0406b interfaceC0406b, xr xrVar, String str) throws IOException {
        xl xlVarA;
        synchronized (this.p) {
            xlVarA = interfaceC0406b.a(xrVar);
            this.f.add(str);
            this.n.c(xlVarA.size(), 1L);
        }
        return xlVarA;
    }

    @GuardedBy
    private void h(long j, CacheEventListener.EvictionReason evictionReason) throws IOException {
        try {
            Collection<b.a> collectionI = i(this.j.d());
            long jB = this.n.b();
            long j2 = jB - j;
            int i = 0;
            long j3 = 0;
            for (b.a aVar : collectionI) {
                if (j3 > j2) {
                    break;
                }
                long jB2 = this.j.b(aVar);
                this.f.remove(aVar.getId());
                if (jB2 > 0) {
                    i++;
                    j3 += jB2;
                    fi3 fi3VarE = fi3.a().j(aVar.getId()).g(evictionReason).i(jB2).f(jB - j3).e(j);
                    this.e.e(fi3VarE);
                    fi3VarE.b();
                }
            }
            this.n.c(-j3, -i);
            this.j.a();
        } catch (IOException e) {
            this.l.a(CacheErrorLogger.CacheErrorCategory.EVICTION, r, "evictAboveSize: " + e.getMessage(), e);
            throw e;
        }
    }

    private Collection<b.a> i(Collection<b.a> collection) {
        long jNow = this.o.now() + s;
        ArrayList arrayList = new ArrayList(collection.size());
        ArrayList arrayList2 = new ArrayList(collection.size());
        for (b.a aVar : collection) {
            if (aVar.getTimestamp() > jNow) {
                arrayList.add(aVar);
            } else {
                arrayList2.add(aVar);
            }
        }
        Collections.sort(arrayList2, this.k.get());
        arrayList.addAll(arrayList2);
        return arrayList;
    }

    private void j() throws IOException {
        synchronized (this.p) {
            boolean zK = k();
            n();
            long jB = this.n.b();
            if (jB > this.d && !zK) {
                this.n.e();
                k();
            }
            long j = this.d;
            if (jB > j) {
                h((j * 9) / 10, CacheEventListener.EvictionReason.CACHE_FULL);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @GuardedBy
    public boolean k() {
        long jNow = this.o.now();
        if (this.n.d()) {
            long j = this.g;
            if (j != -1 && jNow - j <= t) {
                return false;
            }
        }
        return l();
    }

    @GuardedBy
    private boolean l() {
        Set<String> set;
        long j;
        long jNow = this.o.now();
        long j2 = s + jNow;
        Set<String> hashSet = (this.m && this.f.isEmpty()) ? this.f : this.m ? new HashSet<>() : null;
        try {
            long size = 0;
            long jMax = -1;
            int size2 = 0;
            boolean z = false;
            int i = 0;
            int i2 = 0;
            for (b.a aVar : this.j.d()) {
                i++;
                size += aVar.getSize();
                if (aVar.getTimestamp() > j2) {
                    i2++;
                    size2 = (int) (((long) size2) + aVar.getSize());
                    j = j2;
                    jMax = Math.max(aVar.getTimestamp() - jNow, jMax);
                    z = true;
                } else {
                    j = j2;
                    if (this.m) {
                        hashSet.add(aVar.getId());
                    }
                }
                j2 = j;
            }
            if (z) {
                this.l.a(CacheErrorLogger.CacheErrorCategory.READ_INVALID_ENTRY, r, "Future timestamp found in " + i2 + " files , with a total size of " + size2 + " bytes, and a maximum time delta of " + jMax + "ms", null);
            }
            long j3 = i;
            if (this.n.a() != j3 || this.n.b() != size) {
                if (this.m && (set = this.f) != hashSet) {
                    set.clear();
                    this.f.addAll(hashSet);
                }
                this.n.f(size, j3);
            }
            this.g = jNow;
            return true;
        } catch (IOException e) {
            this.l.a(CacheErrorLogger.CacheErrorCategory.GENERIC_IO, r, "calcFileCacheSize: " + e.getMessage(), e);
            return false;
        }
    }

    private b.InterfaceC0406b m(String str, xr xrVar) throws IOException {
        j();
        return this.j.insert(str, xrVar);
    }

    @GuardedBy
    private void n() {
        if (this.i.f(this.j.isExternal() ? StatFsHelper.StorageType.EXTERNAL : StatFsHelper.StorageType.INTERNAL, this.f9003b - this.n.b())) {
            this.d = this.f9002a;
        } else {
            this.d = this.f9003b;
        }
    }

    @Override // defpackage.iv0
    public xl a(xr xrVar) {
        xl xlVarC;
        fi3 fi3VarD = fi3.a().d(xrVar);
        try {
            synchronized (this.p) {
                List<String> listB = cs.b(xrVar);
                String str = null;
                xlVarC = null;
                for (int i = 0; i < listB.size(); i++) {
                    str = listB.get(i);
                    fi3VarD.j(str);
                    xlVarC = this.j.c(str, xrVar);
                    if (xlVarC != null) {
                        break;
                    }
                }
                if (xlVarC == null) {
                    this.e.a(fi3VarD);
                    this.f.remove(str);
                } else {
                    this.e.g(fi3VarD);
                    this.f.add(str);
                }
            }
            return xlVarC;
        } catch (IOException e) {
            this.l.a(CacheErrorLogger.CacheErrorCategory.GENERIC_IO, r, "getResource", e);
            fi3VarD.h(e);
            this.e.c(fi3VarD);
            return null;
        } finally {
            fi3VarD.b();
        }
    }

    @Override // defpackage.iv0
    public void b(xr xrVar) {
        synchronized (this.p) {
            try {
                List<String> listB = cs.b(xrVar);
                for (int i = 0; i < listB.size(); i++) {
                    String str = listB.get(i);
                    this.j.remove(str);
                    this.f.remove(str);
                }
            } catch (IOException e) {
                this.l.a(CacheErrorLogger.CacheErrorCategory.DELETE_FILE, r, "delete: " + e.getMessage(), e);
            }
        }
    }

    @Override // defpackage.iv0
    public xl insert(xr xrVar, ug4 ug4Var) throws IOException {
        String strA;
        fi3 fi3VarD = fi3.a().d(xrVar);
        this.e.d(fi3VarD);
        synchronized (this.p) {
            strA = cs.a(xrVar);
        }
        fi3VarD.j(strA);
        try {
            try {
                b.InterfaceC0406b interfaceC0406bM = m(strA, xrVar);
                try {
                    interfaceC0406bM.b(ug4Var, xrVar);
                    xl xlVarG = g(interfaceC0406bM, xrVar, strA);
                    fi3VarD.i(xlVarG.size()).f(this.n.b());
                    this.e.b(fi3VarD);
                    return xlVarG;
                } finally {
                    if (!interfaceC0406bM.cleanUp()) {
                        su0.d(r, "Failed to delete temp file");
                    }
                }
            } finally {
                fi3VarD.b();
            }
        } catch (IOException e) {
            fi3VarD.h(e);
            this.e.f(fi3VarD);
            su0.e(r, "Failed inserting a file into the cache", e);
            throw e;
        }
    }
}
