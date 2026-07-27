package com.icinfo.fastjson.parser;

import com.icinfo.fastjson.JSON;
import com.icinfo.fastjson.JSONException;
import com.icinfo.fastjson.util.ASMUtils;
import com.icinfo.fastjson.util.IOUtils;
import defpackage.ko4;
import defpackage.vx4;
import defpackage.xo4;
import java.math.BigDecimal;
import java.math.MathContext;
import java.util.Calendar;
import java.util.Collection;
import java.util.Date;
import java.util.SimpleTimeZone;
import java.util.TimeZone;

/* JADX INFO: loaded from: classes4.dex */
public final class JSONScanner extends JSONLexerBase {
    private final int len;
    private final String text;

    public JSONScanner(String str) {
        this(str, JSON.DEFAULT_PARSER_FEATURE);
    }

    public static boolean charArrayCompare(String str, int i, char[] cArr) {
        int length = cArr.length;
        if (length + i > str.length()) {
            return false;
        }
        for (int i2 = 0; i2 < length; i2++) {
            if (cArr[i2] != str.charAt(i + i2)) {
                return false;
            }
        }
        return true;
    }

    public static boolean checkDate(char c2, char c3, char c4, char c5, char c6, char c7, int i, int i2) {
        if (c2 >= '0' && c2 <= '9' && c3 >= '0' && c3 <= '9' && c4 >= '0' && c4 <= '9' && c5 >= '0' && c5 <= '9') {
            if (c6 == '0') {
                if (c7 < '1' || c7 > '9') {
                    return false;
                }
            } else if (c6 != '1' || (c7 != '0' && c7 != '1' && c7 != '2')) {
                return false;
            }
            if (i == 48) {
                return i2 >= 49 && i2 <= 57;
            }
            if (i != 49 && i != 50) {
                return i == 51 && (i2 == 48 || i2 == 49);
            }
            if (i2 >= 48 && i2 <= 57) {
                return true;
            }
        }
        return false;
    }

    private boolean checkTime(char c2, char c3, char c4, char c5, char c6, char c7) {
        if (c2 == '0') {
            if (c3 < '0' || c3 > '9') {
                return false;
            }
        } else {
            if (c2 != '1') {
                if (c2 == '2' && c3 >= '0' && c3 <= '4') {
                }
                return false;
            }
            if (c3 < '0' || c3 > '9') {
                return false;
            }
        }
        if (c4 < '0' || c4 > '5') {
            if (c4 != '6' || c5 != '0') {
                return false;
            }
        } else if (c5 < '0' || c5 > '9') {
            return false;
        }
        return (c6 < '0' || c6 > '5') ? c6 == '6' && c7 == '0' : c7 >= '0' && c7 <= '9';
    }

    private void setCalendar(char c2, char c3, char c4, char c5, char c6, char c7, char c8, char c9) {
        Calendar calendar = Calendar.getInstance(this.timeZone, this.locale);
        this.calendar = calendar;
        int i = c5 - '0';
        calendar.set(1, i + ((c4 - '0') * 10) + ((c3 - '0') * 100) + ((c2 - '0') * 1000));
        this.calendar.set(2, ((c7 - '0') + ((c6 - '0') * 10)) - 1);
        this.calendar.set(5, (c9 - '0') + ((c8 - '0') * 10));
    }

    @Override // com.icinfo.fastjson.parser.JSONLexerBase
    public final String addSymbol(int i, int i2, int i3, SymbolTable symbolTable) {
        return symbolTable.addSymbol(this.text, i, i2, i3);
    }

    @Override // com.icinfo.fastjson.parser.JSONLexerBase
    public final void arrayCopy(int i, char[] cArr, int i2, int i3) {
        this.text.getChars(i, i3 + i, cArr, i2);
    }

    @Override // com.icinfo.fastjson.parser.JSONLexerBase, com.icinfo.fastjson.parser.JSONLexer
    public byte[] bytesValue() {
        if (this.token != 26) {
            return !this.hasSpecial ? IOUtils.decodeBase64(this.text, this.np + 1, this.sp) : IOUtils.decodeBase64(new String(this.sbuf, 0, this.sp));
        }
        int i = this.np + 1;
        int i2 = this.sp;
        if (i2 % 2 != 0) {
            throw new JSONException(xo4.a("illegal state. ", i2));
        }
        int i3 = i2 / 2;
        byte[] bArr = new byte[i3];
        for (int i4 = 0; i4 < i3; i4++) {
            int i5 = (i4 * 2) + i;
            char cCharAt = this.text.charAt(i5);
            char cCharAt2 = this.text.charAt(i5 + 1);
            char c2 = '0';
            int i6 = cCharAt - (cCharAt <= '9' ? '0' : '7');
            if (cCharAt2 > '9') {
                c2 = '7';
            }
            bArr[i4] = (byte) ((i6 << 4) | (cCharAt2 - c2));
        }
        return bArr;
    }

    @Override // com.icinfo.fastjson.parser.JSONLexerBase
    public final char charAt(int i) {
        return i >= this.len ? JSONLexer.EOI : this.text.charAt(i);
    }

    @Override // com.icinfo.fastjson.parser.JSONLexerBase
    public final void copyTo(int i, int i2, char[] cArr) {
        this.text.getChars(i, i2 + i, cArr, 0);
    }

    @Override // com.icinfo.fastjson.parser.JSONLexerBase, com.icinfo.fastjson.parser.JSONLexer
    public final BigDecimal decimalValue() {
        char cCharAt = charAt((this.np + this.sp) - 1);
        int i = this.sp;
        if (cCharAt == 'L' || cCharAt == 'S' || cCharAt == 'B' || cCharAt == 'F' || cCharAt == 'D') {
            i--;
        }
        if (i > 65535) {
            throw new JSONException("decimal overflow");
        }
        int i2 = this.np;
        char[] cArr = this.sbuf;
        if (i < cArr.length) {
            this.text.getChars(i2, i2 + i, cArr, 0);
            return new BigDecimal(this.sbuf, 0, i, MathContext.UNLIMITED);
        }
        char[] cArr2 = new char[i];
        this.text.getChars(i2, i2 + i, cArr2, 0);
        return new BigDecimal(cArr2, 0, i, MathContext.UNLIMITED);
    }

    @Override // com.icinfo.fastjson.parser.JSONLexerBase
    public final int indexOf(char c2, int i) {
        return this.text.indexOf(c2, i);
    }

    @Override // com.icinfo.fastjson.parser.JSONLexerBase, com.icinfo.fastjson.parser.JSONLexer
    public String info() {
        StringBuilder sb = new StringBuilder();
        int i = 0;
        int i2 = 1;
        int i3 = 1;
        while (i < this.bp) {
            if (this.text.charAt(i) == '\n') {
                i2++;
                i3 = 1;
            }
            i++;
            i3++;
        }
        sb.append("pos ");
        sb.append(this.bp);
        sb.append(", line ");
        sb.append(i2);
        sb.append(", column ");
        sb.append(i3);
        if (this.text.length() < 65535) {
            sb.append(this.text);
        } else {
            sb.append(this.text.substring(0, 65535));
        }
        return sb.toString();
    }

    @Override // com.icinfo.fastjson.parser.JSONLexerBase
    public boolean isEOF() {
        int i = this.bp;
        int i2 = this.len;
        if (i != i2) {
            return this.ch == 26 && i + 1 >= i2;
        }
        return true;
    }

    @Override // com.icinfo.fastjson.parser.JSONLexerBase
    public boolean matchField2(char[] cArr) {
        while (JSONLexerBase.isWhitespace(this.ch)) {
            next();
        }
        if (!charArrayCompare(cArr)) {
            this.matchStat = -2;
            return false;
        }
        int length = this.bp + cArr.length;
        int i = length + 1;
        char cCharAt = this.text.charAt(length);
        while (JSONLexerBase.isWhitespace(cCharAt)) {
            cCharAt = this.text.charAt(i);
            i++;
        }
        if (cCharAt != ':') {
            this.matchStat = -2;
            return false;
        }
        this.bp = i;
        this.ch = charAt(i);
        return true;
    }

    @Override // com.icinfo.fastjson.parser.JSONLexerBase, com.icinfo.fastjson.parser.JSONLexer
    public final char next() {
        int i = this.bp + 1;
        this.bp = i;
        char cCharAt = i >= this.len ? JSONLexer.EOI : this.text.charAt(i);
        this.ch = cCharAt;
        return cCharAt;
    }

    @Override // com.icinfo.fastjson.parser.JSONLexerBase, com.icinfo.fastjson.parser.JSONLexer
    public final String numberString() {
        char cCharAt = charAt((this.np + this.sp) - 1);
        int i = this.sp;
        if (cCharAt == 'L' || cCharAt == 'S' || cCharAt == 'B' || cCharAt == 'F' || cCharAt == 'D') {
            i--;
        }
        return subString(this.np, i);
    }

