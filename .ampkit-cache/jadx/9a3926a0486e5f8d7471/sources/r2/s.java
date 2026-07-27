package r2;

import android.os.ConditionVariable;
import java.io.File;
import java.io.IOException;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.NavigableSet;
import java.util.Random;
import java.util.TreeSet;
import r2.a;

/* JADX INFO: loaded from: classes.dex */
public final class s implements r2.a {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final HashSet f13243l = new HashSet();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final File f13244a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final d f13245b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final l f13246c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final f f13247d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final HashMap f13248e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Random f13249f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final boolean f13250g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f13251h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f13252i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f13253j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private a.C0209a f13254k;

    class a extends Thread {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ConditionVariable f13255a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(String str, ConditionVariable conditionVariable) {
            super(str);
            this.f13255a = conditionVariable;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            synchronized (s.this) {
                this.f13255a.open();
                s.this.p();
                s.this.f13245b.c();
            }
        }
    }

    s(File file, d dVar, l lVar, f fVar) {
        if (!s(file)) {
            String strValueOf = String.valueOf(file);
            StringBuilder sb = new StringBuilder(strValueOf.length() + 46);
            sb.append("Another SimpleCache instance uses the folder: ");
            sb.append(strValueOf);
            throw new IllegalStateException(sb.toString());
        }
        this.f13244a = file;
        this.f13245b = dVar;
        this.f13246c = lVar;
        this.f13247d = fVar;
        this.f13248e = new HashMap();
        this.f13249f = new Random();
        this.f13250g = dVar.d();
        this.f13251h = -1L;
        ConditionVariable conditionVariable = new ConditionVariable();
        new a("ExoPlayer:SimpleCacheInit", conditionVariable).start();
        conditionVariable.block();
    }

    private void k(t tVar) {
        this.f13246c.m(tVar.f13204a).a(tVar);
        this.f13252i += tVar.f13206c;
        t(tVar);
    }

    private static long m(File file) throws IOException {
        long jNextLong = new SecureRandom().nextLong();
        long jAbs = jNextLong == Long.MIN_VALUE ? 0L : Math.abs(jNextLong);
        String strValueOf = String.valueOf(Long.toString(jAbs, 16));
        File file2 = new File(file, ".uid".length() != 0 ? strValueOf.concat(".uid") : new String(strValueOf));
        if (file2.createNewFile()) {
            return jAbs;
        }
        String strValueOf2 = String.valueOf(file2);
        StringBuilder sb = new StringBuilder(strValueOf2.length() + 27);
        sb.append("Failed to create UID file: ");
        sb.append(strValueOf2);
        throw new IOException(sb.toString());
    }

