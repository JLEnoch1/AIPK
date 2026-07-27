package c;

import b.j;
import io.jsonwebtoken.JwtParser;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import okhttp3.HttpUrl;

/* JADX INFO: loaded from: classes2.dex */
public final class j$p {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final j$a f3204f = new d.j$n() { // from class: c.j$a
        @Override // d.j$n
        public final Object a(d.j$k j_k) {
            int i6 = j$p.f3205g;
            a.j$h j_h = (a.j$h) j_k.c(d.j$j.j());
            if (j_h == null || (j_h instanceof a.j$i)) {
                return null;
            }
            return j_h;
        }
    };

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ int f3205g = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private j$p f3206a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final j$p f3207b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List f3208c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f3209d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f3210e;

    /* JADX WARN: Type inference failed for: r0v0, types: [c.j$a] */
    static {
        HashMap map = new HashMap();
        map.put('G', d.j$a.ERA);
        map.put('y', d.j$a.YEAR_OF_ERA);
        map.put('u', d.j$a.YEAR);
        d.j$l j_l = d.j$i.f9299a;
        map.put('Q', j_l);
        map.put('q', j_l);
        d.j$a j_a = d.j$a.MONTH_OF_YEAR;
        map.put('M', j_a);
        map.put('L', j_a);
        map.put('D', d.j$a.DAY_OF_YEAR);
        map.put('d', d.j$a.DAY_OF_MONTH);
        map.put('F', d.j$a.ALIGNED_DAY_OF_WEEK_IN_MONTH);
        d.j$a j_a2 = d.j$a.DAY_OF_WEEK;
        map.put('E', j_a2);
        map.put('c', j_a2);
        map.put('e', j_a2);
        map.put('a', d.j$a.AMPM_OF_DAY);
        map.put('H', d.j$a.HOUR_OF_DAY);
        map.put('k', d.j$a.CLOCK_HOUR_OF_DAY);
        map.put('K', d.j$a.HOUR_OF_AMPM);
        map.put('h', d.j$a.CLOCK_HOUR_OF_AMPM);
        map.put('m', d.j$a.MINUTE_OF_HOUR);
        map.put('s', d.j$a.SECOND_OF_MINUTE);
        d.j$a j_a3 = d.j$a.NANO_OF_SECOND;
        map.put('S', j_a3);
        map.put('A', d.j$a.MILLI_OF_DAY);
        map.put('n', j_a3);
        map.put('N', d.j$a.NANO_OF_DAY);
    }

    public j$p() {
        this.f3206a = this;
        this.f3208c = new ArrayList();
        this.f3210e = -1;
        this.f3207b = null;
        this.f3209d = false;
    }

    private j$p(j$p j_p) {
        this.f3206a = this;
        this.f3208c = new ArrayList();
        this.f3210e = -1;
        this.f3207b = j_p;
        this.f3209d = true;
    }

    private int d(j$g j_g) {
        if (j_g == null) {
            throw new NullPointerException("pp");
        }
        j$p j_p = this.f3206a;
        j_p.getClass();
        ((ArrayList) j_p.f3208c).add(j_g);
        this.f3206a.f3210e = -1;
        return ((ArrayList) r2.f3208c).size() - 1;
    }

    private void j(j$j j_j) {
        j$j j_jC;
        j$p j_p = this.f3206a;
        int i6 = j_p.f3210e;
        if (i6 < 0) {
            j_p.f3210e = d(j_j);
            return;
        }
        j$j j_j2 = (j$j) ((ArrayList) j_p.f3208c).get(i6);
        int i7 = j_j.f3187b;
        int i8 = j_j.f3188c;
        if (i7 == i8 && j_j.f3189d == 4) {
            j_jC = j_j2.d(i8);
            d(j_j.c());
            this.f3206a.f3210e = i6;
        } else {
            j_jC = j_j2.c();
            this.f3206a.f3210e = d(j_j);
        }
        ((ArrayList) this.f3206a.f3208c).set(i6, j_jC);
    }

    public final void a(j$b j_b) {
        d(j_b.e());
    }

