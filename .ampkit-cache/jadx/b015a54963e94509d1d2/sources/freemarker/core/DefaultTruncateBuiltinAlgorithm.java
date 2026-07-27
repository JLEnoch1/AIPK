package freemarker.core;

import com.umeng.analytics.AnalyticsConfig;
import defpackage.bc1;
import defpackage.j12;
import defpackage.nu3;
import defpackage.tt3;
import defpackage.wg4;
import defpackage.x04;
import defpackage.zt3;
import freemarker.template.SimpleScalar;
import freemarker.template.TemplateException;
import freemarker.template.TemplateModelException;
import freemarker.template.utility.ClassUtil;
import freemarker.template.utility.NullArgumentException;

/* JADX INFO: loaded from: classes5.dex */
public class DefaultTruncateBuiltinAlgorithm extends x04 {
    public static final tt3 i;
    public static final DefaultTruncateBuiltinAlgorithm j;
    public static final DefaultTruncateBuiltinAlgorithm k;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final nu3 f20962a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f20963b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f20964c;
    private final zt3<?> d;
    private final Integer e;
    private final boolean f;
    private final double g;
    private final boolean h;

    private enum TruncationMode {
        CHAR_BOUNDARY,
        WORD_BOUNDARY,
        AUTO
    }

    static {
        try {
            tt3 tt3VarG = bc1.f2065a.g("<span class='truncateTerminator'>[&#8230;]</span>");
            i = tt3VarG;
            j = new DefaultTruncateBuiltinAlgorithm("[...]", tt3VarG, true);
            k = new DefaultTruncateBuiltinAlgorithm("[…]", tt3VarG, true);
        } catch (TemplateModelException e) {
            throw new IllegalStateException(e);
        }
    }

    public DefaultTruncateBuiltinAlgorithm(String str, zt3<?> zt3Var, boolean z) {
        this(str, null, null, zt3Var, null, null, z, null);
    }

    static boolean g(String str) {
        int i2;
        char cCharAt;
        int i3;
        int length = str.length();
        int i4 = 0;
        while (i4 < length) {
            int i5 = i4 + 1;
            char cCharAt2 = str.charAt(i4);
            if (cCharAt2 != '<') {
                if (cCharAt2 != '&') {
                    return o(cCharAt2);
                }
                int i6 = i5;
                while (i6 < length && str.charAt(i6) != ';') {
                    i6++;
                }
                return p(str.substring(i5, i6));
            }
            if (str.startsWith("!--", i5)) {
                int i7 = i5 + 3;
                while (true) {
                    int i8 = i7 + 2;
                    if (i8 >= length || (str.charAt(i7) == '-' && str.charAt(i7 + 1) == '-' && str.charAt(i8) == '>')) {
                        break;
                    }
                    i7++;
                }
                i2 = i7 + 3;
                if (i2 >= length) {
                    break;
                }
                i4 = i2;
            } else if (str.startsWith("![CDATA[", i5)) {
                int i9 = i5 + 8;
                if (i9 < length && ((cCharAt = str.charAt(i9)) != ']' || (i3 = i9 + 2) >= length || str.charAt(i9 + 1) != ']' || str.charAt(i3) != '>')) {
                    return o(cCharAt);
                }
                i2 = i9 + 3;
                if (i2 >= length) {
                    break;
                }
                i4 = i2;
            } else {
                while (i5 < length && str.charAt(i5) != '>') {
                    i5++;
                }
                i2 = i5 + 1;
                if (i2 >= length) {
                    break;
                }
                i4 = i2;
            }
        }
        return false;
    }

    static int h(String str) {
        int i2;
        int i3;
        char cCharAt = str.charAt(1);
        int i4 = 0;
        boolean z = cCharAt == 'x' || cCharAt == 'X';
        for (int i5 = z ? 2 : 1; i5 < str.length(); i5++) {
            char cCharAt2 = str.charAt(i5);
            int i6 = i4 * (z ? 16 : 10);
            if (cCharAt2 < '0' || cCharAt2 > '9') {
                if (z && cCharAt2 >= 'a' && cCharAt2 <= 'f') {
                    i2 = cCharAt2 - 'a';
                } else {
                    if (!z || cCharAt2 < 'A' || cCharAt2 > 'F') {
                        return -1;
                    }
                    i2 = cCharAt2 - 'A';
                }
                i3 = i2 + 10;
            } else {
                i3 = cCharAt2 - '0';
            }
            i4 = i6 + i3;
        }
        return i4;
    }