    @Override // com.icinfo.fastjson.parser.JSONLexerBase
    public Date scanDate(char c2) {
        char cCharAt;
        long j;
        Date date;
        int i;
        boolean z = false;
        this.matchStat = 0;
        int i2 = this.bp;
        char c3 = this.ch;
        int i3 = i2 + 1;
        char cCharAt2 = charAt(i2);
        if (cCharAt2 == '\"') {
            int iIndexOf = indexOf('\"', i3);
            if (iIndexOf == -1) {
                throw new JSONException("unclosed str");
            }
            this.bp = i3;
            if (!scanISO8601DateIfMatch(false, iIndexOf - i3)) {
                this.bp = i2;
                this.ch = c3;
                this.matchStat = -1;
                return null;
            }
            date = this.calendar.getTime();
            cCharAt = charAt(iIndexOf + 1);
            this.bp = i2;
            while (cCharAt != ',' && cCharAt != ']') {
                if (!JSONLexerBase.isWhitespace(cCharAt)) {
                    this.bp = i2;
                    this.ch = c3;
                    this.matchStat = -1;
                    return null;
                }
                iIndexOf++;
                cCharAt = charAt(iIndexOf + 1);
            }
            this.bp = iIndexOf + 1;
            this.ch = cCharAt;
        } else {
            char c4 = '9';
            if (cCharAt2 != '-' && (cCharAt2 < '0' || cCharAt2 > '9')) {
                if (cCharAt2 == 'n') {
                    int i4 = i3 + 1;
                    if (charAt(i3) == 'u') {
                        int i5 = i4 + 1;
                        if (charAt(i4) == 'l') {
                            int i6 = i5 + 1;
                            if (charAt(i5) == 'l') {
                                cCharAt = charAt(i6);
                                this.bp = i6;
                                date = null;
                            }
                        }
                    }
                }
                this.bp = i2;
                this.ch = c3;
                this.matchStat = -1;
                return null;
            }
            if (cCharAt2 == '-') {
                cCharAt2 = charAt(i3);
                i3++;
                z = true;
            }
            if (cCharAt2 < '0' || cCharAt2 > '9') {
                cCharAt = cCharAt2;
                j = 0;
            } else {
                j = cCharAt2 - '0';
                while (true) {
                    i = i3 + 1;
                    cCharAt = charAt(i3);
                    if (cCharAt < '0' || cCharAt > c4) {
                        break;
                    }
                    j = (j * 10) + ((long) (cCharAt - '0'));
                    i3 = i;
                    c4 = '9';
                }
                if (cCharAt == ',' || cCharAt == ']') {
                    this.bp = i - 1;
                }
            }
            if (j < 0) {
                this.bp = i2;
                this.ch = c3;
                this.matchStat = -1;
                return null;
            }
            if (z) {
                j = -j;
            }
            date = new Date(j);
        }
        if (cCharAt == ',') {
            int i7 = this.bp + 1;
            this.bp = i7;
            this.ch = charAt(i7);
            this.matchStat = 3;
            return date;
        }
        int i8 = this.bp + 1;
        this.bp = i8;
        char cCharAt3 = charAt(i8);
        if (cCharAt3 == ',') {
            this.token = 16;
            int i9 = this.bp + 1;
            this.bp = i9;
            this.ch = charAt(i9);
        } else if (cCharAt3 == ']') {
            this.token = 15;
            int i10 = this.bp + 1;
            this.bp = i10;
            this.ch = charAt(i10);
        } else if (cCharAt3 == '}') {
            this.token = 13;
            int i11 = this.bp + 1;
            this.bp = i11;
            this.ch = charAt(i11);
        } else {
            if (cCharAt3 != 26) {
                this.bp = i2;
                this.ch = c3;
                this.matchStat = -1;
                return null;
            }
            this.ch = JSONLexer.EOI;
            this.token = 20;
        }
        this.matchStat = 4;
        return date;
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x00c0  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:57:0x00c4 -> B:52:0x00b4). Please report as a decompilation issue!!! */
    @Override // com.icinfo.fastjson.parser.JSONLexerBase, com.icinfo.fastjson.parser.JSONLexer
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public double scanDouble(char c2) {
        int i;
        char cCharAt;
        long j;
        int i2;
        int i3;
        double d;
        int i4;
        this.matchStat = 0;
        int i5 = this.bp;
        int i6 = i5 + 1;
        char cCharAt2 = charAt(i5);
        boolean z = cCharAt2 == '\"';
        if (z) {
            int i7 = i6 + 1;
            char cCharAt3 = charAt(i6);
            i6 = i7;
            cCharAt2 = cCharAt3;
        }
        boolean z2 = cCharAt2 == '-';
        if (z2) {
            int i8 = i6 + 1;
            char cCharAt4 = charAt(i6);
            i6 = i8;
            cCharAt2 = cCharAt4;
        }
        if (cCharAt2 >= '0') {
            char c3 = '9';
            if (cCharAt2 <= '9') {
                long j2 = cCharAt2 - '0';
                while (true) {
                    i = i6 + 1;
                    cCharAt = charAt(i6);
                    if (cCharAt < '0' || cCharAt > '9') {
                        break;
                    }
                    j2 = (j2 * 10) + ((long) (cCharAt - '0'));
                    i6 = i;
                }
                if (cCharAt == '.') {
                    int i9 = i + 1;
                    char cCharAt5 = charAt(i);
                    if (cCharAt5 < '0' || cCharAt5 > '9') {
                        this.matchStat = -1;
                        return 0.0d;
                    }
                    j2 = (j2 * 10) + ((long) (cCharAt5 - '0'));
                    j = 10;
                    while (true) {
                        i4 = i9 + 1;
                        cCharAt = charAt(i9);
                        if (cCharAt < '0' || cCharAt > c3) {
                            break;
                        }
                        j2 = (j2 * 10) + ((long) (cCharAt - '0'));
                        j *= 10;
                        i9 = i4;
                        c3 = '9';
                    }
                    i = i4;
                } else {
                    j = 1;
                }
                boolean z3 = cCharAt == 'e' || cCharAt == 'E';
                if (z3) {
                    int i10 = i + 1;
                    char cCharAt6 = charAt(i);
                    if (cCharAt6 == '+' || cCharAt6 == '-') {
                        int i11 = i10 + 1;
                        cCharAt = charAt(i10);
                        i = i11;
                    } else {
                        i = i10;
                        cCharAt = cCharAt6;
                    }
                    if (cCharAt >= '0' && cCharAt <= '9') {
                        i10 = i + 1;
                        cCharAt6 = charAt(i);
                        i = i10;
                        cCharAt = cCharAt6;
                        if (cCharAt >= '0') {
                            i10 = i + 1;
                            cCharAt6 = charAt(i);
                            i = i10;
                            cCharAt = cCharAt6;
                            if (cCharAt >= '0') {
                            }
                        }
                    }
                }
                if (!z) {
                    i2 = this.bp;
                    i3 = (i - i2) - 1;
                } else {
                    if (cCharAt != '\"') {
                        this.matchStat = -1;
                        return 0.0d;
                    }
                    int i12 = i + 1;
                    char cCharAt7 = charAt(i);
                    i2 = this.bp + 1;
                    i3 = (i12 - i2) - 2;
                    i = i12;
                    cCharAt = cCharAt7;
                }
                if (z3 || i3 >= 18) {
                    d = Double.parseDouble(subString(i2, i3));
                } else {
                    d = j2 / j;
                    if (z2) {
                        d = -d;
                    }
                }
                if (cCharAt != c2) {
                    this.matchStat = -1;
                    return d;
                }
                this.bp = i;
                this.ch = charAt(i);
                this.matchStat = 3;
                this.token = 16;
                return d;
            }
        }
        if (cCharAt2 == 'n') {
            int i13 = i6 + 1;
            if (charAt(i6) == 'u') {
                int i14 = i13 + 1;
                if (charAt(i13) == 'l') {
                    int i15 = i14 + 1;
                    if (charAt(i14) == 'l') {
                        this.matchStat = 5;
                        int i16 = i15 + 1;
                        char cCharAt8 = charAt(i15);
                        if (z && cCharAt8 == '\"') {
                            int i17 = i16 + 1;
                            char cCharAt9 = charAt(i16);
                            i16 = i17;
                            cCharAt8 = cCharAt9;
                        }
                        while (cCharAt8 != ',') {
                            if (cCharAt8 == ']') {
                                this.bp = i16;
                                this.ch = charAt(i16);
                                this.matchStat = 5;
                                this.token = 15;
                                return 0.0d;
                            }
                            if (!JSONLexerBase.isWhitespace(cCharAt8)) {
                                this.matchStat = -1;
                                return 0.0d;
                            }
                            int i18 = i16 + 1;
                            char cCharAt10 = charAt(i16);
                            i16 = i18;
                            cCharAt8 = cCharAt10;
                        }
                        this.bp = i16;
                        this.ch = charAt(i16);
                        this.matchStat = 5;
                        this.token = 16;
                        return 0.0d;
                    }
                }
            }
        }
        this.matchStat = -1;
        return 0.0d;
    }

    /* JADX WARN: Removed duplicated region for block: B:110:0x00f3 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0104  */
    @Override // com.icinfo.fastjson.parser.JSONLexerBase
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean scanFieldBoolean(char[] cArr) {
        char cCharAt;
        boolean z;
        this.matchStat = 0;
        if (!charArrayCompare(this.text, this.bp, cArr)) {
            this.matchStat = -2;
            return false;
        }
        int i = this.bp;
        int length = cArr.length + i;
        int i2 = length + 1;
        char cCharAt2 = charAt(length);
        boolean z2 = cCharAt2 == '\"';
        if (z2) {
            int i3 = i2 + 1;
            char cCharAt3 = charAt(i2);
            i2 = i3;
            cCharAt2 = cCharAt3;
        }
        if (cCharAt2 != 't') {
            if (cCharAt2 == 'f') {
                int i4 = i2 + 1;
                if (charAt(i2) != 'a') {
                    this.matchStat = -1;
                    return false;
                }
                int i5 = i4 + 1;
                if (charAt(i4) != 'l') {
                    this.matchStat = -1;
                    return false;
                }
                int i6 = i5 + 1;
                if (charAt(i5) != 's') {
                    this.matchStat = -1;
                    return false;
                }
                int i7 = i6 + 1;
                if (charAt(i6) != 'e') {
                    this.matchStat = -1;
                    return false;
                }
                if (z2) {
                    int i8 = i7 + 1;
                    if (charAt(i7) != '\"') {
                        this.matchStat = -1;
                        return false;
                    }
                    i7 = i8;
                }
                this.bp = i7;
                cCharAt = charAt(i7);
            } else if (cCharAt2 == '1') {
                if (z2) {
                    int i9 = i2 + 1;
                    if (charAt(i2) != '\"') {
                        this.matchStat = -1;
                        return false;
                    }
                    i2 = i9;
                }
                this.bp = i2;
                cCharAt = charAt(i2);
            } else {
                if (cCharAt2 != '0') {
                    this.matchStat = -1;
                    return false;
                }
                if (z2) {
                    int i10 = i2 + 1;
                    if (charAt(i2) != '\"') {
                        this.matchStat = -1;
                        return false;
                    }
                    i2 = i10;
                }
                this.bp = i2;
                cCharAt = charAt(i2);
            }
            z = false;
            while (true) {
                if (cCharAt != ',') {
                    int i11 = this.bp + 1;
                    this.bp = i11;
                    this.ch = charAt(i11);
                    this.matchStat = 3;
                    this.token = 16;
                    break;
                }
                if (cCharAt == '}') {
                    int i12 = this.bp + 1;
                    this.bp = i12;
                    char cCharAt4 = charAt(i12);
                    while (true) {
                        if (cCharAt4 == ',') {
                            this.token = 16;
                            int i13 = this.bp + 1;
                            this.bp = i13;
                            this.ch = charAt(i13);
                            break;
                        }
                        if (cCharAt4 == ']') {
                            this.token = 15;
                            int i14 = this.bp + 1;
                            this.bp = i14;
                            this.ch = charAt(i14);
                            break;
                        }
                        if (cCharAt4 == '}') {
                            this.token = 13;
                            int i15 = this.bp + 1;
                            this.bp = i15;
                            this.ch = charAt(i15);
                            break;
                        }
                        if (cCharAt4 == 26) {
                            this.token = 20;
                            break;
                        }
                        if (!JSONLexerBase.isWhitespace(cCharAt4)) {
                            this.matchStat = -1;
                            return false;
                        }
                        int i16 = this.bp + 1;
                        this.bp = i16;
                        cCharAt4 = charAt(i16);
                    }
                    this.matchStat = 4;
                } else {
                    if (!JSONLexerBase.isWhitespace(cCharAt)) {
                        this.bp = i;
                        charAt(i);
                        this.matchStat = -1;
                        return false;
                    }
                    int i17 = this.bp + 1;
                    this.bp = i17;
                    cCharAt = charAt(i17);
                }
            }
            return z;
        }
        int i18 = i2 + 1;
        if (charAt(i2) != 'r') {
            this.matchStat = -1;
            return false;
        }
        int i19 = i18 + 1;
        if (charAt(i18) != 'u') {
            this.matchStat = -1;
            return false;
        }
        int i20 = i19 + 1;
        if (charAt(i19) != 'e') {
            this.matchStat = -1;
            return false;
        }
        if (z2) {
            int i21 = i20 + 1;
            if (charAt(i20) != '\"') {
                this.matchStat = -1;
                return false;
            }
            i20 = i21;
        }
        this.bp = i20;
        cCharAt = charAt(i20);
        z = true;
        while (true) {
            if (cCharAt != ',') {
            }
            int i172 = this.bp + 1;
            this.bp = i172;
            cCharAt = charAt(i172);
        }
        return z;
    }

