package u3;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f14035a;

    public c(a aVar) {
        this.f14035a = aVar;
    }

    private int[] b(b bVar) throws e {
        int iF = bVar.f();
        int i6 = 0;
        if (iF == 1) {
            return new int[]{bVar.d(1)};
        }
        int[] iArr = new int[iF];
        for (int i7 = 1; i7 < this.f14035a.f() && i6 < iF; i7++) {
            if (bVar.c(i7) == 0) {
                iArr[i6] = this.f14035a.h(i7);
                i6++;
            }
        }
        if (i6 == iF) {
            return iArr;
        }
        throw new e("Error locator degree does not match number of roots");
    }

    private int[] c(b bVar, int[] iArr) {
        int length = iArr.length;
        int[] iArr2 = new int[length];
        for (int i6 = 0; i6 < length; i6++) {
            int iH = this.f14035a.h(iArr[i6]);
            int iJ = 1;
            for (int i7 = 0; i7 < length; i7++) {
                if (i6 != i7) {
                    int iJ2 = this.f14035a.j(iArr[i7], iH);
                    iJ = this.f14035a.j(iJ, (iJ2 & 1) == 0 ? iJ2 | 1 : iJ2 & (-2));
                }
            }
            iArr2[i6] = this.f14035a.j(bVar.c(iH), this.f14035a.h(iJ));
            if (this.f14035a.d() != 0) {
                iArr2[i6] = this.f14035a.j(iArr2[i6], iH);
            }
        }
        return iArr2;
    }

    private b[] d(b bVar, b bVar2, int i6) throws e {
        if (bVar.f() < bVar2.f()) {
            bVar2 = bVar;
            bVar = bVar2;
        }
        b bVarG = this.f14035a.g();
        b bVarE = this.f14035a.e();
        do {
            b bVar3 = bVar2;
            bVar2 = bVar;
            bVar = bVar3;
            b bVar4 = bVarE;
            b bVar5 = bVarG;
            bVarG = bVar4;
            if (bVar.f() < i6 / 2) {
                int iD = bVarG.d(0);
                if (iD == 0) {
                    throw new e("sigmaTilde(0) was zero");
                }
                int iH = this.f14035a.h(iD);
                return new b[]{bVarG.h(iH), bVar.h(iH)};
            }
            if (bVar.g()) {
                throw new e("r_{i-1} was zero");
            }
            b bVarG2 = this.f14035a.g();
            int iH2 = this.f14035a.h(bVar.d(bVar.f()));
            while (bVar2.f() >= bVar.f() && !bVar2.g()) {
                int iF = bVar2.f() - bVar.f();
                int iJ = this.f14035a.j(bVar2.d(bVar2.f()), iH2);
                bVarG2 = bVarG2.a(this.f14035a.b(iF, iJ));
                bVar2 = bVar2.a(bVar.j(iF, iJ));
            }
            bVarE = bVarG2.i(bVarG).a(bVar5);
        } while (bVar2.f() < bVar.f());
        throw new IllegalStateException("Division algorithm failed to reduce polynomial?");
    }

    public void a(int[] iArr, int i6) throws e {
        b bVar = new b(this.f14035a, iArr);
        int[] iArr2 = new int[i6];
        boolean z5 = true;
        for (int i7 = 0; i7 < i6; i7++) {
            a aVar = this.f14035a;
            int iC = bVar.c(aVar.c(aVar.d() + i7));
            iArr2[(i6 - 1) - i7] = iC;
            if (iC != 0) {
                z5 = false;
            }
        }
        if (z5) {
            return;
        }
        b[] bVarArrD = d(this.f14035a.b(i6, 1), new b(this.f14035a, iArr2), i6);
        b bVar2 = bVarArrD[0];
        b bVar3 = bVarArrD[1];
        int[] iArrB = b(bVar2);
        int[] iArrC = c(bVar3, iArrB);
        for (int i8 = 0; i8 < iArrB.length; i8++) {
            int length = (iArr.length - 1) - this.f14035a.i(iArrB[i8]);
            if (length < 0) {
                throw new e("Bad error location");
            }
            iArr[length] = a.a(iArr[length], iArrC[i8]);
        }
    }
}
