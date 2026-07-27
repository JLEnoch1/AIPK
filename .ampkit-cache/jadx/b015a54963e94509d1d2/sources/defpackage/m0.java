package defpackage;

import defpackage.o0;
import java.util.Arrays;
import kotlin.Result;

/* JADX INFO: loaded from: classes5.dex */
public abstract class m0<S extends o0<?>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private S[] f24060a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f24061b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f24062c;
    private sq3 d;

    protected final S e() {
        S s;
        sq3 sq3Var;
        synchronized (this) {
            S[] sArr = this.f24060a;
            if (sArr == null) {
                sArr = (S[]) h(2);
                this.f24060a = sArr;
            } else if (this.f24061b >= sArr.length) {
                Object[] objArrCopyOf = Arrays.copyOf(sArr, sArr.length * 2);
                pn1.e(objArrCopyOf, "copyOf(this, newSize)");
                this.f24060a = (S[]) ((o0[]) objArrCopyOf);
                sArr = (S[]) ((o0[]) objArrCopyOf);
            }
            int i = this.f24062c;
            do {
                s = sArr[i];
                if (s == null) {
                    s = (S) g();
                    sArr[i] = s;
                }
                i++;
                if (i >= sArr.length) {
                    i = 0;
                }
            } while (!s.a(this));
            this.f24062c = i;
            this.f24061b++;
            sq3Var = this.d;
        }
        if (sq3Var != null) {
            sq3Var.X(1);
        }
        return s;
    }

    public final fp3<Integer> f() {
        sq3 sq3Var;
        synchronized (this) {
            sq3Var = this.d;
            if (sq3Var == null) {
                sq3Var = new sq3(this.f24061b);
                this.d = sq3Var;
            }
        }
        return sq3Var;
    }

    protected abstract S g();

    protected abstract S[] h(int i);

    protected final void j(S s) {
        sq3 sq3Var;
        int i;
        o40<k34>[] o40VarArrB;
        synchronized (this) {
            int i2 = this.f24061b - 1;
            this.f24061b = i2;
            sq3Var = this.d;
            if (i2 == 0) {
                this.f24062c = 0;
            }
            o40VarArrB = s.b(this);
        }
        for (o40<k34> o40Var : o40VarArrB) {
            if (o40Var != null) {
                Result.a aVar = Result.Companion;
                o40Var.resumeWith(Result.m788constructorimpl(k34.f23233a));
            }
        }
        if (sq3Var != null) {
            sq3Var.X(-1);
        }
    }

    protected final int k() {
        return this.f24061b;
    }

    protected final S[] l() {
        return this.f24060a;
    }
}
