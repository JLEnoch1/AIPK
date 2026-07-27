package freemarker.core;

import defpackage.nt3;
import java.util.Locale;
import java.util.TimeZone;

/* JADX INFO: loaded from: classes5.dex */
class h8 extends p5 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final h8 f21068c = new h8();

    private h8() {
    }

    @Override // defpackage.ot3
    public nt3 a(String str, int i, Locale locale, TimeZone timeZone, boolean z, Environment environment) throws UnknownDateTypeFormattingUnsupportedException, InvalidFormatParametersException {
        return new g8(str, 2, i, z, timeZone, this, environment);
    }
}
