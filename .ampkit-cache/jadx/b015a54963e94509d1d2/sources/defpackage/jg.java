package defpackage;

import io.sentry.SentryOptions;
import org.jetbrains.annotations.ApiStatus;

/* JADX INFO: loaded from: classes5.dex */
@ApiStatus.Internal
public final class jg implements pg1 {
    @Override // defpackage.pg1
    public og1 a(SentryOptions sentryOptions, p63 p63Var) {
        tl2.c(sentryOptions, "options is required");
        tl2.c(p63Var, "requestDetails is required");
        return new bg(sentryOptions, new c43(sentryOptions), sentryOptions.getTransportGate(), p63Var);
    }
}
