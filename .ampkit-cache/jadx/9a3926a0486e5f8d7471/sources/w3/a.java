package w3;

/* JADX INFO: loaded from: classes.dex */
final class a implements g {
    a() {
    }

    private static char b(char c6, char c7) {
        if (j.f(c6) && j.f(c7)) {
            return (char) (((c6 - '0') * 10) + (c7 - '0') + 130);
        }
        throw new IllegalArgumentException("not digits: " + c6 + c7);
    }

    @Override // w3.g
    public void a(h hVar) {
        if (j.a(hVar.d(), hVar.f14527d) >= 2) {
            hVar.r(b(hVar.d().charAt(hVar.f14527d), hVar.d().charAt(hVar.f14527d + 1)));
            hVar.f14527d += 2;
            return;
        }
        char c6 = hVar.c();
        int iN = j.n(hVar.d(), hVar.f14527d, c());
        if (iN == c()) {
            if (!j.g(c6)) {
                hVar.r((char) (c6 + 1));
                hVar.f14527d++;
                return;
            } else {
                hVar.r((char) 235);
                hVar.r((char) ((c6 - 128) + 1));
                hVar.f14527d++;
                return;
            }
        }
        if (iN == 1) {
            hVar.r((char) 230);
            hVar.o(1);
            return;
        }
        if (iN == 2) {
            hVar.r((char) 239);
            hVar.o(2);
            return;
        }
        if (iN == 3) {
            hVar.r((char) 238);
            hVar.o(3);
        } else if (iN == 4) {
            hVar.r((char) 240);
            hVar.o(4);
        } else if (iN == 5) {
            hVar.r((char) 231);
            hVar.o(5);
        } else {
            throw new IllegalStateException("Illegal mode: " + iN);
        }
    }

    public int c() {
        return 0;
    }
}
