package io.sentry;

import defpackage.kl2;
import defpackage.mf1;
import defpackage.pl2;
import defpackage.pr1;
import defpackage.xq1;
import java.io.IOException;
import java.util.Locale;

/* JADX INFO: loaded from: classes5.dex */
public enum SentryLevel implements pr1 {
    DEBUG,
    INFO,
    WARNING,
    ERROR,
    FATAL;

    public static final class a implements xq1<SentryLevel> {
        @Override // defpackage.xq1
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public SentryLevel a(kl2 kl2Var, mf1 mf1Var) throws Exception {
            return SentryLevel.valueOf(kl2Var.nextString().toUpperCase(Locale.ROOT));
        }
    }

    @Override // defpackage.pr1
    public void serialize(pl2 pl2Var, mf1 mf1Var) throws IOException {
        pl2Var.h(name().toLowerCase(Locale.ROOT));
    }
}
