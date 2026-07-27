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
    */
    private String cw() {
        char[] cArr;
        char c2;
        int i = this.cw;
        if (i + 4 >= this.xt) {
            throw new IllegalStateException("Unexpected end of DN: " + this.j);
        }
        this.r = i;
        this.cw = i + 1;
        while (true) {
            int i2 = this.cw;
            if (i2 == this.xt || (c2 = (cArr = this.ae)[i2]) == '+' || c2 == ',' || c2 == ';') {
                break;
            }
            if (c2 == ' ') {
                this.up = i2;
                this.cw = i2 + 1;
                while (true) {
                    int i3 = this.cw;
                    if (i3 >= this.xt || this.ae[i3] != ' ') {
                        break;
                    }
                    this.cw = i3 + 1;
                }
            } else {
                if (c2 >= 'A' && c2 <= 'F') {
                    cArr[i2] = (char) (c2 + ' ');
                }
                this.cw = i2 + 1;
            }
        }
        int i4 = this.up;
        int i5 = this.r;
        int i6 = i4 - i5;
        if (i6 < 5 || (i6 & 1) == 0) {
            throw new IllegalStateException("Unexpected end of DN: " + this.j);
        }
        int i7 = i6 / 2;
        byte[] bArr = new byte[i7];
        int i8 = i5 + 1;
        for (int i9 = 0; i9 < i7; i9++) {
            bArr[i9] = (byte) j(i8);
            i8 += 2;
        }
        return new String(this.ae, this.r, i6);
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
    */
    private String r() {
        int i;
        int i2;
        char c2;
        int i3 = this.cw;
        this.r = i3;
        this.up = i3;
        while (true) {
            int i4 = this.cw;
            if (i4 >= this.xt) {
                char[] cArr = this.ae;
                int i5 = this.r;
                return new String(cArr, i5, this.up - i5);
            }
            char[] cArr2 = this.ae;
            char c3 = cArr2[i4];
            if (c3 == ' ') {
                int i6 = this.up;
                this.m = i6;
                this.cw = i4 + 1;
                this.up = i6 + 1;
                cArr2[i6] = ' ';
                while (true) {
                    i = this.cw;
                    i2 = this.xt;
                    if (i >= i2) {
                        break;
                    }
                    char[] cArr3 = this.ae;
                    if (cArr3[i] != ' ') {
                        break;
                    }
                    int i7 = this.up;
                    this.up = i7 + 1;
                    cArr3[i7] = ' ';
                    this.cw = i + 1;
                }
                if (i == i2 || (c2 = this.ae[i]) == ',' || c2 == '+' || c2 == ';') {
                    break;
                }
            } else {
                if (c3 == ';') {
                    break;
                }
                if (c3 == '\\') {
                    int i8 = this.up;
                    this.up = i8 + 1;
                    cArr2[i8] = up();
                    this.cw++;
                } else {
                    if (c3 == '+' || c3 == ',') {
                        break;
                    }
                    int i9 = this.up;
                    this.up = i9 + 1;
                    cArr2[i9] = c3;
                    this.cw = i4 + 1;
                }
            }
        }
        char[] cArr4 = this.ae;
        int i10 = this.r;
        return new String(cArr4, i10, this.m - i10);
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
