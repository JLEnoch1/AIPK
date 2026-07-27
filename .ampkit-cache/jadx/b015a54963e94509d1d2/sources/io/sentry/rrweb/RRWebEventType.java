package io.sentry.rrweb;

import defpackage.kl2;
import defpackage.mf1;
import defpackage.pl2;
import defpackage.pr1;
import defpackage.xq1;
import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
public enum RRWebEventType implements pr1 {
    DomContentLoaded,
    Load,
    FullSnapshot,
    IncrementalSnapshot,
    Meta,
    Custom,
    Plugin;

    public static final class a implements xq1<RRWebEventType> {
        @Override // defpackage.xq1
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public RRWebEventType a(kl2 kl2Var, mf1 mf1Var) throws Exception {
            return RRWebEventType.values()[kl2Var.nextInt()];
        }
    }

    @Override // defpackage.pr1
    public void serialize(pl2 pl2Var, mf1 mf1Var) throws IOException {
        pl2Var.a(ordinal());
    }
}
