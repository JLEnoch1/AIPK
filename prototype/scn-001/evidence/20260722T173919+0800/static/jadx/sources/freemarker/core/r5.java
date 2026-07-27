package freemarker.core;

import defpackage.nt3;
import java.util.Locale;
import java.util.TimeZone;

/* JADX INFO: loaded from: classes5.dex */
class r5 extends p5 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final r5 f21156c = new r5();

    private r5() {
    }

    @Override // defpackage.ot3
    public nt3 a(String str, int i, Locale locale, TimeZone timeZone, boolean z, Environment environment) throws UnknownDateTypeFormattingUnsupportedException, InvalidFormatParametersException {
        return new q5(str, 3, i, z, timeZone, this, environment);
    }
}
