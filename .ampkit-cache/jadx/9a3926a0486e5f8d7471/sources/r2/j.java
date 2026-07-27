package r2;

import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public abstract class j implements Comparable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f13204a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f13205b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f13206c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f13207d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final File f13208e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f13209f;

    public j(String str, long j6, long j7, long j8, File file) {
        this.f13204a = str;
        this.f13205b = j6;
        this.f13206c = j7;
        this.f13207d = file != null;
        this.f13208e = file;
        this.f13209f = j8;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(j jVar) {
        if (!this.f13204a.equals(jVar.f13204a)) {
            return this.f13204a.compareTo(jVar.f13204a);
        }
        long j6 = this.f13205b - jVar.f13205b;
        if (j6 == 0) {
            return 0;
        }
        return j6 < 0 ? -1 : 1;
    }

    public boolean b() {
        return !this.f13207d;
    }

    public boolean c() {
        return this.f13206c == -1;
    }

    public String toString() {
        long j6 = this.f13205b;
        long j7 = this.f13206c;
        StringBuilder sb = new StringBuilder(44);
        sb.append("[");
        sb.append(j6);
        sb.append(", ");
        sb.append(j7);
        sb.append("]");
        return sb.toString();
    }
}
