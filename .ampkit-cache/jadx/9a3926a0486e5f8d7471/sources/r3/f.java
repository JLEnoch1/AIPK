package r3;

import java.util.Iterator;
import java.util.LinkedList;

/* JADX INFO: loaded from: classes.dex */
final class f {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static final f f13276e = new f(g.f13281b, 0, 0, 0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f13277a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final g f13278b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f13279c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f13280d;

    private f(g gVar, int i6, int i7, int i8) {
        this.f13278b = gVar;
        this.f13277a = i6;
        this.f13279c = i7;
        this.f13280d = i8;
    }

    f a(int i6) {
        g gVarA = this.f13278b;
        int i7 = this.f13277a;
        int i8 = this.f13280d;
        if (i7 == 4 || i7 == 2) {
            int i9 = d.f13269c[i7][0];
            int i10 = 65535 & i9;
            int i11 = i9 >> 16;
            gVarA = gVarA.a(i10, i11);
            i8 += i11;
            i7 = 0;
        }
        int i12 = this.f13279c;
        f fVar = new f(gVarA, i7, i12 + 1, i8 + ((i12 == 0 || i12 == 31) ? 18 : i12 == 62 ? 9 : 8));
        return fVar.f13279c == 2078 ? fVar.b(i6 + 1) : fVar;
    }

    f b(int i6) {
        int i7 = this.f13279c;
        return i7 == 0 ? this : new f(this.f13278b.b(i6 - i7, i7), this.f13277a, 0, this.f13280d);
    }

    int c() {
        return this.f13279c;
    }

    int d() {
        return this.f13280d;
    }

    int e() {
        return this.f13277a;
    }

    boolean f(f fVar) {
        int i6;
        int i7 = this.f13280d + (d.f13269c[this.f13277a][fVar.f13277a] >> 16);
        int i8 = fVar.f13279c;
        if (i8 > 0 && ((i6 = this.f13279c) == 0 || i6 > i8)) {
            i7 += 10;
        }
        return i7 <= fVar.f13280d;
    }

    f g(int i6, int i7) {
        int i8 = this.f13280d;
        g gVarA = this.f13278b;
        int i9 = this.f13277a;
        if (i6 != i9) {
            int i10 = d.f13269c[i9][i6];
            int i11 = 65535 & i10;
            int i12 = i10 >> 16;
            gVarA = gVarA.a(i11, i12);
            i8 += i12;
        }
        int i13 = i6 == 2 ? 4 : 5;
        return new f(gVarA.a(i7, i13), i6, 0, i8 + i13);
    }

    f h(int i6, int i7) {
        g gVar = this.f13278b;
        int i8 = this.f13277a;
        int i9 = i8 == 2 ? 4 : 5;
        return new f(gVar.a(d.f13271e[i8][i6], i9).a(i7, 5), this.f13277a, 0, this.f13280d + i9 + 5);
    }

    s3.a i(byte[] bArr) {
        LinkedList linkedList = new LinkedList();
        for (g gVarD = b(bArr.length).f13278b; gVarD != null; gVarD = gVarD.d()) {
            linkedList.addFirst(gVarD);
        }
        s3.a aVar = new s3.a();
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            ((g) it.next()).c(aVar, bArr);
        }
        return aVar;
    }

    public String toString() {
        return String.format("%s bits=%d bytes=%d", d.f13268b[this.f13277a], Integer.valueOf(this.f13280d), Integer.valueOf(this.f13279c));
    }
}
