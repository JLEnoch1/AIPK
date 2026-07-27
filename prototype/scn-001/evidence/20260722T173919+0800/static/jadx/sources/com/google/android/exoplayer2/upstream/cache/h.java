package com.google.android.exoplayer2.upstream.cache;

import android.os.ConditionVariable;
import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import com.google.android.exoplayer2.database.DatabaseIOException;
import com.google.android.exoplayer2.upstream.cache.Cache;
import defpackage.ds;
import defpackage.mf;
import defpackage.o80;
import defpackage.p54;
import defpackage.q30;
import defpackage.r30;
import defpackage.s30;
import defpackage.yy1;
import java.io.File;
import java.io.IOException;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Random;

/* JADX INFO: loaded from: classes3.dex */
public final class h implements Cache {
    private static final HashSet<File> l = new HashSet<>();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final File f10172a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b f10173b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final f f10174c;

    @Nullable
    private final d d;
    private final HashMap<String, ArrayList<Cache.a>> e;
    private final Random f;
    private final boolean g;
    private long h;
    private long i;
    private boolean j;
    private Cache.CacheException k;

    class a extends Thread {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ConditionVariable f10175a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(String str, ConditionVariable conditionVariable) {
            super(str);
            this.f10175a = conditionVariable;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            synchronized (h.this) {
                this.f10175a.open();
                h.this.p();
                h.this.f10173b.e();
            }
        }
    }

    public h(File file, b bVar, o80 o80Var) {
        this(file, bVar, o80Var, null, false, false);
    }

    @WorkerThread
    public static void delete(File file, @Nullable o80 o80Var) {
        if (file.exists()) {
            File[] fileArrListFiles = file.listFiles();
            if (fileArrListFiles == null) {
                file.delete();
                return;
            }
            if (o80Var != null) {
                long jR = r(fileArrListFiles);
                if (jR != -1) {
                    try {
                        d.delete(o80Var, jR);
                    } catch (DatabaseIOException unused) {
                        yy1.i("SimpleCache", "Failed to delete file metadata: " + jR);
                    }
                    try {
                        f.delete(o80Var, jR);
                    } catch (DatabaseIOException unused2) {
                        yy1.i("SimpleCache", "Failed to delete file metadata: " + jR);
                    }
                }
            }
            p54.P0(file);
        }
    }

    private void k(i iVar) {
        this.f10174c.m(iVar.f20260a).a(iVar);
        this.i += iVar.f20262c;
        t(iVar);
    }

    private static void m(File file) throws Cache.CacheException {
        if (file.mkdirs() || file.isDirectory()) {
            return;
        }
        String str = "Failed to create cache directory: " + file;
        yy1.c("SimpleCache", str);
        throw new Cache.CacheException(str);
    }

    private static long n(File file) throws IOException {
        long jNextLong = new SecureRandom().nextLong();
        long jAbs = jNextLong == Long.MIN_VALUE ? 0L : Math.abs(jNextLong);
        File file2 = new File(file, Long.toString(jAbs, 16) + ".uid");
        if (file2.createNewFile()) {
            return jAbs;
        }
        throw new IOException("Failed to create UID file: " + file2);
    }

