package defpackage;

import io.sentry.SpanStatus;
import io.sentry.o1;
import io.sentry.protocol.TransactionNameSource;
import org.jetbrains.annotations.ApiStatus;

/* JADX INFO: loaded from: classes5.dex */
public interface lg1 extends ig1 {
    mg3 d();

    TransactionNameSource f();

    @ApiStatus.Internal
    void g(SpanStatus spanStatus, boolean z, jd1 jd1Var);

    String getName();

    o1 l();

    void m();
}
