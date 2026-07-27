package freemarker.core;

import freemarker.template.utility.DateUtil;
import java.util.Date;
import java.util.TimeZone;

/* JADX INFO: loaded from: classes5.dex */
final class q5 extends o5 {
    q5(String str, int i, int i2, boolean z, TimeZone timeZone, p5 p5Var, Environment environment) throws UnknownDateTypeFormattingUnsupportedException, InvalidFormatParametersException {
        super(str, i, i2, z, timeZone, p5Var, environment);
    }

    @Override // freemarker.core.o5
    protected String h(Date date, boolean z, boolean z2, boolean z3, int i, TimeZone timeZone, DateUtil.b bVar) {
        return DateUtil.b(date, z, z2, z2 && z3, i, timeZone, bVar);
    }

    @Override // freemarker.core.o5
    protected String i() {
        return "ISO 8601 (subset) date";
    }

    @Override // freemarker.core.o5
    protected String j() {
        return "ISO 8601 (subset) date-time";
    }

    @Override // freemarker.core.o5
    protected String k() {
        return "ISO 8601 (subset) time";
    }

    @Override // freemarker.core.o5
    protected boolean l() {
        return false;
    }

    @Override // freemarker.core.o5
    protected Date n(String str, TimeZone timeZone, DateUtil.a aVar) throws DateUtil.DateParseException {
        return DateUtil.k(str, timeZone, aVar);
    }

    @Override // freemarker.core.o5
    protected Date o(String str, TimeZone timeZone, DateUtil.a aVar) throws DateUtil.DateParseException {
        return DateUtil.l(str, timeZone, aVar);
    }

    @Override // freemarker.core.o5
    protected Date p(String str, TimeZone timeZone, DateUtil.a aVar) throws DateUtil.DateParseException {
        return DateUtil.m(str, timeZone, aVar);
    }
}
