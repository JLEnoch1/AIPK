package freemarker.core;

import com.beizi.fusion.widget.ScrollClickView;
import defpackage.iq3;
import defpackage.kj4;
import defpackage.pj4;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.Arrays;
import java.util.Currency;
import java.util.HashMap;
import java.util.Locale;
import java.util.Set;

/* JADX INFO: loaded from: classes5.dex */
class ExtendedDecimalFormatParser {
    private static final HashMap<String, ? extends n> f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f20975a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f20976b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final DecimalFormatSymbols f20977c;
    private RoundingMode d;
    private Integer e;

    private static class InvalidParameterValueException extends Exception {
        private final String message;

        public InvalidParameterValueException(String str) {
            this.message = str;
        }
    }

    static class a implements n {
        a() {
        }

        @Override // freemarker.core.ExtendedDecimalFormatParser.n
        public void a(ExtendedDecimalFormatParser extendedDecimalFormatParser, String str) throws InvalidParameterValueException {
            if (str.length() != 1) {
                throw new InvalidParameterValueException("Must contain exactly 1 character.");
            }
            extendedDecimalFormatParser.f20977c.setPercent(str.charAt(0));
        }
    }

    static class b implements n {
        b() {
        }

        @Override // freemarker.core.ExtendedDecimalFormatParser.n
        public void a(ExtendedDecimalFormatParser extendedDecimalFormatParser, String str) throws InvalidParameterValueException {
            if (str.length() != 1) {
                throw new InvalidParameterValueException("Must contain exactly 1 character.");
            }
            extendedDecimalFormatParser.f20977c.setPerMill(str.charAt(0));
        }
    }

    static class c implements n {
        c() {
        }

        @Override // freemarker.core.ExtendedDecimalFormatParser.n
        public void a(ExtendedDecimalFormatParser extendedDecimalFormatParser, String str) throws InvalidParameterValueException {
            if (str.length() != 1) {
                throw new InvalidParameterValueException("Must contain exactly 1 character.");
            }
            extendedDecimalFormatParser.f20977c.setZeroDigit(str.charAt(0));
        }
    }

    static class d implements n {
        d() {
        }

        @Override // freemarker.core.ExtendedDecimalFormatParser.n
        public void a(ExtendedDecimalFormatParser extendedDecimalFormatParser, String str) throws InvalidParameterValueException {
            try {
                extendedDecimalFormatParser.f20977c.setCurrency(Currency.getInstance(str));
            } catch (IllegalArgumentException unused) {
                throw new InvalidParameterValueException("Not a known ISO 4217 code.");
            }
        }
    }

    static class e implements n {
        e() {
        }

        @Override // freemarker.core.ExtendedDecimalFormatParser.n
        public void a(ExtendedDecimalFormatParser extendedDecimalFormatParser, String str) throws InvalidParameterValueException {
            RoundingMode roundingMode;
            if (str.equals("up")) {
                roundingMode = RoundingMode.UP;
            } else if (str.equals(ScrollClickView.DIR_DOWN)) {
                roundingMode = RoundingMode.DOWN;
            } else if (str.equals("ceiling")) {
                roundingMode = RoundingMode.CEILING;
            } else if (str.equals("floor")) {
                roundingMode = RoundingMode.FLOOR;
            } else if (str.equals("halfDown")) {
                roundingMode = RoundingMode.HALF_DOWN;
            } else if (str.equals("halfEven")) {
                roundingMode = RoundingMode.HALF_EVEN;
            } else if (str.equals("halfUp")) {
                roundingMode = RoundingMode.HALF_UP;
            } else {
                if (!str.equals("unnecessary")) {
                    throw new InvalidParameterValueException("Should be one of: up, down, ceiling, floor, halfDown, halfEven, unnecessary");
                }
                roundingMode = RoundingMode.UNNECESSARY;
            }
            if (pj4.f25259b == null) {
                throw new InvalidParameterValueException("For setting the rounding mode you need Java 6 or later.");
            }
            extendedDecimalFormatParser.d = roundingMode;
        }
    }

    static class f implements n {
        f() {
        }

        @Override // freemarker.core.ExtendedDecimalFormatParser.n
        public void a(ExtendedDecimalFormatParser extendedDecimalFormatParser, String str) throws InvalidParameterValueException {
            try {
                extendedDecimalFormatParser.e = Integer.valueOf(str);
            } catch (NumberFormatException unused) {
                throw new InvalidParameterValueException("Malformed integer.");
            }
        }
    }

    static class g implements n {
        g() {
        }