    @Override // com.icinfo.fastjson.parser.JSONLexerBase
    public Date scanFieldDate(char[] cArr) {
        char cCharAt;
        long j;
        char cCharAt2;
        Date date;
        int i;
        boolean z = false;
        this.matchStat = 0;
        int i2 = this.bp;
        char c2 = this.ch;
        if (!charArrayCompare(this.text, i2, cArr)) {
            this.matchStat = -2;
            return null;
        }
        int length = this.bp + cArr.length;
        int i3 = length + 1;
        char cCharAt3 = charAt(length);
        if (cCharAt3 == '\"') {
            int iIndexOf = indexOf('\"', i3);
            if (iIndexOf == -1) {
                throw new JSONException("unclosed str");
            }
            this.bp = i3;
            if (!scanISO8601DateIfMatch(false, iIndexOf - i3)) {
                this.bp = i2;
                this.matchStat = -1;
                return null;
            }
            date = this.calendar.getTime();
            cCharAt2 = charAt(iIndexOf + 1);
            this.bp = i2;
            while (cCharAt2 != ',' && cCharAt2 != '}') {
                if (!JSONLexerBase.isWhitespace(cCharAt2)) {
                    this.matchStat = -1;
                    return null;
                }
                iIndexOf++;
                cCharAt2 = charAt(iIndexOf + 1);
            }
            this.bp = iIndexOf + 1;
            this.ch = cCharAt2;
        } else {
            char c3 = '9';
            char c4 = '0';
            if (cCharAt3 != '-' && (cCharAt3 < '0' || cCharAt3 > '9')) {
                this.matchStat = -1;
                return null;
            }
            if (cCharAt3 == '-') {
                cCharAt3 = charAt(i3);
                i3++;
                z = true;
            }
            if (cCharAt3 < '0' || cCharAt3 > '9') {
                cCharAt = cCharAt3;
                j = 0;
            } else {
                j = cCharAt3 - '0';
                while (true) {
                    i = i3 + 1;
                    cCharAt = charAt(i3);
                    if (cCharAt < c4 || cCharAt > c3) {
                        break;
                    }
                    j = (j * 10) + ((long) (cCharAt - '0'));
                    i3 = i;
                    c3 = '9';
                    c4 = '0';
                }
                if (cCharAt == ',' || cCharAt == '}') {
                    this.bp = i - 1;
                }
            }
            if (j < 0) {
                this.matchStat = -1;
                return null;
            }
            if (z) {
                j = -j;
            }
            cCharAt2 = cCharAt;
            date = new Date(j);
        }
        if (cCharAt2 == ',') {
            int i4 = this.bp + 1;
            this.bp = i4;
            this.ch = charAt(i4);
            this.matchStat = 3;
            this.token = 16;
            return date;
        }
        int i5 = this.bp + 1;
        this.bp = i5;
        char cCharAt4 = charAt(i5);
        if (cCharAt4 == ',') {
            this.token = 16;
            int i6 = this.bp + 1;
            this.bp = i6;
            this.ch = charAt(i6);
        } else if (cCharAt4 == ']') {
            this.token = 15;
            int i7 = this.bp + 1;
            this.bp = i7;
            this.ch = charAt(i7);
        } else if (cCharAt4 == '}') {
            this.token = 13;
            int i8 = this.bp + 1;
            this.bp = i8;
            this.ch = charAt(i8);
        } else {
            if (cCharAt4 != 26) {
                this.bp = i2;
                this.ch = c2;
                this.matchStat = -1;
                return null;
            }
            this.token = 20;
        }
        this.matchStat = 4;
        return date;
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x0065, code lost:
    
        if (r15 != '.') goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0067, code lost:
    
        r14.matchStat = -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0069, code lost:
    
        return 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x006a, code lost:
    
        if (r3 >= 0) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x006c, code lost:
    
        r14.matchStat = -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x006e, code lost:
    
        return 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x006f, code lost:
    
        if (r6 == false) goto L89;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0071, code lost:
    
        if (r15 == '\"') goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0073, code lost:
    
        r14.matchStat = -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0075, code lost:
    
        return 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0076, code lost:
    
        r15 = r11 + 1;
        r4 = charAt(r11);
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x007c, code lost:
    
        r11 = r15;
        r15 = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0082, code lost:
    
        if (r15 == ',') goto L87;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x0084, code lost:
    
        if (r15 != '}') goto L48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x008b, code lost:
    
        if (com.icinfo.fastjson.parser.JSONLexerBase.isWhitespace(r15) == false) goto L86;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x008d, code lost:
    
        r15 = r11 + 1;
        r4 = charAt(r11);
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x0094, code lost:
    
        r14.matchStat = -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x0096, code lost:
    
        return 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x0097, code lost:
    
        r11 = r11 - 1;
        r14.bp = r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x009c, code lost:
    
        if (r15 != ',') goto L59;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x009e, code lost:
    
        r11 = r11 + 1;
        r14.bp = r11;
        r14.ch = charAt(r11);
        r14.matchStat = 3;
        r14.token = 16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x00ac, code lost:
    
        if (r7 == false) goto L95;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x00af, code lost:
    
        return -r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x00b0, code lost:
    
        if (r15 != '}') goto L77;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x00b2, code lost:
    
        r11 = r11 + 1;
        r14.bp = r11;
        r15 = charAt(r11);
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x00b9, code lost:
    
        if (r15 != ',') goto L63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x00bb, code lost:
    
        r14.token = 16;
        r15 = r14.bp + 1;
        r14.bp = r15;
        r14.ch = charAt(r15);
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x00cb, code lost:
    
        if (r15 != ']') goto L66;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x00cd, code lost:
    
        r14.token = 15;
        r15 = r14.bp + 1;
        r14.bp = r15;
        r14.ch = charAt(r15);
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x00dd, code lost:
    
        if (r15 != '}') goto L68;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x00df, code lost:
    
        r14.token = 13;
        r15 = r14.bp + 1;
        r14.bp = r15;
        r14.ch = charAt(r15);
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x00f1, code lost:
    
        if (r15 != 26) goto L72;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x00f3, code lost:
    
        r14.token = 20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x00f7, code lost:
    
        r14.matchStat = 4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x00ff, code lost:
    
        if (com.icinfo.fastjson.parser.JSONLexerBase.isWhitespace(r15) == false) goto L93;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x0101, code lost:
    
        r15 = r14.bp + 1;
        r14.bp = r15;
        r15 = charAt(r15);
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x010b, code lost:
    
        r14.bp = r1;
        r14.ch = r2;
        r14.matchStat = -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x0111, code lost:
    
        return 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x0112, code lost:
    
        if (r7 == false) goto L96;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x0115, code lost:
    
        return -r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x007c, code lost:
    
        r11 = r15;
        r15 = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:?, code lost:
    
        return r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:?, code lost:
    
        return r3;
     */
    @Override // com.icinfo.fastjson.parser.JSONLexerBase
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int scanFieldInt(char[] cArr) {
        this.matchStat = 0;
        int i = this.bp;
        char c2 = this.ch;
        if (!charArrayCompare(this.text, i, cArr)) {
            this.matchStat = -2;
            return 0;
        }
        int length = this.bp + cArr.length;
        int i2 = length + 1;
        char cCharAt = charAt(length);
        boolean z = cCharAt == '\"';
        if (z) {
            cCharAt = charAt(i2);
            i2++;
        }
        boolean z2 = cCharAt == '-';
        if (z2) {
            cCharAt = charAt(i2);
            i2++;
        }
        if (cCharAt < '0' || cCharAt > '9') {
            this.matchStat = -1;
            return 0;
        }
        int i3 = cCharAt - '0';
        while (true) {
            int i4 = i2 + 1;
            char cCharAt2 = charAt(i2);
            if (cCharAt2 < '0' || cCharAt2 > '9') {
                break;
            }
            int i5 = i3 * 10;
            if (i5 < i3) {
                this.matchStat = -1;
                return 0;
            }
            i3 = (cCharAt2 - '0') + i5;
            i2 = i4;
        }
    }

    @Override // com.icinfo.fastjson.parser.JSONLexerBase
    public long scanFieldLong(char[] cArr) {
        boolean z;
        int i;
        char cCharAt;
        this.matchStat = 0;
        int i2 = this.bp;
        char c2 = this.ch;
        if (!charArrayCompare(this.text, i2, cArr)) {
            this.matchStat = -2;
            return 0L;
        }
        int length = this.bp + cArr.length;
        int i3 = length + 1;
        char cCharAt2 = charAt(length);
        boolean z2 = cCharAt2 == '\"';
        if (z2) {
            cCharAt2 = charAt(i3);
            i3++;
        }
        if (cCharAt2 == '-') {
            z = true;
            cCharAt2 = charAt(i3);
            i3++;
        } else {
            z = false;
        }
        if (cCharAt2 >= '0') {
            char c3 = '9';
            if (cCharAt2 <= '9') {
                long j = cCharAt2 - '0';
                while (true) {
                    i = i3 + 1;
                    cCharAt = charAt(i3);
                    if (cCharAt < '0' || cCharAt > c3) {
                        break;
                    }
                    j = (j * 10) + ((long) (cCharAt - '0'));
                    i3 = i;
                    c3 = '9';
                }
                if (cCharAt == '.') {
                    this.matchStat = -1;
                    return 0L;
                }
                if (z2) {
                    if (cCharAt != '\"') {
                        this.matchStat = -1;
                        return 0L;
                    }
                    int i4 = i + 1;
                    char cCharAt3 = charAt(i);
                    i = i4;
                    cCharAt = cCharAt3;
                }
                if (cCharAt == ',' || cCharAt == '}') {
                    this.bp = i - 1;
                }
                if (!(j >= 0 || (j == Long.MIN_VALUE && z))) {
                    this.bp = i2;
                    this.ch = c2;
                    this.matchStat = -1;
                    return 0L;
                }
                while (cCharAt != ',') {
                    if (cCharAt == '}') {
                        int i5 = this.bp + 1;
                        this.bp = i5;
                        char cCharAt4 = charAt(i5);
                        while (true) {
                            if (cCharAt4 == ',') {
                                this.token = 16;
                                int i6 = this.bp + 1;
                                this.bp = i6;
                                this.ch = charAt(i6);
                                break;
                            }
                            if (cCharAt4 == ']') {
                                this.token = 15;
                                int i7 = this.bp + 1;
                                this.bp = i7;
                                this.ch = charAt(i7);
                                break;
                            }
                            if (cCharAt4 == '}') {
                                this.token = 13;
                                int i8 = this.bp + 1;
                                this.bp = i8;
                                this.ch = charAt(i8);
                                break;
                            }
                            if (cCharAt4 == 26) {
                                this.token = 20;
                                break;
                            }
                            if (!JSONLexerBase.isWhitespace(cCharAt4)) {
                                this.bp = i2;
                                this.ch = c2;
                                this.matchStat = -1;
                                return 0L;
                            }
                            int i9 = this.bp + 1;
                            this.bp = i9;
                            cCharAt4 = charAt(i9);
                        }
                        this.matchStat = 4;
                        return z ? -j : j;
                    }
                    if (!JSONLexerBase.isWhitespace(cCharAt)) {
                        this.matchStat = -1;
                        return 0L;
                    }
                    this.bp = i;
                    int i10 = i + 1;
                    char cCharAt5 = charAt(i);
                    i = i10;
                    cCharAt = cCharAt5;
                }
                int i11 = this.bp + 1;
                this.bp = i11;
                this.ch = charAt(i11);
                this.matchStat = 3;
                this.token = 16;
                return z ? -j : j;
            }
        }
        this.bp = i2;
        this.ch = c2;
        this.matchStat = -1;
        return 0L;
    }

    @Override // com.icinfo.fastjson.parser.JSONLexerBase
    public String scanFieldString(char[] cArr) {
        this.matchStat = 0;
        int i = this.bp;
        char c2 = this.ch;
        while (!charArrayCompare(this.text, this.bp, cArr)) {
            if (!JSONLexerBase.isWhitespace(this.ch)) {
                this.matchStat = -2;
                return stringDefaultValue();
            }
            next();
            while (JSONLexerBase.isWhitespace(this.ch)) {
                next();
            }
        }
        int length = this.bp + cArr.length;
        int i2 = length + 1;
        char cCharAt = charAt(length);
        int i3 = 0;
        if (cCharAt != '\"') {
            while (JSONLexerBase.isWhitespace(cCharAt)) {
                i3++;
                int i4 = i2 + 1;
                char cCharAt2 = charAt(i2);
                i2 = i4;
                cCharAt = cCharAt2;
            }
            if (cCharAt != '\"') {
                this.matchStat = -1;
                return stringDefaultValue();
            }
        }
        int iIndexOf = indexOf('\"', i2);
        if (iIndexOf == -1) {
            throw new JSONException("unclosed str");
        }
        String strSubString = subString(i2, iIndexOf - i2);
        if (strSubString.indexOf(92) != -1) {
            while (true) {
                int i5 = 0;
                for (int i6 = iIndexOf - 1; i6 >= 0 && charAt(i6) == '\\'; i6--) {
                    i5++;
                }
                if (i5 % 2 == 0) {
                    break;
                }
                iIndexOf = indexOf('\"', iIndexOf + 1);
            }
            int i7 = this.bp;
            int length2 = iIndexOf - (((cArr.length + i7) + 1) + i3);
            strSubString = JSONLexerBase.readString(sub_chars(i7 + cArr.length + 1 + i3, length2), length2);
        }
        if ((this.features & Feature.TrimStringFieldValue.mask) != 0) {
            strSubString = strSubString.trim();
        }
        char cCharAt3 = charAt(iIndexOf + 1);
        while (cCharAt3 != ',' && cCharAt3 != '}') {
            if (!JSONLexerBase.isWhitespace(cCharAt3)) {
                this.matchStat = -1;
                return stringDefaultValue();
            }
            iIndexOf++;
            cCharAt3 = charAt(iIndexOf + 1);
        }
        int i8 = iIndexOf + 1;
        this.bp = i8;
        this.ch = cCharAt3;
        if (cCharAt3 == ',') {
            int i9 = i8 + 1;
            this.bp = i9;
            this.ch = charAt(i9);
            this.matchStat = 3;
            return strSubString;
        }
        int i10 = i8 + 1;
        this.bp = i10;
        char cCharAt4 = charAt(i10);
        if (cCharAt4 == ',') {
            this.token = 16;
            int i11 = this.bp + 1;
            this.bp = i11;
            this.ch = charAt(i11);
        } else if (cCharAt4 == ']') {
            this.token = 15;
            int i12 = this.bp + 1;
            this.bp = i12;
            this.ch = charAt(i12);
        } else if (cCharAt4 == '}') {
            this.token = 13;
            int i13 = this.bp + 1;
            this.bp = i13;
            this.ch = charAt(i13);
        } else {
            if (cCharAt4 != 26) {
                this.bp = i;
                this.ch = c2;
                this.matchStat = -1;
                return stringDefaultValue();
            }
            this.token = 20;
        }
        this.matchStat = 4;
        return strSubString;
    }

    /* JADX WARN: Code restructure failed: missing block: B:47:0x00db, code lost:
    
        if (r9 != ']') goto L52;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00e1, code lost:
    
        if (r3.size() != 0) goto L52;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00e3, code lost:
    
        r2 = r1 + 1;
        r1 = charAt(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00ed, code lost:
    
        r17.matchStat = -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x00f0, code lost:
    
        return null;
     */
    @Override // com.icinfo.fastjson.parser.JSONLexerBase
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Collection<String> scanFieldStringArray(char[] cArr, Class<?> cls) {
        int i;
        int i2;
        char cCharAt;
        Collection<String> collection;
        boolean z;
        char cCharAt2;
        char cCharAt3;
        int i3;
        this.matchStat = 0;
        while (true) {
            char c2 = this.ch;
            if (c2 != '\n' && c2 != ' ') {
                break;
            }
            int i4 = this.bp + 1;
            this.bp = i4;
            this.ch = i4 >= this.len ? JSONLexer.EOI : this.text.charAt(i4);
        }
        if (!charArrayCompare(this.text, this.bp, cArr)) {
            this.matchStat = -2;
            return null;
        }
        Collection<String> collectionNewCollectionByType = newCollectionByType(cls);
        int i5 = this.bp;
        char c3 = this.ch;
        int length = cArr.length + i5;
        int i6 = length + 1;
        int i7 = -1;
        if (charAt(length) == '[') {
            int i8 = i6 + 1;
            char cCharAt4 = charAt(i6);
            while (true) {
                if (cCharAt4 == '\"') {
                    int iIndexOf = indexOf('\"', i8);
                    if (iIndexOf == i7) {
                        throw new JSONException("unclosed str");
                    }
                    String strSubString = subString(i8, iIndexOf - i8);
                    if (strSubString.indexOf(92) != i7) {
                        while (true) {
                            int i9 = 0;
                            for (int i10 = iIndexOf - 1; i10 >= 0 && charAt(i10) == '\\'; i10--) {
                                i9++;
                            }
                            if (i9 % 2 == 0) {
                                break;
                            }
                            iIndexOf = indexOf('\"', iIndexOf + 1);
                        }
                        int i11 = iIndexOf - i8;
                        strSubString = JSONLexerBase.readString(sub_chars(i8, i11), i11);
                    }
                    int i12 = iIndexOf + 1;
                    i3 = i12 + 1;
                    cCharAt3 = charAt(i12);
                    collectionNewCollectionByType.add(strSubString);
                } else {
                    if (cCharAt4 != 'n' || !this.text.startsWith("ull", i8)) {
                        break;
                    }
                    int i13 = i8 + 3;
                    cCharAt3 = charAt(i13);
                    collectionNewCollectionByType.add(null);
                    i3 = i13 + 1;
                }
                if (cCharAt3 == ',') {
                    cCharAt4 = charAt(i3);
                    i8 = i3 + 1;
                    i7 = -1;
                } else {
                    if (cCharAt3 != ']') {
                        this.matchStat = -1;
                        return null;
                    }
                    i2 = i3 + 1;
                    cCharAt2 = charAt(i3);
                    while (JSONLexerBase.isWhitespace(cCharAt2)) {
                        int i14 = i2 + 1;
                        char cCharAt5 = charAt(i2);
                        i2 = i14;
                        cCharAt2 = cCharAt5;
                    }
                }
            }
            collection = collectionNewCollectionByType;
            cCharAt = cCharAt2;
            i = 3;
        } else {
            if (!this.text.startsWith("ull", i6)) {
                this.matchStat = -1;
                return null;
            }
            i = 3;
            int i15 = i6 + 3;
            i2 = i15 + 1;
            cCharAt = charAt(i15);
            collection = null;
        }
        this.bp = i2;
        if (cCharAt == ',') {
            this.ch = charAt(i2);
            this.matchStat = i;
            return collection;
        }
        if (cCharAt != '}') {
            this.ch = c3;
            this.bp = i5;
            this.matchStat = -1;
            return null;
        }
        char cCharAt6 = charAt(i2);
        do {
            if (cCharAt6 == ',') {
                this.token = 16;
                int i16 = this.bp + 1;
                this.bp = i16;
                this.ch = charAt(i16);
            } else if (cCharAt6 == ']') {
                this.token = 15;
                int i17 = this.bp + 1;
                this.bp = i17;
                this.ch = charAt(i17);
            } else if (cCharAt6 == '}') {
                this.token = 13;
                int i18 = this.bp + 1;
                this.bp = i18;
                this.ch = charAt(i18);
            } else if (cCharAt6 == 26) {
                this.token = 20;
                this.ch = cCharAt6;
            } else {
                z = false;
                while (JSONLexerBase.isWhitespace(cCharAt6)) {
                    int i19 = i2 + 1;
                    char cCharAt7 = charAt(i2);
                    this.bp = i19;
                    z = true;
                    cCharAt6 = cCharAt7;
                    i2 = i19;
                }
            }
            this.matchStat = 4;
            return collection;
        } while (z);
        this.matchStat = -1;
        return null;
    }

    @Override // com.icinfo.fastjson.parser.JSONLexerBase
    public long scanFieldSymbol(char[] cArr) {
        this.matchStat = 0;
        while (!charArrayCompare(this.text, this.bp, cArr)) {
            if (!JSONLexerBase.isWhitespace(this.ch)) {
                this.matchStat = -2;
                return 0L;
            }
            next();
            while (JSONLexerBase.isWhitespace(this.ch)) {
                next();
            }
        }
        int length = this.bp + cArr.length;
        int i = length + 1;
        char cCharAt = charAt(length);
        if (cCharAt != '\"') {
            while (JSONLexerBase.isWhitespace(cCharAt)) {
                cCharAt = charAt(i);
                i++;
            }
            if (cCharAt != '\"') {
                this.matchStat = -1;
                return 0L;
            }
        }
        long j = -3750763034362895579L;
        while (true) {
            int i2 = i + 1;
            char cCharAt2 = charAt(i);
            if (cCharAt2 == '\"') {
                this.bp = i2;
                char cCharAt3 = charAt(i2);
                this.ch = cCharAt3;
                while (cCharAt3 != ',') {
                    if (cCharAt3 == '}') {
                        next();
                        skipWhitespace();
                        char current = getCurrent();
                        if (current == ',') {
                            this.token = 16;
                            int i3 = this.bp + 1;
                            this.bp = i3;
                            this.ch = charAt(i3);
                        } else if (current == ']') {
                            this.token = 15;
                            int i4 = this.bp + 1;
                            this.bp = i4;
                            this.ch = charAt(i4);
                        } else if (current == '}') {
                            this.token = 13;
                            int i5 = this.bp + 1;
                            this.bp = i5;
                            this.ch = charAt(i5);
                        } else {
                            if (current != 26) {
                                this.matchStat = -1;
                                return 0L;
                            }
                            this.token = 20;
                        }
                        this.matchStat = 4;
                        return j;
                    }
                    if (!JSONLexerBase.isWhitespace(cCharAt3)) {
                        this.matchStat = -1;
                        return 0L;
                    }
                    int i6 = this.bp + 1;
                    this.bp = i6;
                    cCharAt3 = charAt(i6);
                }
                int i7 = this.bp + 1;
                this.bp = i7;
                this.ch = charAt(i7);
                this.matchStat = 3;
                return j;
            }
            if (i2 > this.len) {
                this.matchStat = -1;
                return 0L;
            }
            j = (j ^ ((long) cCharAt2)) * 1099511628211L;
            i = i2;
        }
    }

    public boolean scanISO8601DateIfMatch() {
        return scanISO8601DateIfMatch(true);
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x007c, code lost:
    
        if (r3 != '.') goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x007e, code lost:
    
        r16.matchStat = -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0080, code lost:
    
        return 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0081, code lost:
    
        if (r7 == false) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0083, code lost:
    
        if (r3 == '\"') goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0085, code lost:
    
        r16.matchStat = -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0087, code lost:
    
        return 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0088, code lost:
    
        r3 = charAt(r13);
        r13 = r13 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x008f, code lost:
    
        if (r4 >= 0) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0091, code lost:
    
        r16.matchStat = -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0093, code lost:
    
        return 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0096, code lost:
    
        if (r3 != r17) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0098, code lost:
    
        r16.bp = r13;
        r16.ch = charAt(r13);
        r16.matchStat = 3;
        r16.token = 16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00a5, code lost:
    
        if (r8 == false) goto L95;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00a8, code lost:
    
        return -r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00ad, code lost:
    
        if (com.icinfo.fastjson.parser.JSONLexerBase.isWhitespace(r3) == false) goto L89;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00af, code lost:
    
        r3 = charAt(r13);
        r13 = r13 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00b7, code lost:
    
        r16.matchStat = -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x00b9, code lost:
    
        if (r8 == false) goto L96;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x00bc, code lost:
    
        return -r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:?, code lost:
    
        return r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:?, code lost:
    
        return r4;
     */
    @Override // com.icinfo.fastjson.parser.JSONLexerBase, com.icinfo.fastjson.parser.JSONLexer
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int scanInt(char c2) {
        this.matchStat = 0;
        int i = this.bp;
        int i2 = i + 1;
        char cCharAt = charAt(i);
        while (JSONLexerBase.isWhitespace(cCharAt)) {
            cCharAt = charAt(i2);
            i2++;
        }
        boolean z = cCharAt == '\"';
        if (z) {
            cCharAt = charAt(i2);
            i2++;
        }
        boolean z2 = cCharAt == '-';
        if (z2) {
            cCharAt = charAt(i2);
            i2++;
        }
        if (cCharAt < '0' || cCharAt > '9') {
            if (cCharAt == 'n') {
                int i3 = i2 + 1;
                if (charAt(i2) == 'u') {
                    int i4 = i3 + 1;
                    if (charAt(i3) == 'l') {
                        int i5 = i4 + 1;
                        if (charAt(i4) == 'l') {
                            this.matchStat = 5;
                            int i6 = i5 + 1;
                            char cCharAt2 = charAt(i5);
                            if (z && cCharAt2 == '\"') {
                                int i7 = i6 + 1;
                                char cCharAt3 = charAt(i6);
                                i6 = i7;
                                cCharAt2 = cCharAt3;
                            }
                            while (cCharAt2 != ',') {
                                if (cCharAt2 == ']') {
                                    this.bp = i6;
                                    this.ch = charAt(i6);
                                    this.matchStat = 5;
                                    this.token = 15;
                                    return 0;
                                }
                                if (!JSONLexerBase.isWhitespace(cCharAt2)) {
                                    this.matchStat = -1;
                                    return 0;
                                }
                                int i8 = i6 + 1;
                                char cCharAt4 = charAt(i6);
                                i6 = i8;
                                cCharAt2 = cCharAt4;
                            }
                            this.bp = i6;
                            this.ch = charAt(i6);
                            this.matchStat = 5;
                            this.token = 16;
                            return 0;
                        }
                    }
                }
            }
            this.matchStat = -1;
            return 0;
        }
        int i9 = cCharAt - '0';
        while (true) {
            int i10 = i2 + 1;
            char cCharAt5 = charAt(i2);
            if (cCharAt5 < '0' || cCharAt5 > '9') {
                break;
            }
            int i11 = i9 * 10;
            if (i11 < i9) {
                StringBuilder sbA = ko4.a("parseInt error : ");
                sbA.append(subString(i, i10 - 1));
                throw new JSONException(sbA.toString());
            }
            i9 = (cCharAt5 - '0') + i11;
            i2 = i10;
        }
    }

    @Override // com.icinfo.fastjson.parser.JSONLexerBase, com.icinfo.fastjson.parser.JSONLexer
    public long scanLong(char c2) {
        int i;
        char cCharAt;
        boolean z = false;
        this.matchStat = 0;
        int i2 = this.bp;
        int i3 = i2 + 1;
        char cCharAt2 = charAt(i2);
        boolean z2 = cCharAt2 == '\"';
        if (z2) {
            int i4 = i3 + 1;
            char cCharAt3 = charAt(i3);
            i3 = i4;
            cCharAt2 = cCharAt3;
        }
        boolean z3 = cCharAt2 == '-';
        if (z3) {
            int i5 = i3 + 1;
            char cCharAt4 = charAt(i3);
            i3 = i5;
            cCharAt2 = cCharAt4;
        }
        char c3 = '0';
        if (cCharAt2 >= '0' && cCharAt2 <= '9') {
            long j = cCharAt2 - '0';
            while (true) {
                i = i3 + 1;
                cCharAt = charAt(i3);
                if (cCharAt < c3 || cCharAt > '9') {
                    break;
                }
                j = (j * 10) + ((long) (cCharAt - '0'));
                i3 = i;
                c3 = '0';
            }
            if (cCharAt == '.') {
                this.matchStat = -1;
                return 0L;
            }
            if (z2) {
                if (cCharAt != '\"') {
                    this.matchStat = -1;
                    return 0L;
                }
                cCharAt = charAt(i);
                i++;
            }
            if (j >= 0 || (j == Long.MIN_VALUE && z3)) {
                z = true;
            }
            if (!z) {
                this.matchStat = -1;
                return 0L;
            }
            while (cCharAt != c2) {
                if (!JSONLexerBase.isWhitespace(cCharAt)) {
                    this.matchStat = -1;
                    return j;
                }
                cCharAt = charAt(i);
                i++;
            }
            this.bp = i;
            this.ch = charAt(i);
            this.matchStat = 3;
            this.token = 16;
            return z3 ? -j : j;
        }
        if (cCharAt2 == 'n') {
            int i6 = i3 + 1;
            if (charAt(i3) == 'u') {
                int i7 = i6 + 1;
                if (charAt(i6) == 'l') {
                    int i8 = i7 + 1;
                    if (charAt(i7) == 'l') {
                        this.matchStat = 5;
                        int i9 = i8 + 1;
                        char cCharAt5 = charAt(i8);
                        if (z2 && cCharAt5 == '\"') {
                            int i10 = i9 + 1;
                            char cCharAt6 = charAt(i9);
                            i9 = i10;
                            cCharAt5 = cCharAt6;
                        }
                        while (cCharAt5 != ',') {
                            if (cCharAt5 == ']') {
                                this.bp = i9;
                                this.ch = charAt(i9);
                                this.matchStat = 5;
                                this.token = 15;
                                return 0L;
                            }
                            if (!JSONLexerBase.isWhitespace(cCharAt5)) {
                                this.matchStat = -1;
                                return 0L;
                            }
                            int i11 = i9 + 1;
                            char cCharAt7 = charAt(i9);
                            i9 = i11;
                            cCharAt5 = cCharAt7;
                        }
                        this.bp = i9;
                        this.ch = charAt(i9);
                        this.matchStat = 5;
                        this.token = 16;
                        return 0L;
                    }
                }
            }
        }
        this.matchStat = -1;
        return 0L;
    }

    @Override // com.icinfo.fastjson.parser.JSONLexerBase, com.icinfo.fastjson.parser.JSONLexer
    public String scanTypeName(SymbolTable symbolTable) {
        int iIndexOf;
        if (!this.text.startsWith("\"@type\":\"", this.bp) || (iIndexOf = this.text.indexOf(34, this.bp + 9)) == -1) {
            return null;
        }
        int i = this.bp + 9;
        this.bp = i;
        int iCharAt = 0;
        while (i < iIndexOf) {
            iCharAt = (iCharAt * 31) + this.text.charAt(i);
            i++;
        }
        int i2 = this.bp;
        String strAddSymbol = addSymbol(i2, iIndexOf - i2, iCharAt, symbolTable);
        char cCharAt = this.text.charAt(iIndexOf + 1);
        if (cCharAt != ',' && cCharAt != ']') {
            return null;
        }
        int i3 = iIndexOf + 2;
        this.bp = i3;
        this.ch = this.text.charAt(i3);
        return strAddSymbol;
    }

    /* JADX WARN: Code restructure failed: missing block: B:41:0x0084, code lost:
    
        if (r3 == false) goto L63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x008c, code lost:
    
        throw new com.icinfo.fastjson.JSONException("illegal json.");
     */
    @Override // com.icinfo.fastjson.parser.JSONLexerBase
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean seekArrayToItem(int i) {
        if (i < 0) {
            throw new IllegalArgumentException(xo4.a("index must > 0, but ", i));
        }
        int i2 = this.token;
        if (i2 == 20) {
            return false;
        }
        if (i2 != 14) {
            throw new UnsupportedOperationException();
        }
        int i3 = 0;
        while (true) {
            boolean z = true;
            if (i3 >= i) {
                nextToken();
                return true;
            }
            skipWhitespace();
            char c2 = this.ch;
            if (c2 == '\"' || c2 == '\'') {
                skipString();
                char c3 = this.ch;
                if (c3 != ',') {
                    if (c3 != ']') {
                        throw new JSONException("illegal json.");
                    }
                    next();
                    nextToken(16);
                    return false;
                }
                next();
            } else {
                if (c2 != '{') {
                    if (c2 != '[') {
                        int i4 = this.bp + 1;
                        while (true) {
                            if (i4 >= this.text.length()) {
                                z = false;
                                break;
                            }
                            char cCharAt = this.text.charAt(i4);
                            if (cCharAt == ',') {
                                int i5 = i4 + 1;
                                this.bp = i5;
                                this.ch = charAt(i5);
                                break;
                            }
                            if (cCharAt == ']') {
                                int i6 = i4 + 1;
                                this.bp = i6;
                                this.ch = charAt(i6);
                                nextToken();
                                return false;
                            }
                            i4++;
                        }
                    } else {
                        next();
                        this.token = 14;
                        skipArray(false);
                    }
                } else {
                    next();
                    this.token = 12;
                    skipObject(false);
                }
                int i7 = this.token;
                if (i7 != 16) {
                    if (i7 == 15) {
                        return false;
                    }
                    throw new UnsupportedOperationException();
                }
            }
            i3++;
        }
    }

    @Override // com.icinfo.fastjson.parser.JSONLexerBase
    public int seekObjectToField(long j, boolean z) {
        char c2;
        int i = this.token;
        int i2 = -1;
        if (i == 20) {
            return -1;
        }
        if (i != 13) {
            int i3 = 15;
            if (i != 15) {
                int i4 = 16;
                if (i != 12 && i != 16) {
                    throw new UnsupportedOperationException(JSONToken.name(this.token));
                }
                while (true) {
                    char c3 = this.ch;
                    if (c3 == '}') {
                        next();
                        nextToken();
                        return i2;
                    }
                    if (c3 == 26) {
                        return i2;
                    }
                    if (c3 != '\"') {
                        skipWhitespace();
                    }
                    if (this.ch != '\"') {
                        throw new UnsupportedOperationException();
                    }
                    int i5 = this.bp + 1;
                    long j2 = -3750763034362895579L;
                    while (true) {
                        if (i5 >= this.text.length()) {
                            break;
                        }
                        char cCharAt = this.text.charAt(i5);
                        if (cCharAt == '\\') {
                            i5++;
                            if (i5 == this.text.length()) {
                                StringBuilder sbA = ko4.a("unclosed str, ");
                                sbA.append(info());
                                throw new JSONException(sbA.toString());
                            }
                            cCharAt = this.text.charAt(i5);
                        }
                        if (cCharAt == '\"') {
                            int i6 = i5 + 1;
                            this.bp = i6;
                            this.ch = i6 >= this.text.length() ? JSONLexer.EOI : this.text.charAt(this.bp);
                        } else {
                            j2 = (j2 ^ ((long) cCharAt)) * 1099511628211L;
                            i5++;
                        }
                    }
                    if (j2 == j) {
                        if (this.ch != ':') {
                            skipWhitespace();
                        }
                        if (this.ch != ':') {
                            return 3;
                        }
                        int i7 = this.bp + 1;
                        this.bp = i7;
                        char cCharAt2 = i7 >= this.text.length() ? JSONLexer.EOI : this.text.charAt(i7);
                        this.ch = cCharAt2;
                        if (cCharAt2 == ',') {
                            int i8 = this.bp + 1;
                            this.bp = i8;
                            this.ch = i8 >= this.text.length() ? JSONLexer.EOI : this.text.charAt(i8);
                            this.token = i4;
                            return 3;
                        }
                        if (cCharAt2 == ']') {
                            int i9 = this.bp + 1;
                            this.bp = i9;
                            this.ch = i9 >= this.text.length() ? JSONLexer.EOI : this.text.charAt(i9);
                            this.token = i3;
                            return 3;
                        }
                        if (cCharAt2 == '}') {
                            int i10 = this.bp + 1;
                            this.bp = i10;
                            this.ch = i10 >= this.text.length() ? JSONLexer.EOI : this.text.charAt(i10);
                            this.token = 13;
                            return 3;
                        }
                        if (cCharAt2 < '0' || cCharAt2 > '9') {
                            nextToken(2);
                            return 3;
                        }
                        this.sp = 0;
                        this.pos = this.bp;
                        scanNumber();
                        return 3;
                    }
                    if (this.ch != ':') {
                        skipWhitespace();
                    }
                    if (this.ch != ':') {
                        StringBuilder sbA2 = ko4.a("illegal json, ");
                        sbA2.append(info());
                        throw new JSONException(sbA2.toString());
                    }
                    int i11 = this.bp + 1;
                    this.bp = i11;
                    char cCharAt3 = i11 >= this.text.length() ? JSONLexer.EOI : this.text.charAt(i11);
                    this.ch = cCharAt3;
                    if (cCharAt3 != '\"' && cCharAt3 != '\'' && cCharAt3 != '{' && cCharAt3 != '[' && cCharAt3 != '0' && cCharAt3 != '1' && cCharAt3 != '2' && cCharAt3 != '3' && cCharAt3 != '4' && cCharAt3 != '5' && cCharAt3 != '6' && cCharAt3 != '7' && cCharAt3 != '8' && cCharAt3 != '9' && cCharAt3 != '+' && cCharAt3 != '-') {
                        skipWhitespace();
                    }
                    char c4 = this.ch;
                    if (c4 == '-' || c4 == '+' || (c4 >= '0' && c4 <= '9')) {
                        next();
                        while (true) {
                            c2 = this.ch;
                            if (c2 < '0' || c2 > '9') {
                                break;
                            }
                            next();
                        }
                        if (c2 == '.') {
                            next();
                            while (true) {
                                char c5 = this.ch;
                                if (c5 < '0' || c5 > '9') {
                                    break;
                                }
                                next();
                            }
                        }
                        char c6 = this.ch;
                        if (c6 == 'E' || c6 == 'e') {
                            next();
                            char c7 = this.ch;
                            if (c7 == '-' || c7 == '+') {
                                next();
                            }
                            while (true) {
                                char c8 = this.ch;
                                if (c8 < '0' || c8 > '9') {
                                    break;
                                }
                                next();
                            }
                        }
                        if (this.ch != ',') {
                            skipWhitespace();
                        }
                        if (this.ch == ',') {
                            next();
                        }
                    } else if (c4 == '\"') {
                        skipString();
                        char c9 = this.ch;
                        if (c9 != ',' && c9 != '}') {
                            skipWhitespace();
                        }
                        if (this.ch == ',') {
                            next();
                        }
                    } else if (c4 == 't') {
                        next();
                        if (this.ch == 'r') {
                            next();
                            if (this.ch == 'u') {
                                next();
                                if (this.ch == 'e') {
                                    next();
                                }
                            }
                        }
                        char c10 = this.ch;
                        if (c10 != ',' && c10 != '}') {
                            skipWhitespace();
                        }
                        if (this.ch == ',') {
                            next();
                        }
                    } else if (c4 == 'n') {
                        next();
                        if (this.ch == 'u') {
                            next();
                            if (this.ch == 'l') {
                                next();
                                if (this.ch == 'l') {
                                    next();
                                }
                            }
                        }
                        char c11 = this.ch;
                        if (c11 != ',' && c11 != '}') {
                            skipWhitespace();
                        }
                        if (this.ch == ',') {
                            next();
                        }
                    } else if (c4 == 'f') {
                        next();
                        if (this.ch == 'a') {
                            next();
                            if (this.ch == 'l') {
                                next();
                                if (this.ch == 's') {
                                    next();
                                    if (this.ch == 'e') {
                                        next();
                                    }
                                }
                            }
                        }
                        char c12 = this.ch;
                        if (c12 != ',' && c12 != '}') {
                            skipWhitespace();
                        }
                        if (this.ch == ',') {
                            next();
                        }
                    } else if (c4 == '{') {
                        int i12 = this.bp + 1;
                        this.bp = i12;
                        this.ch = i12 >= this.text.length() ? JSONLexer.EOI : this.text.charAt(i12);
                        if (z) {
                            this.token = 12;
                            return 1;
                        }
                        skipObject(false);
                        if (this.token == 13) {
                            return -1;
                        }
                    } else {
                        i2 = -1;
                        if (c4 != '[') {
                            throw new UnsupportedOperationException();
                        }
                        next();
                        if (z) {
                            this.token = 14;
                            return 2;
                        }
                        skipArray(false);
                        if (this.token == 13) {
                            return -1;
                        }
                        i3 = 15;
                        i4 = 16;
                    }
                    i2 = -1;
                    i3 = 15;
                    i4 = 16;
                }
            }
        }
        nextToken();
        return -1;
    }

    public void setTime(char c2, char c3, char c4, char c5, char c6, char c7) {
        this.calendar.set(11, (c3 - '0') + ((c2 - '0') * 10));
        this.calendar.set(12, (c5 - '0') + ((c4 - '0') * 10));
        this.calendar.set(13, (c7 - '0') + ((c6 - '0') * 10));
    }

    public void setTimeZone(char c2, char c3, char c4) {
        setTimeZone(c2, c3, c4, '0', '0');
    }

    @Override // com.icinfo.fastjson.parser.JSONLexerBase
    public final void skipArray() {
        skipArray(false);
    }

    @Override // com.icinfo.fastjson.parser.JSONLexerBase
    public final void skipObject() {
        skipObject(false);
    }

    public final void skipString() {
        if (this.ch != '\"') {
            throw new UnsupportedOperationException();
        }
        int i = this.bp;
        while (true) {
            i++;
            if (i >= this.text.length()) {
                throw new JSONException("unclosed str");
            }
            char cCharAt = this.text.charAt(i);
            if (cCharAt == '\\') {
                if (i < this.len - 1) {
                    i++;
                }
            } else if (cCharAt == '\"') {
                String str = this.text;
                int i2 = i + 1;
                this.bp = i2;
                this.ch = str.charAt(i2);
                return;
            }
        }
    }

    @Override // com.icinfo.fastjson.parser.JSONLexerBase, com.icinfo.fastjson.parser.JSONLexer
    public final String stringVal() {
        return !this.hasSpecial ? subString(this.np + 1, this.sp) : new String(this.sbuf, 0, this.sp);
    }

    @Override // com.icinfo.fastjson.parser.JSONLexerBase
    public final String subString(int i, int i2) {
        if (!ASMUtils.IS_ANDROID) {
            return this.text.substring(i, i2 + i);
        }
        char[] cArr = this.sbuf;
        if (i2 < cArr.length) {
            this.text.getChars(i, i + i2, cArr, 0);
            return new String(this.sbuf, 0, i2);
        }
        char[] cArr2 = new char[i2];
        this.text.getChars(i, i2 + i, cArr2, 0);
        return new String(cArr2);
    }

    @Override // com.icinfo.fastjson.parser.JSONLexerBase
    public final char[] sub_chars(int i, int i2) {
        if (ASMUtils.IS_ANDROID) {
            char[] cArr = this.sbuf;
            if (i2 < cArr.length) {
                this.text.getChars(i, i2 + i, cArr, 0);
                return this.sbuf;
            }
        }
        char[] cArr2 = new char[i2];
        this.text.getChars(i, i2 + i, cArr2, 0);
        return cArr2;
    }

    public JSONScanner(String str, int i) {
        super(i);
        this.text = str;
        this.len = str.length();
        this.bp = -1;
        next();
        if (this.ch == 65279) {
            next();
        }
    }

    public boolean scanISO8601DateIfMatch(boolean z) {
        return scanISO8601DateIfMatch(z, this.len - this.bp);
    }

    public void setTimeZone(char c2, char c3, char c4, char c5, char c6) {
        int i = (((c6 - '0') + ((c5 - '0') * 10)) * 60 * 1000) + (((c4 - '0') + ((c3 - '0') * 10)) * 3600 * 1000);
        if (c2 == '-') {
            i = -i;
        }
        if (this.calendar.getTimeZone().getRawOffset() != i) {
            this.calendar.setTimeZone(new SimpleTimeZone(i, Integer.toString(i)));
        }
    }

    public final void skipArray(boolean z) {
        int i = this.bp;
        boolean z2 = false;
        int i2 = 0;
        while (i < this.text.length()) {
            char cCharAt = this.text.charAt(i);
            if (cCharAt == '\\') {
                if (i >= this.len - 1) {
                    this.ch = cCharAt;
                    this.bp = i;
                    StringBuilder sbA = ko4.a("illegal str, ");
                    sbA.append(info());
                    throw new JSONException(sbA.toString());
                }
                i++;
            } else if (cCharAt == '\"') {
                z2 = !z2;
            } else if (cCharAt != '[') {
                char cCharAt2 = JSONLexer.EOI;
                if (cCharAt == '{' && z) {
                    int i3 = this.bp + 1;
                    this.bp = i3;
                    if (i3 < this.text.length()) {
                        cCharAt2 = this.text.charAt(i3);
                    }
                    this.ch = cCharAt2;
                    skipObject(z);
                } else if (cCharAt == ']' && !z2 && i2 - 1 == -1) {
                    int i4 = i + 1;
                    this.bp = i4;
                    if (i4 == this.text.length()) {
                        this.ch = JSONLexer.EOI;
                        this.token = 20;
                        return;
                    } else {
                        this.ch = this.text.charAt(this.bp);
                        nextToken(16);
                        return;
                    }
                }
            } else if (!z2) {
                i2++;
            }
            i++;
        }
        if (i != this.text.length()) {
            return;
        }
        StringBuilder sbA2 = ko4.a("illegal str, ");
        sbA2.append(info());
        throw new JSONException(sbA2.toString());
    }

    @Override // com.icinfo.fastjson.parser.JSONLexerBase
    public final void skipObject(boolean z) {
        int i = this.bp;
        boolean z2 = false;
        int i2 = 0;
        while (i < this.text.length()) {
            char cCharAt = this.text.charAt(i);
            if (cCharAt == '\\') {
                if (i >= this.len - 1) {
                    this.ch = cCharAt;
                    this.bp = i;
                    StringBuilder sbA = ko4.a("illegal str, ");
                    sbA.append(info());
                    throw new JSONException(sbA.toString());
                }
                i++;
            } else if (cCharAt == '\"') {
                z2 = !z2;
            } else if (cCharAt != '{') {
                if (cCharAt == '}' && !z2 && i2 - 1 == -1) {
                    int i3 = i + 1;
                    this.bp = i3;
                    int length = this.text.length();
                    char cCharAt2 = JSONLexer.EOI;
                    if (i3 == length) {
                        this.ch = JSONLexer.EOI;
                        this.token = 20;
                        return;
                    }
                    char cCharAt3 = this.text.charAt(this.bp);
                    this.ch = cCharAt3;
                    if (cCharAt3 == ',') {
                        this.token = 16;
                        int i4 = this.bp + 1;
                        this.bp = i4;
                        if (i4 < this.text.length()) {
                            cCharAt2 = this.text.charAt(i4);
                        }
                        this.ch = cCharAt2;
                        return;
                    }
                    if (cCharAt3 == '}') {
                        this.token = 13;
                        next();
                        return;
                    } else if (cCharAt3 != ']') {
                        nextToken(16);
                        return;
                    } else {
                        this.token = 15;
                        next();
                        return;
                    }
                }
            } else if (!z2) {
                i2++;
            }
            i++;
        }
        for (int i5 = 0; i5 < this.bp; i5++) {
            if (i5 < this.text.length() && this.text.charAt(i5) == ' ') {
                i++;
            }
        }
        if (i != this.text.length()) {
            return;
        }
        StringBuilder sbA2 = ko4.a("illegal str, ");
        sbA2.append(info());
        throw new JSONException(sbA2.toString());
    }

    private boolean scanISO8601DateIfMatch(boolean z, int i) {
        char cCharAt;
        char c2;
        char c3;
        char c4;
        int i2;
        int i3;
        int i4;
        int i5;
        char c5;
        char c6;
        char cCharAt2;
        char c7;
        char c8;
        char c9;
        int i6;
        char c10;
        char c11;
        char c12;
        char c13;
        char c14;
        char c15;
        int i7;
        int i8;
        char cCharAt3;
        char c16;
        char c17;
        char cA;
        char cA2;
        char cA3;
        char cCharAt4;
        if (i < 8) {
            return false;
        }
        char cCharAt5 = charAt(this.bp);
        char cCharAt6 = charAt(this.bp + 1);
        char cCharAt7 = charAt(this.bp + 2);
        char cCharAt8 = charAt(this.bp + 3);
        char cCharAt9 = charAt(this.bp + 4);
        char cCharAt10 = charAt(this.bp + 5);
        char cCharAt11 = charAt(this.bp + 6);
        char cCharAt12 = charAt(this.bp + 7);
        if (!z && i > 13) {
            char cCharAt13 = charAt((this.bp + i) - 1);
            char cCharAt14 = charAt((this.bp + i) - 2);
            if (cCharAt5 == '/' && cCharAt6 == 'D' && cCharAt7 == 'a' && cCharAt8 == 't' && cCharAt9 == 'e' && cCharAt10 == '(' && cCharAt13 == '/' && cCharAt14 == ')') {
                int i9 = -1;
                for (int i10 = 6; i10 < i; i10++) {
                    char cCharAt15 = charAt(this.bp + i10);
                    if (cCharAt15 != '+') {
                        if (cCharAt15 < '0' || cCharAt15 > '9') {
                            break;
                        }
                    } else {
                        i9 = i10;
                    }
                }
                if (i9 == -1) {
                    return false;
                }
                int i11 = this.bp;
                int i12 = i11 + 6;
                long j = Long.parseLong(subString(i12, (i11 + i9) - i12));
                Calendar calendar = Calendar.getInstance(this.timeZone, this.locale);
                this.calendar = calendar;
                calendar.setTimeInMillis(j);
                this.token = 5;
                return true;
            }
        }
        int i13 = 10;
        if (i == 8 || i == 14 || ((i == 16 && ((cCharAt4 = charAt(this.bp + 10)) == 'T' || cCharAt4 == ' ')) || (i == 17 && charAt(this.bp + 6) != '-'))) {
            if (z) {
                return false;
            }
            char cCharAt16 = charAt(this.bp + 8);
            boolean z2 = cCharAt9 == '-' && cCharAt12 == '-';
            boolean z3 = z2 && i == 16;
            boolean z4 = z2 && i == 17;
            if (z4 || z3) {
                cCharAt = charAt(this.bp + 9);
                c2 = cCharAt10;
                c3 = cCharAt11;
                c4 = cCharAt16;
            } else if (cCharAt9 == '-' && cCharAt11 == '-') {
                c3 = cCharAt10;
                cCharAt = cCharAt12;
                c2 = '0';
                c4 = '0';
            } else {
                c2 = cCharAt9;
                c3 = cCharAt10;
                c4 = cCharAt11;
                cCharAt = cCharAt12;
            }
            if (!checkDate(cCharAt5, cCharAt6, cCharAt7, cCharAt8, c2, c3, c4, cCharAt)) {
                return false;
            }
            setCalendar(cCharAt5, cCharAt6, cCharAt7, cCharAt8, c2, c3, c4, cCharAt);
            if (i != 8) {
                char cCharAt17 = charAt(this.bp + 9);
                char cCharAt18 = charAt(this.bp + 10);
                char cCharAt19 = charAt(this.bp + 11);
                char cCharAt20 = charAt(this.bp + 12);
                char cCharAt21 = charAt(this.bp + 13);
                if ((z4 && cCharAt18 == 'T' && cCharAt21 == ':' && charAt(this.bp + 16) == 'Z') || (z3 && ((cCharAt18 == ' ' || cCharAt18 == 'T') && cCharAt21 == ':'))) {
                    char cCharAt22 = charAt(this.bp + 14);
                    cCharAt2 = charAt(this.bp + 15);
                    c6 = cCharAt22;
                    c8 = cCharAt19;
                    c5 = cCharAt20;
                    c9 = '0';
                    c7 = '0';
                } else {
                    c5 = cCharAt17;
                    c6 = cCharAt18;
                    cCharAt2 = cCharAt19;
                    c7 = cCharAt21;
                    c8 = cCharAt16;
                    c9 = cCharAt20;
                }
                if (!checkTime(c8, c5, c6, cCharAt2, c9, c7)) {
                    return false;
                }
                if (i != 17 || z4) {
                    i6 = 0;
                } else {
                    char cCharAt23 = charAt(this.bp + 14);
                    char cCharAt24 = charAt(this.bp + 15);
                    char cCharAt25 = charAt(this.bp + 16);
                    if (cCharAt23 < '0' || cCharAt23 > '9' || cCharAt24 < '0' || cCharAt24 > '9' || cCharAt25 < '0' || cCharAt25 > '9') {
                        return false;
                    }
                    i6 = (cCharAt25 - '0') + ((cCharAt24 - '0') * 10) + ((cCharAt23 - '0') * 100);
                }
                i3 = (c7 - '0') + ((c9 - '0') * 10);
                i4 = i6;
                i2 = (cCharAt2 - '0') + ((c6 - '0') * 10);
                i5 = (c5 - '0') + ((c8 - '0') * 10);
            } else {
                i2 = 0;
                i3 = 0;
                i4 = 0;
                i5 = 0;
            }
            this.calendar.set(11, i5);
            this.calendar.set(12, i2);
            this.calendar.set(13, i3);
            this.calendar.set(14, i4);
            this.token = 5;
            return true;
        }
        if (i < 9) {
            return false;
        }
        char cCharAt26 = charAt(this.bp + 8);
        char cCharAt27 = charAt(this.bp + 9);
        if ((cCharAt9 == '-' && cCharAt12 == '-') || (cCharAt9 == '/' && cCharAt12 == '/')) {
            cCharAt9 = cCharAt10;
            cCharAt10 = cCharAt11;
            if (cCharAt27 == ' ') {
                cCharAt12 = cCharAt26;
                cCharAt11 = '0';
                i13 = 9;
                c15 = cCharAt11;
                cCharAt27 = cCharAt8;
                c14 = cCharAt7;
                c12 = cCharAt10;
                c10 = cCharAt6;
                cCharAt6 = cCharAt12;
                c11 = cCharAt9;
                c13 = cCharAt5;
            } else {
                cCharAt12 = cCharAt27;
                cCharAt11 = cCharAt26;
                c15 = cCharAt11;
                cCharAt27 = cCharAt8;
                c14 = cCharAt7;
                c12 = cCharAt10;
                c10 = cCharAt6;
                cCharAt6 = cCharAt12;
                c11 = cCharAt9;
                c13 = cCharAt5;
            }
        } else {
            if (cCharAt9 == '-' && cCharAt11 == '-') {
                if (cCharAt26 == ' ') {
                    cCharAt9 = '0';
                    cCharAt11 = '0';
                } else {
                    cCharAt11 = cCharAt12;
                    cCharAt12 = cCharAt26;
                    cCharAt9 = '0';
                    i13 = 9;
                    c15 = cCharAt11;
                    cCharAt27 = cCharAt8;
                    c14 = cCharAt7;
                    c12 = cCharAt10;
                    c10 = cCharAt6;
                    cCharAt6 = cCharAt12;
                    c11 = cCharAt9;
                    c13 = cCharAt5;
                }
            } else if ((cCharAt7 == '.' && cCharAt10 == '.') || (cCharAt7 == '-' && cCharAt10 == '-')) {
                c10 = cCharAt12;
                c11 = cCharAt8;
                i13 = 10;
                c12 = cCharAt9;
                c13 = cCharAt11;
                c14 = cCharAt26;
                c15 = cCharAt5;
            } else {
                if (cCharAt26 != 'T') {
                    if (cCharAt9 != 24180 && cCharAt9 != 45380) {
                        return false;
                    }
                    if (cCharAt12 != 26376 && cCharAt12 != 50900) {
                        if (cCharAt11 != 26376 && cCharAt11 != 50900) {
                            return false;
                        }
                        if (cCharAt26 == 26085 || cCharAt26 == 51068) {
                            cCharAt9 = '0';
                        } else {
                            if (cCharAt27 != 26085 && cCharAt27 != 51068) {
                                return false;
                            }
                            cCharAt11 = cCharAt12;
                            cCharAt12 = cCharAt26;
                            cCharAt9 = '0';
                            i13 = 10;
                        }
                    } else if (cCharAt27 == 26085 || cCharAt27 == 51068) {
                        cCharAt9 = cCharAt10;
                        cCharAt10 = cCharAt11;
                        cCharAt12 = cCharAt26;
                    } else {
                        if (charAt(this.bp + 10) != 26085 && charAt(this.bp + 10) != 51068) {
                            return false;
                        }
                        cCharAt9 = cCharAt10;
                        cCharAt10 = cCharAt11;
                        cCharAt12 = cCharAt27;
                        cCharAt11 = cCharAt26;
                        i13 = 11;
                    }
                    cCharAt11 = '0';
                    i13 = 10;
                }
                c15 = cCharAt11;
                cCharAt27 = cCharAt8;
                c14 = cCharAt7;
                c12 = cCharAt10;
                c10 = cCharAt6;
                cCharAt6 = cCharAt12;
                c11 = cCharAt9;
                c13 = cCharAt5;
            }
            i13 = 8;
            c15 = cCharAt11;
            cCharAt27 = cCharAt8;
            c14 = cCharAt7;
            c12 = cCharAt10;
            c10 = cCharAt6;
            cCharAt6 = cCharAt12;
            c11 = cCharAt9;
            c13 = cCharAt5;
        }
        if (!checkDate(c13, c10, c14, cCharAt27, c11, c12, c15, cCharAt6)) {
            return false;
        }
        setCalendar(c13, c10, c14, cCharAt27, c11, c12, c15, cCharAt6);
        char cCharAt28 = charAt(this.bp + i13);
        char c18 = 'T';
        if (cCharAt28 == 'T') {
            if (i == 16 && i13 == 8 && charAt(this.bp + 15) == 'Z') {
                char cA4 = vx4.a(this.bp, i13, 1, this);
                char cA5 = vx4.a(this.bp, i13, 2, this);
                char cA6 = vx4.a(this.bp, i13, 3, this);
                char cA7 = vx4.a(this.bp, i13, 4, this);
                char cA8 = vx4.a(this.bp, i13, 5, this);
                char cA9 = vx4.a(this.bp, i13, 6, this);
                if (!checkTime(cA4, cA5, cA6, cA7, cA8, cA9)) {
                    return false;
                }
                setTime(cA4, cA5, cA6, cA7, cA8, cA9);
                this.calendar.set(14, 0);
                if (this.calendar.getTimeZone().getRawOffset() != 0) {
                    String[] availableIDs = TimeZone.getAvailableIDs(0);
                    if (availableIDs.length > 0) {
                        this.calendar.setTimeZone(TimeZone.getTimeZone(availableIDs[0]));
                    }
                }
                this.token = 5;
                return true;
            }
            c18 = 'T';
        }
        if (cCharAt28 != c18 && (cCharAt28 != ' ' || z)) {
            if (cCharAt28 != '\"' && cCharAt28 != 26 && cCharAt28 != 26085 && cCharAt28 != 51068) {
                if ((cCharAt28 != '+' && cCharAt28 != '-') || this.len != i13 + 6 || vx4.a(this.bp, i13, 3, this) != ':' || vx4.a(this.bp, i13, 4, this) != '0' || vx4.a(this.bp, i13, 5, this) != '0') {
                    return false;
                }
                setTime('0', '0', '0', '0', '0', '0');
                this.calendar.set(14, 0);
                setTimeZone(cCharAt28, vx4.a(this.bp, i13, 1, this), charAt(this.bp + i13 + 2));
                return true;
            }
            this.calendar.set(11, 0);
            this.calendar.set(12, 0);
            this.calendar.set(13, 0);
            this.calendar.set(14, 0);
            int i14 = this.bp + i13;
            this.bp = i14;
            this.ch = charAt(i14);
            this.token = 5;
            return true;
        }
        if (i < i13 + 9 || vx4.a(this.bp, i13, 3, this) != ':') {
            return false;
        }
        int i15 = 6;
        if (vx4.a(this.bp, i13, 6, this) != ':') {
            return false;
        }
        char cA10 = vx4.a(this.bp, i13, 1, this);
        char cA11 = vx4.a(this.bp, i13, 2, this);
        char cA12 = vx4.a(this.bp, i13, 4, this);
        char cA13 = vx4.a(this.bp, i13, 5, this);
        char cA14 = vx4.a(this.bp, i13, 7, this);
        char cA15 = vx4.a(this.bp, i13, 8, this);
        if (!checkTime(cA10, cA11, cA12, cA13, cA14, cA15)) {
            return false;
        }
        setTime(cA10, cA11, cA12, cA13, cA14, cA15);
        if (vx4.a(this.bp, i13, 9, this) == '.') {
            int i16 = i13 + 11;
            if (i < i16 || (cA = vx4.a(this.bp, i13, 10, this)) < '0' || cA > '9') {
                return false;
            }
            i8 = cA - '0';
            if (i <= i16 || (cA3 = vx4.a(this.bp, i13, 11, this)) < '0' || cA3 > '9') {
                i7 = 1;
            } else {
                i8 = (cA3 - '0') + (i8 * 10);
                i7 = 2;
            }
            if (i7 == 2 && (cA2 = vx4.a(this.bp, i13, 12, this)) >= '0' && cA2 <= '9') {
                i8 = (cA2 - '0') + (i8 * 10);
                i7 = 3;
            }
        } else {
            i7 = -1;
            i8 = 0;
        }
        this.calendar.set(14, i8);
        char cCharAt29 = charAt(this.bp + i13 + 10 + i7);
        if (cCharAt29 == ' ') {
            i7++;
            cCharAt29 = charAt(this.bp + i13 + 10 + i7);
        }
        int i17 = i7;
        if (cCharAt29 == '+' || cCharAt29 == '-') {
            char cCharAt30 = charAt(this.bp + i13 + 10 + i17 + 1);
            if (cCharAt30 < '0' || cCharAt30 > '1' || (cCharAt3 = charAt(this.bp + i13 + 10 + i17 + 2)) < '0' || cCharAt3 > '9') {
                return false;
            }
            char cCharAt31 = charAt(this.bp + i13 + 10 + i17 + 3);
            if (cCharAt31 == ':') {
                char cCharAt32 = charAt(this.bp + i13 + 10 + i17 + 4);
                char cCharAt33 = charAt(this.bp + i13 + 10 + i17 + 5);
                if (cCharAt32 == '4' && cCharAt33 == '5') {
                    if (cCharAt30 != '1' || (cCharAt3 != '2' && cCharAt3 != '3')) {
                        if (cCharAt30 != '0') {
                            return false;
                        }
                        if (cCharAt3 != '5' && cCharAt3 != '8') {
                            return false;
                        }
                    }
                } else if ((cCharAt32 != '0' && cCharAt32 != '3') || cCharAt33 != '0') {
                    return false;
                }
                c17 = cCharAt32;
                c16 = cCharAt33;
            } else if (cCharAt31 == '0') {
                char cCharAt34 = charAt(this.bp + i13 + 10 + i17 + 4);
                if (cCharAt34 != '0' && cCharAt34 != '3') {
                    return false;
                }
                c17 = cCharAt34;
                c16 = '0';
                i15 = 5;
            } else if (cCharAt31 == '3' && charAt(this.bp + i13 + 10 + i17 + 4) == '0') {
                c16 = '0';
                i15 = 5;
                c17 = '3';
            } else if (cCharAt31 == '4' && charAt(this.bp + i13 + 10 + i17 + 4) == '5') {
                c16 = '5';
                i15 = 5;
                c17 = '4';
            } else {
                c16 = '0';
                i15 = 3;
                c17 = '0';
            }
            setTimeZone(cCharAt29, cCharAt30, cCharAt3, c17, c16);
        } else if (cCharAt29 == 'Z') {
            if (this.calendar.getTimeZone().getRawOffset() != 0) {
                String[] availableIDs2 = TimeZone.getAvailableIDs(0);
                if (availableIDs2.length > 0) {
                    this.calendar.setTimeZone(TimeZone.getTimeZone(availableIDs2[0]));
                }
            }
            i15 = 1;
        } else {
            i15 = 0;
        }
        int i18 = i13 + 10 + i17 + i15;
        char cCharAt35 = charAt(this.bp + i18);
        if (cCharAt35 != 26 && cCharAt35 != '\"') {
            return false;
        }
        int i19 = this.bp + i18;
        this.bp = i19;
        this.ch = charAt(i19);
        this.token = 5;
        return true;
    }

    @Override // com.icinfo.fastjson.parser.JSONLexerBase
    public final boolean charArrayCompare(char[] cArr) {
        return charArrayCompare(this.text, this.bp, cArr);
    }

    public JSONScanner(char[] cArr, int i) {
        this(cArr, i, JSON.DEFAULT_PARSER_FEATURE);
    }

    public JSONScanner(char[] cArr, int i, int i2) {
        this(new String(cArr, 0, i), i2);
    }

    @Override // com.icinfo.fastjson.parser.JSONLexerBase
    public String[] scanFieldStringArray(char[] cArr, int i, SymbolTable symbolTable) {
        int i2;
        char cCharAt;
        int i3 = this.bp;
        char c2 = this.ch;
        while (JSONLexerBase.isWhitespace(this.ch)) {
            next();
        }
        if (cArr != null) {
            this.matchStat = 0;
            if (!charArrayCompare(cArr)) {
                this.matchStat = -2;
                return null;
            }
            int length = this.bp + cArr.length;
            int i4 = length + 1;
            char cCharAt2 = this.text.charAt(length);
            while (JSONLexerBase.isWhitespace(cCharAt2)) {
                cCharAt2 = this.text.charAt(i4);
                i4++;
            }
            if (cCharAt2 == ':') {
                i2 = i4 + 1;
                cCharAt = this.text.charAt(i4);
                while (JSONLexerBase.isWhitespace(cCharAt)) {
                    cCharAt = this.text.charAt(i2);
                    i2++;
                }
            } else {
                this.matchStat = -1;
                return null;
            }
        } else {
            i2 = this.bp + 1;
            cCharAt = this.ch;
        }
        if (cCharAt == '[') {
            this.bp = i2;
            this.ch = this.text.charAt(i2);
            String[] strArr = i >= 0 ? new String[i] : new String[4];
            int i5 = 0;
            while (true) {
                if (JSONLexerBase.isWhitespace(this.ch)) {
                    next();
                } else {
                    if (this.ch != '\"') {
                        this.bp = i3;
                        this.ch = c2;
                        this.matchStat = -1;
                        return null;
                    }
                    String strScanSymbol = scanSymbol(symbolTable, '\"');
                    if (i5 == strArr.length) {
                        String[] strArr2 = new String[strArr.length + (strArr.length >> 1) + 1];
                        System.arraycopy(strArr, 0, strArr2, 0, strArr.length);
                        strArr = strArr2;
                    }
                    int i6 = i5 + 1;
                    strArr[i5] = strScanSymbol;
                    while (JSONLexerBase.isWhitespace(this.ch)) {
                        next();
                    }
                    if (this.ch == ',') {
                        next();
                        i5 = i6;
                    } else {
                        if (strArr.length != i6) {
                            String[] strArr3 = new String[i6];
                            System.arraycopy(strArr, 0, strArr3, 0, i6);
                            strArr = strArr3;
                        }
                        while (JSONLexerBase.isWhitespace(this.ch)) {
                            next();
                        }
                        if (this.ch == ']') {
                            next();
                            return strArr;
                        }
                        this.bp = i3;
                        this.ch = c2;
                        this.matchStat = -1;
                        return null;
                    }
                }
            }
        } else {
            if (cCharAt == 'n' && this.text.startsWith("ull", this.bp + 1)) {
                int i7 = this.bp + 4;
                this.bp = i7;
                this.ch = this.text.charAt(i7);
                return null;
            }
            this.matchStat = -1;
            return null;
        }
    }

    @Override // com.icinfo.fastjson.parser.JSONLexerBase
    public int seekObjectToField(long[] jArr) {
        char c2;
        int i = this.token;
        if (i != 12 && i != 16) {
            throw new UnsupportedOperationException();
        }
        while (true) {
            char c3 = this.ch;
            if (c3 == '}') {
                next();
                nextToken();
                this.matchStat = -1;
                return -1;
            }
            char cCharAt = JSONLexer.EOI;
            if (c3 == 26) {
                this.matchStat = -1;
                return -1;
            }
            if (c3 != '\"') {
                skipWhitespace();
            }
            if (this.ch == '\"') {
                int i2 = this.bp + 1;
                long j = -3750763034362895579L;
                while (true) {
                    if (i2 >= this.text.length()) {
                        break;
                    }
                    char cCharAt2 = this.text.charAt(i2);
                    if (cCharAt2 == '\\') {
                        i2++;
                        if (i2 != this.text.length()) {
                            cCharAt2 = this.text.charAt(i2);
                        } else {
                            StringBuilder sbA = ko4.a("unclosed str, ");
                            sbA.append(info());
                            throw new JSONException(sbA.toString());
                        }
                    }
                    if (cCharAt2 == '\"') {
                        int i3 = i2 + 1;
                        this.bp = i3;
                        this.ch = i3 >= this.text.length() ? JSONLexer.EOI : this.text.charAt(this.bp);
                    } else {
                        j = (j ^ ((long) cCharAt2)) * 1099511628211L;
                        i2++;
                    }
                }
                int i4 = 0;
                while (true) {
                    if (i4 >= jArr.length) {
                        i4 = -1;
                        break;
                    }
                    if (j == jArr[i4]) {
                        break;
                    }
                    i4++;
                }
                if (i4 != -1) {
                    if (this.ch != ':') {
                        skipWhitespace();
                    }
                    if (this.ch == ':') {
                        int i5 = this.bp + 1;
                        this.bp = i5;
                        char cCharAt3 = i5 >= this.text.length() ? JSONLexer.EOI : this.text.charAt(i5);
                        this.ch = cCharAt3;
                        if (cCharAt3 == ',') {
                            int i6 = this.bp + 1;
                            this.bp = i6;
                            if (i6 < this.text.length()) {
                                cCharAt = this.text.charAt(i6);
                            }
                            this.ch = cCharAt;
                            this.token = 16;
                        } else if (cCharAt3 == ']') {
                            int i7 = this.bp + 1;
                            this.bp = i7;
                            if (i7 < this.text.length()) {
                                cCharAt = this.text.charAt(i7);
                            }
                            this.ch = cCharAt;
                            this.token = 15;
                        } else if (cCharAt3 == '}') {
                            int i8 = this.bp + 1;
                            this.bp = i8;
                            if (i8 < this.text.length()) {
                                cCharAt = this.text.charAt(i8);
                            }
                            this.ch = cCharAt;
                            this.token = 13;
                        } else if (cCharAt3 >= '0' && cCharAt3 <= '9') {
                            this.sp = 0;
                            this.pos = this.bp;
                            scanNumber();
                        } else {
                            nextToken(2);
                        }
                    }
                    this.matchStat = 3;
                    return i4;
                }
                if (this.ch != ':') {
                    skipWhitespace();
                }
                if (this.ch == ':') {
                    int i9 = this.bp + 1;
                    this.bp = i9;
                    char cCharAt4 = i9 >= this.text.length() ? JSONLexer.EOI : this.text.charAt(i9);
                    this.ch = cCharAt4;
                    if (cCharAt4 != '\"' && cCharAt4 != '\'' && cCharAt4 != '{' && cCharAt4 != '[' && cCharAt4 != '0' && cCharAt4 != '1' && cCharAt4 != '2' && cCharAt4 != '3' && cCharAt4 != '4' && cCharAt4 != '5' && cCharAt4 != '6' && cCharAt4 != '7' && cCharAt4 != '8' && cCharAt4 != '9' && cCharAt4 != '+' && cCharAt4 != '-') {
                        skipWhitespace();
                    }
                    char c4 = this.ch;
                    if (c4 == '-' || c4 == '+' || (c4 >= '0' && c4 <= '9')) {
                        next();
                        while (true) {
                            c2 = this.ch;
                            if (c2 < '0' || c2 > '9') {
                                break;
                            }
                            next();
                        }
                        if (c2 == '.') {
                            next();
                            while (true) {
                                char c5 = this.ch;
                                if (c5 < '0' || c5 > '9') {
                                    break;
                                }
                                next();
                            }
                        }
                        char c6 = this.ch;
                        if (c6 == 'E' || c6 == 'e') {
                            next();
                            char c7 = this.ch;
                            if (c7 == '-' || c7 == '+') {
                                next();
                            }
                            while (true) {
                                char c8 = this.ch;
                                if (c8 < '0' || c8 > '9') {
                                    break;
                                }
                                next();
                            }
                        }
                        if (this.ch != ',') {
                            skipWhitespace();
                        }
                        if (this.ch == ',') {
                            next();
                        }
                    } else if (c4 == '\"') {
                        skipString();
                        char c9 = this.ch;
                        if (c9 != ',' && c9 != '}') {
                            skipWhitespace();
                        }
                        if (this.ch == ',') {
                            next();
                        }
                    } else if (c4 == '{') {
                        int i10 = this.bp + 1;
                        this.bp = i10;
                        if (i10 < this.text.length()) {
                            cCharAt = this.text.charAt(i10);
                        }
                        this.ch = cCharAt;
                        skipObject(false);
                    } else if (c4 == '[') {
                        next();
                        skipArray(false);
                    } else {
                        throw new UnsupportedOperationException();
                    }
                } else {
                    StringBuilder sbA2 = ko4.a("illegal json, ");
                    sbA2.append(info());
                    throw new JSONException(sbA2.toString());
                }
            } else {
                throw new UnsupportedOperationException();
            }
        }
    }
}
