package freemarker.core;

import anetwork.channel.util.RequestConstant;
import defpackage.lu3;
import defpackage.nu3;
import defpackage.yi4;
import freemarker.template.TemplateException;

/* JADX INFO: loaded from: classes5.dex */
final class j7 extends w7 {
    static final String[] l = {"booleanFormat", "boolean_format", "classicCompatible", "classic_compatible", "dateFormat", "date_format", "datetimeFormat", "datetime_format", "locale", "numberFormat", "number_format", "outputEncoding", "output_encoding", "sqlDateAndTimeTimeZone", "sql_date_and_time_time_zone", "timeFormat", "timeZone", "time_format", "time_zone", "urlEscapingCharset", "url_escaping_charset"};
    private final String j;
    private final f5 k;

    /* JADX WARN: Removed duplicated region for block: B:20:0x005e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    j7(freemarker.core.Token r7, freemarker.core.i5 r8, freemarker.core.f5 r9, freemarker.template.a r10) throws freemarker.core.ParseException {
        /*
            r6 = this;
            r6.<init>()
            java.lang.String r0 = r7.image
            java.lang.String[] r1 = freemarker.core.j7.l
            int r1 = java.util.Arrays.binarySearch(r1, r0)
            if (r1 >= 0) goto L7f
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            r9.<init>()
            r1 = 1
            java.util.Set r2 = freemarker.template.n.c(r10, r1)
            boolean r2 = r2.contains(r0)
            if (r2 != 0) goto L6f
            r2 = 0
            java.util.Set r10 = freemarker.template.n.c(r10, r2)
            boolean r10 = r10.contains(r0)
            if (r10 != 0) goto L6f
            java.lang.String r10 = "Unknown setting name: "
            r9.append(r10)
            java.lang.String r10 = defpackage.iq3.G(r0)
            r9.append(r10)
            java.lang.String r10 = "."
            r9.append(r10)
            java.lang.String r10 = " The allowed setting names are: "
            r9.append(r10)
            int r8 = r8.o
            r10 = 10
            r0 = 11
            if (r8 == r10) goto L47
            goto L49
        L47:
            r8 = 11
        L49:
            r10 = 0
        L4a:
            java.lang.String[] r3 = freemarker.core.j7.l
            int r4 = r3.length
            if (r10 >= r4) goto L74
            r4 = r3[r10]
            int r4 = defpackage.yi4.b(r4)
            r5 = 12
            if (r8 != r5) goto L5c
            if (r4 == r0) goto L6c
            goto L5e
        L5c:
            if (r4 == r5) goto L6c
        L5e:
            if (r1 == 0) goto L62
            r1 = 0
            goto L67
        L62:
            java.lang.String r4 = ", "
            r9.append(r4)
        L67:
            r3 = r3[r10]
            r9.append(r3)
        L6c:
            int r10 = r10 + 1
            goto L4a
        L6f:
            java.lang.String r8 = "The setting name is recognized, but changing this setting from inside a template isn't supported."
            r9.append(r8)
        L74:
            freemarker.core.ParseException r8 = new freemarker.core.ParseException
            java.lang.String r9 = r9.toString()
            r10 = 0
            r8.<init>(r9, r10, r7)
            throw r8
        L7f:
            r6.j = r0
            r6.k = r9
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: freemarker.core.j7.<init>(freemarker.core.Token, freemarker.core.i5, freemarker.core.f5, freemarker.template.a):void");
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
