package freemarker.template;

import defpackage.ap2;
import defpackage.st3;
import defpackage.xg;
import freemarker.core.f5;
import freemarker.core.z7;
import freemarker.template.utility.NullArgumentException;
import java.util.Locale;
import java.util.Set;
import java.util.TimeZone;

/* JADX INFO: loaded from: classes5.dex */
public class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f21330a = a.E0.intValue();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f21331b = a.F0.intValue();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f21332c = a.G0.intValue();
    public static final int d = a.H0.intValue();
    public static final int e = a.I0.intValue();
    public static final int f = a.J0.intValue();
    public static final int g = a.K0.intValue();
    public static final int h = a.L0.intValue();
    public static final int i = a.M0.intValue();
    public static final int j = a.N0.intValue();
    public static final int k = a.O0.intValue();
    public static final int l = a.P0.intValue();
    public static final int m = Version.intValueFor(2, 4, 0);

    public static void a(Version version) {
        NullArgumentException.check("incompatibleImprovements", version);
        int iIntValue = version.intValue();
        if (iIntValue <= a.x2().intValue()) {
            if (iIntValue < f21330a) {
                throw new IllegalArgumentException("\"incompatibleImprovements\" must be at least 2.3.0.");
            }
            return;
        }
        throw new IllegalArgumentException("The FreeMarker version requested by \"incompatibleImprovements\" was " + version + ", but the installed FreeMarker version is only " + a.x2() + ". You may need to upgrade FreeMarker in your project.");
    }

    public static f5 b(TemplateException templateException) {
        return templateException.getBlamedExpression();
    }

    public static Set c(a aVar, boolean z) {
        return aVar.e0(z);
    }

    public static xg d(Version version) {
        return a.S1(version);
    }

    public static Locale e() {
        return a.X1();
    }

    public static boolean f(Version version) {
        return a.Y1(version);
    }

    public static st3 g(Version version) {
        return a.c2(version);
    }

    public static TimeZone h() {
        return a.i2();
    }

    public static boolean i(Version version) {
        return a.j2(version);
    }

    public static int j(z7 z7Var) {
        return k(z7Var.y());
    }

    public static int k(Template template) {
        return template.e2().intValue();
    }

    public static void l(Template template, boolean z) {
        template.g2(z);
    }

    public static void m(Template template, ap2 ap2Var) {
        template.j2(ap2Var);
    }

    public static void n(int i2) {
        if (i2 != 21 && i2 != 22 && i2 != 20) {
            throw new IllegalArgumentException("\"auto_escaping\" can only be set to one of these: Configuration.ENABLE_AUTO_ESCAPING_IF_DEFAULT, or Configuration.ENABLE_AUTO_ESCAPING_IF_SUPPORTEDor Configuration.DISABLE_AUTO_ESCAPING");
        }
    }

    public static void o(int i2) {
        if (i2 != 10 && i2 != 11 && i2 != 12) {
            throw new IllegalArgumentException("\"naming_convention\" can only be set to one of these: Configuration.AUTO_DETECT_NAMING_CONVENTION, or Configuration.LEGACY_NAMING_CONVENTIONor Configuration.CAMEL_CASE_NAMING_CONVENTION");
        }
    }

    public static void p(int i2) {
        if (i2 != 20 && i2 != 21 && i2 != 22) {
            throw new IllegalArgumentException("\"interpolation_syntax\" can only be set to one of these: Configuration.LEGACY_INTERPOLATION_SYNTAX, Configuration.DOLLAR_INTERPOLATION_SYNTAX, or Configuration.SQUARE_BRACKET_INTERPOLATION_SYNTAX");
        }
    }

    public static void q(int i2) {
        if (i2 != 0 && i2 != 2 && i2 != 1) {
            throw new IllegalArgumentException("\"tag_syntax\" can only be set to one of these: Configuration.AUTO_DETECT_TAG_SYNTAX, Configuration.ANGLE_BRACKET_TAG_SYNTAX, or Configuration.SQUARE_BRACKET_TAG_SYNTAX");
        }
    }
}