    static int i(String str) {
        int i2;
        int length = str.length();
        int i3 = 0;
        int i4 = 0;
        while (i3 < length) {
            int i5 = i3 + 1;
            char cCharAt = str.charAt(i3);
            if (cCharAt != '<') {
                if (cCharAt == '&') {
                    while (i5 < length && str.charAt(i5) != ';') {
                        i5++;
                    }
                    i5++;
                    i4++;
                    if (i5 >= length) {
                        break;
                    }
                } else {
                    i4++;
                }
                i3 = i5;
            } else if (str.startsWith("!--", i5)) {
                int i6 = i5 + 3;
                while (true) {
                    int i7 = i6 + 2;
                    if (i7 >= length || (str.charAt(i6) == '-' && str.charAt(i6 + 1) == '-' && str.charAt(i7) == '>')) {
                        break;
                    }
                    i6++;
                }
                i5 = i6 + 3;
                if (i5 >= length) {
                    break;
                }
                i3 = i5;
            } else if (str.startsWith("![CDATA[", i5)) {
                int i8 = i5 + 8;
                while (i8 < length && (str.charAt(i8) != ']' || (i2 = i8 + 2) >= length || str.charAt(i8 + 1) != ']' || str.charAt(i2) != '>')) {
                    i4++;
                    i8++;
                }
                i5 = i8 + 3;
                if (i5 >= length) {
                    break;
                }
                i3 = i5;
            } else {
                while (i5 < length && str.charAt(i5) != '>') {
                    i5++;
                }
                i5++;
                if (i5 >= length) {
                    break;
                }
                i3 = i5;
            }
        }
        return i4;
    }

    private int l(freemarker.template.l lVar) throws TemplateModelException {
        return lVar instanceof nu3 ? ((nu3) lVar).getAsString().length() : j((zt3) lVar);
    }

    private boolean m(freemarker.template.l lVar) throws TemplateModelException {
        return lVar instanceof nu3 ? n(((nu3) lVar).getAsString()) : k((zt3) lVar);
    }

    private static boolean o(char c2) {
        return c2 == '.' || c2 == 8230;
    }

    static boolean p(String str) {
        if (str.length() <= 2 || str.charAt(0) != '#') {
            return str.equals("hellip") || str.equals(AnalyticsConfig.RTD_PERIOD);
        }
        int iH = h(str);
        return iH == 8230 || iH == 46;
    }

    private static boolean q(char c2) {
        return o(c2) || Character.isWhitespace(c2);
    }

    private boolean r(j12<?> j12Var) {
        return (j12Var instanceof bc1) || (j12Var instanceof wg4);
    }

    private boolean s(String str, int i2) {
        int i3 = i2 + 1;
        return i3 >= str.length() || Character.isWhitespace(str.charAt(i3));
    }

    private int t(String str, int i2) {
        while (i2 >= 0 && o(str.charAt(i2))) {
            i2--;
        }
        return i2;
    }

    private int u(String str, int i2) {
        while (i2 >= 0 && Character.isWhitespace(str.charAt(i2))) {
            i2--;
        }
        return i2;
    }