    private i o(String str, long j, long j2) {
        i iVarD;
        e eVarG = this.f10174c.g(str);
        if (eVarG == null) {
            return i.h(str, j, j2);
        }
        while (true) {
            iVarD = eVarG.d(j, j2);
            if (!iVarD.d || iVarD.e.length() == iVarD.f20262c) {
                break;
            }
            y();
        }
        return iVarD;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void p() {
        if (!this.f10172a.exists()) {
            try {
                m(this.f10172a);
            } catch (Cache.CacheException e) {
                this.k = e;
                return;
            }
        }
        File[] fileArrListFiles = this.f10172a.listFiles();
        if (fileArrListFiles == null) {
            String str = "Failed to list cache directory files: " + this.f10172a;
            yy1.c("SimpleCache", str);
            this.k = new Cache.CacheException(str);
            return;
        }
        long jR = r(fileArrListFiles);
        this.h = jR;
        if (jR == -1) {
            try {
                this.h = n(this.f10172a);
            } catch (IOException e2) {
                String str2 = "Failed to create cache UID: " + this.f10172a;
                yy1.d("SimpleCache", str2, e2);
                this.k = new Cache.CacheException(str2, e2);
                return;
            }
        }
        try {
            this.f10174c.n(this.h);
            d dVar = this.d;
            if (dVar != null) {
                dVar.e(this.h);
                Map<String, c> mapB = this.d.b();
                q(this.f10172a, true, fileArrListFiles, mapB);
                this.d.g(mapB.keySet());
            } else {
                q(this.f10172a, true, fileArrListFiles, null);
            }
            this.f10174c.r();
            try {
                this.f10174c.s();
            } catch (IOException e3) {
                yy1.d("SimpleCache", "Storing index file failed", e3);
            }
        } catch (IOException e4) {
            String str3 = "Failed to initialize cache indices: " + this.f10172a;
            yy1.d("SimpleCache", str3, e4);
            this.k = new Cache.CacheException(str3, e4);
        }
    }

    private void q(File file, boolean z, @Nullable File[] fileArr, @Nullable Map<String, c> map) {
        long j;
        long j2;
        if (fileArr == null || fileArr.length == 0) {
            if (z) {
                return;
            }
            file.delete();
            return;
        }
        for (File file2 : fileArr) {
            String name = file2.getName();
            if (z && name.indexOf(46) == -1) {
                q(file2, false, file2.listFiles(), map);
            } else if (!z || (!f.o(name) && !name.endsWith(".uid"))) {
                c cVarRemove = map != null ? map.remove(name) : null;
                if (cVarRemove != null) {
                    j2 = cVarRemove.f10152a;
                    j = cVarRemove.f10153b;
                } else {
                    j = -9223372036854775807L;
                    j2 = -1;
                }
                i iVarF = i.f(file2, j2, j, this.f10174c);
                if (iVarF != null) {
                    k(iVarF);
                } else {
                    file2.delete();
                }
            }
        }
    }

    private static long r(File[] fileArr) {
        int length = fileArr.length;
        for (int i = 0; i < length; i++) {
            File file = fileArr[i];
            String name = file.getName();
            if (name.endsWith(".uid")) {
                try {
                    return w(name);
                } catch (NumberFormatException unused) {
                    yy1.c("SimpleCache", "Malformed UID file: " + file);
                    file.delete();
                }
            }
        }
        return -1L;
    }

    private static synchronized boolean s(File file) {
        return l.add(file.getAbsoluteFile());
    }

    private void t(i iVar) {
        ArrayList<Cache.a> arrayList = this.e.get(iVar.f20260a);
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                arrayList.get(size).f(this, iVar);
            }
        }
        this.f10173b.f(this, iVar);
    }

    private void u(ds dsVar) {
        ArrayList<Cache.a> arrayList = this.e.get(dsVar.f20260a);
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                arrayList.get(size).c(this, dsVar);
            }
        }
        this.f10173b.c(this, dsVar);
    }

    private void v(i iVar, ds dsVar) {
        ArrayList<Cache.a> arrayList = this.e.get(iVar.f20260a);
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                arrayList.get(size).a(this, iVar, dsVar);
            }
        }
        this.f10173b.a(this, iVar, dsVar);
    }

    private static long w(String str) {
        return Long.parseLong(str.substring(0, str.indexOf(46)), 16);
    }

    private void x(ds dsVar) {
        e eVarG = this.f10174c.g(dsVar.f20260a);
        if (eVarG == null || !eVarG.j(dsVar)) {
            return;
        }
        this.i -= dsVar.f20262c;
        if (this.d != null) {
            String name = dsVar.e.getName();
            try {
                this.d.f(name);
            } catch (IOException unused) {
                yy1.i("SimpleCache", "Failed to remove file index entry for: " + name);
            }
        }
        this.f10174c.p(eVarG.f10158b);
        u(dsVar);
    }

    private void y() {
        ArrayList arrayList = new ArrayList();
        Iterator<e> it = this.f10174c.h().iterator();
        while (it.hasNext()) {
            for (i iVar : it.next().e()) {
                if (iVar.e.length() != iVar.f20262c) {
                    arrayList.add(iVar);
                }
            }
        }
        for (int i = 0; i < arrayList.size(); i++) {
            x((ds) arrayList.get(i));
        }
    }

    private i z(String str, i iVar) {
        boolean z;
        if (!this.g) {
            return iVar;
        }
        String name = ((File) mf.e(iVar.e)).getName();
        long j = iVar.f20262c;
        long jCurrentTimeMillis = System.currentTimeMillis();
        d dVar = this.d;
        if (dVar != null) {
            try {
                dVar.h(name, j, jCurrentTimeMillis);
            } catch (IOException unused) {
                yy1.i("SimpleCache", "Failed to update index with new touch timestamp.");
            }
            z = false;
        } else {
            z = true;
        }
        i iVarK = this.f10174c.g(str).k(iVar, jCurrentTimeMillis, z);
        v(iVar, iVarK);
        return iVarK;
    }

    @Override // com.google.android.exoplayer2.upstream.cache.Cache
    public synchronized File a(String str, long j, long j2) throws Cache.CacheException {
        e eVarG;
        File file;
        mf.g(!this.j);
        l();
        eVarG = this.f10174c.g(str);
        mf.e(eVarG);
        mf.g(eVarG.g(j, j2));
        if (!this.f10172a.exists()) {
            m(this.f10172a);
            y();
        }
        this.f10173b.d(this, str, j, j2);
        file = new File(this.f10172a, Integer.toString(this.f.nextInt(10)));
        if (!file.exists()) {
            m(file);
        }
        return i.j(file, eVarG.f10157a, j, System.currentTimeMillis());
    }

    @Override // com.google.android.exoplayer2.upstream.cache.Cache
    public synchronized r30 b(String str) {
        mf.g(!this.j);
        return this.f10174c.j(str);
    }

    @Override // com.google.android.exoplayer2.upstream.cache.Cache
    public synchronized void c(ds dsVar) {
        mf.g(!this.j);
        e eVar = (e) mf.e(this.f10174c.g(dsVar.f20260a));
        eVar.l(dsVar.f20261b);
        this.f10174c.p(eVar.f10158b);
        notifyAll();
    }

    @Override // com.google.android.exoplayer2.upstream.cache.Cache
    @Nullable
    public synchronized ds d(String str, long j, long j2) throws Cache.CacheException {
        mf.g(!this.j);
        l();
        i iVarO = o(str, j, j2);
        if (iVarO.d) {
            return z(str, iVarO);
        }
        if (this.f10174c.m(str).i(j, iVarO.f20262c)) {
            return iVarO;
        }
        return null;
    }

    @Override // com.google.android.exoplayer2.upstream.cache.Cache
    public synchronized void e(ds dsVar) {
        mf.g(!this.j);
        x(dsVar);
    }

    @Override // com.google.android.exoplayer2.upstream.cache.Cache
    public synchronized ds f(String str, long j, long j2) throws InterruptedException, Cache.CacheException {
        ds dsVarD;
        mf.g(!this.j);
        l();
        while (true) {
            dsVarD = d(str, j, j2);
            if (dsVarD == null) {
                wait();
            }
        }
        return dsVarD;
    }

    @Override // com.google.android.exoplayer2.upstream.cache.Cache
    public synchronized void g(File file, long j) throws Cache.CacheException {
        boolean z = true;
        mf.g(!this.j);
        if (file.exists()) {
            if (j == 0) {
                file.delete();
                return;
            }
            i iVar = (i) mf.e(i.g(file, j, this.f10174c));
            e eVar = (e) mf.e(this.f10174c.g(iVar.f20260a));
            mf.g(eVar.g(iVar.f20261b, iVar.f20262c));
            long jA = q30.a(eVar.c());
            if (jA != -1) {
                if (iVar.f20261b + iVar.f20262c > jA) {
                    z = false;
                }
                mf.g(z);
            }
            if (this.d == null) {
                k(iVar);
                this.f10174c.s();
                notifyAll();
                return;
            }
            try {
                this.d.h(file.getName(), iVar.f20262c, iVar.f);
                k(iVar);
                try {
                    this.f10174c.s();
                    notifyAll();
                    return;
                } catch (IOException e) {
                    throw new Cache.CacheException(e);
                }
            } catch (IOException e2) {
                throw new Cache.CacheException(e2);
            }
        }
    }

    @Override // com.google.android.exoplayer2.upstream.cache.Cache
    public synchronized void h(String str, s30 s30Var) throws Cache.CacheException {
        mf.g(!this.j);
        l();
        this.f10174c.e(str, s30Var);
        try {
            this.f10174c.s();
        } catch (IOException e) {
            throw new Cache.CacheException(e);
        }
    }

    public synchronized void l() throws Cache.CacheException {
        Cache.CacheException cacheException = this.k;
        if (cacheException != null) {
            throw cacheException;
        }
    }

    public h(File file, b bVar, @Nullable o80 o80Var, @Nullable byte[] bArr, boolean z, boolean z2) {
        this(file, bVar, new f(o80Var, file, bArr, z, z2), (o80Var == null || z2) ? null : new d(o80Var));
    }

    h(File file, b bVar, f fVar, @Nullable d dVar) {
        if (s(file)) {
            this.f10172a = file;
            this.f10173b = bVar;
            this.f10174c = fVar;
            this.d = dVar;
            this.e = new HashMap<>();
            this.f = new Random();
            this.g = bVar.b();
            this.h = -1L;
            ConditionVariable conditionVariable = new ConditionVariable();
            new a("ExoPlayer:SimpleCacheInit", conditionVariable).start();
            conditionVariable.block();
            return;
        }
        throw new IllegalStateException("Another SimpleCache instance uses the folder: " + file);
    }
}