        @Override // freemarker.core.ExtendedDecimalFormatParser.n
        public void a(ExtendedDecimalFormatParser extendedDecimalFormatParser, String str) throws InvalidParameterValueException {
            if (str.length() != 1) {
                throw new InvalidParameterValueException("Must contain exactly 1 character.");
            }
            extendedDecimalFormatParser.f20977c.setDecimalSeparator(str.charAt(0));
        }
    }

    static class h implements n {
        h() {
        }

        @Override // freemarker.core.ExtendedDecimalFormatParser.n
        public void a(ExtendedDecimalFormatParser extendedDecimalFormatParser, String str) throws InvalidParameterValueException {
            if (str.length() != 1) {
                throw new InvalidParameterValueException("Must contain exactly 1 character.");
            }
            extendedDecimalFormatParser.f20977c.setMonetaryDecimalSeparator(str.charAt(0));
        }
    }

    static class i implements n {
        i() {
        }

        @Override // freemarker.core.ExtendedDecimalFormatParser.n
        public void a(ExtendedDecimalFormatParser extendedDecimalFormatParser, String str) throws InvalidParameterValueException {
            if (str.length() != 1) {
                throw new InvalidParameterValueException("Must contain exactly 1 character.");
            }
            extendedDecimalFormatParser.f20977c.setGroupingSeparator(str.charAt(0));
        }
    }

    static class j implements n {
        j() {
        }

        @Override // freemarker.core.ExtendedDecimalFormatParser.n
        public void a(ExtendedDecimalFormatParser extendedDecimalFormatParser, String str) throws InvalidParameterValueException {
            kj4 kj4Var = pj4.f25259b;
            if (kj4Var == null) {
                throw new InvalidParameterValueException("For setting the exponent separator you need Java 6 or later.");
            }
            kj4Var.b(extendedDecimalFormatParser.f20977c, str);
        }
    }

    static class k implements n {
        k() {
        }

        @Override // freemarker.core.ExtendedDecimalFormatParser.n
        public void a(ExtendedDecimalFormatParser extendedDecimalFormatParser, String str) throws InvalidParameterValueException {
            if (str.length() != 1) {
                throw new InvalidParameterValueException("Must contain exactly 1 character.");
            }
            extendedDecimalFormatParser.f20977c.setMinusSign(str.charAt(0));
        }
    }

    static class l implements n {
        l() {
        }

        @Override // freemarker.core.ExtendedDecimalFormatParser.n
        public void a(ExtendedDecimalFormatParser extendedDecimalFormatParser, String str) throws InvalidParameterValueException {
            extendedDecimalFormatParser.f20977c.setInfinity(str);
        }
    }

    static class m implements n {
        m() {
        }

        @Override // freemarker.core.ExtendedDecimalFormatParser.n
        public void a(ExtendedDecimalFormatParser extendedDecimalFormatParser, String str) throws InvalidParameterValueException {
            extendedDecimalFormatParser.f20977c.setNaN(str);
        }
    }

    private interface n {
        void a(ExtendedDecimalFormatParser extendedDecimalFormatParser, String str) throws InvalidParameterValueException;
    }

    static {
        HashMap<String, ? extends n> map = new HashMap<>();
        map.put("roundingMode", new e());
        f fVar = new f();
        map.put("multiplier", fVar);
        map.put("multipier", fVar);
        map.put("decimalSeparator", new g());
        map.put("monetaryDecimalSeparator", new h());
        map.put("groupingSeparator", new i());
        map.put("exponentSeparator", new j());
        map.put("minusSign", new k());
        map.put("infinity", new l());
        map.put("nan", new m());
        map.put("percent", new a());
        map.put("perMill", new b());
        map.put("zeroDigit", new c());
        map.put("currencyCode", new d());
        f = map;
    }

    private ExtendedDecimalFormatParser(String str, Locale locale) {
        this.f20975a = str;
        this.f20977c = new DecimalFormatSymbols(locale);
    }

    private boolean d(char c2) {
        if (this.f20976b >= this.f20975a.length() || this.f20975a.charAt(this.f20976b) != c2) {
            return false;
        }
        this.f20976b++;
        return true;
    }

    private String e() throws java.text.ParseException {
        int length = this.f20975a.length();
        int i2 = this.f20976b;
        boolean z = true;
        while (true) {
            int i3 = this.f20976b;
            if (i3 >= length) {
                break;
            }
            char cCharAt = this.f20975a.charAt(i3);
            if (z) {
                if (!Character.isJavaIdentifierStart(cCharAt)) {
                    break;
                }
                z = false;
                this.f20976b++;
            } else {
                if (!Character.isJavaIdentifierPart(cCharAt)) {
                    break;
                }
                this.f20976b++;
            }
        }
        if (z) {
            return null;
        }
        return this.f20975a.substring(i2, this.f20976b);
    }

