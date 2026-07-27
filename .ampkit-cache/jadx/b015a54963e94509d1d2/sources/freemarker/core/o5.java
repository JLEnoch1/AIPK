package freemarker.core;

import defpackage.iq3;
import defpackage.nt3;
import defpackage.pt3;
import freemarker.template.TemplateModelException;
import freemarker.template.utility.DateUtil;
import java.util.Date;
import java.util.TimeZone;

/* JADX INFO: loaded from: classes5.dex */
abstract class o5 extends nt3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p5 f21142a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Environment f21143b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected final int f21144c;
    protected final boolean d;
    protected final TimeZone e;
    protected final Boolean f;
    protected final Boolean g;
    protected final int h;

    /* JADX WARN: Removed duplicated region for block: B:26:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00c3 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x014f A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public o5(String str, int i, int i2, boolean z, TimeZone timeZone, p5 p5Var, Environment environment) throws UnknownDateTypeFormattingUnsupportedException, InvalidFormatParametersException {
        this.f21142a = p5Var;
        this.f21143b = environment;
        if (i2 == 0) {
            throw new UnknownDateTypeFormattingUnsupportedException();
        }
        this.f21144c = i2;
        this.d = z;
        int length = str.length();
        Boolean bool = Boolean.FALSE;
        int i3 = 7;
        Boolean bool2 = null;
        boolean z2 = false;
        int i4 = i;
        while (i4 < length) {
            int i5 = i4 + 1;
            char cCharAt = str.charAt(i4);
            if (cCharAt == '_' || cCharAt == ' ') {
                i4 = i5;
                z2 = true;
            } else {
                if (!z2) {
                    throw new InvalidFormatParametersException("Missing space or \"_\" before \"" + cCharAt + "\" (at char pos. " + i5 + ").");
                }
                if (cCharAt == 'f') {
                    if (i5 < length && str.charAt(i5) == 'u') {
                        g(bool);
                        i5++;
                        bool = Boolean.TRUE;
                    } else if (bool2 == null) {
                    }
                    i4 = i5;
                    z2 = false;
                } else if (cCharAt == 'h' || cCharAt == 's') {
                    if (i3 == 7) {
                        throw new InvalidFormatParametersException("Character \"" + cCharAt + "\" is unexpected as accuracy was already specified earlier (at char pos. " + i5 + ").");
                    }
                    if (cCharAt != 'h') {
                        if (cCharAt != 'm') {
                            if (cCharAt == 's') {
                                i3 = 6;
                            }
                        } else if (i5 < length && str.charAt(i5) == 's') {
                            i5++;
                            i3 = 8;
                        } else {
                            if (l()) {
                                throw new InvalidFormatParametersException("Less than seconds accuracy isn't allowed by the XML Schema format");
                            }
                            i3 = 5;
                        }
                    } else {
                        if (l()) {
                            throw new InvalidFormatParametersException("Less than seconds accuracy isn't allowed by the XML Schema format");
                        }
                        i3 = 4;
                    }
                    i4 = i5;
                    z2 = false;
                } else if (cCharAt != 'u') {
                    if (cCharAt != 'm') {
                        if (cCharAt != 'n') {
                            throw new InvalidFormatParametersException("Unexpected character, " + iq3.G(String.valueOf(cCharAt)) + ". Expected the beginning of one of: h, m, s, ms, nz, fz, u (at char pos. " + i5 + ").");
                        }
                        if (bool2 == null) {
                            throw new InvalidFormatParametersException("Character \"" + cCharAt + "\" is unexpected as zone offset visibility was already specified earlier. (at char pos. " + i5 + ").");
                        }
                        if (cCharAt != 'f') {
                            if (cCharAt == 'n') {
                                if (i5 >= length || str.charAt(i5) != 'z') {
                                    throw new InvalidFormatParametersException("\"n\" must be followed by \"z\" (at char pos. " + i5 + ").");
                                }
                                i5++;
                                bool2 = Boolean.FALSE;
                            }
                        } else {
                            if (i5 >= length || str.charAt(i5) != 'z') {
                                throw new InvalidFormatParametersException("\"f\" must be followed by \"z\" (at char pos. " + i5 + ").");
                            }
                            i5++;
                            bool2 = Boolean.TRUE;
                        }
                        i4 = i5;
                        z2 = false;
                    }
                    if (i3 == 7) {
                    }
                } else {
                    g(bool);
                    bool = null;
                    i4 = i5;
                    z2 = false;
                }
            }
        }
        this.h = i3;
        this.g = bool2;
        this.f = bool;
        this.e = timeZone;
    }

    private void g(Boolean bool) throws InvalidFormatParametersException {
        if (bool != Boolean.FALSE) {
            throw new InvalidFormatParametersException("The UTC usage option was already set earlier.");
        }
    }

    @Override // defpackage.ru3
    public final String a() {
        int i = this.f21144c;
        return i != 1 ? i != 2 ? i != 3 ? "<error: wrong format dateType>" : j() : i() : k();
    }

    @Override // defpackage.nt3
    public final String c(pt3 pt3Var) throws TemplateModelException {
        Date dateA = y7.a(pt3Var);
        int i = this.f21144c;
        boolean z = i != 1;
        boolean z2 = i != 2;
        Boolean bool = this.g;
        boolean zBooleanValue = bool == null ? !this.d : bool.booleanValue();
        int i2 = this.h;
        Boolean bool2 = this.f;
        return h(dateA, z, z2, zBooleanValue, i2, (bool2 != null ? !bool2.booleanValue() : this.d) ? this.e : DateUtil.f21336a, this.f21142a.c(this.f21143b));
    }

    @Override // defpackage.nt3
    public final boolean d() {
        return false;
    }

    @Override // defpackage.nt3
    public boolean e() {
        return true;
    }

    protected abstract String h(Date date, boolean z, boolean z2, boolean z3, int i, TimeZone timeZone, DateUtil.b bVar);

    protected abstract String i();

    protected abstract String j();

    protected abstract String k();

    protected abstract boolean l();

    @Override // defpackage.nt3
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public final Date f(String str, int i) throws UnparsableValueException {
        DateUtil.a aVarB = this.f21142a.b(this.f21143b);
        TimeZone timeZone = this.f != Boolean.FALSE ? DateUtil.f21336a : this.e;
        try {
            if (i == 2) {
                return n(str, timeZone, aVarB);
            }
            if (i == 1) {
                return p(str, timeZone, aVarB);
            }
            if (i == 3) {
                return o(str, timeZone, aVarB);
            }
            throw new BugException("Unexpected date type: " + i);
        } catch (DateUtil.DateParseException e) {
            throw new UnparsableValueException(e.getMessage(), e);
        }
    }

    protected abstract Date n(String str, TimeZone timeZone, DateUtil.a aVar) throws DateUtil.DateParseException;

    protected abstract Date o(String str, TimeZone timeZone, DateUtil.a aVar) throws DateUtil.DateParseException;

    protected abstract Date p(String str, TimeZone timeZone, DateUtil.a aVar) throws DateUtil.DateParseException;
}