    private freemarker.template.l v(String str, int i2, freemarker.template.l lVar, Integer num, TruncationMode truncationMode, boolean z) throws TemplateException {
        Boolean boolValueOf;
        if (str.length() <= i2) {
            return new SimpleScalar(str);
        }
        if (i2 < 0) {
            throw new IllegalArgumentException("maxLength can't be negative");
        }
        if (lVar != null) {
            if (num == null) {
                num = Integer.valueOf(l(lVar));
            } else if (num.intValue() < 0) {
                throw new IllegalArgumentException("terminatorLength can't be negative");
            }
            boolValueOf = null;
        } else if (!z || (lVar = this.d) == null) {
            lVar = this.f20962a;
            num = Integer.valueOf(this.f20963b);
            boolValueOf = Boolean.valueOf(this.f20964c);
        } else {
            num = this.e;
            boolValueOf = Boolean.valueOf(this.f);
        }
        StringBuilder sbW = w(str, i2, lVar, num.intValue(), boolValueOf, truncationMode);
        if (sbW == null || sbW.length() == 0) {
            return lVar;
        }
        if (lVar instanceof nu3) {
            sbW.append(((nu3) lVar).getAsString());
            return new SimpleScalar(sbW.toString());
        }
        if (lVar instanceof zt3) {
            zt3 zt3Var = (zt3) lVar;
            j12 j12VarF = zt3Var.f();
            return j12VarF.e(j12VarF.h(sbW.toString()), zt3Var);
        }
        throw new IllegalArgumentException("Unsupported terminator type: " + ClassUtil.e(lVar));
    }

