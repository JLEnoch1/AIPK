package defpackage;

import io.sentry.Instrumenter;
import io.sentry.MeasurementUnit;
import io.sentry.SpanStatus;
import io.sentry.p1;
import io.sentry.t1;
import org.jetbrains.annotations.ApiStatus;

/* JADX INFO: loaded from: classes5.dex */
public interface ig1 {
    @ApiStatus.Internal
    ig1 a(String str, String str2, gf3 gf3Var, Instrumenter instrumenter);

    void b(SpanStatus spanStatus, gf3 gf3Var);

    @ApiStatus.Internal
    boolean c(gf3 gf3Var);

    void e(String str, Number number);

    void finish();

    String getDescription();

    SpanStatus getStatus();

    @ApiStatus.Experimental
    t1 h();

    void i(String str, Object obj);

    boolean isFinished();

    void j(SpanStatus spanStatus);

    void k(String str, Number number, MeasurementUnit measurementUnit);

    p1 n();

    @ApiStatus.Internal
    gf3 o();

    @ApiStatus.Internal
    gf3 p();

    void setDescription(String str);
}
