package com.bytedance.sdk.openadsdk.api.plugin.xt;

import javax.security.auth.x500.X500Principal;

/* JADX INFO: loaded from: classes3.dex */
final class xt {
    private char[] ae;
    private int cw;
    private final String j;
    private int m;
    private int r;
    private int up;
    private final int xt;

    xt(X500Principal x500Principal) {
        String name = x500Principal.getName("RFC2253");
        this.j = name;
        this.xt = name.length();
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x0054, code lost:
    
        r6.up = r0;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private java.lang.String cw() {
        /*
            r6 = this;
            int r0 = r6.cw
            int r1 = r0 + 4
            int r2 = r6.xt
            java.lang.String r3 = "Unexpected end of DN: "
            if (r1 >= r2) goto L95
            r6.r = r0
            int r0 = r0 + 1
            r6.cw = r0
        L10:
            int r0 = r6.cw
            int r1 = r6.xt
            if (r0 == r1) goto L54
            char[] r1 = r6.ae
            char r2 = r1[r0]
            r4 = 43
            if (r2 == r4) goto L54
            r4 = 44
            if (r2 == r4) goto L54
            r4 = 59
            if (r2 != r4) goto L27
            goto L54
        L27:
            r4 = 32
            if (r2 != r4) goto L42
            r6.up = r0
            int r0 = r0 + 1
            r6.cw = r0
        L31:
            int r0 = r6.cw
            int r1 = r6.xt
            if (r0 >= r1) goto L56
            char[] r1 = r6.ae
            char r1 = r1[r0]
            if (r1 != r4) goto L56
            int r0 = r0 + 1
            r6.cw = r0
            goto L31
        L42:
            r4 = 65
            if (r2 < r4) goto L4f
            r4 = 70
            if (r2 > r4) goto L4f
            int r2 = r2 + 32
            char r2 = (char) r2
            r1[r0] = r2
        L4f:
            int r0 = r0 + 1
            r6.cw = r0
            goto L10
        L54:
            r6.up = r0
        L56:
            int r0 = r6.up
            int r1 = r6.r
            int r0 = r0 - r1
            r2 = 5
            if (r0 < r2) goto L81
            r2 = r0 & 1
            if (r2 == 0) goto L81
            int r2 = r0 / 2
            byte[] r3 = new byte[r2]
            int r1 = r1 + 1
            r4 = 0
        L69:
            if (r4 >= r2) goto L77
            int r5 = r6.j(r1)
            byte r5 = (byte) r5
            r3[r4] = r5
            int r1 = r1 + 2
            int r4 = r4 + 1
            goto L69
        L77:
            java.lang.String r1 = new java.lang.String
            char[] r2 = r6.ae
            int r3 = r6.r
            r1.<init>(r2, r3, r0)
            return r1
        L81:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>(r3)
            java.lang.String r2 = r6.j
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L95:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>(r3)
            java.lang.String r2 = r6.j
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.api.plugin.xt.xt.cw():java.lang.String");
    }

    private String j() {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        char c2;
        int i6;
        int i7;
        char c3;
        char c4;
        while (true) {
            i = this.cw;
            i2 = this.xt;
            if (i >= i2 || this.ae[i] != ' ') {
                break;
            }
            this.cw = i + 1;
        }
        if (i == i2) {
            return null;
        }
        this.r = i;
        this.cw = i + 1;
        while (true) {
            i3 = this.cw;
            i4 = this.xt;
            if (i3 >= i4 || (c4 = this.ae[i3]) == '=' || c4 == ' ') {
                break;
            }
            this.cw = i3 + 1;
        }
        if (i3 >= i4) {
            throw new IllegalStateException("Unexpected end of DN: " + this.j);
        }
        this.up = i3;
        if (this.ae[i3] == ' ') {
            while (true) {
                i6 = this.cw;
                i7 = this.xt;
                if (i6 >= i7 || (c3 = this.ae[i6]) == '=' || c3 != ' ') {
                    break;
                }
                this.cw = i6 + 1;
            }
            if (this.ae[i6] != '=' || i6 == i7) {
                throw new IllegalStateException("Unexpected end of DN: " + this.j);
            }
        }
        do {
            i5 = this.cw + 1;
            this.cw = i5;
            if (i5 >= this.xt) {
                break;
            }
        } while (this.ae[i5] == ' ');
        int i8 = this.up;
        int i9 = this.r;
        if (i8 - i9 > 4) {
            char[] cArr = this.ae;
            if (cArr[i9 + 3] == '.' && (((c2 = cArr[i9]) == 'O' || c2 == 'o') && ((cArr[i9 + 1] == 'I' || cArr[i9 + 1] == 'i') && (cArr[i9 + 2] == 'D' || cArr[i9 + 2] == 'd')))) {
                this.r = i9 + 4;
            }
        }
        char[] cArr2 = this.ae;
        int i10 = this.r;
        return new String(cArr2, i10, i8 - i10);
    }

    private char m() {
        int i;
        int i2;
        int iJ = j(this.cw);
        this.cw++;
        if (iJ < 128) {
            return (char) iJ;
        }
        if (iJ < 192 || iJ > 247) {
            return '?';
        }
        if (iJ <= 223) {
            i = iJ & 31;
            i2 = 1;
        } else if (iJ <= 239) {
            i = iJ & 15;
            i2 = 2;
        } else {
            i = iJ & 7;
            i2 = 3;
        }
        for (int i3 = 0; i3 < i2; i3++) {
            int i4 = this.cw + 1;
            this.cw = i4;
            if (i4 == this.xt || this.ae[i4] != '\\') {
                return '?';
            }
            int i5 = i4 + 1;
            this.cw = i5;
            int iJ2 = j(i5);
            this.cw++;
            if ((iJ2 & 192) != 128) {
                return '?';
            }
            i = (i << 6) + (iJ2 & 63);
        }
        return (char) i;
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0051, code lost:
    
        r2 = r8.r;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x005b, code lost:
    
        return new java.lang.String(r1, r2, r8.up - r2);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private java.lang.String r() {
        /*
            r8 = this;
            int r0 = r8.cw
            r8.r = r0
            r8.up = r0
        L6:
            int r0 = r8.cw
            int r1 = r8.xt
            if (r0 < r1) goto L19
            java.lang.String r0 = new java.lang.String
            char[] r1 = r8.ae
            int r2 = r8.r
            int r3 = r8.up
            int r3 = r3 - r2
            r0.<init>(r1, r2, r3)
            return r0
        L19:
            char[] r1 = r8.ae
            char r2 = r1[r0]
            r3 = 44
            r4 = 43
            r5 = 59
            r6 = 32
            if (r2 == r6) goto L5c
            if (r2 == r5) goto L51
            r5 = 92
            if (r2 == r5) goto L3e
            if (r2 == r4) goto L51
            if (r2 == r3) goto L51
            int r3 = r8.up
            int r4 = r3 + 1
            r8.up = r4
            r1[r3] = r2
            int r0 = r0 + 1
            r8.cw = r0
            goto L6
        L3e:
            int r0 = r8.up
            int r2 = r0 + 1
            r8.up = r2
            char r2 = r8.up()
            r1[r0] = r2
            int r0 = r8.cw
            int r0 = r0 + 1
            r8.cw = r0
            goto L6
        L51:
            java.lang.String r0 = new java.lang.String
            int r2 = r8.r
            int r3 = r8.up
            int r3 = r3 - r2
            r0.<init>(r1, r2, r3)
            return r0
        L5c:
            int r2 = r8.up
            r8.m = r2
            int r0 = r0 + 1
            r8.cw = r0
            int r0 = r2 + 1
            r8.up = r0
            r1[r2] = r6
        L6a:
            int r0 = r8.cw
            int r1 = r8.xt
            if (r0 >= r1) goto L83
            char[] r2 = r8.ae
            char r7 = r2[r0]
            if (r7 != r6) goto L83
            int r1 = r8.up
            int r7 = r1 + 1
            r8.up = r7
            r2[r1] = r6
            int r0 = r0 + 1
            r8.cw = r0
            goto L6a
        L83:
            if (r0 == r1) goto L8f
            char[] r1 = r8.ae
            char r0 = r1[r0]
            if (r0 == r3) goto L8f
            if (r0 == r4) goto L8f
            if (r0 != r5) goto L6
        L8f:
            java.lang.String r0 = new java.lang.String
            char[] r1 = r8.ae
            int r2 = r8.r
            int r3 = r8.m
            int r3 = r3 - r2
            r0.<init>(r1, r2, r3)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.api.plugin.xt.xt.r():java.lang.String");
    }

    private char up() {
        int i = this.cw + 1;
        this.cw = i;
        if (i == this.xt) {
            throw new IllegalStateException("Unexpected end of DN: " + this.j);
        }
        char c2 = this.ae[i];
        if (c2 == ' ' || c2 == '%' || c2 == '\\' || c2 == '_' || c2 == '\"' || c2 == '#') {
            return c2;
        }
        switch (c2) {
            case '*':
            case '+':
            case ',':
                return c2;
            default:
                switch (c2) {
                    case ';':
                    case '<':
                    case '=':
                    case '>':
                        return c2;
                    default:
                        return m();
                }
        }
    }

    private String xt() {
        int i = this.cw + 1;
        this.cw = i;
        this.r = i;
        this.up = i;
        while (true) {
            int i2 = this.cw;
            if (i2 == this.xt) {
                throw new IllegalStateException("Unexpected end of DN: " + this.j);
            }
            char[] cArr = this.ae;
            char c2 = cArr[i2];
            if (c2 == '\"') {
                this.cw = i2 + 1;
                while (true) {
                    int i3 = this.cw;
                    if (i3 >= this.xt || this.ae[i3] != ' ') {
                        break;
                    }
                    this.cw = i3 + 1;
                }
                char[] cArr2 = this.ae;
                int i4 = this.r;
                return new String(cArr2, i4, this.up - i4);
            }
            if (c2 == '\\') {
                cArr[this.up] = up();
            } else {
                cArr[this.up] = c2;
            }
            this.cw++;
            this.up++;
        }
    }

    private int j(int i) {
        int i2;
        int i3;
        int i4 = i + 1;
        if (i4 < this.xt) {
            char[] cArr = this.ae;
            char c2 = cArr[i];
            if (c2 >= '0' && c2 <= '9') {
                i2 = c2 - '0';
            } else if (c2 >= 'a' && c2 <= 'f') {
                i2 = c2 - 'W';
            } else {
                if (c2 < 'A' || c2 > 'F') {
                    throw new IllegalStateException("Malformed DN: " + this.j);
                }
                i2 = c2 - '7';
            }
            char c3 = cArr[i4];
            if (c3 >= '0' && c3 <= '9') {
                i3 = c3 - '0';
            } else if (c3 >= 'a' && c3 <= 'f') {
                i3 = c3 - 'W';
            } else {
                if (c3 < 'A' || c3 > 'F') {
                    throw new IllegalStateException("Malformed DN: " + this.j);
                }
                i3 = c3 - '7';
            }
            return (i2 << 4) + i3;
        }
        throw new IllegalStateException("Malformed DN: " + this.j);
    }

    public String j(String str) {
        String strXt;
        this.cw = 0;
        this.r = 0;
        this.up = 0;
        this.m = 0;
        this.ae = this.j.toCharArray();
        String strJ = j();
        if (strJ == null) {
            return null;
        }
        do {
            int i = this.cw;
            if (i == this.xt) {
                return null;
            }
            char c2 = this.ae[i];
            if (c2 == '\"') {
                strXt = xt();
            } else if (c2 != '#') {
                strXt = (c2 == '+' || c2 == ',' || c2 == ';') ? "" : r();
            } else {
                strXt = cw();
            }
            if (str.equalsIgnoreCase(strJ)) {
                return strXt;
            }
            int i2 = this.cw;
            if (i2 >= this.xt) {
                return null;
            }
            char c3 = this.ae[i2];
            if (c3 != ',' && c3 != ';' && c3 != '+') {
                throw new IllegalStateException("Malformed DN: " + this.j);
            }
            this.cw = i2 + 1;
            strJ = j();
        } while (strJ != null);
        throw new IllegalStateException("Malformed DN: " + this.j);
    }
}
