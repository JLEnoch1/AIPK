package freemarker.core;

import freemarker.template.utility.DateUtil;
import java.util.Date;
import java.util.TimeZone;

/* JADX INFO: loaded from: classes5.dex */
final class g8 extends o5 {
    g8(String str, int i, int i2, boolean z, TimeZone timeZone, p5 p5Var, Environment environment) throws UnknownDateTypeFormattingUnsupportedException, InvalidFormatParametersException {
        super(str, i, i2, z, timeZone, p5Var, environment);
    }

    @Override // freemarker.core.o5
    protected String h(Date date, boolean z, boolean z2, boolean z3, int i, TimeZone timeZone, DateUtil.b bVar) {
        return DateUtil.d(date, z, z2, z3, i, timeZone, bVar);
    }

    @Override // freemarker.core.o5
    protected String i() {
        return "W3C XML Schema date";
    }

    @Override // freemarker.core.o5
    protected String j() {
        return "W3C XML Schema dateTime";
    }

    @Override // freemarker.core.o5
    protected String k() {
        return "W3C XML Schema time";
    }

    @Override // freemarker.core.o5
    protected boolean l() {
        return true;
    }

    @Override // freemarker.core.o5
    protected Date n(String str, TimeZone timeZone, DateUtil.a aVar) throws DateUtil.DateParseException {
        return DateUtil.p(str, timeZone, aVar);
    }

    @Override // freemarker.core.o5
    protected Date o(String str, TimeZone timeZone, DateUtil.a aVar) throws DateUtil.DateParseException {
        return DateUtil.q(str, timeZone, aVar);
    }

    @Override // freemarker.core.o5
    protected Date p(String str, TimeZone timeZone, DateUtil.a aVar) throws DateUtil.DateParseException {
        return DateUtil.r(str, timeZone, aVar);
    }
}
