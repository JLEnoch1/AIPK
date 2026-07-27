package w3;

/* JADX INFO: loaded from: classes.dex */
class c implements g {
    c() {
    }

    private int b(h hVar, StringBuilder sb, StringBuilder sb2, int i6) {
        int length = sb.length();
        sb.delete(length - i6, length);
        hVar.f14527d--;
        int iC = c(hVar.c(), sb2);
        hVar.k();
        return iC;
    }

    private static String d(CharSequence charSequence, int i6) {
        int iCharAt = (charSequence.charAt(i6) * 1600) + (charSequence.charAt(i6 + 1) * '(') + charSequence.charAt(i6 + 2) + 1;
        return new String(new char[]{(char) (iCharAt / 256), (char) (iCharAt % 256)});
    }

    static void g(h hVar, StringBuilder sb) {
        hVar.s(d(sb, 0));
        sb.delete(0, 3);
    }

    @Override // w3.g
    public void a(h hVar) {
        StringBuilder sb = new StringBuilder();
        while (true) {
            if (!hVar.i()) {
                break;
            }
            char c6 = hVar.c();
            hVar.f14527d++;
            int iC = c(c6, sb);
            int iA = hVar.a() + ((sb.length() / 3) << 1);
            hVar.q(iA);
            int iA2 = hVar.g().a() - iA;
            if (!hVar.i()) {
                StringBuilder sb2 = new StringBuilder();
                if (sb.length() % 3 == 2 && (iA2 < 2 || iA2 > 2)) {
                    iC = b(hVar, sb, sb2, iC);
                }
                while (sb.length() % 3 == 1) {
                    if (iC <= 3 && iA2 != 1) {
                        iC = b(hVar, sb, sb2, iC);
                    } else if (iC <= 3) {
                        break;
                    } else {
                        iC = b(hVar, sb, sb2, iC);
                    }
                }
            } else if (sb.length() % 3 == 0 && j.n(hVar.d(), hVar.f14527d, e()) != e()) {
                hVar.o(0);
                break;
            }
        }
        f(hVar, sb);
    }

    int c(char c6, StringBuilder sb) {
        int i6;
        int i7;
        char c7;
        if (c6 == ' ') {
            c7 = 3;
        } else {
            if (c6 >= '0' && c6 <= '9') {
                i7 = (c6 - '0') + 4;
            } else {
                if (c6 < 'A' || c6 > 'Z') {
                    if (c6 < 0 || c6 > 31) {
                        if (c6 >= '!' && c6 <= '/') {
                            sb.append((char) 1);
                            i6 = c6 - '!';
                        } else if (c6 >= ':' && c6 <= '@') {
                            sb.append((char) 1);
                            i6 = (c6 - ':') + 15;
                        } else if (c6 >= '[' && c6 <= '_') {
                            sb.append((char) 1);
                            i6 = (c6 - '[') + 22;
                        } else {
                            if (c6 < '`' || c6 > 127) {
                                if (c6 >= 128) {
                                    sb.append("\u0001\u001e");
                                    return c((char) (c6 - 128), sb) + 2;
                                }
                                throw new IllegalArgumentException("Illegal character: " + c6);
                            }
                            sb.append((char) 2);
                            i6 = c6 - '`';
                        }
                        c6 = (char) i6;
                    } else {
                        sb.append((char) 0);
                    }
                    sb.append(c6);
                    return 2;
                }
                i7 = (c6 - 'A') + 14;
            }
            c7 = (char) i7;
        }
        sb.append(c7);
        return 1;
    }

    public int e() {
        return 1;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0037  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    void f(h hVar, StringBuilder sb) {
        int length = (sb.length() / 3) << 1;
        int length2 = sb.length() % 3;
        int iA = hVar.a() + length;
        hVar.q(iA);
        int iA2 = hVar.g().a() - iA;
        if (length2 == 2) {
            sb.append((char) 0);
            while (sb.length() >= 3) {
                g(hVar, sb);
            }
            if (hVar.i()) {
                hVar.r((char) 254);
            }
        } else if (iA2 == 1 && length2 == 1) {
            while (sb.length() >= 3) {
                g(hVar, sb);
            }
            if (hVar.i()) {
                hVar.r((char) 254);
            }
            hVar.f14527d--;
        } else {
            if (length2 != 0) {
                throw new IllegalStateException("Unexpected case. Please report!");
            }
            while (sb.length() >= 3) {
                g(hVar, sb);
            }
            if (iA2 > 0 || hVar.i()) {
            }
        }
        hVar.o(0);
    }
}
