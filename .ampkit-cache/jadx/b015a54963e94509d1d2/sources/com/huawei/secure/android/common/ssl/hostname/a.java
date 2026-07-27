package com.huawei.secure.android.common.ssl.hostname;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import javax.security.auth.x500.X500Principal;

/* JADX INFO: loaded from: classes4.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f12681a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f12682b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f12683c;
    private int d;
    private int e;
    private int f;
    private char[] g;

    public a(X500Principal x500Principal) {
        String name = x500Principal.getName("RFC2253");
        this.f12681a = name;
        this.f12682b = name.length();
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0051, code lost:
    
        r2 = r8.d;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x005b, code lost:
    
        return new java.lang.String(r1, r2, r8.e - r2);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private String a() {
        int i;
        int i2;
        char c2;
        int i3 = this.f12683c;
        this.d = i3;
        this.e = i3;
        while (true) {
            int i4 = this.f12683c;
            if (i4 >= this.f12682b) {
                char[] cArr = this.g;
                int i5 = this.d;
                return new String(cArr, i5, this.e - i5);
            }
            char[] cArr2 = this.g;
            char c3 = cArr2[i4];
            if (c3 == ' ') {
                int i6 = this.e;
                this.f = i6;
                this.f12683c = i4 + 1;
                this.e = i6 + 1;
                cArr2[i6] = ' ';
                while (true) {
                    i = this.f12683c;
                    i2 = this.f12682b;
                    if (i >= i2) {
                        break;
                    }
                    char[] cArr3 = this.g;
                    if (cArr3[i] != ' ') {
                        break;
                    }
                    int i7 = this.e;
                    this.e = i7 + 1;
                    cArr3[i7] = ' ';
                    this.f12683c = i + 1;
                }
                if (i == i2 || (c2 = this.g[i]) == ',' || c2 == '+' || c2 == ';') {
                    break;
                }
            } else {
                if (c3 == ';') {
                    break;
                }
                if (c3 == '\\') {
                    int i8 = this.e;
                    this.e = i8 + 1;
                    cArr2[i8] = b();
                    this.f12683c++;
                } else {
                    if (c3 == '+' || c3 == ',') {
                        break;
                    }
                    int i9 = this.e;
                    this.e = i9 + 1;
                    cArr2[i9] = c3;
                    this.f12683c = i4 + 1;
                }
            }
        }
        char[] cArr4 = this.g;
        int i10 = this.d;
        return new String(cArr4, i10, this.f - i10);
    }

    private char b() {
        int i = this.f12683c + 1;
        this.f12683c = i;
        if (i == this.f12682b) {
            throw new IllegalStateException("Unexpected end of DN: " + this.f12681a);
        }
        char c2 = this.g[i];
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
                        return c();
                }
        }
    }

    private char c() {
        int i;
        int i2;
        int iA = a(this.f12683c);
        this.f12683c++;
        if (iA < 128) {
            return (char) iA;
        }
        if (iA < 192 || iA > 247) {
            return '?';
        }
        if (iA <= 223) {
            i = iA & 31;
            i2 = 1;
        } else if (iA <= 239) {
            i = iA & 15;
            i2 = 2;
        } else {
            i = iA & 7;
            i2 = 3;
        }
        for (int i3 = 0; i3 < i2; i3++) {
            int i4 = this.f12683c + 1;
            this.f12683c = i4;
            if (i4 == this.f12682b || this.g[i4] != '\\') {
                return '?';
            }
            int i5 = i4 + 1;
            this.f12683c = i5;
            int iA2 = a(i5);
            this.f12683c++;
            if ((iA2 & 192) != 128) {
                return '?';
            }
            i = (i << 6) + (iA2 & 63);
        }
        return (char) i;
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x0054, code lost:
    
        r6.e = r0;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private String d() {
        char[] cArr;
        char c2;
        int i = this.f12683c;
        if (i + 4 >= this.f12682b) {
            throw new IllegalStateException("Unexpected end of DN: " + this.f12681a);
        }
        this.d = i;
        this.f12683c = i + 1;
        while (true) {
            int i2 = this.f12683c;
            if (i2 == this.f12682b || (c2 = (cArr = this.g)[i2]) == '+' || c2 == ',' || c2 == ';') {
                break;
            }
            if (c2 == ' ') {
                this.e = i2;
                this.f12683c = i2 + 1;
                while (true) {
                    int i3 = this.f12683c;
                    if (i3 >= this.f12682b || this.g[i3] != ' ') {
                        break;
                    }
                    this.f12683c = i3 + 1;
                }
            } else {
                if (c2 >= 'A' && c2 <= 'F') {
                    cArr[i2] = (char) (c2 + ' ');
                }
                this.f12683c = i2 + 1;
            }
        }
        int i4 = this.e;
        int i5 = this.d;
        int i6 = i4 - i5;
        if (i6 < 5 || (i6 & 1) == 0) {
            throw new IllegalStateException("Unexpected end of DN: " + this.f12681a);
        }
        int i7 = i6 / 2;
        byte[] bArr = new byte[i7];
        int i8 = i5 + 1;
        for (int i9 = 0; i9 < i7; i9++) {
            bArr[i9] = (byte) a(i8);
            i8 += 2;
        }
        return new String(this.g, this.d, i6);
    }

    private String e() {
        int i;
        int i2;
        int i3;
        int i4;
        char c2;
        char c3;
        char c4;
        int i5;
        int i6;
        char c5;
        char c6;
        while (true) {
            i = this.f12683c;
            i2 = this.f12682b;
            if (i >= i2 || this.g[i] != ' ') {
                break;
            }
            this.f12683c = i + 1;
        }
        if (i == i2) {
            return null;
        }
        this.d = i;
        this.f12683c = i + 1;
        while (true) {
            i3 = this.f12683c;
            i4 = this.f12682b;
            if (i3 >= i4 || (c6 = this.g[i3]) == '=' || c6 == ' ') {
                break;
            }
            this.f12683c = i3 + 1;
        }
        if (i3 >= i4) {
            throw new IllegalStateException("Unexpected end of DN: " + this.f12681a);
        }
        this.e = i3;
        if (this.g[i3] == ' ') {
            while (true) {
                i5 = this.f12683c;
                i6 = this.f12682b;
                if (i5 >= i6 || (c5 = this.g[i5]) == '=' || c5 != ' ') {
                    break;
                }
                this.f12683c = i5 + 1;
            }
            if (this.g[i5] != '=' || i5 == i6) {
                throw new IllegalStateException("Unexpected end of DN: " + this.f12681a);
            }
        }
        this.f12683c++;
        while (true) {
            int i7 = this.f12683c;
            if (i7 >= this.f12682b || this.g[i7] != ' ') {
                break;
            }
            this.f12683c = i7 + 1;
        }
        int i8 = this.e;
        int i9 = this.d;
        if (i8 - i9 > 4) {
            char[] cArr = this.g;
            if (cArr[i9 + 3] == '.' && (((c2 = cArr[i9]) == 'O' || c2 == 'o') && (((c3 = cArr[i9 + 1]) == 'I' || c3 == 'i') && ((c4 = cArr[i9 + 2]) == 'D' || c4 == 'd')))) {
                this.d = i9 + 4;
            }
        }
        char[] cArr2 = this.g;
        int i10 = this.d;
        return new String(cArr2, i10, i8 - i10);
    }

    private String f() {
        int i = this.f12683c + 1;
        this.f12683c = i;
        this.d = i;
        this.e = i;
        while (true) {
            int i2 = this.f12683c;
            if (i2 == this.f12682b) {
                throw new IllegalStateException("Unexpected end of DN: " + this.f12681a);
            }
            char[] cArr = this.g;
            char c2 = cArr[i2];
            if (c2 == '\"') {
                this.f12683c = i2 + 1;
                while (true) {
                    int i3 = this.f12683c;
                    if (i3 >= this.f12682b || this.g[i3] != ' ') {
                        break;
                    }
                    this.f12683c = i3 + 1;
                }
                char[] cArr2 = this.g;
                int i4 = this.d;
                return new String(cArr2, i4, this.e - i4);
            }
            if (c2 == '\\') {
                cArr[this.e] = b();
            } else {
                cArr[this.e] = c2;
            }
            this.f12683c++;
            this.e++;
        }
    }

    public List<String> b(String str) {
        String strF;
        this.f12683c = 0;
        this.d = 0;
        this.e = 0;
        this.f = 0;
        this.g = this.f12681a.toCharArray();
        List<String> listEmptyList = Collections.emptyList();
        String strE = e();
        if (strE == null) {
            return listEmptyList;
        }
        do {
            int i = this.f12683c;
            if (i < this.f12682b) {
                char c2 = this.g[i];
                if (c2 == '\"') {
                    strF = f();
                } else if (c2 != '#') {
                    strF = (c2 == '+' || c2 == ',' || c2 == ';') ? "" : a();
                } else {
                    strF = d();
                }
                if (str.equalsIgnoreCase(strE)) {
                    if (listEmptyList.isEmpty()) {
                        listEmptyList = new ArrayList<>();
                    }
                    listEmptyList.add(strF);
                }
                int i2 = this.f12683c;
                if (i2 < this.f12682b) {
                    char c3 = this.g[i2];
                    if (c3 != ',' && c3 != ';' && c3 != '+') {
                        throw new IllegalStateException("Malformed DN: " + this.f12681a);
                    }
                    this.f12683c = i2 + 1;
                    strE = e();
                }
            }
            return listEmptyList;
        } while (strE != null);
        throw new IllegalStateException("Malformed DN: " + this.f12681a);
    }

    private int a(int i) {
        int i2;
        int i3;
        int i4 = i + 1;
        if (i4 < this.f12682b) {
            char[] cArr = this.g;
            char c2 = cArr[i];
            if (c2 >= '0' && c2 <= '9') {
                i2 = c2 - '0';
            } else if (c2 >= 'a' && c2 <= 'f') {
                i2 = c2 - 'W';
            } else {
                if (c2 < 'A' || c2 > 'F') {
                    throw new IllegalStateException("Malformed DN: " + this.f12681a);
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
                    throw new IllegalStateException("Malformed DN: " + this.f12681a);
                }
                i3 = c3 - '7';
            }
            return (i2 << 4) + i3;
        }
        throw new IllegalStateException("Malformed DN: " + this.f12681a);
    }

    public String a(String str) {
        String strF;
        this.f12683c = 0;
        this.d = 0;
        this.e = 0;
        this.f = 0;
        this.g = this.f12681a.toCharArray();
        String strE = e();
        if (strE == null) {
            return null;
        }
        do {
            int i = this.f12683c;
            if (i == this.f12682b) {
                return null;
            }
            char c2 = this.g[i];
            if (c2 == '\"') {
                strF = f();
            } else if (c2 != '#') {
                strF = (c2 == '+' || c2 == ',' || c2 == ';') ? "" : a();
            } else {
                strF = d();
            }
            if (str.equalsIgnoreCase(strE)) {
                return strF;
            }
            int i2 = this.f12683c;
            if (i2 >= this.f12682b) {
                return null;
            }
            char c3 = this.g[i2];
            if (c3 != ',' && c3 != ';' && c3 != '+') {
                throw new IllegalStateException("Malformed DN: " + this.f12681a);
            }
            this.f12683c = i2 + 1;
            strE = e();
        } while (strE != null);
        throw new IllegalStateException("Malformed DN: " + this.f12681a);
    }
}
