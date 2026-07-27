package defpackage;

import io.sentry.MeasurementUnit;
import io.sentry.metrics.MetricType;
import java.util.Map;
import org.jetbrains.annotations.ApiStatus;

/* JADX INFO: loaded from: classes5.dex */
@ApiStatus.Internal
public abstract class xa2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final MetricType f27693a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f27694b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final MeasurementUnit f27695c;
    private final Map<String, String> d;

    public String a() {
        return this.f27694b;
    }

    public Map<String, String> b() {
        return this.d;
    }

    public MeasurementUnit c() {
        return this.f27695c;
    }

    public abstract int d();

    public abstract Iterable<?> e();

    public MetricType getType() {
        return this.f27693a;
    }
}