    private t o(String str, long j6, long j7) {
        t tVarD;
        k kVarG = this.f13246c.g(str);
        if (kVarG == null) {
            return t.g(str, j6, j7);
        }
        while (true) {
            tVarD = kVarG.d(j6, j7);
            if (!tVarD.f13207d || tVarD.f13208e.length() == tVarD.f13206c) {
                break;
            }
            y();
        }
        return tVarD;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00b0 A[Catch: IOException -> 0x00e2, TryCatch #0 {IOException -> 0x00e2, blocks: (B:18:0x00a4, B:20:0x00b0, B:21:0x00ca), top: B:30:0x00a4 }] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00ca A[Catch: IOException -> 0x00e2, TRY_LEAVE, TryCatch #0 {IOException -> 0x00e2, blocks: (B:18:0x00a4, B:20:0x00b0, B:21:0x00ca), top: B:30:0x00a4 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void p() {
        a.C0209a c0209a;
        f fVar;
        if (this.f13244a.exists() || this.f13244a.mkdirs()) {
            File[] fileArrListFiles = this.f13244a.listFiles();
            if (fileArrListFiles == null) {
                String strValueOf = String.valueOf(this.f13244a);
                StringBuilder sb = new StringBuilder(strValueOf.length() + 38);
                sb.append("Failed to list cache directory files: ");
                sb.append(strValueOf);
                String string = sb.toString();
                com.google.android.exoplayer2.util.n.c("SimpleCache", string);
                c0209a = new a.C0209a(string);
            } else {
                long jR = r(fileArrListFiles);
                this.f13251h = jR;
                if (jR != -1) {
                    this.f13246c.n(this.f13251h);
                    fVar = this.f13247d;
                    if (fVar == null) {
                    }
                    this.f13246c.r();
                    this.f13246c.s();
                    return;
                }
                try {
                    this.f13251h = m(this.f13244a);
                    try {
                        this.f13246c.n(this.f13251h);
                        fVar = this.f13247d;
                        if (fVar == null) {
                            fVar.e(this.f13251h);
                            Map mapB = this.f13247d.b();
                            q(this.f13244a, true, fileArrListFiles, mapB);
                            this.f13247d.g(mapB.keySet());
                        } else {
                            q(this.f13244a, true, fileArrListFiles, null);
                        }
                        this.f13246c.r();
                        try {
                            this.f13246c.s();
                            return;
                        } catch (IOException e6) {
                            com.google.android.exoplayer2.util.n.d("SimpleCache", "Storing index file failed", e6);
                            return;
                        }
                    } catch (IOException e7) {
                        String strValueOf2 = String.valueOf(this.f13244a);
                        StringBuilder sb2 = new StringBuilder(strValueOf2.length() + 36);
                        sb2.append("Failed to initialize cache indices: ");
                        sb2.append(strValueOf2);
                        String string2 = sb2.toString();
                        com.google.android.exoplayer2.util.n.d("SimpleCache", string2, e7);
                        c0209a = new a.C0209a(string2, e7);
                    }
                } catch (IOException e8) {
                    String strValueOf3 = String.valueOf(this.f13244a);
                    StringBuilder sb3 = new StringBuilder(strValueOf3.length() + 28);
                    sb3.append("Failed to create cache UID: ");
                    sb3.append(strValueOf3);
                    String string3 = sb3.toString();
                    com.google.android.exoplayer2.util.n.d("SimpleCache", string3, e8);
                    c0209a = new a.C0209a(string3, e8);
                }
            }
        } else {
            String strValueOf4 = String.valueOf(this.f13244a);
            StringBuilder sb4 = new StringBuilder(strValueOf4.length() + 34);
            sb4.append("Failed to create cache directory: ");
            sb4.append(strValueOf4);
            String string4 = sb4.toString();
            com.google.android.exoplayer2.util.n.c("SimpleCache", string4);
            c0209a = new a.C0209a(string4);
        }
        this.f13254k = c0209a;
    }

    private void q(File file, boolean z5, File[] fileArr, Map map) {
        long j6;
        long j7;
        if (fileArr == null || fileArr.length == 0) {
            if (z5) {
                return;
            }
            file.delete();
            return;
        }
        for (File file2 : fileArr) {
            String name = file2.getName();
            if (z5 && name.indexOf(46) == -1) {
                q(file2, false, file2.listFiles(), map);
            } else if (!z5 || (!l.o(name) && !name.endsWith(".uid"))) {
                e eVar = map != null ? (e) map.remove(name) : null;
                if (eVar != null) {
                    j7 = eVar.f13198a;
                    j6 = eVar.f13199b;
                } else {
                    j6 = -9223372036854775807L;
                    j7 = -1;
                }
                t tVarE = t.e(file2, j7, j6, this.f13246c);
                if (tVarE != null) {
                    k(tVarE);
                } else {
                    file2.delete();
                }
            }
        }
    }

    private static long r(File[] fileArr) {
        int length = fileArr.length;
        for (int i6 = 0; i6 < length; i6++) {
            File file = fileArr[i6];
            String name = file.getName();
            if (name.endsWith(".uid")) {
                try {
                    return w(name);
                } catch (NumberFormatException unused) {
                    String strValueOf = String.valueOf(file);
                    StringBuilder sb = new StringBuilder(strValueOf.length() + 20);
                    sb.append("Malformed UID file: ");
                    sb.append(strValueOf);
                    com.google.android.exoplayer2.util.n.c("SimpleCache", sb.toString());
                    file.delete();
                }
            }
        }
        return -1L;
    }

    private static synchronized boolean s(File file) {
        return f13243l.add(file.getAbsoluteFile());
    }

    private void t(t tVar) {
        ArrayList arrayList = (ArrayList) this.f13248e.get(tVar.f13204a);
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                ((a.b) arrayList.get(size)).a(this, tVar);
            }
        }
        this.f13245b.a(this, tVar);
    }

    private void u(j jVar) {
        ArrayList arrayList = (ArrayList) this.f13248e.get(jVar.f13204a);
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                ((a.b) arrayList.get(size)).b(this, jVar);
            }
        }
        this.f13245b.b(this, jVar);
    }

    private void v(t tVar, j jVar) {
        ArrayList arrayList = (ArrayList) this.f13248e.get(tVar.f13204a);
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                ((a.b) arrayList.get(size)).e(this, tVar, jVar);
            }
        }
        this.f13245b.e(this, tVar, jVar);
    }

    private static long w(String str) {
        return Long.parseLong(str.substring(0, str.indexOf(46)), 16);
    }

    private void x(j jVar) {
        k kVarG = this.f13246c.g(jVar.f13204a);
        if (kVarG == null || !kVarG.j(jVar)) {
            return;
        }
        this.f13252i -= jVar.f13206c;
        if (this.f13247d != null) {
            String name = jVar.f13208e.getName();
            try {
                this.f13247d.f(name);
            } catch (IOException unused) {
                String strValueOf = String.valueOf(name);
                com.google.android.exoplayer2.util.n.h("SimpleCache", strValueOf.length() != 0 ? "Failed to remove file index entry for: ".concat(strValueOf) : new String("Failed to remove file index entry for: "));
            }
        }
        this.f13246c.p(kVarG.f13211b);
        u(jVar);
    }

    private void y() {
        ArrayList arrayList = new ArrayList();
        Iterator it = this.f13246c.h().iterator();
        while (it.hasNext()) {
            for (j jVar : ((k) it.next()).e()) {
                if (jVar.f13208e.length() != jVar.f13206c) {
                    arrayList.add(jVar);
                }
            }
        }
        for (int i6 = 0; i6 < arrayList.size(); i6++) {
            x((j) arrayList.get(i6));
        }
    }

    private t z(String str, t tVar) {
        boolean z5;
        if (!this.f13250g) {
            return tVar;
        }
        String name = ((File) com.google.android.exoplayer2.util.a.e(tVar.f13208e)).getName();
        long j6 = tVar.f13206c;
        long jCurrentTimeMillis = System.currentTimeMillis();
        f fVar = this.f13247d;
        if (fVar != null) {
            try {
                fVar.h(name, j6, jCurrentTimeMillis);
            } catch (IOException unused) {
                com.google.android.exoplayer2.util.n.h("SimpleCache", "Failed to update index with new touch timestamp.");
            }
            z5 = false;
        } else {
            z5 = true;
        }
        t tVarK = this.f13246c.g(str).k(tVar, jCurrentTimeMillis, z5);
        v(tVar, tVarK);
        return tVarK;
    }

    @Override // r2.a
    public synchronized File a(String str, long j6, long j7) {
        k kVarG;
        File file;
        com.google.android.exoplayer2.util.a.g(!this.f13253j);
        l();
        kVarG = this.f13246c.g(str);
        com.google.android.exoplayer2.util.a.e(kVarG);
        com.google.android.exoplayer2.util.a.g(kVarG.g(j6, j7));
        if (!this.f13244a.exists()) {
            this.f13244a.mkdirs();
            y();
        }
        this.f13245b.f(this, str, j6, j7);
        file = new File(this.f13244a, Integer.toString(this.f13249f.nextInt(10)));
        if (!file.exists()) {
            file.mkdir();
        }
        return t.i(file, kVarG.f13210a, j6, System.currentTimeMillis());
    }

    @Override // r2.a
    public synchronized void b(File file, long j6) {
        boolean z5 = true;
        com.google.android.exoplayer2.util.a.g(!this.f13253j);
        if (file.exists()) {
            if (j6 == 0) {
                file.delete();
                return;
            }
            t tVar = (t) com.google.android.exoplayer2.util.a.e(t.f(file, j6, this.f13246c));
            k kVar = (k) com.google.android.exoplayer2.util.a.e(this.f13246c.g(tVar.f13204a));
            com.google.android.exoplayer2.util.a.g(kVar.g(tVar.f13205b, tVar.f13206c));
            long jA = m.a(kVar.c());
            if (jA != -1) {
                if (tVar.f13205b + tVar.f13206c > jA) {
                    z5 = false;
                }
                com.google.android.exoplayer2.util.a.g(z5);
            }
            if (this.f13247d == null) {
                k(tVar);
                this.f13246c.s();
                notifyAll();
                return;
            }
            try {
                this.f13247d.h(file.getName(), tVar.f13206c, tVar.f13209f);
                k(tVar);
                try {
                    this.f13246c.s();
                    notifyAll();
                    return;
                } catch (IOException e6) {
                    throw new a.C0209a(e6);
                }
            } catch (IOException e7) {
                throw new a.C0209a(e7);
            }
        }
    }

    @Override // r2.a
    public synchronized void c(j jVar) {
        com.google.android.exoplayer2.util.a.g(!this.f13253j);
        k kVar = (k) com.google.android.exoplayer2.util.a.e(this.f13246c.g(jVar.f13204a));
        kVar.l(jVar.f13205b);
        this.f13246c.p(kVar.f13211b);
        notifyAll();
    }

    @Override // r2.a
    public synchronized n d(String str) {
        com.google.android.exoplayer2.util.a.g(!this.f13253j);
        return this.f13246c.j(str);
    }

    @Override // r2.a
    public synchronized j e(String str, long j6, long j7) {
        com.google.android.exoplayer2.util.a.g(!this.f13253j);
        l();
        t tVarO = o(str, j6, j7);
        if (tVarO.f13207d) {
            return z(str, tVarO);
        }
        if (this.f13246c.m(str).i(j6, tVarO.f13206c)) {
            return tVarO;
        }
        return null;
    }

    @Override // r2.a
    public synchronized void f(j jVar) {
        com.google.android.exoplayer2.util.a.g(!this.f13253j);
        x(jVar);
    }

    @Override // r2.a
    public synchronized void g(String str, o oVar) {
        com.google.android.exoplayer2.util.a.g(!this.f13253j);
        l();
        this.f13246c.e(str, oVar);
        try {
            this.f13246c.s();
        } catch (IOException e6) {
            throw new a.C0209a(e6);
        }
    }

    @Override // r2.a
    public synchronized j h(String str, long j6, long j7) {
        j jVarE;
        com.google.android.exoplayer2.util.a.g(!this.f13253j);
        l();
        while (true) {
            jVarE = e(str, j6, j7);
            if (jVarE == null) {
                wait();
            }
        }
        return jVarE;
    }

    public synchronized void l() {
        a.C0209a c0209a = this.f13254k;
        if (c0209a != null) {
            throw c0209a;
        }
    }

    public synchronized NavigableSet n(String str) {
        k kVarG;
        com.google.android.exoplayer2.util.a.g(!this.f13253j);
        kVarG = this.f13246c.g(str);
        return (kVarG == null || kVarG.f()) ? new TreeSet() : new TreeSet((Collection) kVarG.e());
    }

    public s(File file, d dVar, z0.b bVar) {
        this(file, dVar, bVar, null, false, false);
    }

    public s(File file, d dVar, z0.b bVar, byte[] bArr, boolean z5, boolean z6) {
        this(file, dVar, new l(bVar, file, bArr, z5, z6), (bVar == null || z6) ? null : new f(bVar));
    }
}
