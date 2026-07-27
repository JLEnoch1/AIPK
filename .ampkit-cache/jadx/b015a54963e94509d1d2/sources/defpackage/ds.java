package defpackage;

import androidx.annotation.Nullable;
import java.io.File;

/* JADX INFO: loaded from: classes3.dex */
public class ds implements Comparable<ds> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f20260a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f20261b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f20262c;
    public final boolean d;

    @Nullable
    public final File e;
    public final long f;

    public ds(String str, long j, long j2, long j3, @Nullable File file) {
        this.f20260a = str;
        this.f20261b = j;
        this.f20262c = j2;
        this.d = file != null;
        this.e = file;
        this.f = j3;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(ds dsVar) {
        if (!this.f20260a.equals(dsVar.f20260a)) {
            return this.f20260a.compareTo(dsVar.f20260a);
        }
        long j = this.f20261b - dsVar.f20261b;
        if (j == 0) {
            return 0;
        }
        return j < 0 ? -1 : 1;
    }

    public boolean c() {
        return !this.d;
    }

    public boolean d() {
        return this.f20262c == -1;
    }

    public String toString() {
        return "[" + this.f20261b + ", " + this.f20262c + "]";
    }
}
