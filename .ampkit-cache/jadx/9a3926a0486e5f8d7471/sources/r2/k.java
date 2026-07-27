package r2;

import java.io.File;
import java.util.ArrayList;
import java.util.TreeSet;

/* JADX INFO: loaded from: classes.dex */
final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f13210a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f13211b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final TreeSet f13212c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final ArrayList f13213d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private p f13214e;

    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f13215a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f13216b;

        public a(long j6, long j7) {
            this.f13215a = j6;
            this.f13216b = j7;
        }

        public boolean a(long j6, long j7) {
            long j8 = this.f13216b;
            if (j8 == -1) {
                return j6 >= this.f13215a;
            }
            if (j7 == -1) {
                return false;
            }
            long j9 = this.f13215a;
            return j9 <= j6 && j6 + j7 <= j9 + j8;
        }

        public boolean b(long j6, long j7) {
            long j8 = this.f13215a;
            if (j8 > j6) {
                return j7 == -1 || j6 + j7 > j8;
            }
            long j9 = this.f13216b;
            return j9 == -1 || j8 + j9 > j6;
        }
    }

    public k(int i6, String str) {
        this(i6, str, p.f13237c);
    }

    public void a(t tVar) {
        this.f13212c.add(tVar);
    }

    public boolean b(o oVar) {
        this.f13214e = this.f13214e.e(oVar);
        return !r2.equals(r0);
    }

    public p c() {
        return this.f13214e;
    }

    public t d(long j6, long j7) {
        t tVarH = t.h(this.f13211b, j6);
        t tVar = (t) this.f13212c.floor(tVarH);
        if (tVar != null && tVar.f13205b + tVar.f13206c > j6) {
            return tVar;
        }
        t tVar2 = (t) this.f13212c.ceiling(tVarH);
        if (tVar2 != null) {
            long j8 = tVar2.f13205b - j6;
            j7 = j7 == -1 ? j8 : Math.min(j8, j7);
        }
        return t.g(this.f13211b, j6, j7);
    }

    public TreeSet e() {
        return this.f13212c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || k.class != obj.getClass()) {
            return false;
        }
        k kVar = (k) obj;
        return this.f13210a == kVar.f13210a && this.f13211b.equals(kVar.f13211b) && this.f13212c.equals(kVar.f13212c) && this.f13214e.equals(kVar.f13214e);
    }

    public boolean f() {
        return this.f13212c.isEmpty();
    }

    public boolean g(long j6, long j7) {
        for (int i6 = 0; i6 < this.f13213d.size(); i6++) {
            if (((a) this.f13213d.get(i6)).a(j6, j7)) {
                return true;
            }
        }
        return false;
    }

    public boolean h() {
        return this.f13213d.isEmpty();
    }

    public int hashCode() {
        return (((this.f13210a * 31) + this.f13211b.hashCode()) * 31) + this.f13214e.hashCode();
    }

    public boolean i(long j6, long j7) {
        for (int i6 = 0; i6 < this.f13213d.size(); i6++) {
            if (((a) this.f13213d.get(i6)).b(j6, j7)) {
                return false;
            }
        }
        this.f13213d.add(new a(j6, j7));
        return true;
    }

    public boolean j(j jVar) {
        if (!this.f13212c.remove(jVar)) {
            return false;
        }
        File file = jVar.f13208e;
        if (file == null) {
            return true;
        }
        file.delete();
        return true;
    }

    public t k(t tVar, long j6, boolean z5) {
        com.google.android.exoplayer2.util.a.g(this.f13212c.remove(tVar));
        File file = (File) com.google.android.exoplayer2.util.a.e(tVar.f13208e);
        if (z5) {
            File fileI = t.i((File) com.google.android.exoplayer2.util.a.e(file.getParentFile()), this.f13210a, tVar.f13205b, j6);
            if (file.renameTo(fileI)) {
                file = fileI;
            } else {
                String strValueOf = String.valueOf(file);
                String strValueOf2 = String.valueOf(fileI);
                StringBuilder sb = new StringBuilder(strValueOf.length() + 21 + strValueOf2.length());
                sb.append("Failed to rename ");
                sb.append(strValueOf);
                sb.append(" to ");
                sb.append(strValueOf2);
                com.google.android.exoplayer2.util.n.h("CachedContent", sb.toString());
            }
        }
        t tVarD = tVar.d(file, j6);
        this.f13212c.add(tVarD);
        return tVarD;
    }

    public void l(long j6) {
        for (int i6 = 0; i6 < this.f13213d.size(); i6++) {
            if (((a) this.f13213d.get(i6)).f13215a == j6) {
                this.f13213d.remove(i6);
                return;
            }
        }
        throw new IllegalStateException();
    }

    public k(int i6, String str, p pVar) {
        this.f13210a = i6;
        this.f13211b = str;
        this.f13214e = pVar;
        this.f13212c = new TreeSet();
        this.f13213d = new ArrayList();
    }
}
