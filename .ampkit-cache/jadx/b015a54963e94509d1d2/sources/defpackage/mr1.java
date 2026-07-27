package defpackage;

import anetwork.channel.util.RequestConstant;
import com.icinfo.fastjson.parser.JSONLexerBase;
import io.sentry.vendor.gson.stream.JsonToken;
import io.sentry.vendor.gson.stream.MalformedJsonException;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.io.Reader;
import java.util.Arrays;
import org.jetbrains.annotations.ApiStatus;

/* JADX INFO: loaded from: classes5.dex */
@ApiStatus.Internal
public class mr1 implements Closeable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Reader f24305a;
    private long i;
    private int j;
    private String k;
    private int[] l;
    private String[] n;
    private int[] o;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f24306b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final char[] f24307c = new char[1024];
    private int d = 0;
    private int e = 0;
    private int f = 0;
    private int g = 0;
    int h = 0;
    private int m = 0 + 1;

    public mr1(Reader reader) {
        int[] iArr = new int[32];
        this.l = iArr;
        iArr[0] = 6;
        this.n = new String[32];
        this.o = new int[32];
        if (reader == null) {
            throw new NullPointerException("in == null");
        }
        this.f24305a = reader;
    }

    private boolean E(int i) throws IOException {
        int i2;
        int i3;
        char[] cArr = this.f24307c;
        int i4 = this.g;
        int i5 = this.d;
        this.g = i4 - i5;
        int i6 = this.e;
        if (i6 != i5) {
            int i7 = i6 - i5;
            this.e = i7;
            System.arraycopy(cArr, i5, cArr, 0, i7);
        } else {
            this.e = 0;
        }
        this.d = 0;
        do {
            Reader reader = this.f24305a;
            int i8 = this.e;
            int i9 = reader.read(cArr, i8, cArr.length - i8);
            if (i9 == -1) {
                return false;
            }
            i2 = this.e + i9;
            this.e = i2;
            if (this.f == 0 && (i3 = this.g) == 0 && i2 > 0 && cArr[0] == 65279) {
                this.d++;
                this.g = i3 + 1;
                i++;
            }
        } while (i2 < i);
        return true;
    }

    private boolean I(char c2) throws IOException {
        if (c2 == '\t' || c2 == '\n' || c2 == '\f' || c2 == '\r' || c2 == ' ') {
            return false;
        }
        if (c2 != '#') {
            if (c2 == ',') {
                return false;
            }
            if (c2 != '/' && c2 != '=') {
                if (c2 == '{' || c2 == '}' || c2 == ':') {
                    return false;
                }
                if (c2 != ';') {
                    switch (c2) {
                        case '[':
                        case ']':
                            return false;
                        case '\\':
                            break;
                        default:
                            return true;
                    }
                }
            }
        }
        q();
        return false;
    }

    private int P(boolean z) throws IOException {
        char[] cArr = this.f24307c;
        int i = this.d;
        int i2 = this.e;
        while (true) {
            if (i == i2) {
                this.d = i;
                if (!E(1)) {
                    if (!z) {
                        return -1;
                    }
                    throw new EOFException("End of input" + J());
                }
                i = this.d;
                i2 = this.e;
            }
            int i3 = i + 1;
            char c2 = cArr[i];
            if (c2 == '\n') {
                this.f++;
                this.g = i3;
            } else if (c2 != ' ' && c2 != '\r' && c2 != '\t') {
                if (c2 == '/') {
                    this.d = i3;
                    if (i3 == i2) {
                        this.d = i3 - 1;
                        boolean zE = E(2);
                        this.d++;
                        if (!zE) {
                            return c2;
                        }
                    }
                    q();
                    int i4 = this.d;
                    char c3 = cArr[i4];
                    if (c3 == '*') {
                        this.d = i4 + 1;
                        if (!p0("*/")) {
                            throw y0("Unterminated comment");
                        }
                        i = this.d + 2;
                        i2 = this.e;
                    } else {
                        if (c3 != '/') {
                            return c2;
                        }
                        this.d = i4 + 1;
                        t0();
                        i = this.d;
                        i2 = this.e;
                    }
                } else {
                    if (c2 != '#') {
                        this.d = i3;
                        return c2;
                    }
                    this.d = i3;
                    q();
                    t0();
                    i = this.d;
                    i2 = this.e;
                }
            }
            i = i3;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x005c, code lost:
    
        if (r1 != null) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x005e, code lost:
    
        r1 = new java.lang.StringBuilder(java.lang.Math.max((r2 - r3) * 2, 16));
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x006c, code lost:
    
        r1.append(r0, r3, r2 - r3);
        r9.d = r2;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private String T(char c2) throws IOException {
        char[] cArr = this.f24307c;
        StringBuilder sb = null;
        do {
            int i = this.d;
            int i2 = this.e;
            while (true) {
                int i3 = i2;
                int i4 = i;
                while (i < i3) {
                    int i5 = i + 1;
                    char c3 = cArr[i];
                    if (c3 == c2) {
                        this.d = i5;
                        int i6 = (i5 - i4) - 1;
                        if (sb == null) {
                            return new String(cArr, i4, i6);
                        }
                        sb.append(cArr, i4, i6);
                        return sb.toString();
                    }
                    if (c3 == '\\') {
                        this.d = i5;
                        int i7 = (i5 - i4) - 1;
                        if (sb == null) {
                            sb = new StringBuilder(Math.max((i7 + 1) * 2, 16));
                        }
                        sb.append(cArr, i4, i7);
                        sb.append(l0());
                        i = this.d;
                        i2 = this.e;
                    } else {
                        if (c3 == '\n') {
                            this.f++;
                            this.g = i5;
                        }
                        i = i5;
                    }
                }
                break;
            }
        } while (E(1));
        throw y0("Unterminated string");
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x004a, code lost:
    
        q();
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:32:0x0044. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x008a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private String U() throws IOException {
        String string;
        StringBuilder sb = null;
        int i = 0;
        do {
            int i2 = 0;
            while (true) {
                int i3 = this.d;
                if (i3 + i2 < this.e) {
                    char c2 = this.f24307c[i3 + i2];
                    if (c2 != '\t' && c2 != '\n' && c2 != '\f' && c2 != '\r' && c2 != ' ') {
                        if (c2 != '#') {
                            if (c2 != ',') {
                                if (c2 != '/' && c2 != '=') {
                                    if (c2 != '{' && c2 != '}' && c2 != ':') {
                                        if (c2 != ';') {
                                            switch (c2) {
                                                case '[':
                                                case ']':
                                                    break;
                                                case '\\':
                                                    break;
                                                default:
                                                    i2++;
                                                    break;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                } else if (i2 >= this.f24307c.length) {
                    if (sb == null) {
                        sb = new StringBuilder(Math.max(i2, 16));
                    }
                    sb.append(this.f24307c, this.d, i2);
                    this.d += i2;
                } else if (E(i2 + 1)) {
                }
            }
            i = i2;
            if (sb != null) {
                string = new String(this.f24307c, this.d, i);
            } else {
                sb.append(this.f24307c, this.d, i);
                string = sb.toString();
            }
            this.d += i;
            return string;
        } while (E(1));
        if (sb != null) {
        }
        this.d += i;
        return string;
    }

    private int V() throws IOException {
        String str;
        String str2;
        int i;
        char c2 = this.f24307c[this.d];
        if (c2 == 't' || c2 == 'T') {
            str = RequestConstant.TRUE;
            str2 = "TRUE";
            i = 5;
        } else if (c2 == 'f' || c2 == 'F') {
            str = RequestConstant.FALSE;
            str2 = "FALSE";
            i = 6;
        } else {
            if (c2 != 'n' && c2 != 'N') {
                return 0;
            }
            str = "null";
            str2 = "NULL";
            i = 7;
        }
        int length = str.length();
        for (int i2 = 1; i2 < length; i2++) {
            if (this.d + i2 >= this.e && !E(i2 + 1)) {
                return 0;
            }
            char c3 = this.f24307c[this.d + i2];
            if (c3 != str.charAt(i2) && c3 != str2.charAt(i2)) {
                return 0;
            }
        }
        if ((this.d + length < this.e || E(length + 1)) && I(this.f24307c[this.d + length])) {
            return 0;
        }
        this.d += length;
        this.h = i;
        return i;
    }

    /* JADX WARN: Code restructure failed: missing block: B:55:0x0095, code lost:
    
        if (I(r14) != false) goto L79;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x0097, code lost:
    
        if (r9 != 2) goto L69;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x0099, code lost:
    
        if (r10 == false) goto L69;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x009f, code lost:
    
        if (r11 != Long.MIN_VALUE) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x00a1, code lost:
    
        if (r13 == false) goto L69;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x00a7, code lost:
    
        if (r11 != 0) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x00a9, code lost:
    
        if (r13 != false) goto L69;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x00ab, code lost:
    
        if (r13 == false) goto L66;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x00ae, code lost:
    
        r11 = -r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x00af, code lost:
    
        r18.i = r11;
        r18.d += r8;
        r18.h = 15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x00ba, code lost:
    
        return 15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x00bb, code lost:
    
        if (r9 == 2) goto L77;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x00be, code lost:
    
        if (r9 == 4) goto L77;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x00c1, code lost:
    
        if (r9 != 7) goto L75;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x00c4, code lost:
    
        return 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x00c6, code lost:
    
        r18.j = r8;
        r18.h = 16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x00cc, code lost:
    
        return 16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x00cd, code lost:
    
        return 0;
     */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x00f0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private int b0() throws IOException {
        char c2;
        char[] cArr = this.f24307c;
        int i = this.d;
        int i2 = this.e;
        int i3 = 0;
        int i4 = 0;
        char c3 = 0;
        boolean z = true;
        long j = 0;
        boolean z2 = false;
        while (true) {
            if (i + i4 != i2) {
                c2 = cArr[i + i4];
                if (c2 == '+') {
                    if (c2 == 'E' || c2 == 'e') {
                        i3 = 0;
                        if (c3 != 2 && c3 != 4) {
                            return 0;
                        }
                        c3 = 5;
                    } else if (c2 == '-') {
                        i3 = 0;
                        if (c3 == 0) {
                            c3 = 1;
                            z2 = true;
                        } else if (c3 != 5) {
                            return 0;
                        }
                    } else if (c2 == '.') {
                        i3 = 0;
                        if (c3 != 2) {
                            return 0;
                        }
                        c3 = 3;
                    } else {
                        if (c2 < '0' || c2 > '9') {
                            break;
                        }
                        if (c3 == 1 || c3 == 0) {
                            j = -(c2 - '0');
                            i3 = 0;
                            c3 = 2;
                        } else {
                            if (c3 == 2) {
                                if (j == 0) {
                                    return 0;
                                }
                                long j2 = (10 * j) - ((long) (c2 - '0'));
                                z &= j > JSONLexerBase.MULTMIN_RADIX_TEN || (j == JSONLexerBase.MULTMIN_RADIX_TEN && j2 < j);
                                j = j2;
                            } else if (c3 == 3) {
                                i3 = 0;
                                c3 = 4;
                            } else if (c3 == 5 || c3 == 6) {
                                i3 = 0;
                                c3 = 7;
                            }
                            i3 = 0;
                        }
                    }
                    i4++;
                } else {
                    i3 = 0;
                    if (c3 != 5) {
                        return 0;
                    }
                }
                c3 = 6;
                i4++;
            } else {
                if (i4 == cArr.length) {
                    return i3;
                }
                if (!E(i4 + 1)) {
                    break;
                }
                i = this.d;
                i2 = this.e;
                c2 = cArr[i + i4];
                if (c2 == '+') {
                }
                c3 = 6;
                i4++;
            }
        }
    }

    private void k0(int i) {
        int i2 = this.m;
        int[] iArr = this.l;
        if (i2 == iArr.length) {
            int i3 = i2 * 2;
            this.l = Arrays.copyOf(iArr, i3);
            this.o = Arrays.copyOf(this.o, i3);
            this.n = (String[]) Arrays.copyOf(this.n, i3);
        }
        int[] iArr2 = this.l;
        int i4 = this.m;
        this.m = i4 + 1;
        iArr2[i4] = i;
    }

    private char l0() throws IOException {
        int i;
        int i2;
        if (this.d == this.e && !E(1)) {
            throw y0("Unterminated escape sequence");
        }
        char[] cArr = this.f24307c;
        int i3 = this.d;
        int i4 = i3 + 1;
        this.d = i4;
        char c2 = cArr[i3];
        if (c2 == '\n') {
            this.f++;
            this.g = i4;
        } else if (c2 != '\"' && c2 != '\'' && c2 != '/' && c2 != '\\') {
            if (c2 == 'b') {
                return '\b';
            }
            if (c2 == 'f') {
                return '\f';
            }
            if (c2 == 'n') {
                return '\n';
            }
            if (c2 == 'r') {
                return '\r';
            }
            if (c2 == 't') {
                return '\t';
            }
            if (c2 != 'u') {
                throw y0("Invalid escape sequence");
            }
            if (i4 + 4 > this.e && !E(4)) {
                throw y0("Unterminated escape sequence");
            }
            int i5 = this.d;
            int i6 = i5 + 4;
            char c3 = 0;
            while (i5 < i6) {
                char c4 = this.f24307c[i5];
                char c5 = (char) (c3 << 4);
                if (c4 < '0' || c4 > '9') {
                    if (c4 >= 'a' && c4 <= 'f') {
                        i = c4 - 'a';
                    } else {
                        if (c4 < 'A' || c4 > 'F') {
                            throw new NumberFormatException("\\u" + new String(this.f24307c, this.d, 4));
                        }
                        i = c4 - 'A';
                    }
                    i2 = i + 10;
                } else {
                    i2 = c4 - '0';
                }
                c3 = (char) (c5 + i2);
                i5++;
            }
            this.d += 4;
            return c3;
        }
        return c2;
    }

    private void o0(char c2) throws IOException {
        char[] cArr = this.f24307c;
        do {
            int i = this.d;
            int i2 = this.e;
            while (i < i2) {
                int i3 = i + 1;
                char c3 = cArr[i];
                if (c3 == c2) {
                    this.d = i3;
                    return;
                }
                if (c3 == '\\') {
                    this.d = i3;
                    l0();
                    i = this.d;
                    i2 = this.e;
                } else {
                    if (c3 == '\n') {
                        this.f++;
                        this.g = i3;
                    }
                    i = i3;
                }
            }
            this.d = i;
        } while (E(1));
        throw y0("Unterminated string");
    }

    private boolean p0(String str) throws IOException {
        int length = str.length();
        while (true) {
            if (this.d + length > this.e && !E(length)) {
                return false;
            }
            char[] cArr = this.f24307c;
            int i = this.d;
            if (cArr[i] != '\n') {
                for (int i2 = 0; i2 < length; i2++) {
                    if (this.f24307c[this.d + i2] != str.charAt(i2)) {
                        break;
                    }
                }
                return true;
            }
            this.f++;
            this.g = i + 1;
            this.d++;
        }
    }

    private void q() throws IOException {
        if (!this.f24306b) {
            throw y0("Use JsonReader.setLenient(true) to accept malformed JSON");
        }
    }

    private void t0() throws IOException {
        char c2;
        do {
            if (this.d >= this.e && !E(1)) {
                return;
            }
            char[] cArr = this.f24307c;
            int i = this.d;
            int i2 = i + 1;
            this.d = i2;
            c2 = cArr[i];
            if (c2 == '\n') {
                this.f++;
                this.g = i2;
                return;
            }
        } while (c2 != '\r');
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x0048, code lost:
    
        q();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void v0() throws IOException {
        do {
            int i = 0;
            while (true) {
                int i2 = this.d;
                if (i2 + i < this.e) {
                    char c2 = this.f24307c[i2 + i];
                    if (c2 != '\t' && c2 != '\n' && c2 != '\f' && c2 != '\r' && c2 != ' ') {
                        if (c2 != '#') {
                            if (c2 != ',') {
                                if (c2 != '/' && c2 != '=') {
                                    if (c2 != '{' && c2 != '}' && c2 != ':') {
                                        if (c2 != ';') {
                                            switch (c2) {
                                                case '[':
                                                case ']':
                                                    break;
                                                case '\\':
                                                    break;
                                                default:
                                                    i++;
                                                    break;
                                            }
                                            return;
                                        }
                                    }
                                }
                            }
                        }
                    }
                } else {
                    this.d = i2 + i;
                }
            }
            this.d += i;
            return;
        } while (E(1));
    }

    private void w() throws IOException {
        P(true);
        int i = this.d - 1;
        this.d = i;
        if (i + 5 <= this.e || E(5)) {
            char[] cArr = this.f24307c;
            if (cArr[i] == ')' && cArr[i + 1] == ']' && cArr[i + 2] == '}' && cArr[i + 3] == '\'' && cArr[i + 4] == '\n') {
                this.d += 5;
            }
        }
    }

    private IOException y0(String str) throws IOException {
        throw new MalformedJsonException(str + J());
    }

    int A() throws IOException {
        int iP;
        int[] iArr = this.l;
        int i = this.m;
        int i2 = iArr[i - 1];
        if (i2 == 1) {
            iArr[i - 1] = 2;
        } else if (i2 == 2) {
            int iP2 = P(true);
            if (iP2 != 44) {
                if (iP2 != 59) {
                    if (iP2 != 93) {
                        throw y0("Unterminated array");
                    }
                    this.h = 4;
                    return 4;
                }
                q();
            }
        } else {
            if (i2 == 3 || i2 == 5) {
                iArr[i - 1] = 4;
                if (i2 == 5 && (iP = P(true)) != 44) {
                    if (iP != 59) {
                        if (iP != 125) {
                            throw y0("Unterminated object");
                        }
                        this.h = 2;
                        return 2;
                    }
                    q();
                }
                int iP3 = P(true);
                if (iP3 == 34) {
                    this.h = 13;
                    return 13;
                }
                if (iP3 == 39) {
                    q();
                    this.h = 12;
                    return 12;
                }
                if (iP3 == 125) {
                    if (i2 == 5) {
                        throw y0("Expected name");
                    }
                    this.h = 2;
                    return 2;
                }
                q();
                this.d--;
                if (!I((char) iP3)) {
                    throw y0("Expected name");
                }
                this.h = 14;
                return 14;
            }
            if (i2 == 4) {
                iArr[i - 1] = 5;
                int iP4 = P(true);
                if (iP4 != 58) {
                    if (iP4 != 61) {
                        throw y0("Expected ':'");
                    }
                    q();
                    if (this.d < this.e || E(1)) {
                        char[] cArr = this.f24307c;
                        int i3 = this.d;
                        if (cArr[i3] == '>') {
                            this.d = i3 + 1;
                        }
                    }
                }
            } else if (i2 == 6) {
                if (this.f24306b) {
                    w();
                }
                this.l[this.m - 1] = 7;
            } else if (i2 == 7) {
                if (P(false) == -1) {
                    this.h = 17;
                    return 17;
                }
                q();
                this.d--;
            } else if (i2 == 8) {
                throw new IllegalStateException("JsonReader is closed");
            }
        }
        int iP5 = P(true);
        if (iP5 == 34) {
            this.h = 9;
            return 9;
        }
        if (iP5 == 39) {
            q();
            this.h = 8;
            return 8;
        }
        if (iP5 != 44 && iP5 != 59) {
            if (iP5 == 91) {
                this.h = 3;
                return 3;
            }
            if (iP5 != 93) {
                if (iP5 == 123) {
                    this.h = 1;
                    return 1;
                }
                this.d--;
                int iV = V();
                if (iV != 0) {
                    return iV;
                }
                int iB0 = b0();
                if (iB0 != 0) {
                    return iB0;
                }
                if (!I(this.f24307c[this.d])) {
                    throw y0("Expected value");
                }
                q();
                this.h = 10;
                return 10;
            }
            if (i2 == 1) {
                this.h = 4;
                return 4;
            }
        }
        if (i2 != 1 && i2 != 2) {
            throw y0("Unexpected value");
        }
        q();
        this.d--;
        this.h = 7;
        return 7;
    }

    public void D() throws IOException {
        int iA = this.h;
        if (iA == 0) {
            iA = A();
        }
        if (iA != 4) {
            throw new IllegalStateException("Expected END_ARRAY but was " + peek() + J());
        }
        int i = this.m - 1;
        this.m = i;
        int[] iArr = this.o;
        int i2 = i - 1;
        iArr[i2] = iArr[i2] + 1;
        this.h = 0;
    }

    public String F() {
        StringBuilder sb = new StringBuilder();
        sb.append('$');
        int i = this.m;
        for (int i2 = 0; i2 < i; i2++) {
            int i3 = this.l[i2];
            if (i3 == 1 || i3 == 2) {
                sb.append('[');
                sb.append(this.o[i2]);
                sb.append(']');
            } else if (i3 == 3 || i3 == 4 || i3 == 5) {
                sb.append('.');
                String str = this.n[i2];
                if (str != null) {
                    sb.append(str);
                }
            }
        }
        return sb.toString();
    }

    public boolean H() throws IOException {
        int iA = this.h;
        if (iA == 0) {
            iA = A();
        }
        return (iA == 2 || iA == 4) ? false : true;
    }

    String J() {
        return " at line " + (this.f + 1) + " column " + ((this.d - this.g) + 1) + " path " + F();
    }

    public boolean M() throws IOException {
        int iA = this.h;
        if (iA == 0) {
            iA = A();
        }
        if (iA == 5) {
            this.h = 0;
            int[] iArr = this.o;
            int i = this.m - 1;
            iArr[i] = iArr[i] + 1;
            return true;
        }
        if (iA == 6) {
            this.h = 0;
            int[] iArr2 = this.o;
            int i2 = this.m - 1;
            iArr2[i2] = iArr2[i2] + 1;
            return false;
        }
        throw new IllegalStateException("Expected a boolean but was " + peek() + J());
    }

    public void S() throws IOException {
        int iA = this.h;
        if (iA == 0) {
            iA = A();
        }
        if (iA == 7) {
            this.h = 0;
            int[] iArr = this.o;
            int i = this.m - 1;
            iArr[i] = iArr[i] + 1;
            return;
        }
        throw new IllegalStateException("Expected null but was " + peek() + J());
    }

    public void beginObject() throws IOException {
        int iA = this.h;
        if (iA == 0) {
            iA = A();
        }
        if (iA == 1) {
            k0(3);
            this.h = 0;
        } else {
            throw new IllegalStateException("Expected BEGIN_OBJECT but was " + peek() + J());
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.h = 0;
        this.l[0] = 8;
        this.m = 1;
        this.f24305a.close();
    }

    public void endObject() throws IOException {
        int iA = this.h;
        if (iA == 0) {
            iA = A();
        }
        if (iA != 2) {
            throw new IllegalStateException("Expected END_OBJECT but was " + peek() + J());
        }
        int i = this.m - 1;
        this.m = i;
        this.n[i] = null;
        int[] iArr = this.o;
        int i2 = i - 1;
        iArr[i2] = iArr[i2] + 1;
        this.h = 0;
    }

    public void h() throws IOException {
        int iA = this.h;
        if (iA == 0) {
            iA = A();
        }
        if (iA == 3) {
            k0(1);
            this.o[this.m - 1] = 0;
            this.h = 0;
        } else {
            throw new IllegalStateException("Expected BEGIN_ARRAY but was " + peek() + J());
        }
    }

    public double nextDouble() throws IOException {
        int iA = this.h;
        if (iA == 0) {
            iA = A();
        }
        if (iA == 15) {
            this.h = 0;
            int[] iArr = this.o;
            int i = this.m - 1;
            iArr[i] = iArr[i] + 1;
            return this.i;
        }
        if (iA == 16) {
            this.k = new String(this.f24307c, this.d, this.j);
            this.d += this.j;
        } else if (iA == 8 || iA == 9) {
            this.k = T(iA == 8 ? '\'' : '\"');
        } else if (iA == 10) {
            this.k = U();
        } else if (iA != 11) {
            throw new IllegalStateException("Expected a double but was " + peek() + J());
        }
        this.h = 11;
        double d = Double.parseDouble(this.k);
        if (!this.f24306b && (Double.isNaN(d) || Double.isInfinite(d))) {
            throw new MalformedJsonException("JSON forbids NaN and infinities: " + d + J());
        }
        this.k = null;
        this.h = 0;
        int[] iArr2 = this.o;
        int i2 = this.m - 1;
        iArr2[i2] = iArr2[i2] + 1;
        return d;
    }

    public int nextInt() throws IOException {
        int iA = this.h;
        if (iA == 0) {
            iA = A();
        }
        if (iA == 15) {
            long j = this.i;
            int i = (int) j;
            if (j == i) {
                this.h = 0;
                int[] iArr = this.o;
                int i2 = this.m - 1;
                iArr[i2] = iArr[i2] + 1;
                return i;
            }
            throw new NumberFormatException("Expected an int but was " + this.i + J());
        }
        if (iA == 16) {
            this.k = new String(this.f24307c, this.d, this.j);
            this.d += this.j;
        } else {
            if (iA != 8 && iA != 9 && iA != 10) {
                throw new IllegalStateException("Expected an int but was " + peek() + J());
            }
            if (iA == 10) {
                this.k = U();
            } else {
                this.k = T(iA == 8 ? '\'' : '\"');
            }
            try {
                int i3 = Integer.parseInt(this.k);
                this.h = 0;
                int[] iArr2 = this.o;
                int i4 = this.m - 1;
                iArr2[i4] = iArr2[i4] + 1;
                return i3;
            } catch (NumberFormatException unused) {
            }
        }
        this.h = 11;
        double d = Double.parseDouble(this.k);
        int i5 = (int) d;
        if (i5 != d) {
            throw new NumberFormatException("Expected an int but was " + this.k + J());
        }
        this.k = null;
        this.h = 0;
        int[] iArr3 = this.o;
        int i6 = this.m - 1;
        iArr3[i6] = iArr3[i6] + 1;
        return i5;
    }

    public long nextLong() throws IOException {
        int iA = this.h;
        if (iA == 0) {
            iA = A();
        }
        if (iA == 15) {
            this.h = 0;
            int[] iArr = this.o;
            int i = this.m - 1;
            iArr[i] = iArr[i] + 1;
            return this.i;
        }
        if (iA == 16) {
            this.k = new String(this.f24307c, this.d, this.j);
            this.d += this.j;
        } else {
            if (iA != 8 && iA != 9 && iA != 10) {
                throw new IllegalStateException("Expected a long but was " + peek() + J());
            }
            if (iA == 10) {
                this.k = U();
            } else {
                this.k = T(iA == 8 ? '\'' : '\"');
            }
            try {
                long j = Long.parseLong(this.k);
                this.h = 0;
                int[] iArr2 = this.o;
                int i2 = this.m - 1;
                iArr2[i2] = iArr2[i2] + 1;
                return j;
            } catch (NumberFormatException unused) {
            }
        }
        this.h = 11;
        double d = Double.parseDouble(this.k);
        long j2 = (long) d;
        if (j2 != d) {
            throw new NumberFormatException("Expected a long but was " + this.k + J());
        }
        this.k = null;
        this.h = 0;
        int[] iArr3 = this.o;
        int i3 = this.m - 1;
        iArr3[i3] = iArr3[i3] + 1;
        return j2;
    }

    public String nextName() throws IOException {
        String strT;
        int iA = this.h;
        if (iA == 0) {
            iA = A();
        }
        if (iA == 14) {
            strT = U();
        } else if (iA == 12) {
            strT = T('\'');
        } else {
            if (iA != 13) {
                throw new IllegalStateException("Expected a name but was " + peek() + J());
            }
            strT = T('\"');
        }
        this.h = 0;
        this.n[this.m - 1] = strT;
        return strT;
    }

    public String nextString() throws IOException {
        String str;
        int iA = this.h;
        if (iA == 0) {
            iA = A();
        }
        if (iA == 10) {
            str = U();
        } else if (iA == 8) {
            str = T('\'');
        } else if (iA == 9) {
            str = T('\"');
        } else if (iA == 11) {
            str = this.k;
            this.k = null;
        } else if (iA == 15) {
            str = Long.toString(this.i);
        } else {
            if (iA != 16) {
                throw new IllegalStateException("Expected a string but was " + peek() + J());
            }
            str = new String(this.f24307c, this.d, this.j);
            this.d += this.j;
        }
        this.h = 0;
        int[] iArr = this.o;
        int i = this.m - 1;
        iArr[i] = iArr[i] + 1;
        return str;
    }

    public JsonToken peek() throws IOException {
        int iA = this.h;
        if (iA == 0) {
            iA = A();
        }
        switch (iA) {
            case 1:
                return JsonToken.BEGIN_OBJECT;
            case 2:
                return JsonToken.END_OBJECT;
            case 3:
                return JsonToken.BEGIN_ARRAY;
            case 4:
                return JsonToken.END_ARRAY;
            case 5:
            case 6:
                return JsonToken.BOOLEAN;
            case 7:
                return JsonToken.NULL;
            case 8:
            case 9:
            case 10:
            case 11:
                return JsonToken.STRING;
            case 12:
            case 13:
            case 14:
                return JsonToken.NAME;
            case 15:
            case 16:
                return JsonToken.NUMBER;
            case 17:
                return JsonToken.END_DOCUMENT;
            default:
                throw new AssertionError();
        }
    }

    public final void setLenient(boolean z) {
        this.f24306b = z;
    }

    public void skipValue() throws IOException {
        int i = 0;
        do {
            int iA = this.h;
            if (iA == 0) {
                iA = A();
            }
            if (iA == 3) {
                k0(1);
            } else if (iA == 1) {
                k0(3);
            } else if (iA == 4 || iA == 2) {
                this.m--;
                i--;
                this.h = 0;
            } else {
                if (iA == 14 || iA == 10) {
                    v0();
                } else if (iA == 8 || iA == 12) {
                    o0('\'');
                } else if (iA == 9 || iA == 13) {
                    o0('\"');
                } else if (iA == 16) {
                    this.d += this.j;
                }
                this.h = 0;
            }
            i++;
            this.h = 0;
        } while (i != 0);
        int[] iArr = this.o;
        int i2 = this.m;
        int i3 = i2 - 1;
        iArr[i3] = iArr[i3] + 1;
        this.n[i2 - 1] = "null";
    }

    public String toString() {
        return getClass().getSimpleName() + J();
    }
}