    private String f() {
        String strSubstring;
        int i2 = this.f20976b;
        int length = this.f20975a.length();
        boolean z = false;
        int i3 = 0;
        while (i2 < length) {
            char cCharAt = this.f20975a.charAt(i2);
            if (cCharAt == ';' && !z) {
                i3++;
                if (i3 == 2) {
                    break;
                }
            } else if (cCharAt == '\'') {
                if (z) {
                    int i4 = i2 + 1;
                    if (i4 >= length || this.f20975a.charAt(i4) != '\'') {
                        z = false;
                    } else {
                        i2 = i4;
                    }
                } else {
                    z = true;
                }
            }
            i2++;
        }
        if (i3 < 2) {
            strSubstring = this.f20975a;
        } else {
            strSubstring = this.f20975a.substring(0, this.f20975a.charAt(i2 + (-1)) == ';' ? i2 - 1 : i2);
        }
        if (i2 < length) {
            i2++;
        }
        this.f20976b = i2;
        return strSubstring;
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x0081, code lost:
    
        if (r2 != 0) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0083, code lost:
    
        r0 = r8.f20976b;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0085, code lost:
    
        if (r1 != r0) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0087, code lost:
    
        return null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x008f, code lost:
    
        return r8.f20975a.substring(r1, r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00ab, code lost:
    
        throw new java.text.ParseException("The " + r2 + " quotation wasn't closed when the end of the source was reached.", r8.f20976b);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private java.lang.String g() throws java.text.ParseException {
        /*
            r8 = this;
            java.lang.String r0 = r8.f20975a
            int r0 = r0.length()
            int r1 = r8.f20976b
            r2 = 0
            r3 = 0
        La:
            int r4 = r8.f20976b
            java.lang.String r5 = "The "
            if (r4 >= r0) goto L81
            java.lang.String r6 = r8.f20975a
            char r4 = r6.charAt(r4)
            r6 = 39
            r7 = 1
            if (r4 == r6) goto L29
            r6 = 34
            if (r4 != r6) goto L20
            goto L29
        L20:
            if (r2 != 0) goto L7b
            boolean r4 = java.lang.Character.isJavaIdentifierPart(r4)
            if (r4 != 0) goto L7b
            goto L81
        L29:
            if (r2 != 0) goto L4d
            int r2 = r8.f20976b
            if (r1 != r2) goto L31
            r2 = r4
            goto L7b
        L31:
            java.text.ParseException r0 = new java.text.ParseException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r5)
            r1.append(r4)
            java.lang.String r2 = " character can only be used for quoting values, but it was in the middle of an non-quoted value."
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            int r2 = r8.f20976b
            r0.<init>(r1, r2)
            throw r0
        L4d:
            if (r4 != r2) goto L7b
            int r4 = r8.f20976b
            int r5 = r4 + 1
            if (r5 >= r0) goto L66
            java.lang.String r5 = r8.f20975a
            int r4 = r4 + 1
            char r4 = r5.charAt(r4)
            if (r4 != r2) goto L66
            int r3 = r8.f20976b
            int r3 = r3 + r7
            r8.f20976b = r3
            r3 = 1
            goto L7b
        L66:
            java.lang.String r0 = r8.f20975a
            int r1 = r1 + r7
            int r4 = r8.f20976b
            java.lang.String r0 = r0.substring(r1, r4)
            int r1 = r8.f20976b
            int r1 = r1 + r7
            r8.f20976b = r1
            if (r3 == 0) goto L7a
            java.lang.String r0 = r8.p(r0, r2)
        L7a:
            return r0
        L7b:
            int r4 = r8.f20976b
            int r4 = r4 + r7
            r8.f20976b = r4
            goto La
        L81:
            if (r2 != 0) goto L90
            int r0 = r8.f20976b
            if (r1 != r0) goto L89
            r0 = 0
            goto L8f
        L89:
            java.lang.String r2 = r8.f20975a
            java.lang.String r0 = r2.substring(r1, r0)
        L8f:
            return r0
        L90:
            java.text.ParseException r0 = new java.text.ParseException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r5)
            r1.append(r2)
            java.lang.String r2 = " quotation wasn't closed when the end of the source was reached."
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            int r2 = r8.f20976b
            r0.<init>(r1, r2)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: freemarker.core.ExtendedDecimalFormatParser.g():java.lang.String");
    }

    private boolean h(char c2) {
        return c2 == ' ' || c2 == '\t' || c2 == '\r' || c2 == '\n' || c2 == 160;
    }

    private java.text.ParseException i(String str) {
        String strSubstring;
        String str2;
        int length = this.f20975a.length() - 1;
        while (length >= 0 && Character.isWhitespace(this.f20975a.charAt(length))) {
            length--;
        }
        int i2 = length + 1;
        int i3 = this.f20976b;
        if (i3 < i2) {
            int i4 = i3 + 10;
            if (i4 >= i2) {
                strSubstring = this.f20975a.substring(i3, i2);
            } else {
                strSubstring = this.f20975a.substring(this.f20976b, i4 - 5) + "[...]";
            }
        } else {
            strSubstring = null;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Expected a(n) ");
        sb.append(str);
        sb.append(" at position ");
        sb.append(this.f20976b);
        sb.append(" (0-based), but ");
        if (strSubstring == null) {
            str2 = "reached the end of the input.";
        } else {
            str2 = "found: " + strSubstring;
        }
        sb.append(str2);
        return new java.text.ParseException(sb.toString(), this.f20976b);
    }

    private java.text.ParseException j(String str, String str2, int i2, InvalidParameterValueException invalidParameterValueException) {
        return new java.text.ParseException(iq3.G(str2) + " is an invalid value for the \"" + str + "\" parameter: " + invalidParameterValueException.message, i2);
    }

    private java.text.ParseException k(String str, int i2) throws java.text.ParseException {
        StringBuilder sb = new StringBuilder(128);
        sb.append("Unsupported parameter name, ");
        sb.append(iq3.G(str));
        sb.append(". The supported names are: ");
        Set<String> setKeySet = f.keySet();
        String[] strArr = (String[]) setKeySet.toArray(new String[setKeySet.size()]);
        Arrays.sort(strArr);
        for (int i3 = 0; i3 < strArr.length; i3++) {
            if (i3 != 0) {
                sb.append(", ");
            }
            sb.append(strArr[i3]);
        }
        return new java.text.ParseException(sb.toString(), i2);
    }

    private DecimalFormat l() throws java.text.ParseException {
        String strF = f();
        o();
        n();
        try {
            DecimalFormat decimalFormat = new DecimalFormat(strF, this.f20977c);
            RoundingMode roundingMode = this.d;
            if (roundingMode != null) {
                kj4 kj4Var = pj4.f25259b;
                if (kj4Var == null) {
                    throw new java.text.ParseException("Setting rounding mode needs Java 6 or later", 0);
                }
                kj4Var.a(decimalFormat, roundingMode);
            }
            Integer num = this.e;
            if (num != null) {
                decimalFormat.setMultiplier(num.intValue());
            }
            return decimalFormat;
        } catch (IllegalArgumentException e2) {
            java.text.ParseException parseException = new java.text.ParseException(e2.getMessage(), 0);
            if (e2.getCause() == null) {
                throw parseException;
            }
            try {
                e2.initCause(e2.getCause());
                throw parseException;
            } catch (Exception unused) {
                throw parseException;
            }
        }
    }

    static DecimalFormat m(String str, Locale locale) throws java.text.ParseException {
        return new ExtendedDecimalFormatParser(str, locale).l();
    }

    private void n() throws java.text.ParseException {
        int length = this.f20975a.length();
        if (this.f20976b == length) {
            return;
        }
        String str = null;
        while (true) {
            int i2 = this.f20976b;
            String strE = e();
            if (strE == null) {
                throw i("name");
            }
            o();
            if (!d('=')) {
                throw i("\"=\"");
            }
            o();
            int i3 = this.f20976b;
            String strG = g();
            if (strG == null) {
                throw i("value");
            }
            int i4 = this.f20976b;
            n nVar = f.get(strE);
            if (nVar != null) {
                try {
                    nVar.a(this, strG);
                } catch (InvalidParameterValueException e2) {
                    throw j(strE, strG, i3, e2);
                }
            } else {
                if (!strE.equals("currencySymbol")) {
                    throw k(strE, i2);
                }
                str = strG;
            }
            o();
            if (d(',')) {
                o();
            } else {
                int i5 = this.f20976b;
                if (i5 == length) {
                    if (str != null) {
                        this.f20977c.setCurrencySymbol(str);
                        return;
                    }
                    return;
                } else if (i5 == i4) {
                    throw i("parameter separator whitespace or comma");
                }
            }
        }
    }

    private void o() {
        int length = this.f20975a.length();
        while (true) {
            int i2 = this.f20976b;
            if (i2 >= length || !h(this.f20975a.charAt(i2))) {
                return;
            } else {
                this.f20976b++;
            }
        }
    }

    private String p(String str, char c2) {
        String str2;
        String str3;
        if (c2 == '\'') {
            str2 = "''";
            str3 = "'";
        } else {
            str2 = "\"\"";
            str3 = "\"";
        }
        return iq3.R(str, str2, str3);
    }
}