    public final void b(final d.j$a j_a) {
        d(new j$g(j_a) { // from class: c.j$h

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final d.j$l f3181a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private final int f3182b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private final int f3183c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private final boolean f3184d;

            {
                if (j_a == null) {
                    throw new NullPointerException("field");
                }
                if (!j_a.b().f()) {
                    throw new IllegalArgumentException("Field must have a fixed set of values: " + j_a);
                }
                this.f3181a = j_a;
                this.f3182b = 0;
                this.f3183c = 9;
                this.f3184d = true;
            }

            @Override // c.j$g
            public final boolean a(j$r j_r, StringBuilder sb) {
                d.j$l j_l = this.f3181a;
                Long lE = j_r.e(j_l);
                if (lE == null) {
                    return false;
                }
                j$t j_tB = j_r.b();
                long jLongValue = lE.longValue();
                d.j$q j_qB = j_l.b();
                j_qB.b(jLongValue, j_l);
                BigDecimal bigDecimalValueOf = BigDecimal.valueOf(j_qB.e());
                BigDecimal bigDecimalDivide = BigDecimal.valueOf(jLongValue).subtract(bigDecimalValueOf).divide(BigDecimal.valueOf(j_qB.d()).subtract(bigDecimalValueOf).add(BigDecimal.ONE), 9, RoundingMode.FLOOR);
                BigDecimal bigDecimalStripTrailingZeros = bigDecimalDivide.compareTo(BigDecimal.ZERO) == 0 ? BigDecimal.ZERO : bigDecimalDivide.stripTrailingZeros();
                int iScale = bigDecimalStripTrailingZeros.scale();
                boolean z5 = this.f3184d;
                int i6 = this.f3182b;
                if (iScale != 0) {
                    String strSubstring = bigDecimalStripTrailingZeros.setScale(Math.min(Math.max(bigDecimalStripTrailingZeros.scale(), i6), this.f3183c), RoundingMode.FLOOR).toPlainString().substring(2);
                    j_tB.getClass();
                    if (z5) {
                        sb.append(JwtParser.SEPARATOR_CHAR);
                    }
                    sb.append(strSubstring);
                    return true;
                }
                if (i6 <= 0) {
                    return true;
                }
                if (z5) {
                    j_tB.getClass();
                    sb.append(JwtParser.SEPARATOR_CHAR);
                }
                for (int i7 = 0; i7 < i6; i7++) {
                    j_tB.getClass();
                    sb.append('0');
                }
                return true;
            }

            public final String toString() {
                return "Fraction(" + this.f3181a + "," + this.f3182b + "," + this.f3183c + (this.f3184d ? ",DecimalPoint" : HttpUrl.FRAGMENT_ENCODE_SET) + ")";
            }
        });
    }

    public final void c() {
        d(new j$g() { // from class: c.j$i
            @Override // c.j$g
            public final boolean a(j$r j_r, StringBuilder sb) {
                Long lE = j_r.e(d.j$a.INSTANT_SECONDS);
                d.j$k j_kD = j_r.d();
                d.j$a j_a = d.j$a.NANO_OF_SECOND;
                Long lValueOf = j_kD.d(j_a) ? Long.valueOf(j_r.d().a(j_a)) : null;
                int i6 = 0;
                if (lE == null) {
                    return false;
                }
                long jLongValue = lE.longValue();
                int iG = j_a.g(lValueOf != null ? lValueOf.longValue() : 0L);
                if (jLongValue >= -62167219200L) {
                    long j6 = (jLongValue - 315569520000L) + 62167219200L;
                    long jE = a.j$a.e(j6, 315569520000L) + 1;
                    a.j$e j_eI = a.j$e.i(a.j$a.c(j6, 315569520000L) - 62167219200L, 0, a.j$i.f33e);
                    if (jE > 0) {
                        sb.append('+');
                        sb.append(jE);
                    }
                    sb.append(j_eI);
                    if (j_eI.g() == 0) {
                        sb.append(":00");
                    }
                } else {
                    long j7 = jLongValue + 62167219200L;
                    long j8 = j7 / 315569520000L;
                    long j9 = j7 % 315569520000L;
                    a.j$e j_eI2 = a.j$e.i(j9 - 62167219200L, 0, a.j$i.f33e);
                    int length = sb.length();
                    sb.append(j_eI2);
                    if (j_eI2.g() == 0) {
                        sb.append(":00");
                    }
                    if (j8 < 0) {
                        if (j_eI2.h() == -10000) {
                            sb.replace(length, length + 2, Long.toString(j8 - 1));
                        } else if (j9 == 0) {
                            sb.insert(length, j8);
                        } else {
                            sb.insert(length + 1, Math.abs(j8));
                        }
                    }
                }
                if (iG > 0) {
                    sb.append(JwtParser.SEPARATOR_CHAR);
                    int i7 = 100000000;
                    while (true) {
                        if (iG <= 0 && i6 % 3 == 0 && i6 >= -2) {
                            break;
                        }
                        int i8 = iG / i7;
                        sb.append((char) (i8 + 48));
                        iG -= i8 * i7;
                        i7 /= 10;
                        i6++;
                    }
                }
                sb.append('Z');
                return true;
            }

            public final String toString() {
                return "Instant()";
            }
        });
    }

    public final void e(char c6) {
        d(new j$e(c6));
    }

    public final void f(final String str) {
        if (str.length() > 0) {
            d(str.length() == 1 ? new j$e(str.charAt(0)) : new j$g(str) { // from class: c.j$m

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                private final String f3199a;

                {
                    this.f3199a = str;
                }

                @Override // c.j$g
                public final boolean a(j$r j_r, StringBuilder sb) {
                    sb.append(this.f3199a);
                    return true;
                }

                public final String toString() {
                    return "'" + this.f3199a.replace("'", "''") + "'";
                }
            });
        }
    }

