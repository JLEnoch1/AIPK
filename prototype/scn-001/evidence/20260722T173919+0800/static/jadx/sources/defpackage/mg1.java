package defpackage;

import io.sentry.SentryOptions;
import io.sentry.a0;
import java.util.List;
import org.jetbrains.annotations.ApiStatus;

/* JADX INFO: loaded from: classes5.dex */
@ApiStatus.Internal
public interface mg1 {
    void a(lg1 lg1Var);

    a0 b(lg1 lg1Var, List<tr2> list, SentryOptions sentryOptions);

    void close();

    boolean isRunning();

    void start();
}
