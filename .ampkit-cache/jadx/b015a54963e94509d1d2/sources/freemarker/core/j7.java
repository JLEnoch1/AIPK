package freemarker.core;

import anetwork.channel.util.RequestConstant;
import defpackage.iq3;
import defpackage.lu3;
import defpackage.nu3;
import defpackage.yi4;
import freemarker.template.Template;
import freemarker.template.TemplateException;
import java.util.Arrays;

/* JADX INFO: loaded from: classes5.dex */
final class j7 extends w7 {
    static final String[] l = {"booleanFormat", "boolean_format", "classicCompatible", "classic_compatible", "dateFormat", "date_format", "datetimeFormat", "datetime_format", "locale", "numberFormat", "number_format", "outputEncoding", "output_encoding", "sqlDateAndTimeTimeZone", "sql_date_and_time_time_zone", "timeFormat", "timeZone", "time_format", "time_zone", "urlEscapingCharset", "url_escaping_charset"};
    private final String j;
    private final f5 k;

    /* JADX WARN: Removed duplicated region for block: B:20:0x005e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    j7(Token token, i5 i5Var, f5 f5Var, freemarker.template.a aVar) throws ParseException {
        String str = token.image;
        if (Arrays.binarySearch(l, str) >= 0) {
            this.j = str;
            this.k = f5Var;
            return;
        }
        StringBuilder sb = new StringBuilder();
        boolean z = true;
        if (!freemarker.template.n.c(aVar, true).contains(str) && !freemarker.template.n.c(aVar, false).contains(str)) {
            sb.append("Unknown setting name: ");
            sb.append(iq3.G(str));
            sb.append(".");
            sb.append(" The allowed setting names are: ");
            int i = i5Var.o;
            i = i == 10 ? 11 : i;
            int i2 = 0;
            while (true) {
                String[] strArr = l;
                if (i2 >= strArr.length) {
                    break;
                }
                int iB = yi4.b(strArr[i2]);
                if (i == 12) {
                    if (iB != 11) {
                        if (z) {
                            z = false;
                        } else {
                            sb.append(", ");
                        }
                        sb.append(strArr[i2]);
                    }
                } else if (iB != 12) {
                }
                i2++;
            }
        } else {
            sb.append("The setting name is recognized, but changing this setting from inside a template isn't supported.");
        }
        throw new ParseException(sb.toString(), (Template) null, token);
    }

    @Override // freemarker.core.w7
    w7[] F(Environment environment) throws TemplateException {
        freemarker.template.l lVarK = this.k.K(environment);
        environment.z1(this.j, lVarK instanceof nu3 ? ((nu3) lVarK).getAsString() : lVarK instanceof freemarker.template.j ? ((freemarker.template.j) lVarK).getAsBoolean() ? RequestConstant.TRUE : RequestConstant.FALSE : lVarK instanceof lu3 ? ((lu3) lVarK).getAsNumber().toString() : this.k.M(environment));
        return null;
    }

    @Override // freemarker.core.w7
    protected String J(boolean z) {
        StringBuilder sb = new StringBuilder();
        if (z) {
            sb.append('<');
        }
        sb.append(q());
        sb.append(' ');
        sb.append(yi4.f(this.j));
        sb.append('=');
        sb.append(this.k.n());
        if (z) {
            sb.append("/>");
        }
        return sb.toString();
    }

    @Override // freemarker.core.z7
    String q() {
        return "#setting";
    }

    @Override // freemarker.core.z7
    int s() {
        return 2;
    }

    @Override // freemarker.core.z7
    h7 t(int i) {
        if (i == 0) {
            return h7.g;
        }
        if (i == 1) {
            return h7.f;
        }
        throw new IndexOutOfBoundsException();
    }

    @Override // freemarker.core.z7
    Object u(int i) {
        if (i == 0) {
            return this.j;
        }
        if (i == 1) {
            return this.k;
        }
        throw new IndexOutOfBoundsException();
    }
}
