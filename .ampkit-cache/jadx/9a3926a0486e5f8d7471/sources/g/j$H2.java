package g;

import f.InterfaceC0257j$e;
import java.util.Arrays;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
class j$H2 extends j$J2 implements f.j$E {
    j$H2() {
    }

    j$H2(int i6) {
        super(i6);
    }

    @Override // g.j$J2
    protected final Object[] A() {
        return new long[8][];
    }

    @Override // g.j$J2, java.lang.Iterable
    /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
    public e.j$F spliterator() {
        return new j$G2(this, 0, this.f10349c, 0, this.f10348b);
    }

    public final void b(InterfaceC0257j$e interfaceC0257j$e) {
        if (interfaceC0257j$e instanceof f.j$E) {
            l((f.j$E) interfaceC0257j$e);
        } else {
            if (j$A3.f10159a) {
                j$A3.a(getClass(), "{0} calling SpinedBuffer.OfLong.forEach(Consumer)");
                throw null;
            }
            spliterator().b(interfaceC0257j$e);
        }
    }

    @Override // f.j$E
    public void f(long j6) {
        B();
        long[] jArr = (long[]) this.f10219e;
        int i6 = this.f10348b;
        this.f10348b = i6 + 1;
        jArr[i6] = j6;
    }

    @Override // g.j$J2
    public final Object g(int i6) {
        return new long[i6];
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return e.j$X.h(spliterator());
    }

    public final String toString() {
        long[] jArr = (long[]) k();
        return jArr.length < 200 ? String.format("%s[length=%d, chunks=%d]%s", getClass().getSimpleName(), Integer.valueOf(jArr.length), Integer.valueOf(this.f10349c), Arrays.toString(jArr)) : String.format("%s[length=%d, chunks=%d]%s...", getClass().getSimpleName(), Integer.valueOf(jArr.length), Integer.valueOf(this.f10349c), Arrays.toString(Arrays.copyOf(jArr, 200)));
    }

    @Override // g.j$J2
    protected final void w(Object obj, int i6, int i7, Object obj2) {
        long[] jArr = (long[]) obj;
        f.j$E j_e = (f.j$E) obj2;
        while (i6 < i7) {
            j_e.f(jArr[i6]);
            i6++;
        }
    }

    @Override // g.j$J2
    protected final int x(Object obj) {
        return ((long[]) obj).length;
    }
}
