package com.google.android.exoplayer2.upstream.cache;

import androidx.annotation.Nullable;
import defpackage.de0;
import defpackage.ds;
import defpackage.mf;
import defpackage.s30;
import defpackage.yy1;
import java.io.File;
import java.util.ArrayList;
import java.util.TreeSet;

/* JADX INFO: loaded from: classes3.dex */
final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f10157a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f10158b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final TreeSet<i> f10159c;
    private final ArrayList<a> d;
    private de0 e;

    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f10160a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f10161b;

        public a(long j, long j2) {
            this.f10160a = j;
            this.f10161b = j2;
        }

        public boolean a(long j, long j2) {
            long j3 = this.f10161b;
            if (j3 == -1) {
                return j >= this.f10160a;
            }
            if (j2 == -1) {
                return false;
            }
            long j4 = this.f10160a;
            return j4 <= j && j + j2 <= j4 + j3;
        }

        public boolean b(long j, long j2) {
            long j3 = this.f10160a;
            if (j3 > j) {
                return j2 == -1 || j + j2 > j3;
            }
            long j4 = this.f10161b;
            return j4 == -1 || j3 + j4 > j;
        }
    }

    public e(int i, String str) {
        this(i, str, de0.f20115c);
    }

    public void a(i iVar) {
        this.f10159c.add(iVar);
    }

    public boolean b(s30 s30Var) {
        this.e = this.e.d(s30Var);
        return !r2.equals(r0);
    }

    public de0 c() {
        return this.e;
    }

    public i d(long j, long j2) {
        i iVarI = i.i(this.f10158b, j);
        i iVarFloor = this.f10159c.floor(iVarI);
        if (iVarFloor != null && iVarFloor.f20261b + iVarFloor.f20262c > j) {
            return iVarFloor;
        }
        i iVarCeiling = this.f10159c.ceiling(iVarI);
        if (iVarCeiling != null) {
            long j3 = iVarCeiling.f20261b - j;
            j2 = j2 == -1 ? j3 : Math.min(j3, j2);
        }
        return i.h(this.f10158b, j, j2);
    }

    public TreeSet<i> e() {
        return this.f10159c;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || e.class != obj.getClass()) {
            return false;
        }
        e eVar = (e) obj;
        return this.f10157a == eVar.f10157a && this.f10158b.equals(eVar.f10158b) && this.f10159c.equals(eVar.f10159c) && this.e.equals(eVar.e);
    }

    public boolean f() {
        return this.f10159c.isEmpty();
    }

    public boolean g(long j, long j2) {
        for (int i = 0; i < this.d.size(); i++) {
            if (this.d.get(i).a(j, j2)) {
                return true;
            }
        }
        return false;
    }

    public boolean h() {
        return this.d.isEmpty();
    }

    public int hashCode() {
        return (((this.f10157a * 31) + this.f10158b.hashCode()) * 31) + this.e.hashCode();
    }

    public boolean i(long j, long j2) {
        for (int i = 0; i < this.d.size(); i++) {
            if (this.d.get(i).b(j, j2)) {
                return false;
            }
        }
        this.d.add(new a(j, j2));
        return true;
    }

    public boolean j(ds dsVar) {
        if (!this.f10159c.remove(dsVar)) {
            return false;
        }
        File file = dsVar.e;
        if (file == null) {
            return true;
        }
        file.delete();
        return true;
    }

    public i k(i iVar, long j, boolean z) {
        mf.g(this.f10159c.remove(iVar));
        File file = (File) mf.e(iVar.e);
        if (z) {
            File fileJ = i.j((File) mf.e(file.getParentFile()), this.f10157a, iVar.f20261b, j);
            if (file.renameTo(fileJ)) {
                file = fileJ;
            } else {
                yy1.i("CachedContent", "Failed to rename " + file + " to " + fileJ);
            }
        }
        i iVarE = iVar.e(file, j);
        this.f10159c.add(iVarE);
        return iVarE;
    }

    public void l(long j) {
        for (int i = 0; i < this.d.size(); i++) {
            if (this.d.get(i).f10160a == j) {
                this.d.remove(i);
                return;
            }
        }
        throw new IllegalStateException();
    }

    public e(int i, String str, de0 de0Var) {
        this.f10157a = i;
        this.f10158b = str;
        this.e = de0Var;
        this.f10159c = new TreeSet<>();
        this.d = new ArrayList<>();
    }
}
