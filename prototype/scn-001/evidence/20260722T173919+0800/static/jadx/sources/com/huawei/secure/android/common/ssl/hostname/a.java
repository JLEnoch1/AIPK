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
        To view partially-correct add '--show-bad-code' argument
    */
    private java.lang.String a() {
        /*
            r8 = this;
            int r0 = r8.f12683c
            r8.d = r0
            r8.e = r0
        L6:
            int r0 = r8.f12683c
            int r1 = r8.f12682b
            if (r0 < r1) goto L19
            java.lang.String r0 = new java.lang.String
            char[] r1 = r8.g
            int r2 = r8.d
            int r3 = r8.e
            int r3 = r3 - r2
            r0.<init>(r1, r2, r3)
            return r0
        L19:
            char[] r1 = r8.g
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
            int r3 = r8.e
            int r4 = r3 + 1
            r8.e = r4
            r1[r3] = r2
            int r0 = r0 + 1
            r8.f12683c = r0
            goto L6
        L3e:
            int r0 = r8.e
            int r2 = r0 + 1
            r8.e = r2
            char r2 = r8.b()
            r1[r0] = r2
            int r0 = r8.f12683c
            int r0 = r0 + 1
            r8.f12683c = r0
            goto L6
        L51:
            java.lang.String r0 = new java.lang.String
            int r2 = r8.d
            int r3 = r8.e
            int r3 = r3 - r2
            r0.<init>(r1, r2, r3)
            return r0
        L5c:
            int r2 = r8.e
            r8.f = r2
            int r0 = r0 + 1
            r8.f12683c = r0
            int r0 = r2 + 1
            r8.e = r0
            r1[r2] = r6
        L6a:
            int r0 = r8.f12683c
            int r1 = r8.f12682b
            if (r0 >= r1) goto L83
            char[] r2 = r8.g
            char r7 = r2[r0]
            if (r7 != r6) goto L83
            int r1 = r8.e
            int r7 = r1 + 1
            r8.e = r7
            r2[r1] = r6
            int r0 = r0 + 1
            r8.f12683c = r0
            goto L6a
        L83:
            if (r0 == r1) goto L8f
            char[] r1 = r8.g
            char r0 = r1[r0]
            if (r0 == r3) goto L8f
            if (r0 == r4) goto L8f
            if (r0 != r5) goto L6
        L8f:
            java.lang.String r0 = new java.lang.String
            char[] r1 = r8.g
            int r2 = r8.d
            int r3 = r8.f
            int r3 = r3 - r2
            r0.<init>(r1, r2, r3)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.huawei.secure.android.common.ssl.hostname.a.a():java.lang.String");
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
        To view partially-correct add '--show-bad-code' argument
    */
    private java.lang.String d() {
        /*
            r6 = this;
            int r0 = r6.f12683c
            int r1 = r0 + 4
            int r2 = r6.f12682b
            java.lang.String r3 = "Unexpected end of DN: "
            if (r1 >= r2) goto L98
            r6.d = r0
            int r0 = r0 + 1
            r6.f12683c = r0
        L10:
            int r0 = r6.f12683c
            int r1 = r6.f12682b
            if (r0 == r1) goto L54
            char[] r1 = r6.g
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
            r6.e = r0
            int r0 = r0 + 1
            r6.f12683c = r0
        L31:
            int r0 = r6.f12683c
            int r1 = r6.f12682b
            if (r0 >= r1) goto L56
            char[] r1 = r6.g
            char r1 = r1[r0]
            if (r1 != r4) goto L56
            int r0 = r0 + 1
            r6.f12683c = r0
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
            r6.f12683c = r0
            goto L10
        L54:
            r6.e = r0
        L56:
            int r0 = r6.e
            int r1 = r6.d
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
            int r5 = r6.a(r1)
            byte r5 = (byte) r5
            r3[r4] = r5
            int r1 = r1 + 2
            int r4 = r4 + 1
            goto L69
        L77:
            java.lang.String r1 = new java.lang.String
            char[] r2 = r6.g
            int r3 = r6.d
            r1.<init>(r2, r3, r0)
            return r1
        L81:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r3)
            java.lang.String r2 = r6.f12681a
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L98:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r3)
            java.lang.String r2 = r6.f12681a
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.huawei.secure.android.common.ssl.hostname.a.d():java.lang.String");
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