    public final void g(String str, String str2) {
        d(new j$k(str, str2));
    }

    public final void h() {
        d(j$k.f3192d);
    }

    public final void i(final d.j$a j_a, Map map) {
        if (j_a == null) {
            throw new NullPointerException("field");
        }
        final j$c j_c = new j$c(new j$s(Collections.singletonMap(j$v.FULL, new LinkedHashMap(map))));
        d(new j$g(j_a, j_c) { // from class: c.j$n

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final d.j$l f3200a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private final j$c f3201b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private volatile j$j f3202c;

            {
                this.f3200a = j_a;
                this.f3201b = j_c;
            }

            @Override // c.j$g
            public final boolean a(j$r j_r, StringBuilder sb) {
                String strA;
                j.e eVar;
                Long lE = j_r.e(this.f3200a);
                if (lE == null) {
                    return false;
                }
                j.d dVar = (j.d) j_r.d().c(d.j$j.d());
                if (dVar == null || dVar == (eVar = j.e.f2970a)) {
                    j$c j_c2 = this.f3201b;
                    long jLongValue = lE.longValue();
                    j_r.c();
                    strA = j_c2.f3177a.a(jLongValue);
                } else {
                    j$c j_c3 = this.f3201b;
                    d.j$l j_l = this.f3200a;
                    long jLongValue2 = lE.longValue();
                    j_r.c();
                    j_c3.getClass();
                    strA = (dVar == eVar || !(j_l instanceof d.j$a)) ? j_c3.f3177a.a(jLongValue2) : null;
                }
                if (strA != null) {
                    sb.append(strA);
                    return true;
                }
                if (this.f3202c == null) {
                    this.f3202c = new j$j(this.f3200a, 1, 19, 1);
                }
                return this.f3202c.a(j_r, sb);
            }

            public final String toString() {
                return "Text(" + this.f3200a + ")";
            }
        });
    }

    public final void k(d.j$l j_l, int i6) {
        if (j_l == null) {
            throw new NullPointerException("field");
        }
        if (i6 >= 1 && i6 <= 19) {
            j(new j$j(j_l, i6, i6, 4));
        } else {
            throw new IllegalArgumentException("The width must be from 1 to 19 inclusive but was " + i6);
        }
    }

    public final j$p l(d.j$l j_l, int i6, int i7, int i8) {
        if (i6 == i7 && i8 == 4) {
            k(j_l, i7);
            return this;
        }
        if (j_l == null) {
            throw new NullPointerException("field");
        }
        if (i8 == 0) {
            throw new NullPointerException("signStyle");
        }
        if (i6 < 1 || i6 > 19) {
            throw new IllegalArgumentException("The minimum width must be from 1 to 19 inclusive but was " + i6);
        }
        if (i7 < 1 || i7 > 19) {
            throw new IllegalArgumentException("The maximum width must be from 1 to 19 inclusive but was " + i7);
        }
        if (i7 >= i6) {
            j(new j$j(j_l, i6, i7, i8));
            return this;
        }
        throw new IllegalArgumentException("The maximum width must exceed or equal the minimum width but " + i7 + " < " + i6);
    }

    public final void m() {
        final j$a j_a = f3204f;
        d(new j$g(j_a) { // from class: c.j$o

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final d.j$n f3203a;

            {
                this.f3203a = j_a;
            }

            @Override // c.j$g
            public final boolean a(j$r j_r, StringBuilder sb) {
                a.j$h j_h = (a.j$h) j_r.f(this.f3203a);
                if (j_h == null) {
                    return false;
                }
                sb.append(j_h.f());
                return true;
            }

            public final String toString() {
                return "ZoneRegionId()";
            }
        });
    }

    public final void n() {
        j$p j_p = this.f3206a;
        if (j_p.f3207b == null) {
            throw new IllegalStateException("Cannot call optionalEnd() as there was no previous call to optionalStart()");
        }
        if (((ArrayList) j_p.f3208c).size() <= 0) {
            this.f3206a = this.f3206a.f3207b;
            return;
        }
        j$p j_p2 = this.f3206a;
        j$f j_f = new j$f(j_p2.f3208c, j_p2.f3209d);
        this.f3206a = this.f3206a.f3207b;
        d(j_f);
    }

    public final void o() {
        j$p j_p = this.f3206a;
        j_p.f3210e = -1;
        this.f3206a = new j$p(j_p);
    }

    public final void p() {
        d(j$l.INSENSITIVE);
    }

    public final void q() {
        d(j$l.SENSITIVE);
    }

    public final void r() {
        d(j$l.LENIENT);
    }

    final j$b s(int i6, j.e eVar) {
        Locale locale = Locale.getDefault();
        if (locale == null) {
            throw new NullPointerException("locale");
        }
        while (this.f3206a.f3207b != null) {
            n();
        }
        j$f j_f = new j$f(this.f3208c, false);
        j$t j_t = j$t.f3219a;
        return new j$b(j_f, locale, i6, eVar);
    }
}