    /* JADX WARN: Code restructure failed: missing block: B:47:0x00b5, code lost:
    
        r8 = null;
     */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0115 A[PHI: r9
      0x0115: PHI (r9v4 java.lang.Boolean) = (r9v3 java.lang.Boolean), (r9v6 java.lang.Boolean), (r9v3 java.lang.Boolean) binds: [B:71:0x00ed, B:79:0x0107, B:75:0x00f7] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private StringBuilder w(String str, int i2, freemarker.template.l lVar, int i3, Boolean bool, TruncationMode truncationMode) throws TemplateModelException {
        Boolean boolValueOf;
        StringBuilder sb;
        boolean z;
        StringBuilder sb2;
        int i4 = (i2 - i3) - 1;
        int iU = u(str, i4);
        if (iU < 0) {
            return null;
        }
        TruncationMode truncationMode2 = TruncationMode.AUTO;
        if ((truncationMode != truncationMode2 || this.g >= 1.0d) && truncationMode != TruncationMode.WORD_BOUNDARY) {
            boolValueOf = bool;
        } else {
            int i5 = this.h ? i3 + 1 : i3;
            int iMax = truncationMode == truncationMode2 ? Math.max((((int) Math.ceil(((double) i2) * this.g)) - i5) - 1, 0) : 0;
            int iMin = Math.min((i2 - i5) - 1, iU);
            int i6 = iMin + 1;
            boolean zIsWhitespace = str.length() > i6 ? Character.isWhitespace(str.charAt(i6)) : true;
            while (true) {
                if (iMin < iMax) {
                    boolValueOf = bool;
                    break;
                }
                char cCharAt = str.charAt(iMin);
                boolean zIsWhitespace2 = Character.isWhitespace(cCharAt);
                if (zIsWhitespace2 || !zIsWhitespace) {
                    iMin--;
                    zIsWhitespace = zIsWhitespace2;
                } else {
                    if (!this.h && o(cCharAt)) {
                        boolValueOf = bool == null ? Boolean.valueOf(m(lVar)) : bool;
                        if (boolValueOf.booleanValue()) {
                            while (iMin >= iMax && q(str.charAt(iMin))) {
                                iMin--;
                            }
                            if (iMin < iMax) {
                                break;
                            }
                        }
                    } else {
                        boolValueOf = bool;
                    }
                    int i7 = iMin + 1;
                    sb2 = new StringBuilder(i5 + i7);
                    sb2.append((CharSequence) str, 0, i7);
                    if (this.h) {
                        sb2.append(' ');
                    }
                }
            }
            if (sb2 != null || truncationMode == TruncationMode.WORD_BOUNDARY || (truncationMode == TruncationMode.AUTO && this.g == 0.0d)) {
                return sb2;
            }
        }
        if (iU == i4 && this.h && s(str, iU) && iU - 1 < 0) {
            return null;
        }
        StringBuilder sb3 = null;
        while (true) {
            int iU2 = u(str, iU);
            if (iU2 < 0) {
                return sb3;
            }
            if (!o(str.charAt(iU2)) || (this.h && s(str, iU2))) {
                sb = null;
                iU = iU2;
                z = false;
            } else {
                if (boolValueOf == null) {
                    boolValueOf = Boolean.valueOf(m(lVar));
                }
                if (boolValueOf.booleanValue()) {
                    int iT = t(str, iU2);
                    if (iT < 0) {
                        return null;
                    }
                    sb = null;
                    iU = iT;
                    z = true;
                }
            }
            if (!z) {
                int i8 = (this.h && s(str, iU)) ? 1 : 0;
                int i9 = iU + 1;
                StringBuilder sb4 = new StringBuilder(i9 + i8 + i3);
                sb4.append((CharSequence) str, 0, i9);
                if (i8 != 0) {
                    sb4.append(' ');
                }
                return sb4;
            }
            sb3 = sb;
        }
    }

    @Override // defpackage.x04
    public nu3 a(String str, int i2, nu3 nu3Var, Integer num, Environment environment) throws TemplateException {
        return (nu3) v(str, i2, nu3Var, num, TruncationMode.AUTO, false);
    }

    @Override // defpackage.x04
    public nu3 b(String str, int i2, nu3 nu3Var, Integer num, Environment environment) throws TemplateException {
        return (nu3) v(str, i2, nu3Var, num, TruncationMode.CHAR_BOUNDARY, false);
    }

    @Override // defpackage.x04
    public freemarker.template.l c(String str, int i2, freemarker.template.l lVar, Integer num, Environment environment) throws TemplateException {
        return v(str, i2, lVar, num, TruncationMode.CHAR_BOUNDARY, true);
    }

    @Override // defpackage.x04
    public freemarker.template.l d(String str, int i2, freemarker.template.l lVar, Integer num, Environment environment) throws TemplateException {
        return v(str, i2, lVar, num, TruncationMode.AUTO, true);
    }

    @Override // defpackage.x04
    public nu3 e(String str, int i2, nu3 nu3Var, Integer num, Environment environment) throws TemplateException {
        return (nu3) v(str, i2, nu3Var, num, TruncationMode.WORD_BOUNDARY, false);
    }

    @Override // defpackage.x04
    public freemarker.template.l f(String str, int i2, freemarker.template.l lVar, Integer num, Environment environment) throws TemplateException {
        return v(str, i2, lVar, num, TruncationMode.WORD_BOUNDARY, true);
    }

    protected int j(zt3<?> zt3Var) throws TemplateModelException {
        j12<?> j12VarF = zt3Var.f();
        if (r(j12VarF)) {
            return i(j12VarF.i(zt3Var));
        }
        return 3;
    }

    protected boolean k(zt3 zt3Var) throws TemplateModelException {
        if (r(zt3Var.f())) {
            return g(zt3Var.f().i(zt3Var));
        }
        return true;
    }

    protected boolean n(String str) throws TemplateModelException {
        return str.startsWith(".") || str.startsWith("…");
    }

    public DefaultTruncateBuiltinAlgorithm(String str, Integer num, Boolean bool, zt3<?> zt3Var, Integer num2, Boolean bool2, boolean z, Double d) {
        NullArgumentException.check("defaultTerminator", str);
        this.f20962a = new SimpleScalar(str);
        try {
            this.f20963b = num != null ? num.intValue() : str.length();
            this.f20964c = bool != null ? bool.booleanValue() : n(str);
            this.d = zt3Var;
            if (zt3Var != null) {
                try {
                    this.e = Integer.valueOf(num2 != null ? num2.intValue() : j(zt3Var));
                    this.f = bool2 != null ? bool2.booleanValue() : k(zt3Var);
                } catch (TemplateModelException e) {
                    throw new IllegalArgumentException("Failed to examine defaultMTerminator", e);
                }
            } else {
                this.e = null;
                this.f = false;
            }
            if (d == null) {
                d = Double.valueOf(0.75d);
            } else if (d.doubleValue() < 0.0d || d.doubleValue() > 1.0d) {
                throw new IllegalArgumentException("wordBoundaryMinLength must be between 0.0 and 1.0 (inclusive)");
            }
            this.g = d.doubleValue();
            this.h = z;
        } catch (TemplateModelException e2) {
            throw new IllegalArgumentException("Failed to examine defaultTerminator", e2);
        }
    }
}
